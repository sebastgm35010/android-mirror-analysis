package com.google.android.libraries.navigation.internal.sn;

import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public class p extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rl.g f35887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rg.b f35888b;

    public p(com.google.android.libraries.navigation.internal.rl.g gVar, com.google.android.libraries.navigation.internal.rg.b bVar) {
        this.f35887a = gVar;
        this.f35888b = bVar;
    }

    public static final void f(be beVar) {
        boolean z6 = true;
        if (beVar != null && !beVar.k()) {
            z6 = false;
        }
        ar.a(z6);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (pVar.getClass() == getClass() && am.a(this.f35887a, pVar.f35887a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f35887a.hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.sn.s
    public final r i() {
        return r.NAVIGATION_POI;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.s
    public final boolean l() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.s
    public final boolean m() {
        return true;
    }
}
