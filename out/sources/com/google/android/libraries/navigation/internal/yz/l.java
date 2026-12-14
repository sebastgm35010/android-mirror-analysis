package com.google.android.libraries.navigation.internal.yz;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.dg;
import com.google.android.libraries.navigation.internal.yc.hk;
import com.google.android.libraries.navigation.internal.yc.jz;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class l extends dg implements Serializable, hk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final hk f42168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient Collection f42169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient Map f42170c;

    public l(hk hkVar) {
        this.f42168a = hkVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dj, com.google.android.libraries.navigation.internal.yc.jz
    public final boolean B(jz jzVar) {
        boolean zT = false;
        for (Map.Entry entry : jzVar.u()) {
            zT |= t(entry.getKey(), entry.getValue());
        }
        return zT;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dg
    protected final hk a() {
        return this.f42168a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dj, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f42168a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dg, com.google.android.libraries.navigation.internal.yc.dj
    /* JADX INFO: renamed from: b */
    protected final /* synthetic */ jz aF() {
        return this.f42168a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dg, com.google.android.libraries.navigation.internal.yc.dj, com.google.android.libraries.navigation.internal.yc.jz
    public final /* bridge */ /* synthetic */ Collection c(Object obj) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dg, com.google.android.libraries.navigation.internal.yc.hk
    /* JADX INFO: renamed from: g */
    public final List c(Object obj) {
        return new i(this.f42168a.c(obj));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dj, com.google.android.libraries.navigation.internal.yc.jz
    public final boolean t(Object obj, Object obj2) {
        ar.t(obj, "null key in entry (%s, %s)", obj, obj2);
        ar.t(obj2, "null value in entry (%s, %s)", obj, obj2);
        return this.f42168a.t(obj, obj2);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dj, com.google.android.libraries.navigation.internal.yc.jz
    public final Collection u() {
        Collection collection = this.f42169b;
        if (collection != null) {
            return collection;
        }
        h hVar = new h(this.f42168a.u());
        this.f42169b = hVar;
        return hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dj, com.google.android.libraries.navigation.internal.yc.jz
    public final Map w() {
        Map map = this.f42170c;
        if (map != null) {
            return map;
        }
        k kVar = new k(this, this.f42168a.w());
        this.f42170c = kVar;
        return kVar;
    }
}
