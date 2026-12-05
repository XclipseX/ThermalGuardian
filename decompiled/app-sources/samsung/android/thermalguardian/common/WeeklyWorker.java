package com.samsung.android.thermalguardian.common;

import a9.f;
import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.samsung.android.sdhms.SemDeviceHealthManager;
import com.samsung.android.thermalguardian.R;
import com.sec.android.sdhmssdk.SdhmsSDK;
import d7.j;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import l2.l;
import l5.a;
import u2.e;
import y0.r0;
import y4.b;

/* compiled from: r8-map-id-8300ef66b8af224e8c0e4c66aae3822b933fb54195df4192a59f6928b603736d */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/samsung/android/thermalguardian/common/WeeklyWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "ThermalGuardian_release"}, k = f.d, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class WeeklyWorker extends Worker {
    public final Context i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeeklyWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        j.e(context, "context");
        j.e(workerParameters, "workerParams");
        this.i = context.getApplicationContext();
    }

    public static void f(Context context) {
        Integer num;
        a.v("GG.TG.WeeklyWorker", "sendStatusLog");
        r0 r0Var = new r0(context.getApplicationContext());
        e.f7083a.e(context.getString(R.string.status_ThresholdValue), String.valueOf(new SemDeviceHealthManager().getThermalThrottlingDelta() + 38));
        int i = Settings.Global.getInt(context.getContentResolver(), "enhanced_processing", 0);
        boolean d = y4.e.d(context.getApplicationContext());
        String string = context.getString(R.string.status_ProcessingSpeed);
        j.d(string, "getString(...)");
        if (!d) {
            i = -1;
        }
        e.f7083a.e(string, String.valueOf(i));
        SharedPreferences r3 = a.r(context);
        int i10 = 0;
        for (Map.Entry entry : b.d.entrySet()) {
            if (r3.getBoolean((String) entry.getKey(), false) && (num = (Integer) entry.getValue()) != null) {
                i10 |= num.intValue();
            }
        }
        String string2 = context.getString(R.string.status_AdditionalSetting);
        j.d(string2, "getString(...)");
        e.f7083a.e(string2, String.valueOf(i10));
        SdhmsSDK sdhmsSDK = (SdhmsSDK) r0Var.f7898a;
        List heavyLoadApps = sdhmsSDK != null ? sdhmsSDK.getHeavyLoadApps() : null;
        int size = heavyLoadApps != null ? heavyLoadApps.size() : 0;
        String string3 = context.getString(R.string.status_RestrictedAppsCount);
        j.d(string3, "getString(...)");
        e.f7083a.e(string3, String.valueOf(size));
        Calendar calendar = Calendar.getInstance();
        if (calendar.get(12) > 0) {
            calendar.add(11, 1);
        }
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        ArrayList b10 = r0Var.b(timeInMillis - 172800000, timeInMillis);
        e.f7083a.e(context.getString(R.string.status_Overheat_count), String.valueOf(b10 != null ? b10.size() : 0));
    }

    @Override // androidx.work.Worker
    public final l e() {
        try {
            Context context = this.i;
            j.d(context, "appCtx");
            f(context);
        } catch (Error e10) {
            a.m("GG.TG.WeeklyWorker", e10.toString());
        } catch (Exception e11) {
            a.m("GG.TG.WeeklyWorker", e11.toString());
        }
        return new l(l2.f.f4030c);
    }
}
