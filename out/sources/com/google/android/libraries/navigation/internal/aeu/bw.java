package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class bw extends com.google.android.libraries.navigation.internal.aer.ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Throwable f18613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aer.as f18614b;

    public bw(Throwable th) {
        this.f18613a = th;
        com.google.android.libraries.navigation.internal.aer.cl clVarA = com.google.android.libraries.navigation.internal.aer.cl.f18432e.b("Panic! This is a bug!").a(th);
        com.google.android.libraries.navigation.internal.aer.as asVar = com.google.android.libraries.navigation.internal.aer.as.f18344a;
        com.google.android.libraries.navigation.internal.ya.ar.b(!clVarA.c(), "drop status shouldn't be OK");
        this.f18614b = new com.google.android.libraries.navigation.internal.aer.as(null, clVarA, true);
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarA = com.google.android.libraries.navigation.internal.ya.al.a(bw.class);
        akVarA.g("panicPickResult", this.f18614b);
        return akVarA.toString();
    }
}
