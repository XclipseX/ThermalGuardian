package com.samsung.android.thermalguardian;

import a0.a;
import a5.b;
import a5.d;
import a5.g;
import a5.h;
import a5.k;
import a5.l;
import a5.m;
import a5.n;
import a5.o;
import a5.p;
import a5.s;
import a5.t;
import a9.f;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SeslLinearLayoutCompat;
import androidx.appcompat.widget.SeslSeekBar;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.c;
import androidx.databinding.j;
import androidx.recyclerview.widget.RecyclerView;
import com.github.mikephil.charting.charts.LineChart;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout;
import com.google.android.material.tabs.TabLayout;
import com.samsung.android.thermalguardian.presentation.widget.NonScrollExpandableListView;
import com.samsung.android.thermalguardian.presentation.widget.TemperatureChartLayout;
import com.samsung.android.utilityapp.common.GGCommonButton;
import com.samsung.android.utilityapp.common.ui.GGNestedScrollView;
import java.util.ArrayList;
import java.util.List;
import o5.r;

/* compiled from: r8-map-id-8300ef66b8af224e8c0e4c66aae3822b933fb54195df4192a59f6928b603736d */
/* loaded from: classes.dex */
public class DataBinderMapperImpl extends c {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f2147a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(10);
        f2147a = sparseIntArray;
        sparseIntArray.put(R.layout.activity_heavy_load_app, 1);
        sparseIntArray.put(R.layout.activity_home, 2);
        sparseIntArray.put(R.layout.activity_tip, 3);
        sparseIntArray.put(R.layout.content_home, 4);
        sparseIntArray.put(R.layout.custom_actionbar, 5);
        sparseIntArray.put(R.layout.extended_app_bar_layout, 6);
        sparseIntArray.put(R.layout.floating_app_bar_layout, 7);
        sparseIntArray.put(R.layout.layout_chart_legend, 8);
        sparseIntArray.put(R.layout.layout_temperature_chart, 9);
        sparseIntArray.put(R.layout.layout_usage_by_apps, 10);
    }

    @Override // androidx.databinding.c
    public final List a() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.samsung.android.utilityapp.common.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.c
    public final j b(View view, int i) {
        int i10 = f2147a.get(i);
        if (i10 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            switch (i10) {
                case f.d:
                    if (!"layout/activity_heavy_load_app_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for activity_heavy_load_app is invalid. Received: "));
                    }
                    Object[] i11 = j.i(view, 10, b.f70x, b.f71y);
                    r rVar = (r) i11[4];
                    k kVar = (k) i11[2];
                    b bVar = new b(null, view, rVar, kVar, (m) i11[3], (RecyclerView) i11[7], (NestedScrollView) i11[8], (TextView) i11[9], (LinearLayout) i11[6]);
                    bVar.f72w = -1L;
                    r rVar2 = bVar.f63p;
                    if (rVar2 != null) {
                        rVar2.f747l = bVar;
                    }
                    k kVar2 = bVar.f64q;
                    if (kVar2 != null) {
                        kVar2.f747l = bVar;
                    }
                    m mVar = bVar.f65r;
                    if (mVar != null) {
                        mVar.f747l = bVar;
                    }
                    ((RelativeLayout) i11[0]).setTag(null);
                    ((CoordinatorLayout) i11[1]).setTag(null);
                    bVar.k(view);
                    bVar.g();
                    return bVar;
                case 2:
                    if (!"layout/activity_home_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for activity_home is invalid. Received: "));
                    }
                    Object[] i12 = j.i(view, 6, d.f77u, null);
                    d dVar = new d(null, view, (k) i12[3], (m) i12[5], (g) i12[4], (GGNestedScrollView) i12[2]);
                    dVar.f78t = -1L;
                    k kVar3 = dVar.f73p;
                    if (kVar3 != null) {
                        kVar3.f747l = dVar;
                    }
                    m mVar2 = dVar.f74q;
                    if (mVar2 != null) {
                        mVar2.f747l = dVar;
                    }
                    g gVar = dVar.f75r;
                    if (gVar != null) {
                        gVar.f747l = dVar;
                    }
                    ((RelativeLayout) i12[0]).setTag(null);
                    ((CoordinatorLayout) i12[1]).setTag(null);
                    dVar.f76s.setTag(null);
                    dVar.k(view);
                    dVar.g();
                    return dVar;
                case 3:
                    if (!"layout/activity_tip_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for activity_tip is invalid. Received: "));
                    }
                    Object[] i13 = j.i(view, 10, a5.f.f83u, a5.f.f84v);
                    View view2 = (View) i13[9];
                    k kVar4 = (k) i13[2];
                    m mVar3 = (m) i13[3];
                    a5.f fVar = new a5.f(null, view, view2, kVar4, mVar3, (LinearLayout) i13[7]);
                    fVar.f85t = -1L;
                    k kVar5 = fVar.f80q;
                    if (kVar5 != null) {
                        kVar5.f747l = fVar;
                    }
                    m mVar4 = fVar.f81r;
                    if (mVar4 != null) {
                        mVar4.f747l = fVar;
                    }
                    ((RelativeLayout) i13[0]).setTag(null);
                    ((CoordinatorLayout) i13[1]).setTag(null);
                    fVar.k(view);
                    fVar.g();
                    return fVar;
                case 4:
                    if (!"layout/content_home_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for content_home is invalid. Received: "));
                    }
                    Object[] i14 = j.i(view, 28, h.J, h.K);
                    SeslLinearLayoutCompat seslLinearLayoutCompat = (SeslLinearLayoutCompat) i14[11];
                    View view3 = (View) i14[27];
                    GGCommonButton gGCommonButton = (GGCommonButton) i14[18];
                    CardView cardView = (CardView) i14[13];
                    View view4 = (View) i14[25];
                    SeslSeekBar seslSeekBar = (SeslSeekBar) i14[8];
                    View view5 = (View) i14[10];
                    SeslLinearLayoutCompat seslLinearLayoutCompat2 = (SeslLinearLayoutCompat) i14[4];
                    CardView cardView2 = (CardView) i14[20];
                    LinearLayout linearLayout = (LinearLayout) i14[1];
                    s sVar = (s) i14[2];
                    ImageButton imageButton = (ImageButton) i14[26];
                    NonScrollExpandableListView nonScrollExpandableListView = (NonScrollExpandableListView) i14[17];
                    TemperatureChartLayout temperatureChartLayout = (TemperatureChartLayout) i14[3];
                    h hVar = new h(null, view, seslLinearLayoutCompat, view3, gGCommonButton, cardView, view4, seslSeekBar, view5, seslLinearLayoutCompat2, cardView2, linearLayout, sVar, imageButton, nonScrollExpandableListView, temperatureChartLayout, (TextView) i14[19], (TextView) i14[16], (TextView) i14[15], (TextView) i14[5], (TextView) i14[23]);
                    hVar.I = -1L;
                    hVar.f95y.setTag(null);
                    s sVar2 = hVar.f96z;
                    if (sVar2 != null) {
                        sVar2.f747l = hVar;
                    }
                    ((LinearLayout) i14[0]).setTag(null);
                    hVar.k(view);
                    hVar.g();
                    return hVar;
                case 5:
                    if (!"layout/custom_actionbar_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for custom_actionbar is invalid. Received: "));
                    }
                    Object[] i15 = j.i(view, 6, null, a5.j.f103w);
                    a5.j jVar = new a5.j(null, view, (RelativeLayout) i15[0], (CheckBox) i15[2], (LinearLayout) i15[1], (TextView) i15[4], (TextView) i15[5], (TextView) i15[3]);
                    jVar.f104v = -1L;
                    jVar.f97p.setTag(null);
                    view.setTag(R.id.dataBinding, jVar);
                    jVar.g();
                    return jVar;
                case 6:
                    if (!"layout/extended_app_bar_layout_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for extended_app_bar_layout is invalid. Received: "));
                    }
                    Object[] i16 = j.i(view, 2, null, l.f107s);
                    l lVar = new l(null, view, (AppBarLayout) i16[0], (CollapsingToolbarLayout) i16[1]);
                    lVar.f108r = -1L;
                    lVar.f105p.setTag(null);
                    view.setTag(R.id.dataBinding, lVar);
                    lVar.g();
                    return lVar;
                case 7:
                    if (!"layout/floating_app_bar_layout_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for floating_app_bar_layout is invalid. Received: "));
                    }
                    Object[] i17 = j.i(view, 2, null, n.f111s);
                    n nVar = new n(null, view, (FloatingToolbarLayout) i17[0], (Toolbar) i17[1]);
                    nVar.f112r = -1L;
                    nVar.f109p.setTag(null);
                    view.setTag(R.id.dataBinding, nVar);
                    nVar.g();
                    return nVar;
                case 8:
                    if (!"layout/layout_chart_legend_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for layout_chart_legend is invalid. Received: "));
                    }
                    Object[] i18 = j.i(view, 5, null, p.f116t);
                    p pVar = new p(null, view, (LinearLayout) i18[4], (LinearLayout) i18[2], (LinearLayout) i18[3]);
                    pVar.f117s = -1L;
                    ((LinearLayout) i18[0]).setTag(null);
                    pVar.k(view);
                    pVar.g();
                    return pVar;
                case 9:
                    if (!"layout/layout_temperature_chart_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for layout_temperature_chart is invalid. Received: "));
                    }
                    Object[] i19 = j.i(view, 13, a5.r.C, a5.r.D);
                    a5.r rVar3 = new a5.r(null, view, (LinearLayout) i19[7], (LineChart) i19[12], (TextView) i19[2], (FrameLayout) i19[6], (View) i19[10], (o) i19[1], (View) i19[11], (FrameLayout) i19[9], (FrameLayout) i19[8], (TabLayout) i19[3], (TextView) i19[4], (TextView) i19[5]);
                    rVar3.B = -1L;
                    o oVar = rVar3.f123u;
                    if (oVar != null) {
                        oVar.f747l = rVar3;
                    }
                    ((LinearLayout) i19[0]).setTag(null);
                    rVar3.k(view);
                    rVar3.g();
                    return rVar3;
                case 10:
                    if (!"layout/layout_usage_by_apps_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for layout_usage_by_apps is invalid. Received: "));
                    }
                    Object[] i20 = j.i(view, 4, null, t.f130r);
                    t tVar = new t(null, view, (RecyclerView) i20[2]);
                    tVar.f131q = -1L;
                    ((LinearLayout) i20[0]).setTag(null);
                    tVar.k(view);
                    tVar.g();
                    return tVar;
            }
        }
        return null;
    }

    @Override // androidx.databinding.c
    public final j c(View[] viewArr, int i) {
        if (viewArr.length != 0 && f2147a.get(i) > 0 && viewArr[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }
}
