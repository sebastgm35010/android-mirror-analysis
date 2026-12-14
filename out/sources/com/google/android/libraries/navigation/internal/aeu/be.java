package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class be implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bo f18567a;

    public be(bo boVar) {
        this.f18567a = boVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18567a.f18586d.a(2, "Terminated");
        bo boVar = this.f18567a;
        boVar.f18583a.a(boVar);
    }
}
