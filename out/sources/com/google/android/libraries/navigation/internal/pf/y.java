package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
final class y extends em {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ace.dw f31866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f31867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f31868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.an f31869d;

    public y(com.google.android.libraries.navigation.internal.ace.dw dwVar, int i7, int i8, com.google.android.libraries.navigation.internal.ya.an anVar) {
        this.f31866a = dwVar;
        this.f31867b = i7;
        this.f31868c = i8;
        this.f31869d = anVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.em
    public final int a() {
        return this.f31868c;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.em
    public final int b() {
        return this.f31867b;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.em
    public final com.google.android.libraries.navigation.internal.ya.an c() {
        return this.f31869d;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.em
    public final com.google.android.libraries.navigation.internal.ace.dw d() {
        return this.f31866a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof em) {
            em emVar = (em) obj;
            if (this.f31866a.equals(emVar.d()) && this.f31867b == emVar.b() && this.f31868c == emVar.a() && this.f31869d.equals(emVar.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f31866a.hashCode() ^ 1000003) * 1000003) ^ this.f31867b) * 1000003) ^ this.f31868c) * 1000003) ^ this.f31869d.hashCode();
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.an anVar = this.f31869d;
        return "IndependentRepData{opBuilder=" + this.f31866a.toString() + ", tag=" + this.f31867b + ", representationPreferenceValue=" + this.f31868c + ", targetDisplayNameRepresentationTag=" + anVar.toString() + "}";
    }
}
