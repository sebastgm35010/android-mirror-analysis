package com.google.android.libraries.navigation.internal.vn;

import com.google.android.libraries.navigation.internal.acb.ar;
import com.google.android.libraries.navigation.internal.yc.ez;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ar f38068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ez f38069b;

    public a(ar arVar, ez ezVar) {
        if (arVar == null) {
            throw new NullPointerException("Null routeIdSet");
        }
        this.f38068a = arVar;
        this.f38069b = ezVar;
    }

    @Override // com.google.android.libraries.navigation.internal.vn.b
    public final ez a() {
        return this.f38069b;
    }

    @Override // com.google.android.libraries.navigation.internal.vn.b
    public final ar b() {
        return this.f38068a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f38068a.equals(bVar.b()) && this.f38069b.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iN;
        ar arVar = this.f38068a;
        if (arVar.G()) {
            iN = arVar.n();
        } else {
            int iN2 = arVar.ak;
            if (iN2 == 0) {
                iN2 = arVar.n();
                arVar.ak = iN2;
            }
            iN = iN2;
        }
        return ((iN ^ 1000003) * 1000003) ^ this.f38069b.hashCode();
    }

    public final String toString() {
        ez ezVar = this.f38069b;
        return "RoutesForGuidance{routeIdSet=" + this.f38068a.toString() + ", uuidToRouteBundleMap=" + ezVar.toString() + "}";
    }
}
