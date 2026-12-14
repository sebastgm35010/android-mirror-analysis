package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class bf implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ t f18568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f18569b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ bo f18570c;

    public bf(bo boVar, t tVar, boolean z6) {
        this.f18568a = tVar;
        this.f18570c = boVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18570c.f18596n.c(this.f18568a, false);
    }
}
