package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
final class z extends ei {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31871b;

    public z(int i7, int i8) {
        this.f31870a = i7;
        this.f31871b = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ei
    public final int a() {
        return this.f31871b;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ei
    public final int b() {
        return this.f31870a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ei) {
            ei eiVar = (ei) obj;
            if (this.f31870a == eiVar.b() && this.f31871b == eiVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f31870a ^ 1000003) * 1000003) ^ this.f31871b;
    }

    public final String toString() {
        return "RepresentationInfo{tag=" + this.f31870a + ", preference=" + this.f31871b + "}";
    }
}
