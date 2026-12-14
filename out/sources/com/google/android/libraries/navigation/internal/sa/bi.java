package com.google.android.libraries.navigation.internal.sa;

import com.google.android.libraries.navigation.internal.aco.je;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class bi implements com.google.android.libraries.navigation.internal.ru.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f35011b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.sa.bi");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bg f35012a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f35013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final bf f35014d = new bf(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private bh f35015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f35016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rn.a f35017g;

    public bi(com.google.android.libraries.navigation.internal.rn.a aVar, Executor executor) {
        this.f35017g = aVar;
        this.f35013c = executor;
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void a(com.google.android.libraries.navigation.internal.ru.c cVar) {
        this.f35017g.c(this.f35014d, this.f35013c);
        e();
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void b(boolean z6) {
        this.f35017g.d(this.f35014d);
        e();
    }

    public final je c(je jeVar, long j7) {
        if ((jeVar.f14243b & 8) == 0) {
            ((com.google.android.libraries.navigation.internal.ye.h) f35011b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1601)).p("Found traffic report without history token");
            return null;
        }
        bg bgVar = this.f35012a;
        if ((bgVar != null && j7 <= bgVar.f35008b) || j7 <= this.f35016f) {
            return null;
        }
        bh bhVar = this.f35015e;
        if (bhVar != null && j7 < bhVar.f35010b) {
            return null;
        }
        if (bhVar != null && j7 == bhVar.f35010b && jeVar == bhVar.f35009a) {
            return null;
        }
        if (jeVar.f14249h) {
            f(jeVar.f14248g, j7);
            return null;
        }
        this.f35015e = new bh(jeVar, j7);
        return jeVar;
    }

    public final com.google.android.libraries.navigation.internal.adh.x d() {
        bh bhVar = this.f35015e;
        if (bhVar != null) {
            this.f35016f = bhVar.f35010b;
            this.f35015e = null;
        }
        bg bgVar = this.f35012a;
        if (bgVar == null) {
            return null;
        }
        return bgVar.f35007a;
    }

    public final void e() {
        this.f35012a = null;
        this.f35015e = null;
        this.f35016f = -1L;
    }

    public final void f(com.google.android.libraries.navigation.internal.adh.x xVar, long j7) {
        e();
        this.f35012a = new bg(xVar, j7);
    }
}
