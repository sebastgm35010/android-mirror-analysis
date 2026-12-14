package com.google.android.libraries.navigation.internal.xt;

import com.google.android.libraries.navigation.internal.ze.bh;

/* JADX INFO: loaded from: classes4.dex */
public final class w implements Runnable, ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public af f39395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public af f39396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f39397c = com.google.android.libraries.navigation.internal.wy.c.d(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f39398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f39399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f39400f;

    public w(af afVar, boolean z6) {
        this.f39400f = false;
        this.f39395a = afVar;
        this.f39396b = afVar;
        this.f39400f = z6;
    }

    private final void b() {
        this.f39398d = true;
        boolean z6 = this.f39397c;
        af afVar = this.f39395a;
        if (z6 && !this.f39399e) {
            com.google.android.libraries.navigation.internal.wy.c.c();
        }
        afVar.i();
        this.f39395a = null;
    }

    public final void a(bh bhVar) {
        if (this.f39398d) {
            throw new IllegalStateException("Span was already closed. Did you attach it to a future after calling Tracer.endSpan()?");
        }
        if (this.f39399e) {
            throw new IllegalStateException("Signal is already attached to future");
        }
        this.f39399e = true;
        this.f39395a.j();
        bhVar.l(this, com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
    }

    @Override // com.google.android.libraries.navigation.internal.xt.ah, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        af afVar = this.f39396b;
        try {
            this.f39396b = null;
            if (!this.f39399e) {
                if (this.f39398d) {
                    throw new IllegalStateException("Span was already closed!");
                }
                b();
            }
            if (afVar != null) {
                afVar.close();
            }
            if (this.f39400f) {
                j.d(u.f39393a);
            }
        } catch (Throwable th) {
            if (afVar != null) {
                try {
                    afVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f39398d || !this.f39399e) {
            com.google.android.libraries.navigation.internal.wy.c.b(new Runnable() { // from class: com.google.android.libraries.navigation.internal.xt.v
                @Override // java.lang.Runnable
                public final void run() {
                    throw new IllegalStateException("Span was closed by an invalid call to SpanEndSignal.run()");
                }
            });
        } else {
            b();
        }
    }
}
