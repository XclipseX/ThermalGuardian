package com.samsung.android.utilityapp.common.permission;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.e;
import androidx.fragment.app.v;
import com.samsung.android.thermalguardian.R;
import h.n;
import l5.a;
import l5.b;
import o5.f;

/* compiled from: r8-map-id-8300ef66b8af224e8c0e4c66aae3822b933fb54195df4192a59f6928b603736d */
/* loaded from: classes.dex */
public class NoticePermissionActivity extends n implements View.OnClickListener {
    public f A;
    public String B = "";
    public String C = "";

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Intent launchIntentForPackage;
        if (view.getId() == R.id.continue_button) {
            setResult(-1);
            String str = "com.android.samsung.icebox".equals(this.B) ? "icebox_preference" : "app_booster_preference";
            String concat = str.concat("app_booster_notice_permission_needed");
            SharedPreferences.Editor edit = getSharedPreferences(str, 0).edit();
            edit.putBoolean(concat, false);
            edit.apply();
            String str2 = this.B;
            str2.getClass();
            String str3 = !str2.equals("com.android.samsung.icebox") ? !str2.equals("com.samsung.android.appbooster") ? "" : "com.samsung.android.appbooster.app.presentation.home.HomeActivity" : "com.android.samsung.icebox.app.presentation.home.HomeActivity";
            Intent intent = new Intent();
            intent.setClassName(getPackageName(), str3);
            a.l("GalaxyLabs", " start " + intent.getClass());
            try {
                intent.addFlags(872415232);
                startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                a.m("GalaxyLabs", "Exception. startActivitySafely." + intent.getClass());
            }
        } else if (view.getId() == R.id.cancel_button && (launchIntentForPackage = getPackageManager().getLaunchIntentForPackage("com.android.samsung.utilityapp")) != null) {
            startActivity(launchIntentForPackage);
        }
        finish();
    }

    @Override // h.n, androidx.activity.m, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String string = extras.getString("packageName");
            this.B = string;
            string.getClass();
            this.C = !string.equals("com.android.samsung.icebox") ? !string.equals("com.samsung.android.appbooster") ? "" : "usage data access" : "storage";
            a.v("GalaxyLabs", " NoticePermissionActivity mPermissionName = " + this.C);
        }
        this.A = (f) e.c(this, R.layout.activity_notice_permissions);
        this.A.f5495r.setText(String.format(getString(R.string.chn_permissions_title), b.a(this, this.B)));
        this.A.f5493p.setOnClickListener(this);
        this.A.f5494q.setOnClickListener(this);
        v B = m().B(R.id.permissions);
        Bundle bundle2 = new Bundle();
        bundle2.putString("permission", this.C);
        if (B != null) {
            B.J(bundle2);
        }
        setResult(0);
    }
}
