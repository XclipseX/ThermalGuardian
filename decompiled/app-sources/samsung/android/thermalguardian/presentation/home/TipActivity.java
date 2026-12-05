package com.samsung.android.thermalguardian.presentation.home;

import a.a;
import a5.e;
import a9.f;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.j;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout;
import com.samsung.android.thermalguardian.R;
import kotlin.Metadata;
import l5.d;

/* compiled from: r8-map-id-8300ef66b8af224e8c0e4c66aae3822b933fb54195df4192a59f6928b603736d */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/samsung/android/thermalguardian/presentation/home/TipActivity;", "Ll5/d;", "<init>", "()V", "ThermalGuardian_release"}, k = f.d, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TipActivity extends d {
    public e G;

    @Override // h.n, androidx.activity.m, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j c4 = androidx.databinding.e.c(this, R.layout.activity_tip);
        d7.j.d(c4, "setContentView(...)");
        this.G = (e) c4;
        z();
        e eVar = this.G;
        if (eVar == null) {
            d7.j.i("mBinding");
            throw null;
        }
        u(eVar.f81r.f110q);
        a l10 = l();
        if (l10 != null) {
            l10.h0();
            l10.e0(true);
        }
        y(getString(R.string.tip_title));
        A(this);
        if (y4.e.a()) {
            return;
        }
        e eVar2 = this.G;
        if (eVar2 != null) {
            eVar2.f82s.setVisibility(8);
        } else {
            d7.j.i("mBinding");
            throw null;
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        d7.j.e(menuItem, "item");
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    @Override // l5.d
    public final void x() {
        e eVar = this.G;
        if (eVar == null) {
            d7.j.i("mBinding");
            throw null;
        }
        CollapsingToolbarLayout collapsingToolbarLayout = eVar.f80q.f106q;
        d7.j.d(collapsingToolbarLayout, "collapsingToolbar");
        this.A = collapsingToolbarLayout;
        e eVar2 = this.G;
        if (eVar2 == null) {
            d7.j.i("mBinding");
            throw null;
        }
        Toolbar toolbar = eVar2.f81r.f110q;
        d7.j.d(toolbar, "toolbar");
        this.B = toolbar;
        e eVar3 = this.G;
        if (eVar3 == null) {
            d7.j.i("mBinding");
            throw null;
        }
        FloatingToolbarLayout floatingToolbarLayout = eVar3.f81r.f109p;
        d7.j.d(floatingToolbarLayout, "seslFloatingToolbarLayout");
        this.C = floatingToolbarLayout;
        e eVar4 = this.G;
        if (eVar4 == null) {
            d7.j.i("mBinding");
            throw null;
        }
        AppBarLayout appBarLayout = eVar4.f80q.f105p;
        d7.j.d(appBarLayout, "appBar");
        this.D = appBarLayout;
    }
}
