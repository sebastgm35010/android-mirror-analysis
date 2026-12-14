package com.google.android.libraries.navigation.internal.aer;

/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f18461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cl f18462b;

    public s(r rVar, cl clVar) {
        com.google.android.libraries.navigation.internal.ya.ar.r(rVar, "state is null");
        this.f18461a = rVar;
        com.google.android.libraries.navigation.internal.ya.ar.r(clVar, "status is null");
        this.f18462b = clVar;
    }

    public static s a(r rVar) {
        com.google.android.libraries.navigation.internal.ya.ar.b(rVar != r.TRANSIENT_FAILURE, "state is TRANSIENT_ERROR. Use forError() instead");
        return new s(rVar, cl.f18429b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f18461a.equals(sVar.f18461a) && this.f18462b.equals(sVar.f18462b);
    }

    public final int hashCode() {
        cl clVar = this.f18462b;
        return clVar.hashCode() ^ this.f18461a.hashCode();
    }

    public final String toString() {
        if (this.f18462b.c()) {
            return this.f18461a.toString();
        }
        r rVar = this.f18461a;
        cl clVar = this.f18462b;
        return String.valueOf(rVar) + "(" + String.valueOf(clVar) + ")";
    }
}
