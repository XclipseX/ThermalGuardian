package com.samsung.android.thermalguardian;

import android.app.Application;
import android.content.Context;
import d7.j;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import l2.q;
import l2.w;
import l5.a;
import r5.c;
import u2.e;
import u2.m;

/* compiled from: r8-map-id-8300ef66b8af224e8c0e4c66aae3822b933fb54195df4192a59f6928b603736d */
/* loaded from: classes.dex */
public class ThermalGuardianApplication extends Application {
    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        e.f7083a = new c(this);
        a.v("GG-DiagMonLog", "setUp : " + getPackageName());
        try {
            l6.c.a0(this);
            l6.c.o(this);
        } catch (Error e10) {
            a.m("GG-DiagMonLog", " setup error " + e10);
        } catch (Exception e11) {
            a.m("GG-DiagMonLog", " setup exception " + e11);
        }
        Context applicationContext = getApplicationContext();
        j.e(applicationContext, "context");
        try {
            TimeUnit timeUnit = TimeUnit.DAYS;
            q qVar = new q();
            TimeUnit timeUnit2 = TimeUnit.HOURS;
            j.e(timeUnit2, "timeUnit");
            ((m) qVar.f2459c).f7107g = timeUnit2.toMillis(1L);
            if (Long.MAX_VALUE - System.currentTimeMillis() <= ((m) qVar.f2459c).f7107g) {
                throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
            }
            ((LinkedHashSet) qVar.d).add("GG.TG.Weekly.worker");
            j.b(new m2.m(m2.q.Q(applicationContext.getApplicationContext()), "GG.TG.Weekly.worker", 2, Collections.singletonList((w) qVar.b()), 0).a0());
        } catch (Exception e12) {
            a.m("GG.WeeklyWorkManager", e12.toString());
        }
    }
}
