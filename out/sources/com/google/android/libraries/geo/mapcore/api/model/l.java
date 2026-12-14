package com.google.android.libraries.geo.mapcore.api.model;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends aq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z[] f3757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ap f3758b;

    protected l(z[] zVarArr) {
        this.f3757a = zVarArr;
        this.f3758b = ap.i(zVarArr);
    }

    public static l d(z zVar, z zVar2, z zVar3, z zVar4) {
        return new l(new z[]{zVar, zVar2, zVar4, zVar3});
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.aq, com.google.android.libraries.geo.mapcore.api.model.e
    public final ap a() {
        return this.f3758b;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.aq
    public final int c() {
        return 4;
    }

    public final z e() {
        return this.f3757a[3];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            return Arrays.equals(this.f3757a, ((l) obj).f3757a);
        }
        return false;
    }

    public final z f() {
        return this.f3757a[2];
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.aq
    public final z g() {
        return this.f3757a[3];
    }

    public final z h() {
        return this.f3757a[0];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f3757a);
    }

    public final z i() {
        return this.f3757a[1];
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.aq
    public final z j(int i7) {
        return this.f3757a[i7];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    @Override // com.google.android.libraries.geo.mapcore.api.model.aq
    public final boolean k(z zVar) {
        for (z zVar2 : this.f3757a) {
            if (zVar2.equals(zVar)) {
                return true;
            }
        }
        z[] zVarArr = this.f3757a;
        ?? F = aa.f(zVarArr[0], zVarArr[1], zVar);
        z[] zVarArr2 = this.f3757a;
        int i7 = F;
        if (aa.f(zVarArr2[1], zVarArr2[2], zVar)) {
            i7 = F + 1;
        }
        z[] zVarArr3 = this.f3757a;
        int i8 = i7;
        if (aa.f(zVarArr3[2], zVarArr3[3], zVar)) {
            i8 = i7 + 1;
        }
        z[] zVarArr4 = this.f3757a;
        int i9 = i8;
        if (aa.f(zVarArr4[3], zVarArr4[0], zVar)) {
            i9 = i8 + 1;
        }
        return i9 == 1;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.aq
    public final boolean l(aq aqVar) {
        if (!this.f3758b.b(aqVar)) {
            return false;
        }
        for (int i7 = 0; i7 < 4; i7++) {
            if (!k(aqVar.j(i7))) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        z[] zVarArr = this.f3757a;
        return "[" + String.valueOf(zVarArr[0]) + "," + String.valueOf(zVarArr[1]) + "," + String.valueOf(zVarArr[2]) + "," + String.valueOf(zVarArr[3]) + "]";
    }
}
