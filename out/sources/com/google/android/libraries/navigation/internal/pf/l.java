package com.google.android.libraries.navigation.internal.pf;

import com.google.android.libraries.navigation.internal.ace.ix;

/* JADX INFO: loaded from: classes4.dex */
final class l extends aq {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ix f31813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pk.i f31814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f31815d;

    public l(ix ixVar, com.google.android.libraries.navigation.internal.pk.i iVar, int i7) {
        if (ixVar == null) {
            throw new NullPointerException("Null animation");
        }
        this.f31813b = ixVar;
        if (iVar == null) {
            throw new NullPointerException("Null sourceTexture");
        }
        this.f31814c = iVar;
        this.f31815d = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.aq
    public final com.google.android.libraries.navigation.internal.pk.i a() {
        return this.f31814c;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.aq
    public final ix b() {
        return this.f31813b;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.aq
    public final int c() {
        return this.f31815d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof aq) {
            aq aqVar = (aq) obj;
            if (this.f31813b.equals(aqVar.b()) && this.f31814c.equals(aqVar.a()) && this.f31815d == aqVar.c()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iN;
        ix ixVar = this.f31813b;
        if (ixVar.G()) {
            iN = ixVar.n();
        } else {
            int iN2 = ixVar.ak;
            if (iN2 == 0) {
                iN2 = ixVar.n();
                ixVar.ak = iN2;
            }
            iN = iN2;
        }
        return ((((iN ^ 1000003) * 1000003) ^ this.f31814c.hashCode()) * 1000003) ^ am.b(this.f31815d);
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.pk.i iVar = this.f31814c;
        return "TransitionElement{animation=" + this.f31813b.toString() + ", sourceTexture=" + iVar.toString() + ", sourceType=" + am.a(this.f31815d) + "}";
    }
}
