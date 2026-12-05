package com.samsung.android.utilityapp.common.aboutpage;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.databinding.e;
import androidx.fragment.app.v;
import com.samsung.android.thermalguardian.R;
import h.n;
import l5.a;
import o5.h;

/* compiled from: r8-map-id-8300ef66b8af224e8c0e4c66aae3822b933fb54195df4192a59f6928b603736d */
/* loaded from: classes.dex */
public class PermissionsActivity extends n {
    public h A;
    public String B = "";

    @Override // h.n, androidx.activity.m, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.B = extras.getString("permission");
            a.v("GalaxyLabs", " PermissionsActivity mPermissionName = " + this.B);
        }
        h hVar = (h) e.c(this, R.layout.activity_permissions);
        this.A = hVar;
        u(hVar.f5499q);
        a.a l10 = l();
        if (l10 != null) {
            l10.h0();
            l10.e0(true);
            l10.k0(getString(R.string.permissions));
        }
        this.A.f5498p.setTitle(getString(R.string.permissions));
        v B = m().B(R.id.permissions);
        if (B != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("permission", this.B);
            B.J(bundle2);
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }
}
