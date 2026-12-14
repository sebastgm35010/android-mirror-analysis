package com.google.android.libraries.navigation.internal.aer;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class bs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cl f18388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18389b;

    public bs(Object obj) {
        this.f18389b = obj;
        this.f18388a = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bs.class == obj.getClass()) {
            bs bsVar = (bs) obj;
            if (com.google.android.libraries.navigation.internal.ya.am.a(this.f18388a, bsVar.f18388a) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18389b, bsVar.f18389b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18388a, this.f18389b});
    }

    public final String toString() {
        if (this.f18389b != null) {
            com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
            akVarB.g("config", this.f18389b);
            return akVarB.toString();
        }
        com.google.android.libraries.navigation.internal.ya.ak akVarB2 = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB2.g("error", this.f18388a);
        return akVarB2.toString();
    }

    public bs(cl clVar) {
        this.f18389b = null;
        com.google.android.libraries.navigation.internal.ya.ar.r(clVar, "status");
        this.f18388a = clVar;
        com.google.android.libraries.navigation.internal.ya.ar.f(!clVar.c(), "cannot use OK status: %s", clVar);
    }
}
