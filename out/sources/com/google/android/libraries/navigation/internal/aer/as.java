package com.google.android.libraries.navigation.internal.aer;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final as f18344a = new as(null, cl.f18429b, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final aw f18345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final cl f18346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f18347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f18348e = null;

    public as(aw awVar, cl clVar, boolean z6) {
        this.f18345b = awVar;
        com.google.android.libraries.navigation.internal.ya.ar.r(clVar, "status");
        this.f18346c = clVar;
        this.f18347d = z6;
    }

    public static as a(cl clVar) {
        com.google.android.libraries.navigation.internal.ya.ar.b(!clVar.c(), "error status shouldn't be OK");
        return new as(null, clVar, false);
    }

    public static as b(aw awVar) {
        return new as(awVar, cl.f18429b, false);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof as)) {
            return false;
        }
        as asVar = (as) obj;
        return com.google.android.libraries.navigation.internal.ya.am.a(this.f18345b, asVar.f18345b) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18346c, asVar.f18346c) && com.google.android.libraries.navigation.internal.ya.am.a(null, null) && this.f18347d == asVar.f18347d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18345b, this.f18346c, null, Boolean.valueOf(this.f18347d)});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("subchannel", this.f18345b);
        akVarB.g("streamTracerFactory", null);
        akVarB.g("status", this.f18346c);
        return akVarB.e("drop", this.f18347d).toString();
    }
}
