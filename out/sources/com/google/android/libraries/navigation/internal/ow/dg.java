package com.google.android.libraries.navigation.internal.ow;

import com.google.android.libraries.navigation.internal.yc.kq;
import com.google.android.libraries.navigation.internal.yc.md;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class dg implements com.google.android.libraries.navigation.internal.pf.bb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final md f30573a = new com.google.android.libraries.navigation.internal.yc.ea();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f30574b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f30575c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kq f30576d = com.google.android.libraries.navigation.internal.yc.ec.n();

    final synchronized void a(com.google.android.libraries.navigation.internal.nu.t tVar) {
        this.f30574b.add(tVar);
        com.google.android.libraries.navigation.internal.pf.ba baVar = (com.google.android.libraries.navigation.internal.pf.ba) this.f30575c.remove(tVar);
        this.f30576d.h(tVar);
        if (baVar != null) {
            kq kqVar = this.f30576d;
            com.google.android.libraries.navigation.internal.nu.t tVar2 = baVar.f31476c;
            com.google.android.libraries.navigation.internal.ya.ar.q(tVar2);
            kqVar.remove(tVar2);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bb
    public final synchronized boolean b(com.google.android.libraries.navigation.internal.nu.t tVar, com.google.android.libraries.navigation.internal.pf.ba baVar) {
        com.google.android.libraries.navigation.internal.pf.ba baVar2 = (com.google.android.libraries.navigation.internal.pf.ba) this.f30575c.get(tVar);
        if (baVar2 == null || !this.f30576d.contains(baVar2.f31476c)) {
            return false;
        }
        baVar.f31474a = baVar2.f31474a;
        baVar.f31475b = baVar2.f31475b;
        baVar.f31476c = baVar2.f31476c;
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bb
    public final synchronized boolean c(com.google.android.libraries.navigation.internal.nu.t tVar) {
        return this.f30576d.contains(tVar);
    }
}
