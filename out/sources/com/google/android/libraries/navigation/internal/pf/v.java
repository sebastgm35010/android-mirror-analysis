package com.google.android.libraries.navigation.internal.pf;

import com.google.android.libraries.navigation.internal.yc.ht;

/* JADX INFO: loaded from: classes4.dex */
final class v extends ee {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.yc.er f31856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.yc.er f31857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.yc.er f31858c;

    public v(com.google.android.libraries.navigation.internal.yc.er erVar, com.google.android.libraries.navigation.internal.yc.er erVar2, com.google.android.libraries.navigation.internal.yc.er erVar3) {
        if (erVar == null) {
            throw new NullPointerException("Null removedLabels");
        }
        this.f31856a = erVar;
        if (erVar2 == null) {
            throw new NullPointerException("Null addedLabels");
        }
        this.f31857b = erVar2;
        if (erVar3 == null) {
            throw new NullPointerException("Null updatedLabels");
        }
        this.f31858c = erVar3;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ee
    public final com.google.android.libraries.navigation.internal.yc.er a() {
        return this.f31857b;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ee
    public final com.google.android.libraries.navigation.internal.yc.er b() {
        return this.f31856a;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ee
    public final com.google.android.libraries.navigation.internal.yc.er c() {
        return this.f31858c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ee) {
            ee eeVar = (ee) obj;
            if (ht.i(this.f31856a, eeVar.b()) && ht.i(this.f31857b, eeVar.a()) && ht.i(this.f31858c, eeVar.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f31856a.hashCode() ^ 1000003) * 1000003) ^ this.f31857b.hashCode()) * 1000003) ^ this.f31858c.hashCode();
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.yc.er erVar = this.f31858c;
        com.google.android.libraries.navigation.internal.yc.er erVar2 = this.f31857b;
        return "PlacementPassResult{removedLabels=" + this.f31856a.toString() + ", addedLabels=" + erVar2.toString() + ", updatedLabels=" + erVar.toString() + "}";
    }
}
