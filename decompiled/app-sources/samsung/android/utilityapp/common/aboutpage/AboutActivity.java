package com.samsung.android.utilityapp.common.aboutpage;

import a6.b;
import a9.f;
import android.accounts.AccountManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import com.samsung.android.thermalguardian.R;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import l5.d;
import o5.a;
import o5.j;
import o5.l;
import s5.c;
import s5.e;
import s5.g;

/* compiled from: r8-map-id-8300ef66b8af224e8c0e4c66aae3822b933fb54195df4192a59f6928b603736d */
/* loaded from: classes.dex */
public class AboutActivity extends d implements e {
    public static final /* synthetic */ int O = 0;
    public a G;
    public long I;
    public int J;
    public c M;
    public ExecutorService N;
    public String H = "";
    public String K = null;
    public boolean L = false;

    public final void C(String str) {
        l5.a.v("GalaxyLabs", " StubListener onUpdateCheckFail with packageName = " + str);
        b.C(this, "-1");
        D("-1");
    }

    public final void D(String str) {
        this.G.A.setVisibility(8);
        this.G.f5475q.setVisibility(0);
        if (!str.equals("2")) {
            this.G.f5475q.setText(R.string.guide_latest_version);
            this.G.f5481w.setVisibility(8);
        } else {
            this.G.f5481w.setVisibility(0);
            this.G.f5475q.setText(R.string.guide_update_available);
            this.G.f5481w.setOnClickListener(new m5.a(this, 3));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // h.n, androidx.activity.m, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.H = extras.getString("packageName");
            l5.a.v("GalaxyLabs", " AboutActivity packageName = " + this.H);
        }
        a aVar = (a) androidx.databinding.e.c(this, R.layout.activity_about);
        this.G = aVar;
        u(aVar.f5483y.f5507q);
        int i = 1;
        if (l() != null) {
            l().e0(true);
            l().h0();
            l().g0();
        }
        z();
        A(this);
        int i10 = 2;
        if (getBaseContext().getResources().getConfiguration().orientation != 2) {
            findViewById(R.id.about_button_bottom_margin_view).getLayoutParams().height = (int) getResources().getFraction(R.fraction.winset_about_layout_margin_ratio_common, getResources().getDisplayMetrics().heightPixels, 1);
        }
        this.G.f5484z.seslSetFadingEdgeEnabled(true);
        this.G.f5484z.seslSetFadingEdgeColor(getColor(R.color.sec_round_and_bg_color));
        Object[] objArr = 0;
        try {
            this.G.B.setText(String.format(getString(R.string.version_text), getPackageManager().getPackageInfo(this.H, 0).versionName));
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
        }
        this.M = new c(getApplicationContext(), new androidx.core.widget.e(4, this));
        this.N = Executors.newSingleThreadExecutor();
        String str2 = this.H;
        str2.getClass();
        char c4 = 65535;
        switch (str2.hashCode()) {
            case -1600898667:
                if (str2.equals("com.samsung.android.mediaguardian")) {
                    c4 = 0;
                    break;
                }
                break;
            case 650505276:
                if (str2.equals("com.samsung.android.displayassistant")) {
                    c4 = 1;
                    break;
                }
                break;
            case 1148125061:
                if (str2.equals("com.samsung.android.statsd")) {
                    c4 = 2;
                    break;
                }
                break;
        }
        switch (c4) {
            case 0:
                str = "pref_key_clean_database";
                break;
            case f.d:
                str = "pref_key_da_test_mode";
                break;
            case 2:
                str = "pref_key_history";
                break;
            default:
                str = null;
                break;
        }
        this.K = str;
        if (str != null) {
            this.G.B.setOnClickListener(new m5.a(this, objArr == true ? 1 : 0));
        }
        if ("com.android.samsung.icebox".equals(this.H)) {
            this.G.f5480v.setVisibility(0);
            this.G.f5480v.setOnClickListener(new m5.a(this, i));
        }
        if (bundle != null) {
            boolean z8 = bundle.getBoolean("key_is_update_checked", false);
            this.L = z8;
            if (z8) {
                D(l5.a.r(this).getString("key_last_update_result_code", ""));
            }
        } else if ("com.samsung.android.displayassistant".equals(this.H)) {
            ArrayList arrayList = g.f6500a;
            long j6 = l5.a.r(this).getLong("key_time_check_update", 0L);
            long currentTimeMillis = System.currentTimeMillis();
            String string = l5.a.r(this).getString("key_last_update_result_code", "");
            if (g.c() || currentTimeMillis - j6 >= 172800000 || string.equals("-1")) {
                l5.a.v("StubUtil", "need checkUpdate");
                l5.a.v("GalaxyLabs", " showProgress");
                this.L = true;
                this.G.A.setVisibility(0);
                this.G.f5475q.setVisibility(8);
                c cVar = this.M;
                Context context = cVar.f6487a;
                boolean z10 = AccountManager.get(context).getAccountsByType("com.osp.app.signin").length > 0;
                Log.i("GG.samsungAccount", "isSA : " + z10);
                if (!z10) {
                    androidx.core.widget.e eVar = cVar.f6491f;
                    if (eVar != null) {
                        eVar.a("NONE");
                    }
                } else if (cVar.f6490e) {
                    cVar.c();
                } else {
                    try {
                        Intent intent = new Intent("com.msc.action.samsungaccount.REQUEST_SERVICE");
                        intent.setPackage("com.osp.app.signin");
                        context.bindService(intent, cVar.f6493h, 1);
                    } catch (SecurityException e11) {
                        Log.w("GG.samsungAccount", "err", e11);
                        androidx.core.widget.e eVar2 = cVar.f6491f;
                        if (eVar2 != null) {
                            eVar2.a("FAIL");
                        }
                    }
                }
            } else {
                l5.a.v("StubUtil", "don't check update");
            }
        }
        this.G.f5479u.setOnClickListener(new m5.a(this, i10));
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_about, menu);
        return true;
    }

    @Override // l5.d, h.n, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        c cVar = this.M;
        if (cVar != null) {
            cVar.b();
        }
        ExecutorService executorService = this.N;
        if (executorService != null) {
            executorService.shutdownNow();
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        }
        if (itemId != R.id.about_menu_info) {
            return super.onOptionsItemSelected(menuItem);
        }
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setFlags(872448000);
            intent.setData(Uri.parse("package:" + this.H));
            startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            l5.a.m("GalaxyLabs", "Exception. Show app info. Package=" + this.H);
        }
        return true;
    }

    @Override // androidx.activity.m, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("key_is_update_checked", this.L);
        super.onSaveInstanceState(bundle);
    }

    @Override // l5.d
    public final void x() {
        a aVar = this.G;
        j jVar = aVar.f5482x;
        this.A = jVar.f5503q;
        l lVar = aVar.f5483y;
        this.B = lVar.f5507q;
        this.C = lVar.f5506p;
        this.D = jVar.f5502p;
    }
}
