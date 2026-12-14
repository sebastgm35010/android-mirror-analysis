package com.google.android.libraries.navigation.internal.hb;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acd.i f25660a = (com.google.android.libraries.navigation.internal.acd.i) com.google.android.libraries.navigation.internal.acd.j.f11433a.q();

    public final boolean a() {
        return !((com.google.android.libraries.navigation.internal.acd.j) this.f25660a.v()).equals(com.google.android.libraries.navigation.internal.acd.j.f11433a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return ((com.google.android.libraries.navigation.internal.acd.j) this.f25660a.v()).equals(((b) obj).f25660a.v());
        }
        return false;
    }

    public final int hashCode() {
        com.google.android.libraries.navigation.internal.acd.j jVar = (com.google.android.libraries.navigation.internal.acd.j) this.f25660a.v();
        if (jVar.G()) {
            return jVar.n();
        }
        int iN = jVar.ak;
        if (iN == 0) {
            iN = jVar.n();
            jVar.ak = iN;
        }
        return iN;
    }
}
