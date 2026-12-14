package com.google.android.libraries.navigation.internal.vx;

import com.google.android.libraries.navigation.internal.zz.f;
import com.google.android.libraries.navigation.internal.zz.h;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f38122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f38123b;

    public a(f fVar, h hVar) {
        if (fVar == null) {
            throw new NullPointerException("Null signedOutState");
        }
        this.f38122a = fVar;
        if (hVar == null) {
            throw new NullPointerException("Null signedOutStateResponse");
        }
        this.f38123b = hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.vx.b
    public final f a() {
        return this.f38122a;
    }

    @Override // com.google.android.libraries.navigation.internal.vx.b
    public final h b() {
        return this.f38123b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f38122a.equals(bVar.a()) && this.f38123b.equals(bVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iN;
        int iN2;
        f fVar = this.f38122a;
        if (fVar.G()) {
            iN = fVar.n();
        } else {
            int iN3 = fVar.ak;
            if (iN3 == 0) {
                iN3 = fVar.n();
                fVar.ak = iN3;
            }
            iN = iN3;
        }
        h hVar = this.f38123b;
        if (hVar.G()) {
            iN2 = hVar.n();
        } else {
            int iN4 = hVar.ak;
            if (iN4 == 0) {
                iN4 = hVar.n();
                hVar.ak = iN4;
            }
            iN2 = iN4;
        }
        return ((iN ^ 1000003) * 1000003) ^ iN2;
    }

    public final String toString() {
        h hVar = this.f38123b;
        return "SignedOutStateHandler{signedOutState=" + this.f38122a.toString() + ", signedOutStateResponse=" + hVar.toString() + "}";
    }
}
