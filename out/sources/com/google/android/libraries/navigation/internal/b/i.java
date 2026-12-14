package com.google.android.libraries.navigation.internal.b;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f20400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f20401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f20402c;

    public i(t tVar, z zVar, Runnable runnable) {
        this.f20400a = tVar;
        this.f20401b = zVar;
        this.f20402c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar;
        if (this.f20400a.n()) {
            this.f20400a.i("canceled-at-delivery");
            return;
        }
        z zVar = this.f20401b;
        if (zVar.a()) {
            this.f20400a.h(zVar.f20444a);
        } else {
            t tVar = this.f20400a;
            synchronized (tVar.f20423e) {
                xVar = tVar.f20424f;
            }
            if (xVar != null) {
                xVar.a(zVar.f20446c);
            }
        }
        if (this.f20401b.f20447d) {
            this.f20400a.f("intermediate-response");
        } else {
            this.f20400a.i("done");
        }
        Runnable runnable = this.f20402c;
        if (runnable != null) {
            runnable.run();
        }
    }
}
