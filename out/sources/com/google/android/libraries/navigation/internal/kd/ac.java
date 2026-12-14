package com.google.android.libraries.navigation.internal.kd;

/* JADX INFO: loaded from: classes4.dex */
public final class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kb.m f27324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.iv.a f27325b = com.google.android.libraries.navigation.internal.iv.a.b(new ab(this));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f27326c;

    public ac(com.google.android.libraries.navigation.internal.kb.m mVar) {
        this.f27324a = mVar;
    }

    public final synchronized void a() {
        if (this.f27326c) {
            return;
        }
        ((com.google.android.libraries.navigation.internal.kb.l) this.f27325b.a()).b();
        ((com.google.android.libraries.navigation.internal.kb.l) this.f27325b.a()).a();
    }

    public final synchronized void b() {
        ((com.google.android.libraries.navigation.internal.kb.l) this.f27325b.a()).b();
        this.f27326c = true;
    }

    public final synchronized void c() {
        if (this.f27326c) {
            ((com.google.android.libraries.navigation.internal.kb.l) this.f27325b.a()).a();
            this.f27326c = false;
        }
    }

    public final synchronized boolean d() {
        return this.f27326c;
    }
}
