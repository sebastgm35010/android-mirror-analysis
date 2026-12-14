package com.google.android.libraries.navigation.internal.mk;

/* JADX INFO: loaded from: classes4.dex */
public final class ak extends bz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cc f28729b;

    public ak(int i7, cc ccVar) {
        this.f28728a = i7;
        this.f28729b = ccVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bz
    public final int a() {
        return this.f28728a;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bz
    public final cc b() {
        return this.f28729b;
    }

    public final boolean equals(Object obj) {
        cc ccVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bz) {
            bz bzVar = (bz) obj;
            if (this.f28728a == bzVar.a() && ((ccVar = this.f28729b) != null ? ccVar.equals(bzVar.b()) : bzVar.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        cc ccVar = this.f28729b;
        return (ccVar == null ? 0 : ccVar.hashCode()) ^ ((this.f28728a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "Rule{verb=" + this.f28728a + ", token=" + String.valueOf(this.f28729b) + "}";
    }
}
