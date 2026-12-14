package com.google.android.libraries.navigation.internal.qm;

import com.google.android.libraries.navigation.internal.ace.eq;

/* JADX INFO: loaded from: classes4.dex */
final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final eq f33770a;

    public b(eq eqVar) {
        if (eqVar == null) {
            throw new NullPointerException("Null namedStyle");
        }
        this.f33770a = eqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qm.e
    public final eq a() {
        return this.f33770a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            return this.f33770a.equals(((e) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        int iN;
        eq eqVar = this.f33770a;
        if (eqVar.G()) {
            iN = eqVar.n();
        } else {
            int iN2 = eqVar.ak;
            if (iN2 == 0) {
                iN2 = eqVar.n();
                eqVar.ak = iN2;
            }
            iN = iN2;
        }
        return iN ^ 1000003;
    }

    public final String toString() {
        return "LegendNamed{namedStyle=" + this.f33770a.toString() + "}";
    }
}
