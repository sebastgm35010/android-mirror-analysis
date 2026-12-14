package com.google.android.libraries.geo.mapcore.api.model;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class t implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f3771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f3772b;

    public t() {
        this.f3772b = new r();
        this.f3771a = new r();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f3771a.equals(tVar.f3771a) && this.f3772b.equals(tVar.f3772b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3771a, this.f3772b});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("southwest", this.f3771a);
        akVarB.g("northeast", this.f3772b);
        return akVarB.toString();
    }

    public t(r rVar, r rVar2) {
        double d7 = rVar2.f3765a;
        double d8 = rVar.f3765a;
        com.google.android.libraries.navigation.internal.ya.ar.i(d7 >= d8, "Southern latitude exceeds northern latitude (%s > %s)", Double.valueOf(d8), Double.valueOf(d7));
        this.f3771a = rVar;
        this.f3772b = rVar2;
    }
}
