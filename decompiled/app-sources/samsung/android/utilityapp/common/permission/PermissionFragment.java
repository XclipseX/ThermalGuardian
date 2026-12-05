package com.samsung.android.utilityapp.common.permission;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.e;
import androidx.fragment.app.v;
import com.samsung.android.thermalguardian.R;
import o5.p;

/* compiled from: r8-map-id-8300ef66b8af224e8c0e4c66aae3822b933fb54195df4192a59f6928b603736d */
/* loaded from: classes.dex */
public class PermissionFragment extends v {

    /* renamed from: a0, reason: collision with root package name */
    public p f2176a0;

    /* renamed from: b0, reason: collision with root package name */
    public String f2177b0 = "";

    @Override // androidx.fragment.app.v
    public final void C() {
        this.H = true;
        String str = this.f2177b0;
        if ("storage".equals(str)) {
            this.f2176a0.f5513p.setVisibility(0);
            this.f2176a0.f5515r.setVisibility(0);
            this.f2176a0.f5515r.setText((k().getString(R.string.permission_storage) + ": " + k().getString(R.string.permission_storage_description)) + " (" + k().getString(R.string.only_for_android_10_or_less) + ")");
        }
        if ("usage data access".equals(str)) {
            this.f2176a0.f5514q.setVisibility(0);
            this.f2176a0.f5516s.setVisibility(0);
            this.f2176a0.f5516s.setText(k().getString(R.string.permission_usage_data_access) + ": " + k().getString(R.string.permission_usage_data_access_description));
        }
    }

    @Override // androidx.fragment.app.v
    public final void J(Bundle bundle) {
        super.J(bundle);
        if (bundle == null || !bundle.containsKey("permission")) {
            return;
        }
        String string = bundle.getString("permission");
        if (this.f2177b0.equals(string)) {
            return;
        }
        this.f2177b0 = string;
    }

    @Override // androidx.fragment.app.v
    public final View v(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (this.f2176a0 == null) {
            this.f2176a0 = (p) e.b(layoutInflater, R.layout.fragment_permissions, viewGroup, false);
        }
        return this.f2176a0.f743g;
    }
}
