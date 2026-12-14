package com.google.android.libraries.navigation.internal.wp;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.libraries.navigation.internal.wu.an;
import com.google.android.libraries.navigation.internal.wu.bx;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.wu.i f38860c = new com.google.android.libraries.navigation.internal.wu.m();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f38861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final br f38862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bx f38863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final br f38864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final an f38865h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final br f38866m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final br f38867n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final br f38868o;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f38856i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ai f38857j = new ai();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f38854a = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile x f38858k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile x f38859l = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final br f38855b = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.wp.p
        @Override // com.google.android.libraries.navigation.internal.ya.br
        public final Object a() {
            return com.google.android.libraries.navigation.internal.ze.br.a(Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.google.android.libraries.navigation.internal.wp.t
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    return new Thread(runnable, "ProcessStablePhenotypeFlag");
                }
            }));
        }
    });

    public interface a {
        com.google.android.libraries.navigation.internal.ya.an a();
    }

    public x(Context context, br brVar, br brVar2, br brVar3, br brVar4, br brVar5) {
        Context applicationContext = context.getApplicationContext();
        ar.q(applicationContext);
        ar.q(brVar);
        ar.q(brVar2);
        ar.q(brVar3);
        ar.q(brVar4);
        ar.q(brVar5);
        this.f38861d = applicationContext;
        this.f38866m = bw.a(brVar);
        this.f38867n = bw.a(brVar2);
        this.f38862e = brVar3;
        this.f38868o = bw.a(brVar4);
        this.f38863f = new bx(applicationContext, brVar, brVar4, brVar2);
        this.f38864g = bw.a(brVar5);
        this.f38865h = new an(brVar3, brVar2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static x a(Context context) {
        boolean z6;
        x xVar = f38858k;
        if (xVar != null) {
            return xVar;
        }
        final Context applicationContext = context.getApplicationContext();
        try {
            Object applicationContext2 = applicationContext.getApplicationContext();
            if (!(applicationContext2 instanceof com.google.android.libraries.navigation.internal.aek.a)) {
                throw new IllegalStateException("Given application context does not implement GeneratedComponentManager: ".concat(String.valueOf(applicationContext2.getClass())));
            }
            try {
                com.google.android.libraries.navigation.internal.ya.an anVarA = ((a) a.class.cast(((com.google.android.libraries.navigation.internal.aek.a) applicationContext2).a())).a();
                z6 = true;
                try {
                    if (anVarA.g()) {
                        return (x) anVarA.c();
                    }
                } catch (IllegalStateException unused) {
                }
            } catch (ClassCastException e7) {
                throw new IllegalStateException("Failed to get an entry point. Did you mark your interface with @SingletonEntryPoint?", e7);
            }
        } catch (IllegalStateException unused2) {
            z6 = false;
        }
        synchronized (f38856i) {
            try {
                if (f38858k != null) {
                    return f38858k;
                }
                com.google.android.libraries.navigation.internal.ya.an anVarA2 = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                boolean z7 = applicationContext instanceof a;
                if (z7) {
                    anVarA2 = ((a) applicationContext).a();
                }
                x xVar2 = (x) anVarA2.d(new br() { // from class: com.google.android.libraries.navigation.internal.wp.q
                    @Override // com.google.android.libraries.navigation.internal.ya.br
                    public final Object a() {
                        final w wVar = new w();
                        Context context2 = applicationContext;
                        wVar.f38848a = context2;
                        ar.q(context2);
                        if (wVar.f38849b == null) {
                            wVar.f38849b = x.f38855b;
                        }
                        if (wVar.f38850c == null) {
                            final Context context3 = wVar.f38848a;
                            wVar.f38850c = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.wp.r
                                @Override // com.google.android.libraries.navigation.internal.ya.br
                                public final Object a() {
                                    return new com.google.android.libraries.navigation.internal.wq.j(new com.google.android.libraries.navigation.internal.ls.aj(context3));
                                }
                            });
                        }
                        if (wVar.f38851d == null) {
                            wVar.f38851d = new br() { // from class: com.google.android.libraries.navigation.internal.wp.u
                                @Override // com.google.android.libraries.navigation.internal.ya.br
                                public final Object a() {
                                    return com.google.android.libraries.navigation.internal.ya.an.i(new com.google.android.libraries.navigation.internal.wu.ar(wVar.f38849b));
                                }
                            };
                        }
                        if (wVar.f38852e == null) {
                            Context context4 = wVar.f38848a;
                            final ArrayList arrayList = new ArrayList();
                            Collections.addAll(arrayList, new com.google.android.libraries.navigation.internal.xa.d(new com.google.android.libraries.navigation.internal.xa.c(context4)), new com.google.android.libraries.navigation.internal.xa.k());
                            wVar.f38852e = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.wp.s
                                @Override // com.google.android.libraries.navigation.internal.ya.br
                                public final Object a() {
                                    return new com.google.android.libraries.navigation.internal.wz.f(arrayList, Collections.emptyList(), Collections.emptyList());
                                }
                            });
                        }
                        if (wVar.f38853f == null) {
                            wVar.f38853f = new br() { // from class: com.google.android.libraries.navigation.internal.wp.v
                                @Override // com.google.android.libraries.navigation.internal.ya.br
                                public final Object a() {
                                    Context context5 = wVar.f38848a;
                                    Context context6 = x.f38854a;
                                    try {
                                        return com.google.android.libraries.navigation.internal.ya.an.i(context5.getPackageManager().getApplicationInfo("com.google.android.gms", 0));
                                    } catch (PackageManager.NameNotFoundException unused3) {
                                        return com.google.android.libraries.navigation.internal.ya.a.f39427a;
                                    }
                                }
                            };
                        }
                        return new x(wVar.f38848a, wVar.f38849b, wVar.f38850c, wVar.f38851d, wVar.f38852e, wVar.f38853f);
                    }
                });
                f38858k = xVar2;
                if (!z6 && !z7) {
                    f38857j.a(Level.CONFIG, xVar2.d(), "Application doesn't implement PhenotypeApplication interface, falling back to globally set context. See go/phenotype-flag#process-stable-init for more info.", new Object[0]);
                }
                return xVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void e(Context context) {
        synchronized (f38856i) {
            if (f38854a != null) {
                return;
            }
            try {
                f38854a = context.getApplicationContext();
            } catch (NullPointerException unused) {
                f();
                f38857j.a(Level.WARNING, (Executor) f38855b.a(), "context.getApplicationContext() yielded NullPointerException", new Object[0]);
            }
        }
    }

    public static void f() {
        z.a();
        if (f38854a == null && z.f38869a == null) {
            z.f38869a = new y();
        }
    }

    public final com.google.android.libraries.navigation.internal.wq.f b() {
        return (com.google.android.libraries.navigation.internal.wq.f) this.f38867n.a();
    }

    public final com.google.android.libraries.navigation.internal.wz.f c() {
        return (com.google.android.libraries.navigation.internal.wz.f) this.f38868o.a();
    }

    public final bl d() {
        return (bl) this.f38866m.a();
    }
}
