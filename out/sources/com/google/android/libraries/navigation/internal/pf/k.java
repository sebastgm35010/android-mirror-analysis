package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
final class k extends an {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pk.i f31809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ace.n f31810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f31811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f31812d;

    public k(com.google.android.libraries.navigation.internal.pk.i iVar, com.google.android.libraries.navigation.internal.ace.n nVar, int i7, int i8) {
        this.f31809a = iVar;
        if (nVar == null) {
            throw new NullPointerException("Null animation");
        }
        this.f31810b = nVar;
        this.f31811c = i7;
        this.f31812d = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.an
    public final int a() {
        return this.f31811c;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.an
    public final com.google.android.libraries.navigation.internal.pk.i b() {
        return this.f31809a;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.an
    public final com.google.android.libraries.navigation.internal.ace.n c() {
        return this.f31810b;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.an
    public final int d() {
        return this.f31812d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof an) {
            an anVar = (an) obj;
            if (this.f31809a.equals(anVar.b()) && this.f31810b.equals(anVar.c()) && this.f31811c == anVar.a() && this.f31812d == anVar.d()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iN;
        int iHashCode = this.f31809a.hashCode() ^ 1000003;
        com.google.android.libraries.navigation.internal.ace.n nVar = this.f31810b;
        if (nVar.G()) {
            iN = nVar.n();
        } else {
            int iN2 = nVar.ak;
            if (iN2 == 0) {
                iN2 = nVar.n();
                nVar.ak = iN2;
            }
            iN = iN2;
        }
        return (((((iHashCode * 1000003) ^ iN) * 1000003) ^ this.f31811c) * 1000003) ^ am.b(this.f31812d);
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ace.n nVar = this.f31810b;
        return "Element{texture=" + this.f31809a.toString() + ", animation=" + nVar.toString() + ", animationClass=" + this.f31811c + ", type=" + am.a(this.f31812d) + "}";
    }
}
