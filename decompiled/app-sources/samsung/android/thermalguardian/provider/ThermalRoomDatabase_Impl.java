package com.samsung.android.thermalguardian.provider;

import a2.d;
import android.content.Context;
import androidx.fragment.app.u0;
import d7.j;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k5.c;
import k5.h;
import k5.i;
import w1.b;
import w1.g;
import x1.a;

/* compiled from: r8-map-id-8300ef66b8af224e8c0e4c66aae3822b933fb54195df4192a59f6928b603736d */
/* loaded from: classes.dex */
public final class ThermalRoomDatabase_Impl extends ThermalRoomDatabase {

    /* renamed from: n, reason: collision with root package name */
    public volatile i f2172n;

    /* renamed from: o, reason: collision with root package name */
    public volatile c f2173o;

    @Override // w1.k
    public final g d() {
        return new g(this, new HashMap(0), new HashMap(0), "table_throttling_level", "table_abuse_app");
    }

    @Override // w1.k
    public final d e(b bVar) {
        u0 u0Var = new u0(bVar, new k5.g(this), "fc19cc7b9cb1bfdd6eb8640b8eeaba71", "22a919eea92ee8a9edf47828c78719ff");
        Context context = bVar.f7508a;
        j.e(context, "context");
        return bVar.f7510c.b(new a2.b(context, bVar.f7509b, u0Var, false, false));
    }

    @Override // w1.k
    public final List f(Map map) {
        return Arrays.asList(new a[0]);
    }

    @Override // w1.k
    public final Set h() {
        return new HashSet();
    }

    @Override // w1.k
    public final Map i() {
        HashMap hashMap = new HashMap();
        List list = Collections.EMPTY_LIST;
        hashMap.put(i.class, list);
        hashMap.put(c.class, list);
        return hashMap;
    }

    @Override // com.samsung.android.thermalguardian.provider.ThermalRoomDatabase
    public final c p() {
        c cVar;
        if (this.f2173o != null) {
            return this.f2173o;
        }
        synchronized (this) {
            try {
                if (this.f2173o == null) {
                    this.f2173o = new c(this);
                }
                cVar = this.f2173o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    @Override // com.samsung.android.thermalguardian.provider.ThermalRoomDatabase
    public final i q() {
        i iVar;
        if (this.f2172n != null) {
            return this.f2172n;
        }
        synchronized (this) {
            try {
                if (this.f2172n == null) {
                    i iVar2 = new i();
                    iVar2.d = this;
                    iVar2.f3962e = new k5.a(this, 1);
                    new h(this, 0);
                    this.f2172n = iVar2;
                }
                iVar = this.f2172n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }
}
