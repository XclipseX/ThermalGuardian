package com.samsung.android.thermalguardian.presentation.home;

import a5.c;
import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.n0;
import androidx.fragment.app.u;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ca.l;
import ca.n;
import ca.o;
import com.github.mikephil.charting.charts.LineChart;
import com.samsung.android.feature.SemFloatingFeature;
import com.samsung.android.thermalguardian.R;
import com.samsung.android.thermalguardian.presentation.heavyLoadApp.view.HeavyLoadAppActivity;
import com.samsung.android.thermalguardian.presentation.home.HomeActivity;
import com.samsung.android.thermalguardian.presentation.widget.TemperatureChartLayout;
import com.samsung.android.thermalguardian.provider.ThermalRoomDatabase_Impl;
import com.samsung.android.utilityapp.common.aboutpage.AboutActivity;
import com.samsung.android.widget.SemTipPopup;
import g5.d;
import g5.i;
import g5.j;
import g5.m;
import g5.p;
import g5.q;
import g5.t;
import h.k;
import i5.e;
import i5.f;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import n5.a;
import org.greenrobot.eventbus.ThreadMode;
import q5.b;
import z4.h;

/* compiled from: r8-map-id-8300ef66b8af224e8c0e4c66aae3822b933fb54195df4192a59f6928b603736d */
/* loaded from: classes.dex */
public class HomeActivity extends a implements q, f, e, View.OnClickListener, b, q5.a {
    public static final /* synthetic */ int Z = 0;
    public c H;
    public p I;
    public t L;
    public SemTipPopup M;
    public d N;
    public g5.b O;
    public c5.b P;
    public c5.e Q;
    public boolean W;
    public int J = 0;
    public boolean K = false;
    public String R = "";
    public int S = 0;
    public int T = 0;
    public int U = 0;
    public final Handler V = new Handler(Looper.getMainLooper());
    public final i X = new i(this);
    public final m Y = new m(this, new Handler(Looper.getMainLooper()));

    public static void C(final HomeActivity homeActivity) {
        SemTipPopup semTipPopup = homeActivity.M;
        if ((semTipPopup == null || !semTipPopup.isShowing()) && l5.a.r(homeActivity).getBoolean("pref_key_thermal_control_tip", true) && homeActivity.H.f75r.f93w.getVisibility() != 8 && !homeActivity.H()) {
            if (homeActivity.M == null) {
                SemTipPopup semTipPopup2 = new SemTipPopup(homeActivity.H.f75r.f93w);
                homeActivity.M = semTipPopup2;
                semTipPopup2.setAction(homeActivity.getText(R.string.dont_show_again), new j(homeActivity, 1));
            }
            int[] iArr = new int[2];
            TextView textView = homeActivity.H.f75r.G;
            textView.getLocationInWindow(iArr);
            homeActivity.M.setMessage(homeActivity.getString(R.string.thorttling_threshold_control_help_tip));
            homeActivity.M.setTargetPosition(homeActivity.getResources().getDimensionPixelSize(R.dimen.smart_tip_margin) + textView.getWidth() + iArr[0], (textView.getHeight() / 2) + iArr[1]);
            homeActivity.M.setBackgroundColor(homeActivity.getColor(R.color.color_thumb_stick));
            homeActivity.M.setActionTextColor(homeActivity.getColor(R.color.color_tip_card));
            homeActivity.M.setOnStateChangeListener(new SemTipPopup.OnStateChangeListener() { // from class: g5.k
                public final void onStateChanged(int i) {
                    HomeActivity.E(HomeActivity.this, i);
                }
            });
            try {
                if (homeActivity.isFinishing() || homeActivity.isDestroyed()) {
                    return;
                }
                homeActivity.M.show(1);
                homeActivity.H.f75r.C.J = true;
            } catch (Exception e10) {
                l5.a.m("ThermalGuardian", "Exception " + e10.getMessage());
            }
        }
    }

    public static void D(HomeActivity homeActivity) {
        homeActivity.M.dismiss(false);
        SharedPreferences.Editor edit = l5.a.r(homeActivity).edit();
        edit.putBoolean("pref_key_thermal_control_tip", false);
        edit.apply();
    }

    public static void E(HomeActivity homeActivity, int i) {
        if (i == 2) {
            homeActivity.H.f75r.C.c();
            homeActivity.M.update();
        }
        if (i == 0) {
            TemperatureChartLayout temperatureChartLayout = homeActivity.H.f75r.C;
            temperatureChartLayout.J = false;
            if (temperatureChartLayout.K) {
                temperatureChartLayout.r(temperatureChartLayout.f2152j, temperatureChartLayout.f2153k + 2.0f);
                temperatureChartLayout.K = false;
            }
        }
    }

    public static void F(HomeActivity homeActivity) {
        SemTipPopup semTipPopup = homeActivity.M;
        if (semTipPopup != null && semTipPopup.isShowing()) {
            if (homeActivity.H()) {
                homeActivity.G();
            } else {
                int[] iArr = new int[2];
                TextView textView = homeActivity.H.f75r.G;
                textView.getLocationInWindow(iArr);
                homeActivity.M.setTargetPosition(homeActivity.getResources().getDimensionPixelSize(R.dimen.smart_tip_margin) + textView.getWidth() + iArr[0], textView.getHeight() + iArr[1]);
                homeActivity.M.update();
            }
        }
        homeActivity.H.f75r.C.n();
    }

    public final void G() {
        SemTipPopup semTipPopup = this.M;
        if (semTipPopup != null) {
            semTipPopup.dismiss(false);
            this.M = null;
        }
    }

    public final boolean H() {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        View view = this.H.f743g;
        view.getLocationInWindow(iArr2);
        TextView textView = this.H.f75r.G;
        textView.getLocationInWindow(iArr);
        return getResources().getDimensionPixelSize(R.dimen.smart_tip_margin) + (textView.getWidth() + iArr[0]) > view.getWidth() + iArr2[0] || textView.getHeight() + iArr[1] > view.getHeight() + iArr2[1];
    }

    public final boolean I() {
        return (this.H.f75r.f93w.getVisibility() == 8 || this.H.f75r.f89s.getVisibility() == 0 || this.K) ? false : true;
    }

    public final void J(int i) {
        k kVar;
        c5.e eVar;
        k kVar2;
        if (i != 0) {
            if (i == 1 && (eVar = this.Q) != null && (kVar2 = eVar.f5852r0) != null && kVar2.isShowing()) {
                this.Q.K(false, false);
                return;
            }
            return;
        }
        this.H.f75r.f91u.setProgress(this.T);
        c5.b bVar = this.P;
        if (bVar != null && (kVar = bVar.f5852r0) != null && kVar.isShowing()) {
            this.P.K(false, false);
        }
        K();
    }

    public final void K() {
        l5.a.l("ThermalGuardian", "onPeriodTimeDeselected");
        if (this.K) {
            this.H.f75r.f96z.f129p.setVisibility(8);
            this.H.f75r.D.setVisibility(0);
            this.H.f75r.f88r.setVisibility(0);
        } else {
            this.H.f75r.f93w.setVisibility(0);
            O();
        }
        this.H.f75r.f89s.setVisibility(8);
        this.H.f75r.C.p();
    }

    public final void L(int i) {
        if (i == 0) {
            M(R.string.event_Change_threshold, this.U + 38);
            p pVar = this.I;
            int i10 = this.U;
            h hVar = pVar.f3144c;
            hVar.getClass();
            h.k(new z4.c(hVar, i10, 1));
            K();
            return;
        }
        if (i != 1) {
            return;
        }
        int i11 = this.Q.f1630u0;
        if (i11 == 0) {
            p pVar2 = this.I;
            final String str = this.R;
            final ArrayList arrayList = pVar2.f3148h;
            if (arrayList.contains(str)) {
                l5.a.l("ThermalGuardian", " addHeavyLoadApp already contain");
            } else {
                arrayList.add(str);
                final h hVar2 = pVar2.f3144c;
                hVar2.getClass();
                final int i12 = 1;
                h.k(new Runnable() { // from class: z4.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i12) {
                            case 0:
                                boolean a7 = hVar2.f8035c.a(arrayList);
                                l5.a.v("ThermalGuardian", "deleteHeavyLoadApp " + a7);
                                if (a7) {
                                    final int i13 = 0;
                                    final String str2 = str;
                                    h.j(new Runnable() { // from class: z4.g
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i13) {
                                                case 0:
                                                    h.f8028h.d(new b5.a(str2));
                                                    return;
                                                default:
                                                    u2.j jVar = h.f8028h;
                                                    b5.a aVar = new b5.a(str2);
                                                    k5.c cVar = (k5.c) jVar.d;
                                                    ThermalRoomDatabase_Impl thermalRoomDatabase_Impl = (ThermalRoomDatabase_Impl) cVar.f3955e;
                                                    thermalRoomDatabase_Impl.b();
                                                    thermalRoomDatabase_Impl.c();
                                                    try {
                                                        ((k5.a) cVar.f3956f).i(aVar);
                                                        thermalRoomDatabase_Impl.n();
                                                        return;
                                                    } finally {
                                                        thermalRoomDatabase_Impl.j();
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                            default:
                                boolean a10 = hVar2.f8035c.a(arrayList);
                                l5.a.v("ThermalGuardian", "addHeavyLoadApp " + a10);
                                if (a10) {
                                    final int i14 = 1;
                                    final String str3 = str;
                                    h.j(new Runnable() { // from class: z4.g
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i14) {
                                                case 0:
                                                    h.f8028h.d(new b5.a(str3));
                                                    return;
                                                default:
                                                    u2.j jVar = h.f8028h;
                                                    b5.a aVar = new b5.a(str3);
                                                    k5.c cVar = (k5.c) jVar.d;
                                                    ThermalRoomDatabase_Impl thermalRoomDatabase_Impl = (ThermalRoomDatabase_Impl) cVar.f3955e;
                                                    thermalRoomDatabase_Impl.b();
                                                    thermalRoomDatabase_Impl.c();
                                                    try {
                                                        ((k5.a) cVar.f3956f).i(aVar);
                                                        thermalRoomDatabase_Impl.n();
                                                        return;
                                                    } finally {
                                                        thermalRoomDatabase_Impl.j();
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
        } else {
            p pVar3 = this.I;
            final String str2 = this.R;
            final ArrayList arrayList2 = pVar3.f3148h;
            if (arrayList2.contains(str2)) {
                arrayList2.remove(str2);
                final h hVar3 = pVar3.f3144c;
                hVar3.getClass();
                final int i13 = 0;
                h.k(new Runnable() { // from class: z4.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i13) {
                            case 0:
                                boolean a7 = hVar3.f8035c.a(arrayList2);
                                l5.a.v("ThermalGuardian", "deleteHeavyLoadApp " + a7);
                                if (a7) {
                                    final int i132 = 0;
                                    final String str22 = str2;
                                    h.j(new Runnable() { // from class: z4.g
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i132) {
                                                case 0:
                                                    h.f8028h.d(new b5.a(str22));
                                                    return;
                                                default:
                                                    u2.j jVar = h.f8028h;
                                                    b5.a aVar = new b5.a(str22);
                                                    k5.c cVar = (k5.c) jVar.d;
                                                    ThermalRoomDatabase_Impl thermalRoomDatabase_Impl = (ThermalRoomDatabase_Impl) cVar.f3955e;
                                                    thermalRoomDatabase_Impl.b();
                                                    thermalRoomDatabase_Impl.c();
                                                    try {
                                                        ((k5.a) cVar.f3956f).i(aVar);
                                                        thermalRoomDatabase_Impl.n();
                                                        return;
                                                    } finally {
                                                        thermalRoomDatabase_Impl.j();
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                            default:
                                boolean a10 = hVar3.f8035c.a(arrayList2);
                                l5.a.v("ThermalGuardian", "addHeavyLoadApp " + a10);
                                if (a10) {
                                    final int i14 = 1;
                                    final String str3 = str2;
                                    h.j(new Runnable() { // from class: z4.g
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i14) {
                                                case 0:
                                                    h.f8028h.d(new b5.a(str3));
                                                    return;
                                                default:
                                                    u2.j jVar = h.f8028h;
                                                    b5.a aVar = new b5.a(str3);
                                                    k5.c cVar = (k5.c) jVar.d;
                                                    ThermalRoomDatabase_Impl thermalRoomDatabase_Impl = (ThermalRoomDatabase_Impl) cVar.f3955e;
                                                    thermalRoomDatabase_Impl.b();
                                                    thermalRoomDatabase_Impl.c();
                                                    try {
                                                        ((k5.a) cVar.f3956f).i(aVar);
                                                        thermalRoomDatabase_Impl.n();
                                                        return;
                                                    } finally {
                                                        thermalRoomDatabase_Impl.j();
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                        }
                    }
                });
            } else {
                l5.a.l("ThermalGuardian", " deleteHeavyLoadApp don't have");
            }
        }
        M(R.string.event_apply_restrictedApp, i11 == 0 ? 1 : 0);
        this.L.c(this.I.f3148h, true);
    }

    public final void M(int i, int i10) {
        String string = getString(R.string.screen_ThermalGuardian_threshold_page);
        String string2 = getString(i);
        if (i10 != -1) {
            u2.e.f7083a.c(string, string2, String.valueOf(i10));
            return;
        }
        r5.c cVar = u2.e.f7083a;
        cVar.getClass();
        if (r5.c.f(string, string2)) {
            r5.a.a(new r5.b(cVar, string, string2, 1));
        }
    }

    public final void N(int i, int i10) {
        this.T = i;
        this.U = i10;
        c5.b bVar = (c5.b) m().C(c5.b.class.getName());
        this.P = bVar;
        if (bVar != null && bVar.n()) {
            n0 m10 = m();
            m10.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(m10);
            aVar.h(this.P);
            aVar.e(true, true);
            this.P = null;
        }
        if (this.P == null) {
            c5.b bVar2 = new c5.b();
            this.P = bVar2;
            bVar2.t0 = this;
            bVar2.f5853s0 = this;
        }
        int i11 = this.U;
        if (i11 < 0) {
            this.P.f1625u0 = String.format(getString(R.string.change_control_level_message_decreased), Integer.valueOf(Math.abs(i10)));
        } else if (i11 > 0) {
            this.P.f1625u0 = String.format(getString(R.string.change_control_level_message_increased), Integer.valueOf(Math.abs(i10)));
        } else {
            this.P.f1625u0 = getString(R.string.change_control_level_message_default);
        }
        c5.b bVar3 = this.P;
        n0 m11 = m();
        String name = c5.b.class.getName();
        bVar3.f951n0 = false;
        bVar3.f952o0 = true;
        m11.getClass();
        androidx.fragment.app.a aVar2 = new androidx.fragment.app.a(m11);
        aVar2.f812o = true;
        aVar2.f(0, bVar3, name, 1);
        aVar2.e(false, true);
    }

    public final void O() {
        int i = Settings.Global.getInt(getContentResolver(), "enhanced_processing", 0);
        this.H.f75r.H.setText(getString(i == 2 ? R.string.maximum : R.string.high_processing_speed));
        boolean z8 = true;
        if (i != 1 && i != 2) {
            z8 = false;
        }
        boolean d = y4.e.d(getApplicationContext());
        String string = getString(R.string.status_ProcessingSpeed);
        if (!d) {
            i = -1;
        }
        u2.e.f7083a.e(string, String.valueOf(i));
        if (!d || !z8) {
            this.H.f75r.f94x.setVisibility(8);
        } else {
            this.H.f75r.f94x.setVisibility(0);
            this.H.f75r.A.setOnClickListener(this);
        }
    }

    public final void P(int i, boolean z8) {
        this.H.f75r.f93w.setVisibility(0);
        this.H.f75r.f91u.setProgress(i);
        if (z8) {
            this.H.f75r.f93w.post(new g5.h(this, 1));
        }
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onClick(View view) {
        l5.a.l("ThermalGuardian", "onClick:" + view.getId());
        int id = view.getId();
        if (id == R.id.seekbar_add) {
            int progress = this.H.f75r.f91u.getProgress();
            if (progress == this.J) {
                l5.a.v("ThermalGuardian", " currentPosition = Max supported ");
                return;
            } else {
                N(progress, progress + 1);
                return;
            }
        }
        if (id == R.id.seekbar_remove) {
            int progress2 = this.H.f75r.f91u.getProgress();
            if (progress2 == (-this.J)) {
                l5.a.v("ThermalGuardian", " currentPosition = Min supported ");
                return;
            } else {
                N(progress2, progress2 - 1);
                return;
            }
        }
        if (id == R.id.processing_speed_button) {
            M(R.string.event_Select_processingSpeed, -1);
            try {
                String string = SemFloatingFeature.getInstance().getString("SEC_FLOATING_FEATURE_SMARTMANAGER_CONFIG_PACKAGE_NAME");
                Intent intent = new Intent();
                intent.setAction("com.samsung.android.sm.ACTION_ENHANCED_PROCESSING");
                intent.setPackage(string);
                intent.setFlags(872415232);
                startActivity(intent);
                return;
            } catch (ActivityNotFoundException e10) {
                l5.a.m("ThermalGuardian", "Exception. startDeviceCare." + e10);
                return;
            }
        }
        if (id == R.id.additional_setting_layout) {
            if (this.O == null) {
                this.O = new g5.b(this, this.S);
            }
            M(R.string.event_Select_additionalSetting, -1);
            g5.b bVar = this.O;
            i iVar = new i(this);
            bVar.getClass();
            bVar.f3111e = iVar;
            g5.b bVar2 = this.O;
            bVar2.getClass();
            int i = this.S;
            bVar2.a().setOnCancelListener(bVar2);
            bVar2.a().i.f3260f.setPadding(0, bVar2.f3116k, 0, 0);
            bVar2.a().show();
            if (i >= 0 && (i != 0 || SystemClock.elapsedRealtime() >= 300000)) {
                bVar2.f3112f = i;
            }
            int i10 = bVar2.f3112f;
            boolean[] zArr = bVar2.i;
            int length = bVar2.f3113g.length - 1;
            if (length >= 0) {
                int i11 = 0;
                while (true) {
                    Object obj = bVar2.f3115j.get(i11);
                    d7.j.d(obj, "get(...)");
                    boolean z8 = (((Number) obj).intValue() & i10) != 0;
                    zArr[i11] = z8;
                    bVar2.f3114h[i11] = z8;
                    bVar2.a().i.f3260f.setItemChecked(i11, false);
                    if (i11 == length) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            bVar2.b(false);
        }
    }

    @Override // h.n, androidx.activity.m, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.H.f75r.C.getLowestVisibleXValue();
        this.V.postDelayed(new g5.h(this, 0), 50L);
    }

    @Override // n5.a, h.n, androidx.activity.m, android.app.Activity
    public final void onCreate(Bundle bundle) {
        o oVar;
        Method[] methods;
        l lVar;
        boolean a7;
        super.onCreate(bundle);
        getApplicationContext();
        int i = 0;
        if (!y4.e.e()) {
            Toast.makeText(this, y4.a.c() ? R.string.tablet_not_supported : R.string.phone_not_supported, 0).show();
            finish();
            return;
        }
        this.H = (c) androidx.databinding.e.c(this, R.layout.activity_home);
        z();
        u(this.B);
        a.a l10 = l();
        boolean z8 = true;
        if (l10 != null) {
            l10.h0();
            l10.e0(!this.G);
        }
        y(getString(R.string.app_name));
        this.H.f75r.C.setOnPeriodTimeSelected(this);
        this.H.f75r.C.setOnCPUTabSelected(this);
        A(this);
        l5.a.l("ThermalGuardian", "initSeekBar ");
        this.H.f75r.f91u.setMode(8);
        this.H.f75r.f91u.setOnSeekBarChangeListener(new g5.l((Object) this));
        this.H.f75r.f96z.f129p.setLayoutManager(new LinearLayoutManager(1));
        d dVar = new d(this);
        this.N = dVar;
        this.H.f75r.f96z.f129p.setAdapter(dVar);
        this.C.setRecyclerView(this.H.f75r.f96z.f129p);
        this.I = new p(getApplicationContext(), new WeakReference(this));
        l5.a.l("ThermalGuardian", " controlSeekBar");
        p pVar = this.I;
        if (pVar != null) {
            h hVar = pVar.f3144c;
            hVar.getClass();
            h.k(new z4.e(hVar, 6));
            h hVar2 = this.I.f3144c;
            hVar2.getClass();
            h.j(new z4.e(hVar2, 2));
        }
        ca.f b10 = ca.f.b();
        Class<?> cls = getClass();
        b10.i.getClass();
        ConcurrentHashMap concurrentHashMap = ca.p.f1702a;
        List list = (List) concurrentHashMap.get(cls);
        List list2 = list;
        if (list == null) {
            synchronized (ca.p.f1703b) {
                int i10 = 0;
                while (true) {
                    if (i10 >= 4) {
                        oVar = new o();
                        oVar.f1698b = new ArrayList();
                        oVar.f1699c = new HashMap();
                        oVar.d = new HashMap();
                        oVar.f1700e = new StringBuilder(128);
                        break;
                    }
                    try {
                        o[] oVarArr = ca.p.f1703b;
                        oVar = oVarArr[i10];
                        if (oVar != null) {
                            oVarArr[i10] = null;
                        } else {
                            i10++;
                        }
                    } finally {
                    }
                }
            }
            oVar.f1701f = cls;
            oVar.f1697a = false;
            while (true) {
                Class cls2 = (Class) oVar.f1701f;
                if (cls2 != null) {
                    try {
                        try {
                            methods = cls2.getDeclaredMethods();
                        } catch (Throwable unused) {
                            methods = ((Class) oVar.f1701f).getMethods();
                            oVar.f1697a = z8;
                        }
                        int length = methods.length;
                        int i11 = i;
                        while (i11 < length) {
                            Method method = methods[i11];
                            int modifiers = method.getModifiers();
                            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                                Class<?>[] parameterTypes = method.getParameterTypes();
                                if (parameterTypes.length == z8 && (lVar = (l) method.getAnnotation(l.class)) != null) {
                                    Class<?> cls3 = parameterTypes[i];
                                    HashMap hashMap = (HashMap) oVar.f1699c;
                                    Object put = hashMap.put(cls3, method);
                                    if (put == null) {
                                        a7 = true;
                                    } else {
                                        if (put instanceof Method) {
                                            if (!oVar.a((Method) put, cls3)) {
                                                throw new IllegalStateException();
                                            }
                                            hashMap.put(cls3, oVar);
                                        }
                                        a7 = oVar.a(method, cls3);
                                    }
                                    if (a7) {
                                        ((ArrayList) oVar.f1698b).add(new n(method, cls3, lVar.threadMode(), lVar.priority(), lVar.sticky()));
                                    }
                                }
                            }
                            i11++;
                            i = 0;
                            z8 = true;
                        }
                        if (oVar.f1697a) {
                            oVar.f1701f = null;
                        } else {
                            Class superclass = ((Class) oVar.f1701f).getSuperclass();
                            oVar.f1701f = superclass;
                            String name = superclass.getName();
                            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
                                oVar.f1701f = null;
                            }
                        }
                        i = 0;
                        z8 = true;
                    } catch (LinkageError e10) {
                        throw new u(a0.a.i("Could not inspect methods of ".concat(((Class) oVar.f1701f).getName()), ". Please make this class visible to EventBus annotation processor to avoid reflection."), e10);
                    }
                } else {
                    ArrayList arrayList = new ArrayList((ArrayList) oVar.f1698b);
                    ((ArrayList) oVar.f1698b).clear();
                    ((HashMap) oVar.f1699c).clear();
                    ((HashMap) oVar.d).clear();
                    ((StringBuilder) oVar.f1700e).setLength(0);
                    oVar.f1701f = null;
                    oVar.f1697a = false;
                    synchronized (ca.p.f1703b) {
                        int i12 = 0;
                        while (true) {
                            if (i12 >= 4) {
                                break;
                            }
                            try {
                                o[] oVarArr2 = ca.p.f1703b;
                                if (oVarArr2[i12] == null) {
                                    oVarArr2[i12] = oVar;
                                    break;
                                }
                                i12++;
                            } finally {
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        throw new u("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
                    }
                    concurrentHashMap.put(cls, arrayList);
                    list2 = arrayList;
                }
            }
        }
        synchronized (b10) {
            try {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    b10.i(this, (n) it.next());
                }
            } finally {
            }
        }
        this.W = false;
        this.H.f75r.f88r.setVisibility(8);
        this.H.f75r.f88r.setOnClickListener(new j(this, 0));
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_thermal_guardian, menu);
        menu.findItem(R.id.action_heave_app).setVisible(y4.e.b());
        menu.findItem(R.id.action_tip).setVisible(y4.e.b());
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:6|13|31|(1:33)|34|(2:35|36)|(2:38|39)|40|(2:42|43)|47|48|50|51|(2:55|56)|53|54) */
    /* JADX WARN: Can't wrap try/catch for region: R(17:6|13|31|(1:33)|34|35|36|(2:38|39)|40|(2:42|43)|47|48|50|51|(2:55|56)|53|54) */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0100, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0104, code lost:
    
        l5.a.m("ThermalGuardian", "cleanChart get moveViewJobPool error " + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0102, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0103, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0115 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // l5.d, h.n, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDestroy() {
        Field field;
        Field field2;
        getApplicationContext();
        if (!y4.e.e()) {
            super.onDestroy();
            return;
        }
        ca.f b10 = ca.f.b();
        synchronized (b10) {
            try {
                List list = (List) b10.f1667b.get(this);
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        List list2 = (List) b10.f1666a.get((Class) it.next());
                        if (list2 != null) {
                            int size = list2.size();
                            int i = 0;
                            while (i < size) {
                                ca.q qVar = (ca.q) list2.get(i);
                                if (qVar.f1704a == this) {
                                    qVar.f1706c = false;
                                    list2.remove(i);
                                    i--;
                                    size--;
                                }
                                i++;
                            }
                        }
                    }
                    b10.f1667b.remove(this);
                } else {
                    b10.f1679p.b(Level.WARNING, "Subscriber to unregister was not registered before: " + getClass());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g5.b bVar = this.O;
        if (bVar != null) {
            bVar.a().dismiss();
            this.O = null;
        }
        this.H.f75r.f91u.setOnSeekBarChangeListener(null);
        this.V.removeCallbacksAndMessages(null);
        this.H.f75r.C.setOnPeriodTimeSelected(null);
        this.H.f75r.C.setOnCPUTabSelected(null);
        this.H.f75r.C.getClass();
        try {
            field = h3.a.class.getDeclaredField("j");
        } catch (NoSuchFieldException e10) {
            e = e10;
            field = null;
        }
        try {
            field.setAccessible(true);
        } catch (NoSuchFieldException e11) {
            e = e11;
            l5.a.m("ThermalGuardian", "cleanChart get moveViewJobPool error " + e);
            if (field != null) {
            }
            field2 = h3.c.class.getDeclaredField("k");
            field2.setAccessible(true);
            if (field2 != null) {
            }
            super.onDestroy();
        }
        if (field != null) {
            try {
                field.set(null, k3.e.a(2, new h3.a(null, RecyclerView.A2, null, null)));
            } catch (IllegalAccessException e12) {
                l5.a.m("ThermalGuardian", "cleanChart set moveViewJobPool error " + e12);
            }
        }
        field2 = h3.c.class.getDeclaredField("k");
        field2.setAccessible(true);
        if (field2 != null) {
            try {
                field2.set(null, k3.e.a(2, new h3.c()));
            } catch (IllegalAccessException e13) {
                l5.a.m("ThermalGuardian", "cleanChart set moveViewJobPool error " + e13);
            }
        }
        super.onDestroy();
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(k5.j jVar) {
        l5.a.v("ThermalGuardian", "event from receiver");
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            h().b();
            return true;
        }
        if (itemId == R.id.action_tip) {
            Intent intent = new Intent(this, (Class<?>) TipActivity.class);
            intent.addFlags(872415232);
            startActivity(intent);
            return true;
        }
        if (itemId == R.id.action_about) {
            String packageName = getPackageName();
            Intent intent2 = new Intent(this, (Class<?>) AboutActivity.class);
            intent2.putExtra("packageName", packageName);
            intent2.setFlags(872415232);
            startActivity(intent2);
            return true;
        }
        if (itemId != R.id.action_heave_app) {
            return super.onOptionsItemSelected(menuItem);
        }
        try {
            Intent intent3 = new Intent(this, (Class<?>) HeavyLoadAppActivity.class);
            intent3.setFlags(872415232);
            startActivity(intent3);
        } catch (Exception e10) {
            l5.a.m("ThermalGuardian", "action_heave_app " + e10.getMessage());
        }
        return true;
    }

    @Override // h.n, android.app.Activity
    public final void onPause() {
        super.onPause();
        G();
        this.H.f75r.C.c();
    }

    @Override // h.n, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (I()) {
            O();
        }
        p pVar = this.I;
        final h hVar = pVar.f3144c;
        int i = 1;
        if (System.currentTimeMillis() - pVar.f3146f > 60000) {
            pVar.f3146f = System.currentTimeMillis();
            l5.a.l("ThermalGuardian", "start");
            Calendar calendar = Calendar.getInstance();
            if (calendar.get(12) > 0) {
                calendar.add(11, 1);
            }
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            long timeInMillis = calendar.getTimeInMillis();
            if (pVar.f3145e != timeInMillis) {
                long j6 = timeInMillis - 86400000;
                pVar.d = j6;
                pVar.f3145e = timeInMillis;
                HomeActivity homeActivity = (HomeActivity) pVar.f3143b;
                TemperatureChartLayout temperatureChartLayout = homeActivity.H.f75r.C;
                if (temperatureChartLayout.d.f119q.getData() != null) {
                    c3.d dVar = (c3.d) temperatureChartLayout.d.f119q.getData();
                    ArrayList arrayList = dVar.i;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    dVar.b();
                }
                LineChart lineChart = temperatureChartLayout.d.f119q;
                lineChart.f37e = null;
                lineChart.C = false;
                lineChart.D = null;
                lineChart.f48q.f3534e = null;
                lineChart.invalidate();
                TemperatureChartLayout temperatureChartLayout2 = homeActivity.H.f75r.C;
                temperatureChartLayout2.f2150g = j6;
                temperatureChartLayout2.f2151h = timeInMillis;
                j5.a aVar = new j5.a(new ArrayList(), "Temp. history");
                temperatureChartLayout2.f2160r = aVar;
                aVar.d = 1;
                aVar.i(temperatureChartLayout2.getContext().getColor(R.color.color_temperature_primary));
                j5.a aVar2 = temperatureChartLayout2.f2160r;
                aVar2.B = true;
                aVar2.f3805y = temperatureChartLayout2.getContext().getDrawable(R.drawable.temperature_fill_color);
                temperatureChartLayout2.f2160r.g(temperatureChartLayout2.getContext().getColor(R.color.color_temperature_primary));
                temperatureChartLayout2.f2160r.k(1.5f);
                j5.a aVar3 = temperatureChartLayout2.f2160r;
                aVar3.K = false;
                aVar3.J = false;
                aVar3.f3790j = false;
                aVar3.C = 3;
                aVar3.j(0.05f);
                temperatureChartLayout2.f2160r.f3786e = false;
                j5.a aVar4 = new j5.a(new ArrayList(), "Temp. history disable");
                temperatureChartLayout2.f2166x = aVar4;
                aVar4.d = 1;
                aVar4.i(temperatureChartLayout2.getContext().getColor(R.color.color_temperature_primary));
                temperatureChartLayout2.f2166x.b(4.0f, 6.0f);
                temperatureChartLayout2.f2166x.k(1.5f);
                j5.a aVar5 = temperatureChartLayout2.f2166x;
                aVar5.K = false;
                aVar5.J = false;
                aVar5.f3790j = false;
                aVar5.C = 3;
                aVar5.j(0.05f);
                temperatureChartLayout2.f2166x.f3786e = false;
                j5.a aVar6 = new j5.a(new ArrayList(), "Throttling");
                temperatureChartLayout2.f2161s = aVar6;
                aVar6.d = 1;
                aVar6.i(temperatureChartLayout2.getContext().getColor(R.color.color_throttling_primary));
                temperatureChartLayout2.f2161s.b(5.0f, 5.0f);
                temperatureChartLayout2.f2161s.k(1.0f);
                j5.a aVar7 = temperatureChartLayout2.f2161s;
                aVar7.K = false;
                aVar7.J = false;
                aVar7.f3790j = false;
                aVar7.C = 2;
                aVar7.f3786e = false;
                j5.a aVar8 = new j5.a(new ArrayList(), "Cpu limit");
                aVar8.d = 2;
                aVar8.i(temperatureChartLayout2.getContext().getColor(R.color.color_cpu_primary));
                aVar8.k(1.0f);
                aVar8.K = false;
                aVar8.J = false;
                aVar8.f3790j = false;
                aVar8.C = 2;
                aVar8.f3786e = false;
                j5.a aVar9 = new j5.a(new ArrayList(), "Cpu Usage");
                temperatureChartLayout2.f2165w = aVar9;
                aVar9.d = 2;
                aVar9.i(temperatureChartLayout2.getContext().getColor(R.color.color_cpu_line));
                temperatureChartLayout2.f2165w.g(temperatureChartLayout2.getContext().getColor(R.color.color_cpu_line));
                j5.a aVar10 = temperatureChartLayout2.f2165w;
                aVar10.B = true;
                aVar10.f3805y = temperatureChartLayout2.getContext().getDrawable(R.drawable.cpu_usage_fill_color);
                temperatureChartLayout2.f2165w.k(1.5f);
                j5.a aVar11 = temperatureChartLayout2.f2165w;
                aVar11.K = false;
                aVar11.J = false;
                aVar11.f3790j = false;
                aVar11.C = 3;
                aVar11.j(0.05f);
                temperatureChartLayout2.f2165w.f3786e = false;
                j5.a aVar12 = new j5.a(new ArrayList(), "cpu usage Point");
                temperatureChartLayout2.A = aVar12;
                aVar12.d = 2;
                aVar12.b(RecyclerView.A2, 1.0f);
                temperatureChartLayout2.A.k(2.0f);
                j5.a aVar13 = temperatureChartLayout2.A;
                aVar13.K = false;
                aVar13.J = true;
                aVar13.g(temperatureChartLayout2.getContext().getColor(R.color.color_cpu_primary));
                temperatureChartLayout2.A.h(4.0f);
                j5.a aVar14 = temperatureChartLayout2.A;
                aVar14.C = 3;
                aVar14.j(0.02f);
                j5.a aVar15 = temperatureChartLayout2.A;
                aVar15.f3786e = true;
                aVar15.f3790j = false;
                aVar15.f3801u = false;
                aVar15.f3802v = false;
                j5.a aVar16 = new j5.a(new ArrayList(), "cpu usage Point");
                temperatureChartLayout2.f2167y = aVar16;
                aVar16.d = 2;
                aVar16.b(RecyclerView.A2, 1.0f);
                temperatureChartLayout2.f2167y.k(2.0f);
                j5.a aVar17 = temperatureChartLayout2.f2167y;
                aVar17.K = false;
                aVar17.J = true;
                aVar17.g(0);
                temperatureChartLayout2.f2167y.h(2.0f);
                j5.a aVar18 = temperatureChartLayout2.f2167y;
                aVar18.f3790j = false;
                aVar18.C = 3;
                aVar18.j(0.02f);
                j5.a aVar19 = temperatureChartLayout2.f2167y;
                aVar19.f3786e = true;
                aVar19.f3801u = false;
                aVar19.f3802v = false;
                j5.a aVar20 = new j5.a(new ArrayList(), "cpu usage event Point");
                temperatureChartLayout2.f2168z = aVar20;
                aVar20.d = 2;
                aVar20.b(RecyclerView.A2, 1.0f);
                temperatureChartLayout2.f2168z.k(2.0f);
                j5.a aVar21 = temperatureChartLayout2.f2168z;
                aVar21.K = false;
                aVar21.J = true;
                aVar21.g(temperatureChartLayout2.getContext().getColor(R.color.color_cpu_primary));
                temperatureChartLayout2.f2168z.h(2.5f);
                j5.a aVar22 = temperatureChartLayout2.f2168z;
                aVar22.f3790j = false;
                aVar22.C = 3;
                aVar22.j(0.02f);
                j5.a aVar23 = temperatureChartLayout2.f2168z;
                aVar23.f3786e = true;
                aVar23.f3801u = false;
                aVar23.f3802v = false;
                j5.a aVar24 = new j5.a(new ArrayList(), "Overheat");
                temperatureChartLayout2.f2162t = aVar24;
                aVar24.d = 1;
                aVar24.b(RecyclerView.A2, 1.0f);
                temperatureChartLayout2.f2162t.k(2.0f);
                j5.a aVar25 = temperatureChartLayout2.f2162t;
                aVar25.K = false;
                aVar25.J = true;
                aVar25.g(-65536);
                temperatureChartLayout2.f2162t.h(2.5f);
                j5.a aVar26 = temperatureChartLayout2.f2162t;
                aVar26.f3790j = false;
                aVar26.C = 3;
                aVar26.j(0.02f);
                j5.a aVar27 = temperatureChartLayout2.f2162t;
                aVar27.f3786e = true;
                aVar27.f3801u = false;
                aVar27.f3802v = false;
                j5.a aVar28 = new j5.a(new ArrayList(), "Normal");
                temperatureChartLayout2.f2163u = aVar28;
                aVar28.d = 1;
                aVar28.b(RecyclerView.A2, 1.0f);
                temperatureChartLayout2.f2163u.k(2.0f);
                j5.a aVar29 = temperatureChartLayout2.f2163u;
                aVar29.K = false;
                aVar29.J = true;
                aVar29.g(0);
                temperatureChartLayout2.f2163u.h(2.5f);
                j5.a aVar30 = temperatureChartLayout2.f2163u;
                aVar30.f3790j = false;
                aVar30.C = 3;
                aVar30.j(0.02f);
                j5.a aVar31 = temperatureChartLayout2.f2163u;
                aVar31.f3786e = true;
                aVar31.f3801u = false;
                aVar31.f3802v = false;
                j5.a aVar32 = new j5.a(new ArrayList(), "Point");
                temperatureChartLayout2.f2164v = aVar32;
                aVar32.d = 1;
                aVar32.b(RecyclerView.A2, 1.0f);
                temperatureChartLayout2.f2164v.k(2.0f);
                j5.a aVar33 = temperatureChartLayout2.f2164v;
                aVar33.K = false;
                aVar33.J = true;
                aVar33.g(-65536);
                temperatureChartLayout2.f2164v.h(4.0f);
                j5.a aVar34 = temperatureChartLayout2.f2164v;
                aVar34.f3790j = false;
                aVar34.C = 3;
                aVar34.j(0.02f);
                j5.a aVar35 = temperatureChartLayout2.f2164v;
                aVar35.f3786e = true;
                aVar35.f3801u = false;
                aVar35.f3802v = false;
                l5.a.l("ThermalGuardian", "startTime: " + y4.d.a(j6) + " - endTime: " + y4.d.a(timeInMillis));
                l5.a.v("ThermalGuardian", "startTime: " + j6 + " - endTime: " + timeInMillis);
            }
            long j10 = pVar.d;
            long j11 = pVar.f3145e;
            l5.a.l("ThermalGuardian", "getThermalHistory: started = " + y4.d.b(System.currentTimeMillis()));
            hVar.getClass();
            h.k(new z4.b(hVar, j10, j11, 0));
            long j12 = pVar.d;
            long j13 = pVar.f3145e;
            l5.a.v("ThermalGuardian", "startTime: " + j12 + " - " + y4.d.a(j12));
            l5.a.v("ThermalGuardian", "endTime: " + j13 + " - " + y4.d.a(j13));
            h.k(new z4.b(hVar, j12, j13, 2));
            h.k(new z4.b(hVar, pVar.d, pVar.f3145e, 4));
            final long j14 = pVar.d;
            h.j(new Runnable() { // from class: z4.a
                @Override // java.lang.Runnable
                public final void run() {
                    h.f(h.this, j14);
                }
            });
            long j15 = pVar.f3145e;
            l5.a.v("ThermalGuardian", "getLast48hOverheatEvents");
            h.k(new z4.b(hVar, j15 - 172800000, j15, 1));
        }
        if (y4.e.b()) {
            hVar.getClass();
            h.k(new z4.c(hVar, 10, 2));
        }
        if (y4.e.b()) {
            hVar.getClass();
            h.k(new z4.e(hVar, 3));
        } else {
            i = 0;
        }
        u2.e.f7083a.e(pVar.f3142a.getString(R.string.status_AdditionalSetting), String.valueOf(i));
    }

    @Override // n5.a, androidx.activity.m, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        c5.b bVar = this.P;
        if (bVar != null) {
            bVar.f1626v0 = true;
        }
        c5.e eVar = this.Q;
        if (eVar != null) {
            eVar.f1631v0 = true;
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // h.n, android.app.Activity
    public final void onStart() {
        p pVar = this.I;
        pVar.f3144c.f8036e.a(pVar.f3151l);
        super.onStart();
        getApplicationContext().getContentResolver().registerContentObserver(Settings.Global.getUriFor("enhanced_processing"), false, this.Y);
    }

    @Override // h.n, android.app.Activity
    public final void onStop() {
        p pVar = this.I;
        pVar.f3144c.f8036e.b(pVar.f3151l);
        getApplicationContext().getContentResolver().unregisterContentObserver(this.Y);
        super.onStop();
    }

    @Override // l5.d
    public final void x() {
        c cVar = this.H;
        a5.k kVar = cVar.f73p;
        this.A = kVar.f106q;
        a5.m mVar = cVar.f74q;
        this.B = mVar.f110q;
        this.C = mVar.f109p;
        this.D = kVar.f105p;
    }
}
