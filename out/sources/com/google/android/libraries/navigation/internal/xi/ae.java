package com.google.android.libraries.navigation.internal.xi;

import android.net.Uri;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.bx;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class ae implements at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bh f39202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f39203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.wz.f f39204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.an f39205e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final r f39208h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.xt.p f39209i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f39206f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ze.al f39210j = new com.google.android.libraries.navigation.internal.ze.al();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public bh f39207g = null;

    public ae(String str, bh bhVar, r rVar, Executor executor, com.google.android.libraries.navigation.internal.wz.f fVar, com.google.android.libraries.navigation.internal.ya.an anVar, com.google.android.libraries.navigation.internal.xt.p pVar) {
        this.f39201a = str;
        this.f39202b = ax.h(bhVar);
        this.f39208h = rVar;
        this.f39203c = new bx(executor);
        this.f39204d = fVar;
        this.f39205e = anVar;
        this.f39209i = pVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001c A[Catch: all -> 0x0013, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000d, B:13:0x0016, B:14:0x0018, B:16:0x001c, B:17:0x0033, B:18:0x0035), top: B:24:0x0003, inners: #0 }] */
    public final bh a() {
        bh bhVar;
        synchronized (this.f39206f) {
            bh bhVar2 = this.f39207g;
            if (bhVar2 == null || !bhVar2.isDone()) {
                if (this.f39207g == null) {
                    this.f39207g = ax.h(this.f39210j.a(com.google.android.libraries.navigation.internal.xt.ak.c(new com.google.android.libraries.navigation.internal.ze.s() { // from class: com.google.android.libraries.navigation.internal.xi.z
                        @Override // com.google.android.libraries.navigation.internal.ze.s
                        public final bh a() {
                            final ae aeVar = this.f39286a;
                            try {
                                return ax.g(aeVar.b((Uri) ax.l(aeVar.f39202b)));
                            } catch (IOException e7) {
                                ad adVar = new ad(aeVar);
                                if (aeVar.f39205e.g()) {
                                    return ((e7 instanceof com.google.android.libraries.navigation.internal.xc.b) || (e7.getCause() instanceof com.google.android.libraries.navigation.internal.xc.b)) ? ax.f(e7) : com.google.android.libraries.navigation.internal.ze.j.i(((c) aeVar.f39205e.c()).a(e7, adVar), com.google.android.libraries.navigation.internal.xt.ak.d(new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.xi.u
                                        @Override // com.google.android.libraries.navigation.internal.ze.t
                                        public final bh a(Object obj) {
                                            ae aeVar2 = aeVar;
                                            return ax.g(aeVar2.b((Uri) ax.l(aeVar2.f39202b)));
                                        }
                                    }), aeVar.f39203c);
                                }
                                return ax.f(e7);
                            }
                        }
                    }), this.f39203c));
                }
                bhVar = this.f39207g;
            } else {
                try {
                    ax.l(this.f39207g);
                } catch (ExecutionException unused) {
                    this.f39207g = null;
                }
                if (this.f39207g == null) {
                    this.f39207g = ax.h(this.f39210j.a(com.google.android.libraries.navigation.internal.xt.ak.c(new com.google.android.libraries.navigation.internal.ze.s() { // from class: com.google.android.libraries.navigation.internal.xi.z
                        @Override // com.google.android.libraries.navigation.internal.ze.s
                        public final bh a() {
                            final ae aeVar = this.f39286a;
                            try {
                                return ax.g(aeVar.b((Uri) ax.l(aeVar.f39202b)));
                            } catch (IOException e7) {
                                ad adVar = new ad(aeVar);
                                if (aeVar.f39205e.g()) {
                                    return ((e7 instanceof com.google.android.libraries.navigation.internal.xc.b) || (e7.getCause() instanceof com.google.android.libraries.navigation.internal.xc.b)) ? ax.f(e7) : com.google.android.libraries.navigation.internal.ze.j.i(((c) aeVar.f39205e.c()).a(e7, adVar), com.google.android.libraries.navigation.internal.xt.ak.d(new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.xi.u
                                        @Override // com.google.android.libraries.navigation.internal.ze.t
                                        public final bh a(Object obj) {
                                            ae aeVar2 = aeVar;
                                            return ax.g(aeVar2.b((Uri) ax.l(aeVar2.f39202b)));
                                        }
                                    }), aeVar.f39203c);
                                }
                                return ax.f(e7);
                            }
                        }
                    }), this.f39203c));
                }
                bhVar = this.f39207g;
            }
            throw th;
        }
        return bhVar;
    }

    public final Object b(Uri uri) throws IOException {
        try {
            try {
                com.google.android.libraries.navigation.internal.xt.w wVarA = this.f39209i.a("Read " + this.f39201a, com.google.android.libraries.navigation.internal.xt.au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
                try {
                    InputStream inputStream = (InputStream) this.f39204d.b(uri, new com.google.android.libraries.navigation.internal.xf.c());
                    try {
                        r rVar = this.f39208h;
                        Object objH = ((com.google.android.libraries.navigation.internal.xn.b) rVar).b().z().h(inputStream, ((com.google.android.libraries.navigation.internal.xn.b) rVar).a());
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        wVarA.close();
                        return objH;
                    } catch (Throwable th) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        wVarA.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (FileNotFoundException e7) {
                if (this.f39204d.d(uri)) {
                    throw e7;
                }
                return ((com.google.android.libraries.navigation.internal.xn.a) this.f39208h).f39296a;
            }
        } catch (IOException e8) {
            throw com.google.android.libraries.navigation.internal.xj.a.a(this.f39204d, uri, e8, this.f39201a);
        }
    }

    public final void c(Uri uri, Object obj) throws IOException {
        Uri uriA = com.google.android.libraries.navigation.internal.xj.c.a(uri, ".tmp");
        try {
            com.google.android.libraries.navigation.internal.xt.w wVarA = this.f39209i.a("Write " + this.f39201a, com.google.android.libraries.navigation.internal.xt.au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
            try {
                com.google.android.libraries.navigation.internal.xb.a aVar = new com.google.android.libraries.navigation.internal.xb.a();
                try {
                    com.google.android.libraries.navigation.internal.wz.f fVar = this.f39204d;
                    com.google.android.libraries.navigation.internal.xf.f fVar2 = new com.google.android.libraries.navigation.internal.xf.f();
                    fVar2.f39184a = new com.google.android.libraries.navigation.internal.xb.a[]{aVar};
                    OutputStream outputStream = (OutputStream) fVar.b(uriA, fVar2);
                    try {
                        ((cy) obj).l(outputStream);
                        aVar.c();
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        wVarA.close();
                        this.f39204d.c(uriA, uri);
                    } catch (Throwable th) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e7) {
                    throw com.google.android.libraries.navigation.internal.xj.a.a(this.f39204d, uri, e7, this.f39201a);
                }
            } catch (Throwable th3) {
                try {
                    wVarA.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException e8) {
            if (this.f39204d.d(uriA)) {
                try {
                    com.google.android.libraries.navigation.internal.wz.d dVarA = this.f39204d.a(uriA);
                    dVarA.f39135a.k(dVarA.f39139e);
                } catch (IOException e9) {
                    e8.addSuppressed(e9);
                }
            }
            throw e8;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.xi.at
    public final bh d(final com.google.android.libraries.navigation.internal.ze.t tVar, final Executor executor) {
        final bh bhVarA = a();
        return this.f39210j.a(com.google.android.libraries.navigation.internal.xt.ak.c(new com.google.android.libraries.navigation.internal.ze.s() { // from class: com.google.android.libraries.navigation.internal.xi.aa
            @Override // com.google.android.libraries.navigation.internal.ze.s
            public final bh a() {
                final ae aeVar = this.f39192a;
                com.google.android.libraries.navigation.internal.ze.t tVar2 = new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.xi.w
                    @Override // com.google.android.libraries.navigation.internal.ze.t
                    public final bh a(Object obj) {
                        bh bhVar;
                        ae aeVar2 = aeVar;
                        synchronized (aeVar2.f39206f) {
                            bhVar = aeVar2.f39207g;
                        }
                        return bhVar;
                    }
                };
                bh bhVar = bhVarA;
                com.google.android.libraries.navigation.internal.ze.ac acVar = com.google.android.libraries.navigation.internal.ze.ac.INSTANCE;
                final bh bhVarI = com.google.android.libraries.navigation.internal.ze.j.i(bhVar, tVar2, acVar);
                final bh bhVarI2 = com.google.android.libraries.navigation.internal.ze.j.i(bhVarI, tVar, executor);
                return com.google.android.libraries.navigation.internal.ze.j.i(bhVarI2, com.google.android.libraries.navigation.internal.xt.ak.d(new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.xi.ab
                    @Override // com.google.android.libraries.navigation.internal.ze.t
                    public final bh a(Object obj) {
                        final bh bhVar2 = bhVarI2;
                        if (ax.l(bhVarI).equals(ax.l(bhVar2))) {
                            return ax.g(obj);
                        }
                        final ae aeVar2 = aeVar;
                        bh bhVarI3 = com.google.android.libraries.navigation.internal.ze.j.i(bhVar2, com.google.android.libraries.navigation.internal.xt.ak.d(new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.xi.x
                            @Override // com.google.android.libraries.navigation.internal.ze.t
                            public final bh a(Object obj2) throws IOException {
                                ae aeVar3 = aeVar2;
                                aeVar3.c((Uri) ax.l(aeVar3.f39202b), obj2);
                                bh bhVar3 = bhVar2;
                                synchronized (aeVar3.f39206f) {
                                    aeVar3.f39207g = bhVar3;
                                }
                                return ax.g(obj2);
                            }
                        }), aeVar2.f39203c);
                        synchronized (aeVar2.f39206f) {
                        }
                        return bhVarI3;
                    }
                }), acVar);
            }
        }), com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
    }
}
