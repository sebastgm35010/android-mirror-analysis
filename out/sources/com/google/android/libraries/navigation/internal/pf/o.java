package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends cq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.acj.u f31820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.adh.x f31821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f31822c = null;

    public o(com.google.android.libraries.navigation.internal.acj.u uVar, com.google.android.libraries.navigation.internal.adh.x xVar, String str) {
        this.f31820a = uVar;
        this.f31821b = xVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.cq
    public final com.google.android.libraries.navigation.internal.acj.u a() {
        return this.f31820a;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.cq
    public final com.google.android.libraries.navigation.internal.adh.x b() {
        return this.f31821b;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.cq
    public final String c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cq) {
            cq cqVar = (cq) obj;
            if (this.f31820a.equals(cqVar.a()) && this.f31821b.equals(cqVar.b())) {
                cqVar.c();
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iN;
        com.google.android.libraries.navigation.internal.acj.u uVar = this.f31820a;
        if (uVar.G()) {
            iN = uVar.n();
        } else {
            int iN2 = uVar.ak;
            if (iN2 == 0) {
                iN2 = uVar.n();
                uVar.ak = iN2;
            }
            iN = iN2;
        }
        return (((iN ^ 1000003) * 1000003) ^ this.f31821b.hashCode()) * 1000003;
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.adh.x xVar = this.f31821b;
        return "LabelCandidatesData{labelCandidatesTileInfo=" + String.valueOf(this.f31820a) + ", labelGroupBytes=" + String.valueOf(xVar) + ", tileVersionId=" + ((String) null) + "}";
    }
}
