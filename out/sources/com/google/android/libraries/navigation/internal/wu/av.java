package com.google.android.libraries.navigation.internal.wu;

import android.content.Context;
import androidx.collection.SimpleArrayMap;

/* JADX INFO: loaded from: classes4.dex */
public final class av implements com.google.android.libraries.navigation.internal.ya.br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f39008a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.wr.a f39009b = new com.google.android.libraries.navigation.internal.wr.a(new com.google.android.libraries.navigation.internal.ws.a() { // from class: com.google.android.libraries.navigation.internal.wu.au
        @Override // com.google.android.libraries.navigation.internal.ws.a
        public final void a() {
            int i7 = av.f39008a;
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f39010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f39011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f39012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final n f39013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile ag f39014g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile Object f39016i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SimpleArrayMap f39017j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SimpleArrayMap f39018k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private SimpleArrayMap f39019l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile int f39015h = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f39020m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile boolean f39021n = false;

    public av(String str, String str2, Object obj, n nVar, boolean z6) {
        this.f39010c = str;
        this.f39011d = str2;
        this.f39012e = obj;
        this.f39013f = nVar;
    }

    private final Object b(com.google.android.libraries.navigation.internal.wp.x xVar) {
        com.google.android.libraries.navigation.internal.wp.x.f();
        Object objB = this.f39013f.b(xVar, this.f39010c, this.f39011d);
        return objB != null ? objB : this.f39012e;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.br
    public final Object a() {
        Context context = com.google.android.libraries.navigation.internal.wp.x.f38854a;
        com.google.android.libraries.navigation.internal.wp.z.f38870b = true;
        if (com.google.android.libraries.navigation.internal.wp.z.f38871c == null) {
            com.google.android.libraries.navigation.internal.wp.z.f38871c = new com.google.android.libraries.navigation.internal.wp.y();
        }
        Context context2 = com.google.android.libraries.navigation.internal.wp.x.f38854a;
        if (context2 == null) {
            com.google.android.libraries.navigation.internal.wp.z.a();
            throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
        }
        com.google.android.libraries.navigation.internal.wp.x xVarA = com.google.android.libraries.navigation.internal.wp.x.a(context2);
        int i7 = this.f39015h;
        Object obj = this.f39016i;
        if (this.f39014g == null || i7 < this.f39014g.a() || obj == null) {
            synchronized (this) {
                try {
                    if (this.f39014g == null) {
                        this.f39014g = this.f39013f.c(xVarA, this.f39010c);
                    }
                    if (this.f39015h < this.f39014g.a()) {
                        this.f39015h = this.f39014g.a();
                        this.f39016i = b(xVarA);
                    }
                    obj = this.f39016i;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
