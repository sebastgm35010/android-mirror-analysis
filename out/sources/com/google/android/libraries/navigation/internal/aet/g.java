package com.google.android.libraries.navigation.internal.aet;

import com.google.android.libraries.navigation.internal.aer.aj;
import com.google.android.libraries.navigation.internal.aer.ce;
import com.google.android.libraries.navigation.internal.aer.cl;
import com.google.android.libraries.navigation.internal.aeu.ap;
import com.google.android.libraries.navigation.internal.aeu.da;
import com.google.android.libraries.navigation.internal.aeu.et;
import com.google.android.libraries.navigation.internal.aeu.t;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.net.InetSocketAddress;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class g implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public da f18486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aer.c f18487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final aj f18488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InetSocketAddress f18489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f18490e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f18491f = Collections.newSetFromMap(new IdentityHashMap());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f18492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f18493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f18494i;

    public g(InetSocketAddress inetSocketAddress, com.google.android.libraries.navigation.internal.aer.c cVar, Executor executor, et etVar) {
        ar.r(inetSocketAddress, "address");
        this.f18489d = inetSocketAddress;
        this.f18488c = aj.a(g.class, inetSocketAddress.toString());
        ar.r(executor, "executor");
        ar.r(etVar, "transportTracer");
        com.google.android.libraries.navigation.internal.aer.a aVar = new com.google.android.libraries.navigation.internal.aer.a(com.google.android.libraries.navigation.internal.aer.c.f18396a);
        aVar.b(ap.f18548a, ce.PRIVACY_AND_INTEGRITY);
        aVar.b(ap.f18549b, cVar);
        this.f18487b = aVar.a();
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.db
    public final Runnable a(da daVar) {
        this.f18486a = daVar;
        synchronized (this.f18490e) {
        }
        return new f(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aer.al
    public final aj b() {
        return this.f18488c;
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.db
    public final void c(cl clVar) {
        synchronized (this.f18490e) {
            try {
                if (this.f18492g) {
                    return;
                }
                synchronized (this.f18490e) {
                    try {
                        if (this.f18493h) {
                            return;
                        }
                        this.f18493h = true;
                        this.f18486a.d(clVar);
                        synchronized (this.f18490e) {
                            this.f18492g = true;
                        }
                        synchronized (this.f18490e) {
                            if (this.f18492g && !this.f18494i && this.f18491f.isEmpty()) {
                                this.f18494i = true;
                                this.f18486a.e();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String toString() {
        InetSocketAddress inetSocketAddress = this.f18489d;
        return super.toString() + "(" + String.valueOf(inetSocketAddress) + ")";
    }
}
