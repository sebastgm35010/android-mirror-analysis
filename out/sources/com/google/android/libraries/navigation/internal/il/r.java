package com.google.android.libraries.navigation.internal.il;

import com.google.android.libraries.navigation.internal.acg.af;
import com.google.android.libraries.navigation.internal.acg.al;
import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.acg.ar;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.x;
import com.google.android.libraries.navigation.internal.aef.y;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.aq;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements com.google.android.libraries.navigation.internal.im.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f26535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f26536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f26537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f26538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f26539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hp.q f26540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ie.c f26541g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f26545k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.cm.c f26546l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f26547m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f26548n;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f26544j = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile long f26542h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CountDownLatch f26543i = new CountDownLatch(0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nh.p f26549o = new com.google.android.libraries.navigation.internal.nh.p(Boolean.FALSE);

    public r(com.google.android.libraries.navigation.internal.aei.a aVar, d dVar, a aVar2, com.google.android.libraries.navigation.internal.ie.c cVar, Executor executor, com.google.android.libraries.navigation.internal.cm.c cVar2, com.google.android.libraries.navigation.internal.hi.d dVar2, com.google.android.libraries.navigation.internal.aei.a aVar3, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.hp.q qVar, com.google.android.libraries.navigation.internal.aei.a aVar4) {
        this.f26535a = aVar;
        this.f26536b = dVar;
        this.f26545k = aVar2;
        this.f26541g = cVar;
        this.f26537c = executor;
        this.f26546l = cVar2;
        this.f26547m = dVar2;
        this.f26538d = aVar3;
        this.f26539e = bVar;
        this.f26540f = qVar;
        this.f26548n = aVar4;
    }

    @Override // com.google.android.libraries.navigation.internal.im.a
    public final long a() {
        return this.f26542h;
    }

    @Override // com.google.android.libraries.navigation.internal.im.a
    public final com.google.android.libraries.navigation.internal.gk.d b() {
        return this.f26541g;
    }

    @Override // com.google.android.libraries.navigation.internal.im.a
    public final synchronized com.google.android.libraries.navigation.internal.nh.m c() {
        return this.f26549o.f29299a;
    }

    public final synchronized void d(com.google.android.libraries.navigation.internal.go.m mVar) {
        af afVarB;
        try {
            ((com.google.android.libraries.navigation.internal.dq.c) this.f26535a.a()).c();
            String string = ((com.google.android.libraries.navigation.internal.ne.a) this.f26548n.a()).c().toString();
            String strA = aq.a(mVar.f25098c);
            String str = mVar.f25099d;
            this.f26546l.a();
            boolean z6 = true;
            if (am.a(strA, null) && am.a(str, string) && (afVarB = com.google.android.libraries.navigation.internal.gk.b.b(this.f26541g)) != null) {
                ar arVar = afVarB.f12561c;
                if (arVar == null) {
                    arVar = ar.f12640a;
                }
                for (al alVar : arVar.f12643c) {
                    an anVarB = an.b(alVar.f12596c);
                    if (anVarB == null) {
                        anVarB = an.UNKNOWN;
                    }
                    if (anVarB == an.GMM_VECTOR_BASE && alVar.f12599f.size() != 0) {
                        z6 = false;
                        break;
                    }
                }
            }
            this.f26542h = mVar.f25100e;
            if (z6) {
                this.f26542h = 0L;
            }
            this.f26549o.c(Boolean.TRUE);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.im.a
    public final void e(y yVar, boolean z6, com.google.android.libraries.navigation.internal.fz.h hVar, final Locale locale) {
        boolean zAe;
        final y yVarAd;
        String strD = null;
        if (hVar != null && (hVar.f() || hVar.g())) {
            strD = hVar.d();
        }
        x xVar = yVar.f17681d;
        bz bzVar = yVar.f17680c;
        long j7 = yVar.f17682e;
        synchronized (this) {
            zAe = this.f26541g.ae(strD, xVar, j7, 4, bzVar);
            this.f26542h = this.f26539e.g().toEpochMilli();
            f(4);
            yVarAd = this.f26541g.ac().ad();
        }
        if (zAe) {
            this.f26545k.a(this.f26541g, false);
        }
        final long j8 = this.f26542h;
        final String str = strD;
        this.f26537c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.il.p
            @Override // java.lang.Runnable
            public final void run() {
                r rVar = this.f26528a;
                rVar.f26536b.c(str, locale, j8, yVarAd);
                rVar.f26543i.countDown();
            }
        });
        com.google.android.libraries.navigation.internal.hi.d dVar = this.f26547m;
        com.google.android.libraries.navigation.internal.hi.s sVar = com.google.android.libraries.navigation.internal.hi.y.ch;
        if (dVar.v(sVar)) {
            return;
        }
        this.f26547m.q(sVar, j7);
    }

    public final synchronized void f(int i7) {
        this.f26544j = i7;
        if (com.google.android.libraries.navigation.internal.gk.f.a(i7)) {
            notifyAll();
        }
    }
}
