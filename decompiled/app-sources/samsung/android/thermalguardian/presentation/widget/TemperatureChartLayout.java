package com.samsung.android.thermalguardian.presentation.widget;

import a5.q;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.graphics.DashPathEffect;
import android.graphics.RectF;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.widget.b0;
import androidx.recyclerview.widget.RecyclerView;
import c3.d;
import com.github.mikephil.charting.charts.LineChart;
import com.google.android.material.tabs.TabLayout;
import com.samsung.android.thermalguardian.R;
import com.samsung.android.thermalguardian.presentation.home.HomeActivity;
import com.samsung.android.thermalguardian.presentation.widget.TemperatureChartLayout;
import com.samsung.android.widget.SemTipPopup;
import d9.d0;
import g5.p;
import i3.c;
import i5.b;
import i5.e;
import i5.f;
import j5.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import k3.g;
import m2.s;
import r4.h;

/* compiled from: r8-map-id-8300ef66b8af224e8c0e4c66aae3822b933fb54195df4192a59f6928b603736d */
/* loaded from: classes.dex */
public class TemperatureChartLayout extends FrameLayout implements c {
    public static final long[] O = {3600000, 1800000, 1200000, 600000};
    public static final int[] P = {1, 2, 3, 6};
    public a A;
    public final g B;
    public ArrayList C;
    public ArrayList D;
    public ArrayList E;
    public ArrayList F;
    public SemTipPopup G;
    public float H;
    public boolean I;
    public boolean J;
    public boolean K;
    public List L;
    public ArrayList M;
    public float N;
    public final q d;

    /* renamed from: e, reason: collision with root package name */
    public f f2148e;

    /* renamed from: f, reason: collision with root package name */
    public e f2149f;

    /* renamed from: g, reason: collision with root package name */
    public long f2150g;

    /* renamed from: h, reason: collision with root package name */
    public long f2151h;
    public int i;

    /* renamed from: j, reason: collision with root package name */
    public float f2152j;

    /* renamed from: k, reason: collision with root package name */
    public float f2153k;

    /* renamed from: l, reason: collision with root package name */
    public final HashMap f2154l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap f2155m;

    /* renamed from: n, reason: collision with root package name */
    public final HashMap f2156n;

    /* renamed from: o, reason: collision with root package name */
    public final HashMap f2157o;

    /* renamed from: p, reason: collision with root package name */
    public final HashMap f2158p;

    /* renamed from: q, reason: collision with root package name */
    public d f2159q;

    /* renamed from: r, reason: collision with root package name */
    public a f2160r;

    /* renamed from: s, reason: collision with root package name */
    public a f2161s;

    /* renamed from: t, reason: collision with root package name */
    public a f2162t;

    /* renamed from: u, reason: collision with root package name */
    public a f2163u;

    /* renamed from: v, reason: collision with root package name */
    public a f2164v;

    /* renamed from: w, reason: collision with root package name */
    public a f2165w;

    /* renamed from: x, reason: collision with root package name */
    public a f2166x;

    /* renamed from: y, reason: collision with root package name */
    public a f2167y;

    /* renamed from: z, reason: collision with root package name */
    public a f2168z;

    public TemperatureChartLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        float f6;
        float f10;
        this.i = 0;
        this.f2152j = RecyclerView.A2;
        this.f2153k = RecyclerView.A2;
        this.f2154l = new HashMap();
        this.f2155m = new HashMap();
        this.f2156n = new HashMap();
        this.f2157o = new HashMap();
        this.f2158p = new HashMap();
        this.f2159q = new d();
        this.J = false;
        this.K = false;
        float f11 = 1.0f;
        this.N = 1.0f;
        this.I = false;
        q qVar = (q) androidx.databinding.e.b((LayoutInflater) getContext().getSystemService("layout_inflater"), R.layout.layout_temperature_chart, this, false);
        this.d = qVar;
        qVar.f120r.setText(String.format(getContext().getString(R.string.last_24_hours), 24));
        TabLayout tabLayout = this.d.f127y;
        ArrayList arrayList = tabLayout.f2058k;
        if (tabLayout.S == 1) {
            tabLayout.S = 2;
            if (!tabLayout.T) {
                tabLayout.f2072s = tabLayout.getResources().getColorStateList(s.F(tabLayout.getContext()) ? R.color.sesl_tablayout_subtab_text_color_light : R.color.sesl_tablayout_subtab_text_color_dark);
            }
            if (arrayList.isEmpty()) {
                f6 = 1.0f;
            } else {
                int selectedTabPosition = tabLayout.getSelectedTabPosition();
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int i = 0;
                while (i < arrayList.size()) {
                    r4.f o9 = tabLayout.o();
                    o9.f6050a = ((r4.f) arrayList.get(i)).f6050a;
                    ((r4.f) arrayList.get(i)).getClass();
                    o9.f6052c = ((r4.f) arrayList.get(i)).f6052c;
                    ((r4.f) arrayList.get(i)).getClass();
                    if (i == selectedTabPosition) {
                        TabLayout tabLayout2 = o9.f6054f;
                        if (tabLayout2 == null) {
                            throw new IllegalArgumentException("Tab not attached to a TabLayout");
                        }
                        ArrayList arrayList3 = tabLayout2.P;
                        o9.f6055g.isEnabled();
                        r4.f fVar = tabLayout2.f2060l;
                        if (fVar != o9) {
                            int i10 = o9.f6051b;
                            f10 = f11;
                            if ((fVar == null || fVar.f6051b == -1) && i10 != -1) {
                                tabLayout2.q(i10);
                            } else {
                                tabLayout2.f(i10);
                            }
                            if (i10 != -1) {
                                tabLayout2.r(i10);
                            }
                            tabLayout2.f2060l = o9;
                            if (fVar != null && fVar.f6054f != null) {
                                for (int size = arrayList3.size() - 1; size >= 0; size--) {
                                    ((r4.c) arrayList3.get(size)).getClass();
                                }
                            }
                            for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                                b bVar = (b) ((r4.c) arrayList3.get(size2));
                                bVar.getClass();
                                int i11 = o9.f6051b;
                                TemperatureChartLayout temperatureChartLayout = bVar.f3625a;
                                temperatureChartLayout.f2159q.i(temperatureChartLayout.f2164v);
                                temperatureChartLayout.f2159q.i(temperatureChartLayout.A);
                                temperatureChartLayout.p();
                                b(temperatureChartLayout, i11);
                                l5.a.l("ThermalGuardian", "draw index = " + i11);
                                temperatureChartLayout.d.f119q.setData(temperatureChartLayout.f2159q);
                                temperatureChartLayout.d.f119q.invalidate();
                            }
                            o9.f6055g.e();
                            arrayList2.add(o9);
                            i++;
                            f11 = f10;
                        } else if (fVar != null) {
                            for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
                                ((r4.c) arrayList3.get(size3)).getClass();
                            }
                            tabLayout2.f(o9.f6051b);
                        }
                    }
                    f10 = f11;
                    o9.f6055g.e();
                    arrayList2.add(o9);
                    i++;
                    f11 = f10;
                }
                f6 = f11;
                tabLayout.p();
                int i12 = 0;
                while (i12 < arrayList2.size()) {
                    tabLayout.e((r4.f) arrayList2.get(i12), i12 == selectedTabPosition);
                    if (arrayList.get(i12) != null) {
                        ((r4.f) arrayList.get(i12)).f6055g.e();
                    }
                    i12++;
                }
                arrayList2.clear();
            }
            tabLayout.g(tabLayout.getContext());
        } else {
            f6 = 1.0f;
        }
        TabLayout tabLayout3 = this.d.f127y;
        r4.f o10 = tabLayout3.o();
        String string = getContext().getString(R.string.throttling);
        if (TextUtils.isEmpty(null) && !TextUtils.isEmpty(string)) {
            o10.f6055g.setContentDescription(string);
        }
        o10.f6050a = string;
        h hVar = o10.f6055g;
        if (hVar != null) {
            hVar.e();
        }
        tabLayout3.e(o10, tabLayout3.f2058k.isEmpty());
        TabLayout tabLayout4 = this.d.f127y;
        r4.f o11 = tabLayout4.o();
        String string2 = getContext().getString(R.string.cpu_usage);
        if (TextUtils.isEmpty(null) && !TextUtils.isEmpty(string2)) {
            o11.f6055g.setContentDescription(string2);
        }
        o11.f6050a = string2;
        h hVar2 = o11.f6055g;
        if (hVar2 != null) {
            hVar2.e();
        }
        tabLayout4.e(o11, tabLayout4.f2058k.isEmpty());
        TabLayout tabLayout5 = this.d.f127y;
        b bVar2 = new b(this);
        ArrayList arrayList4 = tabLayout5.P;
        if (!arrayList4.contains(bVar2)) {
            arrayList4.add(bVar2);
        }
        g viewPortHandler = this.d.f119q.getViewPortHandler();
        this.B = viewPortHandler;
        int[] iArr = P;
        float f12 = iArr[3];
        viewPortHandler.getClass();
        viewPortHandler.f3943h = f12 == RecyclerView.A2 ? Float.MAX_VALUE : f12;
        viewPortHandler.d(viewPortHandler.f3937a, viewPortHandler.f3938b);
        g gVar = this.B;
        float f13 = iArr[0];
        gVar.getClass();
        gVar.f3942g = f13 < f6 ? f6 : f13;
        gVar.d(gVar.f3937a, gVar.f3938b);
        Context context2 = getContext();
        j5.b bVar3 = new j5.b(this.B, this.d.f119q.getAxisLeft(), this.d.f119q.f28e0);
        bVar3.f3810p = context2;
        int i13 = 0;
        while (true) {
            int[] iArr2 = j5.b.f3807q;
            if (i13 >= 10) {
                this.d.f119q.setRendererLeftYAxis(bVar3);
                this.d.f119q.getDescription().f1377a = false;
                this.d.f119q.setTouchEnabled(true);
                this.d.f119q.setDrawGridBackground(false);
                this.d.f119q.setDragEnabled(true);
                this.d.f119q.setScaleXEnabled(true);
                this.d.f119q.setScaleYEnabled(false);
                this.d.f119q.setPinchZoom(false);
                this.d.f119q.setLongClickable(false);
                this.d.f119q.setDoubleTapToZoomEnabled(false);
                this.d.f119q.setExtraBottomOffset(4.0f);
                this.d.f119q.setOnChartGestureListener(this);
                this.d.f119q.setNoDataText("");
                int color = getContext().getColor(R.color.main_text_color);
                b3.g xAxis = this.d.f119q.getXAxis();
                xAxis.g(RecyclerView.A2);
                xAxis.f(8.64E7f);
                xAxis.f1367q = true;
                xAxis.B = 2;
                xAxis.f1364n = 5;
                xAxis.f1365o = true;
                xAxis.f1366p = true;
                xAxis.f1369s = new DashPathEffect(new float[]{10.0f, 20000.0f}, RecyclerView.A2);
                xAxis.a(11.0f);
                xAxis.f1380e = getContext().getColor(R.color.color_text_gray);
                xAxis.f1357f = new i5.c(this);
                xAxis.f1379c = k3.f.c(10.0f);
                b3.h axisLeft = this.d.f119q.getAxisLeft();
                axisLeft.f1366p = true;
                axisLeft.f1358g = getContext().getColor(R.color.color_grid_line);
                axisLeft.f1367q = false;
                axisLeft.f1364n = 5;
                axisLeft.f1365o = true;
                axisLeft.a(10.0f);
                axisLeft.f1380e = color;
                axisLeft.f1357f = new i5.d(0);
                b3.h axisRight = this.d.f119q.getAxisRight();
                axisRight.f1366p = false;
                axisRight.f1367q = false;
                axisRight.f1364n = 3;
                axisRight.f1365o = true;
                axisRight.a(10.0f);
                axisRight.f1380e = 0;
                axisRight.f1357f = new i5.d(1);
                this.d.f119q.getLegend().f1377a = false;
                addView(this.d.f743g);
                return;
            }
            j5.b.f3809s.put(Integer.valueOf(iArr2[i13]), Integer.valueOf(j5.b.f3808r[i13]));
            i13++;
        }
    }

    public static void a(TemperatureChartLayout temperatureChartLayout, c3.c cVar, a aVar, a aVar2) {
        float f6 = cVar.f1623f;
        aVar.getClass();
        for (int i = 0; i < aVar.f3795o.size(); i++) {
            if (aVar.d(i).equals(cVar)) {
                temperatureChartLayout.f2159q.i(aVar2);
                temperatureChartLayout.d.f119q.invalidate();
                f fVar = temperatureChartLayout.f2148e;
                if (fVar != null) {
                    ((HomeActivity) fVar).K();
                    return;
                }
                return;
            }
        }
        long j6 = O[temperatureChartLayout.i];
        long j10 = (((int) (f6 / j6)) * j6) + temperatureChartLayout.f2150g;
        if (temperatureChartLayout.f2159q.d(aVar2)) {
            temperatureChartLayout.f2159q.i(aVar2);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new c3.c(f6, cVar.d));
        aVar2.l(arrayList);
        temperatureChartLayout.f2159q.a(aVar2);
        temperatureChartLayout.d.f119q.invalidate();
        f fVar2 = temperatureChartLayout.f2148e;
        if (fVar2 != null) {
            long j11 = j10 + j6;
            HomeActivity homeActivity = (HomeActivity) fVar2;
            l5.a.l("ThermalGuardian", "startTime = " + y4.d.b(j10) + ", endTime = " + y4.d.b(j11));
            if (homeActivity.I != null) {
                if (!homeActivity.K) {
                    homeActivity.H.f75r.F.setText(Html.fromHtml(homeActivity.getString(R.string.reason_list, y4.d.d(j10), y4.d.d(j11)), 63));
                    p pVar = homeActivity.I;
                    pVar.f3149j.execute(new z4.b(pVar, j10, j11, 5));
                } else {
                    homeActivity.H.f75r.D.setVisibility(8);
                    homeActivity.H.f75r.f88r.setVisibility(8);
                    z4.h hVar = homeActivity.I.f3144c;
                    hVar.getClass();
                    z4.h.k(new z4.b(hVar, j10, j11, 3));
                }
            }
        }
    }

    public static void b(TemperatureChartLayout temperatureChartLayout, int i) {
        temperatureChartLayout.f2162t.f3786e = i == 0;
        if (i == 0) {
            temperatureChartLayout.f2159q.i(temperatureChartLayout.f2167y);
            temperatureChartLayout.f2159q.i(temperatureChartLayout.f2168z);
            temperatureChartLayout.f2159q.i(temperatureChartLayout.A);
            temperatureChartLayout.f2159q.i(temperatureChartLayout.f2165w);
            if (temperatureChartLayout.f2159q.d(temperatureChartLayout.f2166x)) {
                temperatureChartLayout.f2159q.i(temperatureChartLayout.f2166x);
            }
            if (!temperatureChartLayout.f2159q.d(temperatureChartLayout.f2162t)) {
                temperatureChartLayout.f2159q.a(temperatureChartLayout.f2162t);
            }
            temperatureChartLayout.f2159q.a(temperatureChartLayout.f2161s);
            temperatureChartLayout.f2159q.a(temperatureChartLayout.f2160r);
            temperatureChartLayout.f2159q.a(temperatureChartLayout.f2163u);
        } else {
            temperatureChartLayout.f2159q.i(temperatureChartLayout.f2161s);
            temperatureChartLayout.f2159q.i(temperatureChartLayout.f2160r);
            temperatureChartLayout.f2159q.i(temperatureChartLayout.f2163u);
            temperatureChartLayout.f2159q.a(temperatureChartLayout.f2165w);
            if (temperatureChartLayout.l()) {
                temperatureChartLayout.f2159q.a(temperatureChartLayout.f2166x);
            }
            if (temperatureChartLayout.f2159q.d(temperatureChartLayout.f2162t)) {
                temperatureChartLayout.f2159q.i(temperatureChartLayout.f2162t);
            }
            temperatureChartLayout.f2159q.a(temperatureChartLayout.f2167y);
            temperatureChartLayout.f2159q.a(temperatureChartLayout.f2168z);
        }
        boolean z8 = i == 0;
        b3.h axisRight = temperatureChartLayout.d.f119q.getAxisRight();
        b3.h axisLeft = temperatureChartLayout.d.f119q.getAxisLeft();
        if (z8) {
            temperatureChartLayout.d.A.setVisibility(4);
            temperatureChartLayout.d.f128z.setVisibility(0);
            axisRight.f1380e = 0;
            temperatureChartLayout.setMinMaxDegreeAxis(O[temperatureChartLayout.i]);
            axisLeft.f1368r = true;
        } else {
            axisRight.f(100.0f);
            axisRight.g(RecyclerView.A2);
            temperatureChartLayout.d.A.setVisibility(0);
            temperatureChartLayout.d.f128z.setVisibility(temperatureChartLayout.l() ? 0 : 4);
            axisRight.f1380e = temperatureChartLayout.getContext().getColor(R.color.main_text_color);
            axisLeft.f1368r = temperatureChartLayout.l();
        }
        boolean z10 = i == 0;
        temperatureChartLayout.d.f123u.f115r.setVisibility(z10 ? 0 : 8);
        temperatureChartLayout.d.f123u.f113p.setVisibility(z10 ? 8 : 0);
        temperatureChartLayout.d.f123u.f114q.setVisibility(temperatureChartLayout.l() ? 0 : 8);
        e eVar = temperatureChartLayout.f2149f;
        if (eVar != null) {
            if (i == 0) {
                HomeActivity homeActivity = (HomeActivity) eVar;
                homeActivity.K = false;
                if (homeActivity.H.f75r.f93w.getVisibility() == 8 && homeActivity.H.f75r.f89s.getVisibility() == 8) {
                    l5.a.v("ThermalGuardian", "onCPUTabDeselected");
                    homeActivity.H.f75r.f93w.setVisibility(0);
                    homeActivity.O();
                }
                if (homeActivity.H.f75r.D.getVisibility() == 0) {
                    homeActivity.H.f75r.D.setVisibility(8);
                    homeActivity.H.f75r.f88r.setVisibility(8);
                }
                if (homeActivity.H.f75r.f96z.f129p.getVisibility() == 0) {
                    homeActivity.H.f75r.f96z.f129p.setVisibility(8);
                }
            } else {
                HomeActivity homeActivity2 = (HomeActivity) eVar;
                homeActivity2.K = true;
                l5.a.v("ThermalGuardian", "onCPUTabSelected");
                homeActivity2.G();
                homeActivity2.H.f75r.f93w.setVisibility(8);
                homeActivity2.H.f75r.f89s.setVisibility(8);
                homeActivity2.H.f75r.f94x.setVisibility(8);
                if (homeActivity2.H.f75r.f89s.getVisibility() == 8) {
                    homeActivity2.H.f75r.D.setVisibility(0);
                    homeActivity2.H.f75r.f88r.setVisibility(0);
                }
            }
        }
        temperatureChartLayout.q(i == 0 ? R.string.screen_ThermalGuardian_cpu_page : R.string.screen_ThermalGuardian_threshold_page, R.string.event_Select_tab, i);
    }

    private Activity getActivityFromContext() {
        Context context = getContext();
        if (context instanceof ContextWrapper) {
            return (Activity) context;
        }
        return null;
    }

    public static int[] k(int[] iArr) {
        int i = 100;
        int i10 = 0;
        for (int i11 : iArr) {
            if (i11 >= 0) {
                i = Math.min(i, i11);
                i10 = Math.max(i10, i11);
            }
        }
        return new int[]{i, i10};
    }

    private void setMinMaxDegreeAxis(long j6) {
        int i;
        int[] iArr = (int[]) this.f2154l.get(Long.valueOf(j6));
        int[] iArr2 = (int[]) this.f2157o.get(Long.valueOf(j6));
        int i10 = 0;
        if (iArr != null && iArr.length > 0) {
            int[] k10 = k(iArr);
            if (iArr2 == null || iArr2.length <= 0) {
                i10 = k10[0];
                i = k10[1];
            } else {
                int[] k11 = k(iArr2);
                i10 = Math.min(k10[0], k11[0]);
                i = Math.max(k10[1], k11[1]);
            }
        } else if (iArr2 == null || iArr2.length <= 0) {
            i = 99;
        } else {
            int[] k12 = k(iArr2);
            i10 = k12[0];
            i = k12[1];
        }
        b3.h axisLeft = this.d.f119q.getAxisLeft();
        b3.h axisRight = this.d.f119q.getAxisRight();
        int i11 = (i10 / 10) * 10;
        int i12 = ((((i - i11) / 20) + 1) * 20) + i11;
        if (i12 - i11 < 40) {
            i12 = i11 + 40;
        }
        float f6 = i11;
        axisLeft.g(f6);
        float f10 = i12;
        axisLeft.f(f10);
        if (this.d.f127y.getSelectedTabPosition() == 0) {
            axisRight.g(f6);
            axisRight.f(f10);
        }
    }

    public final void c() {
        SemTipPopup semTipPopup = this.G;
        if (semTipPopup != null) {
            semTipPopup.dismiss(false);
            this.G = null;
        }
    }

    public final void d() {
        boolean z8;
        View findViewWithTag;
        ArrayList arrayList = this.D;
        boolean z10 = true;
        if (arrayList == null || arrayList.size() == 0) {
            this.D = new ArrayList();
        } else {
            int i = 0;
            while (i < this.D.size()) {
                String str = (String) this.D.get(i);
                ArrayList arrayList2 = this.C;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    Iterator it = this.C.iterator();
                    while (it.hasNext()) {
                        if (str.contains(String.valueOf(((b5.e) it.next()).f1491a))) {
                            break;
                        }
                    }
                }
                this.d.f121s.removeView(this.d.f121s.findViewWithTag(str));
                this.D.remove(str);
                i--;
                i++;
            }
        }
        ArrayList arrayList3 = this.C;
        String str2 = "ThermalGuardian";
        if (arrayList3 == null || arrayList3.size() == 0) {
            l5.a.m("ThermalGuardian", "ChargingTimes is null or empty => Skip drawing");
            return;
        }
        Iterator it2 = this.C.iterator();
        while (it2.hasNext()) {
            b5.e eVar = (b5.e) it2.next();
            Iterator it3 = this.D.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z8 = false;
                    break;
                } else if (((String) it3.next()).contains(String.valueOf(eVar.f1491a))) {
                    z8 = z10;
                    break;
                }
            }
            if (z8) {
                findViewWithTag = this.d.f121s.findViewWithTag("ChargingView_" + eVar.f1491a);
            } else {
                findViewWithTag = LayoutInflater.from(getContext()).inflate(R.layout.layout_charging_view, (ViewGroup) null);
            }
            long j6 = eVar.f1491a;
            long j10 = eVar.f1491a;
            long j11 = eVar.f1492b;
            l5.a.l(str2, "setChargingTime: " + j6 + " - " + j11);
            int o9 = (int) a.a.o(getResources(), (float) getResources().getInteger(R.integer.charging_icon_size));
            g gVar = this.B;
            String str3 = str2;
            int width = (int) (((gVar.f3938b.width() * gVar.i) * ((float) (j11 - j6))) / ((float) (this.f2151h - this.f2150g)));
            findViewWithTag.findViewById(R.id.view_charging_time).setLayoutParams(new LinearLayout.LayoutParams(width, (int) this.B.f3938b.height()));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.d.f118p.getWidth(), this.d.f118p.getHeight());
            layoutParams.width = Math.max(o9, width);
            layoutParams.height = (int) (a.a.o(getResources(), getResources().getInteger(R.integer.chart_margin_top)) + this.B.f3938b.height());
            layoutParams.gravity = 48;
            g gVar2 = this.B;
            RectF rectF = gVar2.f3938b;
            float f6 = rectF.left;
            float width2 = rectF.width() * gVar2.i;
            Iterator it4 = it2;
            long j12 = this.f2150g;
            float f10 = ((width2 * (j6 - j12)) / (this.f2151h - j12)) + f6;
            g gVar3 = this.B;
            layoutParams.setMargins(((int) (f10 + gVar3.f3945k)) - ((layoutParams.width - width) / 2), (int) gVar3.f3938b.top, 0, 0);
            findViewWithTag.setLayoutParams(layoutParams);
            if (!z8) {
                findViewWithTag.setVisibility(0);
                findViewWithTag.setTag("ChargingView_" + j10);
                this.D.add("ChargingView_" + j10);
                this.d.f121s.addView(findViewWithTag, 0);
            }
            it2 = it4;
            str2 = str3;
            z10 = true;
        }
    }

    public final void e(long j6) {
        int[] iArr;
        int[] iArr2 = (int[]) this.f2154l.get(Long.valueOf(j6));
        boolean[] zArr = (boolean[]) this.f2155m.get(Long.valueOf(j6));
        float[] fArr = (float[]) this.f2158p.get(Long.valueOf(j6));
        if (this.f2159q.d(this.f2162t)) {
            this.f2159q.i(this.f2162t);
        }
        if (this.f2159q.d(this.f2163u)) {
            this.f2159q.i(this.f2163u);
        }
        if (this.f2159q.d(this.f2167y)) {
            this.f2159q.i(this.f2167y);
        }
        if (this.f2159q.d(this.f2168z)) {
            this.f2159q.i(this.f2168z);
        }
        if (iArr2 == null || iArr2.length <= 0 || zArr == null || zArr.length <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int i = 0;
        float f6 = RecyclerView.A2;
        float f10 = RecyclerView.A2;
        while (i < iArr2.length) {
            if (zArr[i]) {
                if (f6 == RecyclerView.A2) {
                    f10 = ((i * 2) + 1) * (j6 / 2.0f);
                    f6 = iArr2[i];
                }
                float f11 = fArr != null ? fArr[i] : 0.0f;
                iArr = iArr2;
                float f12 = (j6 / 2.0f) * ((i * 2) + 1);
                arrayList.add(new c3.c(f12, iArr[i]));
                arrayList3.add(new c3.c(f12, f11));
            } else {
                iArr = iArr2;
                float f13 = fArr != null ? fArr[i] : 0.0f;
                float f14 = (j6 / 2.0f) * ((i * 2) + 1);
                arrayList2.add(new c3.c(f14, iArr[i]));
                arrayList4.add(new c3.c(f14, f13));
            }
            i++;
            iArr2 = iArr;
        }
        r5.c cVar = u2.e.f7083a;
        int i10 = this.i;
        cVar.e(i10 == 0 ? getContext().getString(R.string.status_Overheat_count_60) : i10 == 1 ? getContext().getString(R.string.status_Overheat_count_30) : i10 == 2 ? getContext().getString(R.string.status_Overheat_count_20) : i10 == 3 ? getContext().getString(R.string.status_Overheat_count_10) : "", String.valueOf(arrayList.size()));
        this.f2167y.l(arrayList4);
        this.f2168z.l(arrayList3);
        this.f2162t.l(arrayList);
        this.f2163u.l(arrayList2);
        if (this.d.f127y.getSelectedTabPosition() == 1) {
            this.f2159q.a(this.f2168z);
        } else if (l()) {
            this.f2159q.a(this.f2163u);
            this.f2159q.a(this.f2162t);
        }
        this.d.f119q.setData(this.f2159q);
        this.d.f119q.d();
        this.d.f119q.invalidate();
        if (this.d.f127y.getSelectedTabPosition() == 0 && this.i == 0 && this.G == null && l5.a.r(getContext()).getBoolean("pref_key_thermal_zoom_tip", true) && arrayList.size() > 0 && f6 > 35.0f) {
            this.f2152j = f10;
            this.f2153k = f6;
            if (this.J) {
                this.K = true;
            } else {
                r(f10, f6 + 2.0f);
            }
        }
    }

    public final void f() {
        boolean z8;
        ArrayList arrayList = this.M;
        if (arrayList == null || arrayList.size() == 0) {
            this.M = new ArrayList();
        } else {
            o();
        }
        List list = this.L;
        if (list == null || list.size() == 0) {
            l5.a.m("ThermalGuardian", "OverheatPeriodTimes is null or empty => Skip drawing");
            return;
        }
        for (b5.e eVar : this.L) {
            Iterator it = this.M.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((String) it.next()).contains(String.valueOf(eVar.f1491a))) {
                        z8 = true;
                        break;
                    }
                } else {
                    z8 = false;
                    break;
                }
            }
            View findViewWithTag = z8 ? this.d.f121s.findViewWithTag("OverheatView_" + eVar.f1491a) : LayoutInflater.from(getContext()).inflate(R.layout.layout_overheat_event, (ViewGroup) null);
            long j6 = eVar.f1491a;
            long j10 = eVar.f1491a;
            long j11 = eVar.f1492b;
            l5.a.l("ThermalGuardian", "setOverheatPeriodTime: " + j6 + " - " + j11);
            int o9 = (int) a.a.o(getResources(), (float) getResources().getInteger(R.integer.charging_icon_size));
            g gVar = this.B;
            View view = findViewWithTag;
            int width = (int) (((gVar.f3938b.width() * gVar.i) * ((float) (j11 - j6))) / ((float) (this.f2151h - this.f2150g)));
            view.findViewById(R.id.view_overheat_period_time).setLayoutParams(new LinearLayout.LayoutParams(width, (int) this.B.f3938b.height()));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.d.f125w.getWidth(), this.d.f125w.getHeight());
            layoutParams.width = Math.max(o9, width);
            layoutParams.height = (int) (a.a.o(getResources(), getResources().getInteger(R.integer.chart_margin_top)) + this.B.f3938b.height());
            layoutParams.gravity = 48;
            g gVar2 = this.B;
            RectF rectF = gVar2.f3938b;
            float f6 = rectF.left;
            float width2 = rectF.width() * gVar2.i;
            boolean z10 = z8;
            long j12 = this.f2150g;
            float f10 = ((width2 * (j6 - j12)) / (this.f2151h - j12)) + f6;
            g gVar3 = this.B;
            layoutParams.setMargins(((int) (f10 + gVar3.f3945k)) - ((layoutParams.width - width) / 2), (int) gVar3.f3938b.top, 0, 0);
            view.setLayoutParams(layoutParams);
            if (!z10) {
                view.setVisibility(0);
                view.setTag("OverheatView_" + j10);
                this.M.add("OverheatView_" + j10);
                this.d.f121s.addView(view, 0);
            }
        }
    }

    public final void g() {
        boolean z8;
        View findViewWithTag;
        ArrayList arrayList = this.F;
        boolean z10 = true;
        if (arrayList == null || arrayList.size() == 0) {
            this.F = new ArrayList();
        } else {
            int i = 0;
            while (i < this.F.size()) {
                String str = (String) this.F.get(i);
                ArrayList arrayList2 = this.E;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    Iterator it = this.E.iterator();
                    while (it.hasNext()) {
                        if (str.contains(String.valueOf(((b5.e) it.next()).f1491a))) {
                            break;
                        }
                    }
                }
                this.d.f121s.removeView(this.d.f121s.findViewWithTag(str));
                this.F.remove(str);
                i--;
                i++;
            }
        }
        ArrayList arrayList3 = this.E;
        String str2 = "ThermalGuardian";
        if (arrayList3 == null || arrayList3.size() == 0) {
            l5.a.m("ThermalGuardian", "PowerOffPeriodTimes is null or empty => Skip drawing");
            return;
        }
        Iterator it2 = this.E.iterator();
        while (it2.hasNext()) {
            b5.e eVar = (b5.e) it2.next();
            Iterator it3 = this.F.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z8 = false;
                    break;
                } else if (((String) it3.next()).contains(String.valueOf(eVar.f1491a))) {
                    z8 = z10;
                    break;
                }
            }
            if (z8) {
                findViewWithTag = this.d.f121s.findViewWithTag("PowerEventView_" + eVar.f1491a);
            } else {
                findViewWithTag = LayoutInflater.from(getContext()).inflate(R.layout.layout_power_event, (ViewGroup) null);
            }
            long j6 = eVar.f1491a;
            long j10 = eVar.f1491a;
            long j11 = eVar.f1492b;
            l5.a.l(str2, "setPowerOffPeriodTime: " + j6 + " - " + j11);
            int o9 = (int) a.a.o(getResources(), (float) getResources().getInteger(R.integer.charging_icon_size));
            g gVar = this.B;
            String str3 = str2;
            int width = (int) (((gVar.f3938b.width() * gVar.i) * ((float) (j11 - j6))) / ((float) (this.f2151h - this.f2150g)));
            findViewWithTag.findViewById(R.id.view_powerOffPeriod_time).setLayoutParams(new LinearLayout.LayoutParams(width, (int) this.B.f3938b.height()));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.d.f126x.getWidth(), this.d.f126x.getHeight());
            layoutParams.width = Math.max(o9, width);
            layoutParams.height = (int) (a.a.o(getResources(), getResources().getInteger(R.integer.chart_margin_top)) + this.B.f3938b.height());
            layoutParams.gravity = 48;
            g gVar2 = this.B;
            RectF rectF = gVar2.f3938b;
            float f6 = rectF.left;
            float width2 = rectF.width() * gVar2.i;
            Iterator it4 = it2;
            long j12 = this.f2150g;
            float f10 = ((width2 * (j6 - j12)) / (this.f2151h - j12)) + f6;
            g gVar3 = this.B;
            layoutParams.setMargins(((int) (f10 + gVar3.f3945k)) - ((layoutParams.width - width) / 2), (int) gVar3.f3938b.top, 0, 0);
            findViewWithTag.setLayoutParams(layoutParams);
            if (!z8) {
                findViewWithTag.setVisibility(0);
                findViewWithTag.setTag("PowerEventView_" + j10);
                this.F.add("PowerEventView_" + j10);
                this.d.f121s.addView(findViewWithTag, 0);
            }
            it2 = it4;
            str2 = str3;
            z10 = true;
        }
    }

    public void getLowestVisibleXValue() {
        this.H = this.d.f119q.getLowestVisibleX();
    }

    public final void h(int i) {
        long j6 = O[i];
        int[] iArr = (int[]) this.f2154l.get(Long.valueOf(j6));
        float[] fArr = (float[]) this.f2158p.get(Long.valueOf(j6));
        l5.a.v("ThermalGuardian", "drawThermalHistory: interval = " + j6);
        if (iArr == null || fArr == null) {
            l5.a.v("ThermalGuardian", "drawThermalHistory: temps or cpuMaxes is null => Skip drawing");
            return;
        }
        if (this.f2159q.d(this.f2160r)) {
            this.f2159q.i(this.f2160r);
        }
        if (this.f2159q.d(this.f2165w)) {
            this.f2159q.i(this.f2165w);
        }
        if (this.f2159q.d(this.f2166x)) {
            this.f2159q.i(this.f2166x);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f6 = (j6 / 2.0f) * ((i10 * 2) + 1);
            int i11 = iArr[i10];
            if (i11 >= 0) {
                arrayList.add(new c3.c(f6, i11));
            }
            float f10 = fArr[i10];
            if (f10 >= RecyclerView.A2) {
                arrayList2.add(new c3.c(f6, Math.min(f10, 99.7f)));
            }
        }
        this.f2160r.l(arrayList);
        this.f2166x.l(arrayList);
        this.f2165w.l(arrayList2);
        if (this.f2148e != null) {
            if (this.f2159q.d(this.f2164v)) {
                this.f2159q.i(this.f2164v);
            }
            if (this.f2159q.d(this.A)) {
                this.f2159q.i(this.A);
            }
            ((HomeActivity) this.f2148e).K();
        }
        this.d.f119q.setOnChartValueSelectedListener(new b0(12, this));
        setMinMaxDegreeAxis(j6);
        if (this.d.f127y.getSelectedTabPosition() == 1) {
            if (l()) {
                this.f2159q.a(this.f2166x);
            }
            this.f2159q.a(this.f2165w);
            this.d.f119q.setData(this.f2159q);
            this.d.f119q.invalidate();
            return;
        }
        if (this.d.f127y.getSelectedTabPosition() == 0) {
            this.f2159q.a(this.f2160r);
            this.d.f119q.setData(this.f2159q);
            this.d.f119q.invalidate();
        }
    }

    public final void i(long j6, int[] iArr) {
        if (l()) {
            l5.a.v("ThermalGuardian", "drawThrottlingHistory: interval = " + j6);
            if (iArr == null) {
                l5.a.v("ThermalGuardian", "drawThermalHistory: throttlingHistoryItems is null => Skip drawing");
                return;
            }
            if (this.f2159q.d(this.f2161s)) {
                this.f2159q.i(this.f2161s);
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < iArr.length; i++) {
                int i10 = iArr[i];
                if (i10 >= 0) {
                    arrayList.add(new c3.c((j6 / 2.0f) * ((i * 2) + 1), i10));
                }
            }
            this.f2161s.l(arrayList);
            if (this.d.f127y.getSelectedTabPosition() == 0) {
                this.f2159q.a(this.f2161s);
                setMinMaxDegreeAxis(j6);
                this.d.f119q.setData(this.f2159q);
                this.d.f119q.invalidate();
            }
        }
    }

    public final void j() {
        this.d.f122t.setVisibility(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.d.f122t.getWidth(), this.d.f122t.getHeight());
        RectF rectF = this.B.f3938b;
        layoutParams.width = (int) rectF.left;
        layoutParams.height = (int) (a.a.o(getResources(), getResources().getInteger(R.integer.chart_margin_top)) + rectF.height());
        layoutParams.gravity = 48;
        layoutParams.setMargins(0, (int) this.B.f3938b.top, 0, 0);
        this.d.f122t.setLayoutParams(layoutParams);
        this.d.f124v.setVisibility(0);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(this.d.f124v.getWidth(), this.d.f124v.getHeight());
        g gVar = this.B;
        float f6 = gVar.f3939c;
        RectF rectF2 = gVar.f3938b;
        float f10 = rectF2.right;
        layoutParams2.width = (int) ((f6 - f10) + (f6 - f10));
        layoutParams2.height = (int) (a.a.o(getResources(), getResources().getInteger(R.integer.chart_margin_top)) + rectF2.height());
        layoutParams2.gravity = 48;
        RectF rectF3 = this.B.f3938b;
        layoutParams2.setMargins((int) rectF3.right, (int) rectF3.top, 0, 0);
        this.d.f124v.setLayoutParams(layoutParams2);
    }

    public final boolean l() {
        return this.d.f127y.getSelectedTabPosition() == 0 || this.I;
    }

    public final void m() {
        float scaleX = this.d.f119q.getScaleX();
        l5.a.l("ThermalGuardian", "setOnChartGestureListener: onChartScale: currentScaleX=" + scaleX + " - " + this.B.f3945k);
        d();
        g();
        f();
        int i = scaleX < 1.5f ? 0 : scaleX < 2.5f ? 1 : scaleX < 4.5f ? 2 : 3;
        if (i != this.i) {
            this.f2159q = new d();
            this.i = i;
            this.d.f119q.c(null, false);
            f fVar = this.f2148e;
            if (fVar != null) {
                ((HomeActivity) fVar).K();
            }
            if (this.f2159q.d(this.f2160r)) {
                this.f2159q.i(this.f2160r);
            }
            if (this.f2159q.d(this.f2165w)) {
                this.f2159q.i(this.f2165w);
            }
            if (this.f2159q.d(this.f2166x)) {
                this.f2159q.i(this.f2166x);
            }
            if (this.f2159q.d(this.f2162t)) {
                this.f2159q.i(this.f2162t);
            }
            if (this.f2159q.d(this.f2163u)) {
                this.f2159q.i(this.f2163u);
            }
            if (this.f2159q.d(this.f2167y)) {
                this.f2159q.i(this.f2167y);
            }
            if (this.f2159q.d(this.f2168z)) {
                this.f2159q.i(this.f2168z);
            }
            h(this.i);
            int i10 = this.i;
            long[] jArr = O;
            long j6 = jArr[i10];
            i(j6, (int[]) this.f2157o.get(Long.valueOf(j6)));
            e(jArr[this.i]);
            q(this.d.f127y.getSelectedTabPosition() == 0 ? R.string.screen_ThermalGuardian_threshold_page : R.string.screen_ThermalGuardian_cpu_page, R.string.event_Zoom, this.i);
        }
    }

    public final void n() {
        LineChart lineChart = this.d.f119q;
        float f6 = this.H;
        g gVar = lineChart.f54w;
        d0 d0Var = lineChart.f28e0;
        h3.a aVar = (h3.a) h3.a.f3394j.b();
        aVar.f3396f = gVar;
        aVar.f3397g = f6;
        aVar.f3398h = d0Var;
        aVar.i = lineChart;
        if (gVar.d <= RecyclerView.A2 || gVar.f3939c <= RecyclerView.A2) {
            lineChart.F.add(aVar);
        } else {
            lineChart.post(aVar);
        }
        j();
        g();
        d();
        f();
        SemTipPopup semTipPopup = this.G;
        if (semTipPopup == null || !semTipPopup.isShowing()) {
            return;
        }
        this.G.dismiss(false);
        r(this.f2152j, this.f2153k);
    }

    public final void o() {
        int i = 0;
        while (i < this.M.size()) {
            String str = (String) this.M.get(i);
            List list = this.L;
            if (list != null && list.size() > 0) {
                Iterator it = this.L.iterator();
                while (it.hasNext()) {
                    if (str.contains(String.valueOf(((b5.e) it.next()).f1491a))) {
                        break;
                    }
                }
            }
            this.d.f121s.removeView(this.d.f121s.findViewWithTag(str));
            this.M.remove(str);
            i--;
            i++;
        }
    }

    public final void p() {
        this.L = null;
        if (this.M == null) {
            return;
        }
        o();
        this.f2159q.i(this.A);
        this.f2159q.i(this.f2164v);
        this.d.f119q.invalidate();
    }

    public final void q(int i, int i10, int i11) {
        u2.e.f7083a.c(getContext().getString(i), getContext().getString(i10), String.valueOf(i11));
    }

    public final void r(float f6, float f10) {
        this.G = new SemTipPopup(this.d.f119q, 1);
        int[] iArr = new int[2];
        this.d.f119q.getLocationInWindow(iArr);
        g gVar = this.B;
        RectF rectF = gVar.f3938b;
        int width = (int) (((f6 / (this.f2151h - this.f2150g)) * rectF.width() * gVar.i) + rectF.left + this.B.f3945k);
        b3.h axisLeft = this.d.f119q.getAxisLeft();
        float f11 = axisLeft.f1374x;
        int height = (int) ((this.B.f3938b.height() * ((f11 - f10) / (f11 - axisLeft.f1375y))) + this.B.f3938b.top);
        l5.a.v("ThermalGuardian", "showSmartTip: " + f6 + " " + f10 + " " + iArr[0] + " " + iArr[1] + " " + width + " " + height);
        this.G.setExpanded(true);
        this.G.setMessage(getContext().getString(R.string.zoom_help_tip));
        this.G.setTargetPosition(width + iArr[0], height + iArr[1]);
        this.G.setOnStateChangeListener(new SemTipPopup.OnStateChangeListener() { // from class: i5.a
            public final void onStateChanged(int i) {
                TemperatureChartLayout temperatureChartLayout = TemperatureChartLayout.this;
                long[] jArr = TemperatureChartLayout.O;
                if (i != 0) {
                    temperatureChartLayout.getClass();
                    return;
                }
                SharedPreferences.Editor edit = l5.a.r(temperatureChartLayout.getContext()).edit();
                edit.putBoolean("pref_key_thermal_zoom_tip", false);
                edit.apply();
            }
        });
        Activity activityFromContext = getActivityFromContext();
        if (activityFromContext != null) {
            try {
                if (activityFromContext.isFinishing() || activityFromContext.isDestroyed()) {
                    return;
                }
                this.G.show(1);
            } catch (Exception e10) {
                l5.a.m("ThermalGuardian", "Exception " + e10.getMessage());
            }
        }
    }

    public void setChargingTime(ArrayList<b5.e> arrayList) {
        l5.a.v("ThermalGuardian", "setChargingTime");
        this.C = arrayList;
        if (this.B.f3938b.width() == RecyclerView.A2 || this.B.f3938b.height() == RecyclerView.A2) {
            return;
        }
        d();
    }

    public void setOnCPUTabSelected(e eVar) {
        this.f2149f = eVar;
    }

    public void setOnPeriodTimeSelected(f fVar) {
        this.f2148e = fVar;
    }

    public void setOverheatEventHistory(List<b5.c> list) {
        for (int i = 0; i < 4; i++) {
            long[] jArr = O;
            long j6 = jArr[i];
            int i10 = (int) (86400000 / j6);
            boolean[] zArr = new boolean[i10];
            Arrays.fill(zArr, false);
            for (b5.c cVar : list) {
                int floorDiv = (int) Math.floorDiv(cVar.f1482a - this.f2150g, j6);
                int floorDiv2 = (int) Math.floorDiv(cVar.f1483b - this.f2150g, j6);
                if (floorDiv2 >= 0 && floorDiv < i10 && floorDiv <= floorDiv2) {
                    for (int max = Math.max(0, floorDiv); max <= Math.min(floorDiv2, i10 - 1); max++) {
                        zArr[max] = true;
                    }
                }
            }
            l5.a.l("ThermalGuardian", "Interval: " + j6 + " => Overheat array: " + Arrays.toString(zArr));
            this.f2155m.put(Long.valueOf(j6), zArr);
            if (j6 == jArr[this.i] && this.f2154l.size() > 0) {
                e(j6);
            }
        }
    }

    public void setOverheatPeriodTimes(List<b5.e> list) {
        l5.a.v("ThermalGuardian", "setOverheatPeriodTimes");
        this.L = list;
        if (this.B.f3938b.width() == RecyclerView.A2 || this.B.f3938b.height() == RecyclerView.A2) {
            return;
        }
        f();
    }

    public void setPowerOffPeriodTimes(ArrayList<b5.e> arrayList) {
        l5.a.v("ThermalGuardian", "setPowerOffPeriodTime");
        this.E = arrayList;
        if (this.B.f3938b.width() == RecyclerView.A2 || this.B.f3938b.height() == RecyclerView.A2) {
            return;
        }
        g();
    }
}
