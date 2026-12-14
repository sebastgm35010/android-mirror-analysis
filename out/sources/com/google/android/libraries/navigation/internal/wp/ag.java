package com.google.android.libraries.navigation.internal.wp;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f38802a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile af f38803b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f38804c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.wr.a f38805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicInteger f38806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ae f38807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f38808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile int f38809h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile Object f38810i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Object f38811j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f38812k;

    static {
        new AtomicReference();
        f38805d = new com.google.android.libraries.navigation.internal.wr.a(new com.google.android.libraries.navigation.internal.ws.a() { // from class: com.google.android.libraries.navigation.internal.wp.ac
            @Override // com.google.android.libraries.navigation.internal.ws.a
            public final void a() {
                af afVar = ag.f38803b;
            }
        });
        f38806e = new AtomicInteger();
    }

    public ag(ae aeVar, String str, Object obj) {
        if (aeVar.f38799a == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.f38807f = aeVar;
        this.f38808g = str;
        this.f38811j = obj;
        this.f38812k = false;
    }

    public static void e() {
        f38806e.incrementAndGet();
    }

    public static void f(final Context context) {
        if (f38803b == null) {
            Object obj = f38802a;
            synchronized (obj) {
                try {
                    if (f38803b == null) {
                        synchronized (obj) {
                            try {
                                af afVar = f38803b;
                                Context applicationContext = context.getApplicationContext();
                                if (applicationContext != null) {
                                    context = applicationContext;
                                }
                                if (afVar == null || ((a) afVar).f38795a != context) {
                                    if (afVar != null) {
                                        d.b();
                                        aj.b();
                                        l.d();
                                    }
                                    f38803b = new a(context, bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.wp.ab
                                        @Override // com.google.android.libraries.navigation.internal.ya.br
                                        public final Object a() {
                                            af afVar2 = ag.f38803b;
                                            return m.a(context);
                                        }
                                    }));
                                    e();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public abstract Object a(Object obj);

    public final Object b() {
        return this.f38811j;
    }

    public final String c() {
        return d(this.f38807f.f38801c);
    }

    public final String d(String str) {
        return str.isEmpty() ? this.f38808g : str.concat(this.f38808g);
    }
}
