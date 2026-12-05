package com.samsung.android.utilityapp.common;

import a0.a;
import a9.f;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.SeslLinearLayoutCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.c;
import androidx.databinding.j;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.oneui.dividerbuttonlayout.DividerButtonLayout;
import com.google.android.material.oneui.floatingactioncontainer.FloatingBottomLayout;
import com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout;
import com.samsung.android.thermalguardian.R;
import java.util.ArrayList;
import java.util.List;
import o5.b;
import o5.e;
import o5.g;
import o5.i;
import o5.k;
import o5.l;
import o5.m;
import o5.o;
import o5.q;
import o5.s;
import o5.u;

/* compiled from: r8-map-id-8300ef66b8af224e8c0e4c66aae3822b933fb54195df4192a59f6928b603736d */
/* loaded from: classes.dex */
public class DataBinderMapperImpl extends c {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f2174a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(10);
        f2174a = sparseIntArray;
        sparseIntArray.put(R.layout.activity_about, 1);
        sparseIntArray.put(R.layout.activity_licenses, 2);
        sparseIntArray.put(R.layout.activity_notice_permissions, 3);
        sparseIntArray.put(R.layout.activity_permissions, 4);
        sparseIntArray.put(R.layout.extended_app_bar_layout_common, 5);
        sparseIntArray.put(R.layout.floating_app_bar_layout_common, 6);
        sparseIntArray.put(R.layout.floating_bottom_one_button, 7);
        sparseIntArray.put(R.layout.fragment_permissions, 8);
        sparseIntArray.put(R.layout.layout_floating_bottom_button, 9);
        sparseIntArray.put(R.layout.settings_item_with_radio_button, 10);
    }

    @Override // androidx.databinding.c
    public final List a() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.c
    public final j b(View view, int i) {
        int i10 = f2174a.get(i);
        if (i10 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            switch (i10) {
                case f.d:
                    if ("layout-land/activity_about_0".equals(tag)) {
                        Object[] i11 = j.i(view, 12, o5.c.D, o5.c.E);
                        TextView textView = (TextView) i11[7];
                        GGCommonButton gGCommonButton = (GGCommonButton) i11[11];
                        GGCommonButton gGCommonButton2 = (GGCommonButton) i11[10];
                        GGCommonButton gGCommonButton3 = (GGCommonButton) i11[8];
                        o5.j jVar = (o5.j) i11[2];
                        l lVar = (l) i11[3];
                        o5.c cVar = new o5.c(null, view, null, textView, null, null, null, gGCommonButton, gGCommonButton2, gGCommonButton3, jVar, lVar, (NestedScrollView) i11[4], (ProgressBar) i11[9], (TextView) i11[6]);
                        cVar.C = -1L;
                        o5.j jVar2 = cVar.f5482x;
                        if (jVar2 != null) {
                            jVar2.f747l = cVar;
                        }
                        l lVar2 = cVar.f5483y;
                        if (lVar2 != null) {
                            lVar2.f747l = cVar;
                        }
                        ((RelativeLayout) i11[0]).setTag(null);
                        ((CoordinatorLayout) i11[1]).setTag(null);
                        view.setTag(R.id.dataBinding, cVar);
                        cVar.g();
                        return cVar;
                    }
                    if (!"layout/activity_about_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for activity_about is invalid. Received: "));
                    }
                    Object[] i12 = j.i(view, 16, b.D, b.E);
                    View view2 = (View) i12[14];
                    TextView textView2 = (TextView) i12[8];
                    View view3 = (View) i12[11];
                    View view4 = (View) i12[5];
                    View view5 = (View) i12[15];
                    GGCommonButton gGCommonButton4 = (GGCommonButton) i12[13];
                    GGCommonButton gGCommonButton5 = (GGCommonButton) i12[12];
                    GGCommonButton gGCommonButton6 = (GGCommonButton) i12[9];
                    o5.j jVar3 = (o5.j) i12[2];
                    l lVar3 = (l) i12[3];
                    b bVar = new b(null, view, view2, textView2, view3, view4, view5, gGCommonButton4, gGCommonButton5, gGCommonButton6, jVar3, lVar3, (NestedScrollView) i12[4], (ProgressBar) i12[10], (TextView) i12[7]);
                    bVar.C = -1L;
                    o5.j jVar4 = bVar.f5482x;
                    if (jVar4 != null) {
                        jVar4.f747l = bVar;
                    }
                    l lVar4 = bVar.f5483y;
                    if (lVar4 != null) {
                        lVar4.f747l = bVar;
                    }
                    ((RelativeLayout) i12[0]).setTag(null);
                    ((CoordinatorLayout) i12[1]).setTag(null);
                    view.setTag(R.id.dataBinding, bVar);
                    bVar.g();
                    return bVar;
                case 2:
                    if (!"layout/activity_licenses_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for activity_licenses is invalid. Received: "));
                    }
                    Object[] i13 = j.i(view, 7, e.f5490v, e.f5491w);
                    e eVar = new e(null, view, (View) i13[6], (o5.j) i13[2], (l) i13[3], (NestedScrollView) i13[4], (TextView) i13[5]);
                    eVar.f5492u = -1L;
                    o5.j jVar5 = eVar.f5486q;
                    if (jVar5 != null) {
                        jVar5.f747l = eVar;
                    }
                    l lVar5 = eVar.f5487r;
                    if (lVar5 != null) {
                        lVar5.f747l = eVar;
                    }
                    ((RelativeLayout) i13[0]).setTag(null);
                    ((CoordinatorLayout) i13[1]).setTag(null);
                    view.setTag(R.id.dataBinding, eVar);
                    eVar.g();
                    return eVar;
                case 3:
                    if (!"layout/activity_notice_permissions_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for activity_notice_permissions is invalid. Received: "));
                    }
                    Object[] i14 = j.i(view, 6, null, g.f5496t);
                    Button button = (Button) i14[4];
                    g gVar = new g(null, view, button, (Button) i14[5], (TextView) i14[1]);
                    gVar.f5497s = -1L;
                    ((ConstraintLayout) i14[0]).setTag(null);
                    view.setTag(R.id.dataBinding, gVar);
                    gVar.g();
                    return gVar;
                case 4:
                    if (!"layout/activity_permissions_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for activity_permissions is invalid. Received: "));
                    }
                    Object[] i15 = j.i(view, 5, null, i.f5500s);
                    CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) i15[2];
                    i iVar = new i(null, view, collapsingToolbarLayout, (Toolbar) i15[3]);
                    iVar.f5501r = -1L;
                    ((CoordinatorLayout) i15[0]).setTag(null);
                    view.setTag(R.id.dataBinding, iVar);
                    iVar.g();
                    return iVar;
                case 5:
                    if (!"layout/extended_app_bar_layout_common_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for extended_app_bar_layout_common is invalid. Received: "));
                    }
                    Object[] i16 = j.i(view, 2, null, k.f5504s);
                    k kVar = new k(null, view, (AppBarLayout) i16[0], (CollapsingToolbarLayout) i16[1]);
                    kVar.f5505r = -1L;
                    kVar.f5502p.setTag(null);
                    view.setTag(R.id.dataBinding, kVar);
                    kVar.g();
                    return kVar;
                case 6:
                    if (!"layout/floating_app_bar_layout_common_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for floating_app_bar_layout_common is invalid. Received: "));
                    }
                    Object[] i17 = j.i(view, 2, null, m.f5508s);
                    m mVar = new m(null, view, (FloatingToolbarLayout) i17[0], (Toolbar) i17[1]);
                    mVar.f5509r = -1L;
                    mVar.f5506p.setTag(null);
                    view.setTag(R.id.dataBinding, mVar);
                    mVar.g();
                    return mVar;
                case 7:
                    if (!"layout/floating_bottom_one_button_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for floating_bottom_one_button is invalid. Received: "));
                    }
                    Object[] i18 = j.i(view, 2, null, o.f5511r);
                    o oVar = new o(null, view, (FloatingBottomLayout) i18[0]);
                    oVar.f5512q = -1L;
                    oVar.f5510p.setTag(null);
                    view.setTag(R.id.dataBinding, oVar);
                    oVar.g();
                    return oVar;
                case 8:
                    if (!"layout/fragment_permissions_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for fragment_permissions is invalid. Received: "));
                    }
                    Object[] i19 = j.i(view, 5, null, q.f5517u);
                    q qVar = new q(null, view, (TextView) i19[1], (TextView) i19[3], (TextView) i19[2], (TextView) i19[4]);
                    qVar.f5518t = -1L;
                    ((ScrollView) i19[0]).setTag(null);
                    view.setTag(R.id.dataBinding, qVar);
                    qVar.g();
                    return qVar;
                case 9:
                    if (!"layout/layout_floating_bottom_button_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for layout_floating_bottom_button is invalid. Received: "));
                    }
                    Object[] i20 = j.i(view, 2, null, s.f5521s);
                    s sVar = new s(null, view, (DividerButtonLayout) i20[1], (FloatingBottomLayout) i20[0]);
                    sVar.f5522r = -1L;
                    sVar.f5520q.setTag(null);
                    view.setTag(R.id.dataBinding, sVar);
                    sVar.g();
                    return sVar;
                case 10:
                    if (!"layout/settings_item_with_radio_button_0".equals(tag)) {
                        throw new IllegalArgumentException(a.g(tag, "The tag for settings_item_with_radio_button is invalid. Received: "));
                    }
                    Object[] i21 = j.i(view, 8, null, u.f5525s);
                    View view6 = (View) i21[6];
                    SeslLinearLayoutCompat seslLinearLayoutCompat = (SeslLinearLayoutCompat) i21[0];
                    u uVar = new u(null, view, view6, seslLinearLayoutCompat);
                    uVar.f5526r = -1L;
                    uVar.f5524q.setTag(null);
                    view.setTag(R.id.dataBinding, uVar);
                    uVar.g();
                    return uVar;
            }
        }
        return null;
    }

    @Override // androidx.databinding.c
    public final j c(View[] viewArr, int i) {
        if (viewArr.length != 0 && f2174a.get(i) > 0 && viewArr[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }
}
