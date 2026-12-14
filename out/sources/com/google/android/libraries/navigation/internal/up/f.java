package com.google.android.libraries.navigation.internal.up;

import com.google.android.libraries.navigation.internal.mk.at;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.sn.v;
import com.google.android.libraries.navigation.internal.tz.y;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.android.libraries.navigation.internal.uq.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f37669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.acr.y f37670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.eg.c f37671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rt.a f37672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f37673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.eg.k f37674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final at f37675g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ak.e f37676h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final bl f37677i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Executor f37678j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mu.t f37679k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mu.t f37680l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f37681m = true;

    public abstract class a {
        public abstract f a(y yVar, com.google.android.libraries.navigation.internal.acr.y yVar2, com.google.android.libraries.navigation.internal.eg.c cVar, com.google.android.libraries.navigation.internal.mu.t tVar, com.google.android.libraries.navigation.internal.mu.t tVar2);
    }

    public f(y<v> yVar, com.google.android.libraries.navigation.internal.acr.y yVar2, com.google.android.libraries.navigation.internal.eg.c cVar, com.google.android.libraries.navigation.internal.mu.t tVar, com.google.android.libraries.navigation.internal.mu.t tVar2, bl blVar, Executor executor, com.google.android.libraries.navigation.internal.rt.a aVar, com.google.android.libraries.navigation.internal.aei.a<com.google.android.libraries.navigation.internal.uk.e> aVar2, com.google.android.libraries.navigation.internal.eg.h hVar, com.google.android.libraries.navigation.internal.eg.k kVar, final at atVar) {
        this.f37669a = yVar;
        this.f37670b = yVar2;
        this.f37671c = cVar;
        this.f37677i = blVar;
        this.f37678j = executor;
        this.f37672d = aVar;
        this.f37673e = aVar2;
        this.f37674f = kVar;
        this.f37675g = atVar;
        this.f37679k = tVar;
        this.f37680l = tVar2;
        this.f37676h = new com.google.android.libraries.navigation.internal.ak.e(new g(this), blVar, executor);
        cVar.c(new com.google.android.libraries.navigation.internal.bq.b() { // from class: com.google.android.libraries.navigation.internal.up.d
            @Override // com.google.android.libraries.navigation.internal.bq.b
            public final void a(ah ahVar) {
                atVar.a(this.f37666a);
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.uq.a
    public com.google.android.libraries.navigation.internal.al.a a() {
        return this.f37676h;
    }

    @Override // com.google.android.libraries.navigation.internal.uq.a
    public cs.a b() {
        this.f37676h.c();
        e();
        return cs.a.f28838a;
    }

    @Override // com.google.android.libraries.navigation.internal.uq.a
    public cs.a c() {
        if (!this.f37681m) {
            com.google.android.libraries.navigation.internal.io.n.a(this.f37677i.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.up.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f37668a.f37669a.K();
                }
            }, 2000L, TimeUnit.MILLISECONDS), this.f37678j);
        } else if (!this.f37676h.i()) {
            this.f37676h.f(4000L);
        }
        return cs.a.f28838a;
    }

    @Override // com.google.android.libraries.navigation.internal.uq.a
    public cs.a d() {
        this.f37676h.c();
        this.f37669a.K();
        return cs.a.f28838a;
    }

    final cs.a e() {
        this.f37681m = false;
        if (!((com.google.android.libraries.navigation.internal.uk.e) this.f37673e.a()).b()) {
            this.f37669a.K();
            return cs.a.f28838a;
        }
        v vVar = (v) this.f37669a.l();
        this.f37672d.d(vVar.g(), this.f37670b, Float.valueOf(vVar.f()), vVar.h(), vVar.j());
        this.f37672d.c(vVar.g(), this.f37670b);
        this.f37675g.a(this);
        return cs.a.f28838a;
    }

    @Override // com.google.android.libraries.navigation.internal.uq.a
    public com.google.android.libraries.navigation.internal.mu.t f() {
        return this.f37680l;
    }

    @Override // com.google.android.libraries.navigation.internal.uq.a
    public com.google.android.libraries.navigation.internal.mu.t g() {
        return this.f37679k;
    }

    @Override // com.google.android.libraries.navigation.internal.uq.a
    public ah h() {
        return this.f37671c.f23881a;
    }

    @Override // com.google.android.libraries.navigation.internal.uq.a
    public Boolean i() {
        return Boolean.valueOf(this.f37681m);
    }
}
