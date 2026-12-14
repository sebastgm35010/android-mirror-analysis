package com.google.android.libraries.navigation.internal.cr;

/* JADX INFO: loaded from: classes4.dex */
final class aq implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f21662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f21663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21664c;

    public aq(com.google.android.libraries.navigation.internal.nu.an anVar, com.google.android.libraries.navigation.internal.nu.an anVar2, int i7) {
        this.f21662a = anVar;
        this.f21663b = anVar2;
        this.f21664c = i7;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f21664c - ((aq) obj).f21664c;
    }
}
