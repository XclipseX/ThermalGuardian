package com.samsung.android.thermalguardian.provider;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.activity.d;
import b5.f;
import java.util.Map;
import java.util.Random;
import k5.j;
import l5.a;
import y0.r0;
import y4.b;
import z4.c;
import z4.e;
import z4.h;

/* compiled from: r8-map-id-8300ef66b8af224e8c0e4c66aae3822b933fb54195df4192a59f6928b603736d */
/* loaded from: classes.dex */
public class ThrottlingLevelChangeReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Integer num;
        String action = intent.getAction();
        a.v("ThrottlingLevelChangeReceiver", "ThrottlingLevelChangeReceiver onReceive, action is " + action);
        if (TextUtils.isEmpty(action)) {
            return;
        }
        Application application = (Application) context.getApplicationContext();
        if (h.f8027g == null) {
            h.f8027g = new h(application);
        }
        h hVar = h.f8027g;
        if ("com.sec.android.sdhms.action.THERMAL_THROTTLING_DELTA_CHANGED".equals(action)) {
            long longExtra = intent.getLongExtra("time", 0L);
            int intExtra = intent.getIntExtra("delta", 0);
            if (longExtra > 0) {
                f fVar = new f(intExtra, longExtra);
                hVar.getClass();
                h.j(new d(25, fVar));
                a.v("ThrottlingLevelChangeReceiver", "throttling level is changed " + y4.d.b(longExtra) + ", " + intExtra);
            } else {
                a.v("ThrottlingLevelChangeReceiver", "adding test throttling level data");
                long currentTimeMillis = System.currentTimeMillis();
                Random random = new Random();
                for (int i = 0; i < 5; i++) {
                    f fVar2 = new f(random.nextInt(4) - 2, currentTimeMillis - ((random.nextInt() % 24) * 3600000));
                    hVar.getClass();
                    h.j(new d(25, fVar2));
                }
            }
            ca.f.b().e(new j());
            return;
        }
        if ("com.sec.android.sdhms.action.INIT_COMPLETED".equals(action)) {
            r0 r0Var = hVar.f8035c;
            if (r0Var.c()) {
                a.v("GG.TG.DM", " updateThrottlingLevelFromDB skip ");
            } else {
                h.j(new e(hVar, 5));
            }
            if (y4.e.b()) {
                if (r0Var.c()) {
                    a.v("GG.TG.DM", " updateThermalControlFlagFromDB skip ");
                } else {
                    SharedPreferences r3 = a.r(hVar.d.getApplicationContext());
                    int i10 = 0;
                    for (Map.Entry entry : b.d.entrySet()) {
                        String str = (String) entry.getKey();
                        if (r3.getBoolean(str, false) && (num = (Integer) entry.getValue()) != null) {
                            a.l("ThermalGuardian", "getThermalControl key=" + str + " value=" + num);
                            i10 |= num.intValue();
                        }
                    }
                    h.k(new c(hVar, i10, 3));
                }
            }
            if (y4.e.b()) {
                if (r0Var.c()) {
                    a.v("GG.TG.DM", "updateHeavyLoadAppFromDB skip ");
                } else {
                    h.j(new e(hVar, 4));
                }
            }
        }
    }
}
