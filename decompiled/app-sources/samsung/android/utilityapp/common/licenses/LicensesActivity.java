package com.samsung.android.utilityapp.common.licenses;

import a.a;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.databinding.e;
import com.samsung.android.thermalguardian.R;
import l5.d;
import o5.j;
import o5.l;

/* compiled from: r8-map-id-8300ef66b8af224e8c0e4c66aae3822b933fb54195df4192a59f6928b603736d */
/* loaded from: classes.dex */
public class LicensesActivity extends d {
    public o5.d G;
    public int H = R.string.apache_license;

    @Override // h.n, androidx.activity.m, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.G = (o5.d) e.c(this, R.layout.activity_licenses);
        String stringExtra = getIntent().getStringExtra("packageName");
        if (stringExtra != null && stringExtra.equals("com.samsung.android.mediaguardian")) {
            this.H = R.string.apache_license_2;
        }
        u(this.G.f5487r.f5507q);
        a l10 = l();
        if (l10 != null) {
            l10.h0();
            l10.e0(true);
            l10.k0(getString(R.string.open_source_licenses));
        }
        this.G.f5486q.f5503q.setTitle(getString(R.string.open_source_licenses));
        this.G.f5489t.setText(this.H);
        this.G.f5488s.seslSetFadingEdgeEnabled(true);
        this.G.f5488s.seslSetFadingEdgeColor(getColor(R.color.sec_round_and_bg_color));
        A(this);
        z();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    @Override // l5.d
    public final void x() {
        o5.d dVar = this.G;
        j jVar = dVar.f5486q;
        this.A = jVar.f5503q;
        l lVar = dVar.f5487r;
        this.B = lVar.f5507q;
        this.C = lVar.f5506p;
        this.D = jVar.f5502p;
    }
}
