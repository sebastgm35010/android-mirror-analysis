package com.google.android.libraries.navigation.internal.kq;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aee.f f27780a;

    public g(com.google.android.libraries.navigation.internal.aee.f fVar) {
        this.f27780a = fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kq.p
    public final com.google.android.libraries.navigation.internal.aee.f a() {
        return this.f27780a;
    }

    @Override // com.google.android.libraries.navigation.internal.kq.p
    public final void b() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            pVar.b();
            if (this.f27780a.equals(pVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f27780a.hashCode() ^ (-615537384);
    }

    public final String toString() {
        return "ComplianceProductData{productId=79508299, productIdOrigin=" + this.f27780a.toString() + "}";
    }
}
