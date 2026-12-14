package com.google.android.libraries.navigation.internal.hb;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.by;
import java.net.URL;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f25672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f25673b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gj.f f25676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ie.g f25677f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f25674c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f25678g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final by f25675d = new by();

    public g(com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.ie.g gVar, Executor executor, com.google.android.libraries.navigation.internal.gj.f fVar) {
        this.f25672a = eVar;
        this.f25677f = gVar;
        this.f25673b = executor;
        this.f25676e = fVar;
    }

    public final synchronized URL a() {
        return this.f25676e.a();
    }

    public final void b() {
        com.google.android.libraries.navigation.internal.gj.f fVar = this.f25676e;
        URL urlA = fVar.f25016c.a();
        synchronized (fVar) {
            try {
                if (fVar.f25015b == null || !urlA.equals(fVar.f25014a)) {
                    fVar.f25014a = urlA;
                    synchronized (fVar) {
                        com.google.android.libraries.navigation.internal.gj.c cVar = fVar.f25017d;
                        cVar.getClass();
                        com.google.android.libraries.navigation.internal.gj.e eVarA = cVar.a(fVar.f25014a);
                        fVar.f25015b = eVarA;
                        ar.q(eVarA);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f25675d.d(null);
        if (this.f25678g.getAndSet(true)) {
            return;
        }
        this.f25672a.e(this);
    }
}
