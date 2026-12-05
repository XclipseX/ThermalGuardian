package com.samsung.android.thermalguardian.presentation.heavyLoadApp.view;

import a5.a;
import a5.i;
import a5.k;
import a5.m;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.core.widget.j;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.material.oneui.dividerbuttonlayout.DividerButtonLayout;
import com.google.android.material.oneui.floatingactioncontainer.FloatingBottomLayout;
import com.samsung.android.thermalguardian.R;
import d5.b;
import d9.d0;
import f5.h;
import i4.s;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import l5.d;
import u2.e;
import x0.l;
import z4.c;

/* compiled from: r8-map-id-8300ef66b8af224e8c0e4c66aae3822b933fb54195df4192a59f6928b603736d */
/* loaded from: classes.dex */
public class HeavyLoadAppActivity extends d implements b, View.OnClickListener {
    public static final /* synthetic */ int S = 0;
    public a G;
    public HeavyLoadAppActivity H;
    public d0 I;
    public h J;
    public Menu L;
    public MenuItem M;
    public i N;
    public a.a O;
    public int Q;
    public int K = 0;
    public ArrayList P = new ArrayList();
    public final j R = new j(9, this);

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0034  */
    @Override // l5.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(int i) {
        int i10;
        h hVar;
        int i11;
        boolean z8;
        this.Q = i;
        boolean z10 = this.K != 0;
        if (z10) {
            DividerButtonLayout dividerButtonLayout = this.G.f63p.f5519p;
            try {
                dividerButtonLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                i10 = dividerButtonLayout.getMeasuredHeight();
            } catch (Exception unused) {
            }
            hVar = this.J;
            RecyclerView recyclerView = this.G.f66s;
            i11 = this.Q;
            if (hVar.f2788f == i11) {
                hVar.f2788f = i11;
                z8 = true;
            } else {
                z8 = false;
            }
            if (hVar.f2789g != i10) {
                hVar.f2789g = i10;
                z8 = true;
            }
            if (z8) {
                int max = (int) Math.max(0.0d, hVar.f2788f);
                if (hVar.f2787e != max) {
                    hVar.f2787e = max;
                    int h10 = hVar.h();
                    if (hVar.d && h10 > 0) {
                        hVar.f5082a.c(h10);
                    }
                }
                if (recyclerView != null) {
                    recyclerView.seslSetGoToTopBottomPadding(recyclerView.getContext().getResources().getDimensionPixelSize(R.dimen.go_to_top_scrollable_view_gap) + i11 + i10);
                }
            }
            RecyclerView recyclerView2 = this.G.f66s;
            d7.j.e(recyclerView2, "recyclerView");
            l lVar = recyclerView2.v1;
            lVar.f7737m = recyclerView2;
            lVar.l(true, false, z10);
            recyclerView2.invalidate();
            lVar.k(getResources().getColor(R.color.sec_round_and_bg_color, null), new androidx.activity.d(14, recyclerView2));
            recyclerView2.invalidate();
        }
        i10 = 0;
        hVar = this.J;
        RecyclerView recyclerView3 = this.G.f66s;
        i11 = this.Q;
        if (hVar.f2788f == i11) {
        }
        if (hVar.f2789g != i10) {
        }
        if (z8) {
        }
        RecyclerView recyclerView22 = this.G.f66s;
        d7.j.e(recyclerView22, "recyclerView");
        l lVar2 = recyclerView22.v1;
        lVar2.f7737m = recyclerView22;
        lVar2.l(true, false, z10);
        recyclerView22.invalidate();
        lVar2.k(getResources().getColor(R.color.sec_round_and_bg_color, null), new androidx.activity.d(14, recyclerView22));
        recyclerView22.invalidate();
    }

    public final void C(int i) {
        h hVar = this.J;
        if (i != hVar.f2791j) {
            hVar.f2791j = i;
            if (i == 0) {
                Iterator it = hVar.i.iterator();
                while (it.hasNext()) {
                    ((d5.a) it.next()).f2332f = false;
                }
            }
            hVar.d();
        }
        this.J.f2792k = this.R;
        this.G.f66s.setNestedScrollingEnabled(true);
        D(i);
        F(this.J.i(), i);
        B(this.Q);
        invalidateOptionsMenu();
    }

    public final void D(int i) {
        if (i == 0) {
            this.G.f63p.f5520q.setVisibility(8);
            return;
        }
        this.G.f63p.f5520q.setVisibility(0);
        this.M.setTitle(R.string.delete);
        this.M.setEnabled(this.J.i() > 0);
    }

    public final void E(ArrayList arrayList) {
        this.G.f69v.setVisibility(8);
        e.f7083a.e(getString(R.string.status_RestrictedAppsCount), Integer.toString(arrayList.size()));
        ArrayList arrayList2 = this.P;
        if (arrayList2 != null && arrayList2.isEmpty()) {
            this.P = arrayList;
        }
        ArrayList arrayList3 = this.P;
        ArrayList g4 = this.J.g();
        ArrayList arrayList4 = new ArrayList();
        if (g4.size() != 0) {
            Iterator it = g4.iterator();
            while (it.hasNext()) {
                arrayList4.add(((d5.a) it.next()).d);
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                d5.a aVar = (d5.a) it2.next();
                if (arrayList4.contains(aVar.d)) {
                    aVar.f2332f = true;
                }
            }
        }
        h hVar = this.J;
        ArrayList arrayList5 = this.P;
        ArrayList arrayList6 = hVar.i;
        arrayList6.clear();
        arrayList6.addAll(arrayList5);
        hVar.d();
        ArrayList arrayList7 = this.P;
        if (arrayList7 == null || !arrayList7.isEmpty()) {
            this.G.f67t.setVisibility(8);
            this.G.f68u.setVisibility(8);
            int i = this.J.i();
            H(i, this.K);
            this.M.setEnabled(i > 0);
            this.N.f98q.setChecked(i == this.J.h());
        } else {
            this.G.f68u.setText(this.H.getText(R.string.no_data));
            this.G.f68u.setVisibility(0);
            this.G.f67t.setVisibility(0);
        }
        G(this.L);
    }

    public final void F(int i, int i10) {
        boolean z8 = true;
        if (i10 == 0) {
            i iVar = this.N;
            if (iVar != null) {
                this.G.f65r.f110q.removeView(iVar.f743g);
                this.N = null;
            }
            this.O.e0(true);
            this.G.f65r.f109p.setFloatingAware(null);
        } else {
            if (this.N == null) {
                i iVar2 = (i) androidx.databinding.e.b(LayoutInflater.from(this), R.layout.custom_actionbar, this.G.f65r.f110q, true);
                this.N = iVar2;
                iVar2.f98q.setOnClickListener(this);
                this.N.f99r.setVisibility(0);
                this.N.f98q.setChecked(i == this.J.a());
            }
            this.O.e0(false);
            i iVar3 = this.N;
            if (iVar3 != null) {
                int i11 = this.D.f1708a0.f1556a;
                if (i11 != 4 && i11 != 6) {
                    z8 = false;
                }
                iVar3.f102u.setVisibility(z8 ? 8 : 0);
                this.N.f100s.setVisibility(z8 ? 8 : 0);
                this.N.f101t.setVisibility(z8 ? 0 : 8);
            }
            this.G.f65r.f109p.setFloatingAware(new f5.b(this, this.G.f65r.f109p));
        }
        H(i, i10);
    }

    public final void G(Menu menu) {
        if (menu == null) {
            return;
        }
        MenuItem findItem = menu.findItem(R.id.menu_remove);
        if (this.K != 0) {
            findItem.setVisible(false);
        } else {
            findItem.setVisible(this.J.h() > 1);
        }
    }

    public final void H(int i, int i10) {
        i iVar = this.N;
        if (iVar != null) {
            iVar.f98q.jumpDrawablesToCurrentState();
        }
        if (i <= 0 || i10 == 0) {
            i iVar2 = this.N;
            if (iVar2 != null) {
                iVar2.f100s.setText(R.string.select_apps);
            }
            this.A.setTitle(getString(R.string.select_apps));
        } else {
            String str = i + " " + getApplicationContext().getString(R.string.selected);
            i iVar3 = this.N;
            if (iVar3 != null) {
                iVar3.f100s.setText(str);
            }
            this.A.setTitle(str);
        }
        if (i10 == 0) {
            i iVar4 = this.N;
            if (iVar4 != null) {
                iVar4.f100s.setText(R.string.restricted_app_title);
            } else {
                this.G.f65r.f110q.setTitle(R.string.restricted_app_title);
            }
            this.A.setTitle(getString(R.string.restricted_app_title));
            return;
        }
        i iVar5 = this.N;
        if (iVar5 != null) {
            iVar5.f101t.setText(i + "");
        }
    }

    @Override // h.n, androidx.activity.m, android.app.Activity
    public final void onBackPressed() {
        if (this.K == 0) {
            finish();
            return;
        }
        this.K = 0;
        C(0);
        G(this.L);
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onClick(View view) {
        if (view.getId() == R.id.all_checkbox) {
            boolean isChecked = this.N.f98q.isChecked();
            this.N.f98q.setChecked(isChecked);
            h hVar = this.J;
            Iterator it = hVar.i.iterator();
            while (it.hasNext()) {
                ((d5.a) it.next()).f2332f = isChecked;
            }
            hVar.d();
            int h10 = this.K == 0 ? this.J.h() - 1 : this.J.h();
            if (!isChecked) {
                h10 = 0;
            }
            H(h10, this.K);
            this.M.setEnabled(h10 > 0);
        }
    }

    @Override // h.n, androidx.activity.m, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.G = (a) androidx.databinding.e.c(this, R.layout.activity_heavy_load_app);
        this.H = this;
        if (bundle != null) {
            this.P = bundle.getParcelableArrayList("list_app_selected");
            this.K = bundle.getInt("key_mode", 0);
        }
        this.G.f63p.f5519p.e();
        this.M = this.G.f63p.f5519p.getMenu().findItem(R.id.menu_delete);
        this.G.f63p.f5519p.setOnMenuItemClickListener(new androidx.core.widget.e(2, this));
        a aVar = this.G;
        aVar.f63p.f5520q.setRecyclerView(aVar.f66s);
        FloatingBottomLayout floatingBottomLayout = this.G.f63p.f5520q;
        floatingBottomLayout.getClass();
        s0.a.c(floatingBottomLayout, "FloatingLayout Transition enabled:false show:true");
        floatingBottomLayout.f3600t = false;
        if (floatingBottomLayout.B) {
            floatingBottomLayout.f3593m.i(false);
            floatingBottomLayout.B = false;
        }
        s.n(floatingBottomLayout, true, true, 8);
        int i = this.K;
        z();
        u(this.B);
        boolean z8 = i == 0;
        a.a l10 = l();
        this.O = l10;
        if (l10 != null) {
            l10.e0(z8);
            this.O.h0();
            this.O.g0();
            this.O.f0();
        }
        y(getString(R.string.restricted_app_title));
        A(this);
        this.D.a(new f5.a(this, 0));
        this.G.f69v.setVisibility(0);
        this.I = new d0(getApplicationContext(), new WeakReference(this));
        h hVar = new h(this.H);
        this.J = hVar;
        this.G.f66s.setAdapter(hVar);
        this.G.f66s.setLayoutManager(new LinearLayoutManager(1));
        RecyclerView recyclerView = this.G.f66s;
        boolean F = m2.s.F(recyclerView.f1212x0);
        androidx.core.widget.d0 d0Var = recyclerView.M0;
        if (d0Var == null) {
            recyclerView.M0 = a6.b.o(1, recyclerView.I0(), recyclerView.N0, "SeslRecyclerView");
        } else {
            d0Var.d = recyclerView.I0();
        }
        androidx.core.widget.d0 d0Var2 = recyclerView.M0;
        if (d0Var2 != null) {
            d0Var2.o(true, F);
            recyclerView.M0.f673m = new androidx.core.widget.e(5, recyclerView);
        }
        RecyclerView recyclerView2 = this.G.f66s;
        recyclerView2.getClass();
        if (recyclerView2.f1194q instanceof StaggeredGridLayoutManager) {
            Log.w("SeslRecyclerView", "FastScroller cannot be used with StaggeredGridLayoutManager.");
        }
        this.G.f66s.semSetRoundedCorners(15);
        this.G.f66s.semSetRoundedCornerColor(15, this.H.getColor(R.color.common_round_and_bg_color));
        C(this.K);
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_heavy_app, menu);
        this.L = menu;
        G(menu);
        return true;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        }
        if (itemId != R.id.menu_remove) {
            return super.onOptionsItemSelected(menuItem);
        }
        this.K = 1;
        C(1);
        G(this.L);
        return true;
    }

    @Override // h.n, android.app.Activity
    public final void onResume() {
        super.onResume();
        C(this.K);
    }

    @Override // androidx.activity.m, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelableArrayList("list_app_selected", this.J.i);
        bundle.putInt("key_mode", this.K);
        super.onSaveInstanceState(bundle);
    }

    @Override // h.n, android.app.Activity
    public final void onStart() {
        d0 d0Var = this.I;
        z4.h hVar = (z4.h) d0Var.f2391g;
        hVar.f8036e.a((e5.b) d0Var.f2394k);
        if (y4.e.b()) {
            z4.h.k(new c(hVar, 21, 2));
        } else {
            b bVar = (b) d0Var.f2389e;
            if (bVar != null) {
                ((HeavyLoadAppActivity) bVar).E((ArrayList) d0Var.f2390f);
            }
        }
        super.onStart();
    }

    @Override // h.n, android.app.Activity
    public final void onStop() {
        d0 d0Var = this.I;
        ((z4.h) d0Var.f2391g).f8036e.b((e5.b) d0Var.f2394k);
        super.onStop();
    }

    @Override // l5.d
    public final void x() {
        a aVar = this.G;
        k kVar = aVar.f64q;
        this.A = kVar.f106q;
        m mVar = aVar.f65r;
        this.B = mVar.f110q;
        this.C = mVar.f109p;
        this.D = kVar.f105p;
    }
}
