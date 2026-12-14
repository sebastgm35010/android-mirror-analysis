package com.google.android.libraries.geo.mapcore.api.model;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class an implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f3646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f3647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f3649d;

    public an(z zVar, double d7, double d8, int i7) {
        this.f3646a = zVar;
        this.f3647b = d7;
        this.f3649d = d8;
        this.f3648c = i7;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Double.compare(this.f3649d, ((an) obj).f3649d);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof an)) {
            return false;
        }
        an anVar = (an) obj;
        return com.google.android.libraries.navigation.internal.ya.am.a(this.f3646a, anVar.f3646a) && this.f3647b == anVar.f3647b && this.f3649d == anVar.f3649d && this.f3648c == anVar.f3648c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3646a, Double.valueOf(this.f3647b), Double.valueOf(this.f3649d), Integer.valueOf(this.f3648c)});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("position", this.f3646a);
        return akVarB.a("bearing", this.f3647b).a("distanceMeters", this.f3649d).c("index", this.f3648c).c("hash", hashCode()).toString();
    }
}
