package com.google.android.libraries.navigation.internal.qd;

/* JADX INFO: loaded from: classes4.dex */
final class cf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f33516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acg.an f33517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f33518c = (long) (Math.random() * 5000.0d);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f33519d;

    public cf(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.acg.an anVar) {
        this.f33516a = bVar;
        this.f33517b = anVar;
        this.f33519d = bVar.g().toEpochMilli() + this.f33518c;
        anVar.name();
    }
}
