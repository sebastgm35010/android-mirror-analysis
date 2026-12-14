package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
final class w extends ef {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ea f31859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ea f31860b;

    public w(ea eaVar, ea eaVar2) {
        if (eaVar == null) {
            throw new NullPointerException("Null previous");
        }
        this.f31859a = eaVar;
        this.f31860b = eaVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ef
    public final ea a() {
        return this.f31860b;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ef
    public final ea b() {
        return this.f31859a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ef) {
            ef efVar = (ef) obj;
            if (this.f31859a.equals(efVar.b()) && this.f31860b.equals(efVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f31859a.hashCode() ^ 1000003) * 1000003) ^ this.f31860b.hashCode();
    }

    public final String toString() {
        ea eaVar = this.f31860b;
        return "UpdatedLabel{previous=" + this.f31859a.toString() + ", current=" + eaVar.toString() + "}";
    }
}
