package com.google.android.libraries.navigation.internal.sy;

import android.app.Application;
import com.google.android.libraries.navigation.internal.ro.ep;
import com.google.android.libraries.navigation.internal.ro.eu;
import com.google.android.libraries.navigation.internal.xt.ah;
import java.io.File;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements com.google.android.libraries.navigation.internal.sz.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.sz.b[] f36309a = new com.google.android.libraries.navigation.internal.sz.b[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Application f36310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gk.d f36311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f36312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f36313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.sl.c f36314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PriorityBlockingQueue f36315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final eu f36316h;

    public final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final PriorityBlockingQueue f36317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Executor f36318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ep f36319c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Application f36320d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ab f36321e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final com.google.android.libraries.navigation.internal.gk.d f36322f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final w f36323g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Executor f36324h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final com.google.android.libraries.navigation.internal.sl.c f36325i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final s f36326j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final s f36327k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final com.google.android.libraries.navigation.internal.gm.a f36328l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final eu f36329m;

        public a(Application application, PriorityBlockingQueue priorityBlockingQueue, ep epVar, ab abVar, com.google.android.libraries.navigation.internal.gk.d dVar, w wVar, Executor executor, Executor executor2, com.google.android.libraries.navigation.internal.sl.c cVar, s sVar, s sVar2, com.google.android.libraries.navigation.internal.gm.a aVar, eu euVar) {
            this.f36320d = application;
            this.f36317a = priorityBlockingQueue;
            this.f36319c = epVar;
            this.f36321e = abVar;
            this.f36322f = dVar;
            this.f36323g = wVar;
            this.f36318b = executor;
            this.f36324h = executor2;
            this.f36325i = cVar;
            this.f36326j = sVar;
            this.f36327k = sVar2;
            this.f36328l = aVar;
            this.f36329m = euVar;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0037  */
        /* JADX WARN: Code duplicated, block: B:30:0x00a3  */
        @Override // java.lang.Runnable
        public final void run() {
            boolean z6;
            String strA;
            try {
                com.google.android.libraries.navigation.internal.sz.b bVar = (com.google.android.libraries.navigation.internal.sz.b) this.f36317a.take();
                if (bVar != null) {
                    final r rVar = bVar.f36365a;
                    String absolutePath = this.f36321e.a().getAbsolutePath();
                    final boolean z7 = true;
                    boolean z8 = this.f36323g.a(q.b(this.f36322f, rVar, this.f36329m)) != null;
                    if (z8 || this.f36328l.a()) {
                        z6 = false;
                    } else {
                        this.f36325i.h();
                        this.f36325i.g();
                        s sVar = (!this.f36322f.O().f17378m || ((e) rVar).f36267b == null) ? this.f36326j : this.f36327k;
                        this.f36325i.o(((e) rVar).f36266a);
                        boolean zB = sVar.b(rVar, absolutePath);
                        this.f36325i.n(((e) rVar).f36266a);
                        if (zB) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    }
                    if (!z8) {
                        if (z6) {
                            File file = new File(absolutePath);
                            w wVar = this.f36323g;
                            String strB = w.b(q.b(this.f36322f, rVar, this.f36329m));
                            File file2 = null;
                            if (wVar.f36330a.g(file, strB) && (strA = wVar.f36330a.a(strB)) != null) {
                                file2 = new File(strA);
                            }
                            if (file2 == null) {
                                z7 = false;
                            }
                        } else {
                            z7 = false;
                        }
                    }
                    if (bVar.f36366b == com.google.android.libraries.navigation.internal.sz.c.NOW) {
                        this.f36324h.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.sy.p
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f36306a.f36319c.a(rVar, z7);
                            }
                        });
                    }
                }
            } catch (InterruptedException unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1829)).p("Interrupted while waiting for an element in the queue.");
            }
            ah ahVarA = com.google.android.libraries.navigation.internal.xw.f.a();
            try {
                this.f36318b.execute(this);
                ahVarA.close();
            } catch (Throwable th) {
                try {
                    ahVarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public q(Application application, w wVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.sl.c cVar, PriorityBlockingQueue priorityBlockingQueue, a aVar, eu euVar) {
        this.f36310b = application;
        this.f36312d = wVar;
        this.f36311c = dVar;
        this.f36314f = cVar;
        this.f36315g = priorityBlockingQueue;
        this.f36313e = aVar;
        this.f36316h = euVar;
    }

    public static v b(com.google.android.libraries.navigation.internal.gk.d dVar, r rVar, eu euVar) {
        String str;
        int i7 = dVar.O().f17370e;
        f fVar = new f();
        fVar.a("");
        fVar.f36268a = rVar;
        fVar.f36269b = Locale.getDefault();
        fVar.f36270c = i7;
        fVar.f36272e = (byte) 1;
        fVar.f36273f = 1;
        if (euVar.e()) {
            fVar.a(euVar.a());
        }
        if (fVar.f36272e == 1 && (str = fVar.f36271d) != null) {
            return new g(fVar.f36268a, fVar.f36269b, fVar.f36270c, fVar.f36273f, str);
        }
        StringBuilder sb = new StringBuilder();
        if (fVar.f36272e == 0) {
            sb.append(" epoch");
        }
        if (fVar.f36271d == null) {
            sb.append(" voiceName");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.sz.d
    public final File a(r rVar) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.sz.d
    public final void c() {
        throw null;
    }
}
