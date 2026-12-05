# Thermal Guardian (com.samsung.android.thermalguardian) v9.0.07 — phân tích APK

## Tổng quan
- App hệ thống của Samsung (One UI), minSdk 33, targetSdk 37, versionCode 900700000, build 2026-06-29.
- Chức năng: theo dõi nhiệt độ máy, lịch sử throttling, ngưỡng nhiệt, và danh sách "app nặng" bị hạn chế.
- Chỉ ~20 class là code app thật (`com.samsung.android.thermalguardian.*`, `com.samsung.android.utilityapp.*`).
  ~2900 class còn lại là thư viện đã R8-obfuscate (AndroidX, Room, WorkManager, MPAndroidChart, Samsung SESL/One UI, Kotlin).
- Không có packer; `SEC-INF/` là token build/ký của Samsung. Native lib duy nhất `libDiagMonKey.so` chỉ trả `getSALTKey` cho Samsung Analytics.

## Thành phần (AndroidManifest)
| Thành phần | Vai trò |
|---|---|
| `HomeActivity` (launcher INFO) | Màn hình chính: biểu đồ nhiệt, thanh ngưỡng, các tuỳ chọn kiểm soát |
| `HeavyLoadAppActivity` | Quản lý danh sách app nặng bị hạn chế |
| `TipActivity` | Màn hình hướng dẫn |
| `ThrottlingLevelChangeReceiver` | Nhận broadcast từ SDHMS: `THERMAL_THROTTLING_DELTA_CHANGED`, `INIT_COMPLETED` |
| `WeeklyWorker` (WorkManager) | Gửi log trạng thái định kỳ (Samsung Analytics) |
| `ThermalRoomDatabase` | Room DB: `table_throttling_level(level_changed_time, level)`, `table_abuse_app(package_name)` |
| `AboutActivity`, `LicensesActivity`, `PermissionsActivity`, `NoticePermissionActivity` | UI chung của utilityapp |

Quyền đáng chú ý: `BATTERY_STATS`, `INTERACT_ACROSS_USERS` (signatureOrSystem – chỉ app hệ thống), `SSRM_NOTIFICATION_PERMISSION`,
`ACCESS_PROCESSING_SPEED`, `QUERY_ALL_PACKAGES`. Không có quyền INTERNET → app không tự gửi mạng.

## Luồng hoạt động chính
1. **ThermalGuardianApplication.onCreate**: khởi tạo Samsung Analytics (`l6.c.a0/o`), đăng ký `WeeklyWorker` (tag `GG.TG.Weekly.worker`, delay 1 giờ).
2. **Nguồn dữ liệu** là framework Samsung ẩn, không phải sensor chuẩn:
   - `SemDeviceHealthManager`: `getThermalStats` (lịch sử `skinTemperature`, chia theo 4 khoảng 60/30/20/10 phút = mảng `{3600000,1800000,1200000,600000}`),
     `getThermalThrottlingDelta`/`setThermalThrottlingDelta`, `getBatteryEventHistory` (lịch sử tắt/mở nguồn, bỏ qua đoạn tắt < 10 phút), `getProcessUsageStats`.
   - `SdhmsSDK` (`com.sec.android.sdhmssdk`, bọc bởi `y0.r0`): `getHeavyLoadApps/addHeavyLoadApps`, `getOverheatEventHistory`, `setThermalControlFlag`.
   - `SemTemperatureManager.getThermistor(9)` để kiểm tra thiết bị hỗ trợ.
3. **Ngưỡng nhiệt**: giá trị hiển thị = `delta + 38` (°C). Người dùng chỉnh bằng SeekBar → `setThermalThrottlingDelta(delta)` (`z4.h`).
4. **Thermal control flags** (bitmask, lưu SharedPreferences, gửi vào `SdhmsSDK.setThermalControlFlag`):
   - `pref_key_control_cpu_speed` = 1
   - `pref_key_control_brightness` = 2
   - `pref_key_control_hrr` (tốc độ làm tươi cao) = 4
   - `pref_key_control_network` (5G) = 8
5. **Receiver**: khi delta throttling đổi → lưu vào Room (`table_throttling_level`) và bắn event bus; nếu `time==0` thì chèn dữ liệu test ngẫu nhiên.
   Khi `INIT_COMPLETED` → nạp lại level/flag/heavy-load-apps từ DB vào SDHMS (nếu SDHMS < 2.0.0; từ 2.0.0 SDHMS tự giữ).
6. **Heavy load apps**: thêm/xoá package vào danh sách → `SdhmsSDK.addHeavyLoadApps` + ghi bản sao vào `table_abuse_app`.
7. **WeeklyWorker** gửi log: ngưỡng hiện tại, Processing Speed (`Settings.Global enhanced_processing`), bitmask control, số app bị hạn chế, số lần overheat 48h gần nhất.
8. Kiểm tra tính năng: `y4.e` – 5G (`ro.telephony.default_network >= 23`), HFR (floating feature `LCD_CONFIG_HFR_*`), Enhanced Processing, phiên bản SDHMS ≥ 1.1.0.

## Bảo mật / lưu ý
- Receiver `exported=false`, chỉ `HomeActivity` exported (MAIN/INFO). `allowBackup=false`.
- `DiagnosticsReceiver`, `ProfileInstallReceiver` exported nhưng được bảo vệ bằng quyền `DUMP` (mặc định của AndroidX).
- App **chỉ chạy đầy đủ trên máy Samsung** (cần framework `Sem*`, SDHMS, quyền signature). Trên máy khác sẽ lỗi ở các class `Sem*`.

## Công cụ & lệnh tái tạo
- jadx 1.5.1 (`--show-bad-code`, 8 lỗi decompile nhỏ trên 2757 class), apktool 2.10.0.
- Thư mục `decompiled/`: `app-sources/` (code app, đã bỏ R.java), `res/` (resource giải mã), `AndroidManifest.xml`, `apktool.yml`.
- Toàn bộ output đầy đủ (31 MB jadx) nằm ở scratchpad `/tmp/claude-0/s/306193736686/scratchpad/out/` và sẽ mất khi session kết thúc.
