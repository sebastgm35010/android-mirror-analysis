package com.google.android.libraries.navigation.internal.gw;

import com.google.android.libraries.navigation.internal.yc.ba;
import com.google.android.libraries.navigation.internal.yc.lz;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.bj;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.PriorityQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
class as implements ak {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f25301g = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.gw.as");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bl f25302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f25303b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f25305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final aj f25306e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final s f25308h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PriorityQueue f25304c = new PriorityQueue(10, new ba(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.gw.ao
        @Override // com.google.android.libraries.navigation.internal.ya.aa
        public final Object a(Object obj) {
            return Long.valueOf(((ai) obj).f25289a);
        }
    }, lz.f40168a));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public bj f25307f = null;

    public as(bl blVar, s sVar, com.google.android.libraries.navigation.internal.mb.b bVar, aj ajVar) {
        this.f25302a = blVar;
        this.f25303b = com.google.android.libraries.navigation.internal.io.l.a(blVar);
        this.f25308h = sVar;
        this.f25305d = bVar;
        this.f25306e = ajVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gw.ak
    public final void a(Object obj, bh bhVar, Object obj2) {
        com.google.android.libraries.navigation.internal.ya.an anVarI;
        final long jA = s.a(obj2);
        if (jA <= 0 || obj == null || !this.f25306e.b()) {
            anVarI = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        } else {
            final ai aiVar = new ai(this.f25305d.c() + jA);
            this.f25303b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.gw.al
                @Override // java.lang.Runnable
                public final void run() {
                    as asVar = this.f25290a;
                    PriorityQueue priorityQueue = asVar.f25304c;
                    ai aiVar2 = aiVar;
                    priorityQueue.offer(aiVar2);
                    asVar.f25305d.c();
                    if (asVar.f25304c.peek() == aiVar2) {
                        asVar.c(jA);
                    }
                }
            });
            anVarI = com.google.android.libraries.navigation.internal.ya.an.i(aiVar);
        }
        if (anVarI.g()) {
            com.google.android.libraries.navigation.internal.xw.c.c(bhVar, new ar(this, anVarI), this.f25302a);
        }
    }

    public final void b(final com.google.android.libraries.navigation.internal.ya.an anVar) {
        if (anVar.g()) {
            this.f25303b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.gw.an
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25294a.f25304c.remove(anVar.c());
                }
            });
        }
    }

    public final void c(long j7) {
        bj bjVar = this.f25307f;
        if (bjVar != null) {
            bjVar.cancel(true);
        }
        this.f25307f = this.f25302a.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.gw.ap
            @Override // java.lang.Runnable
            public final void run() {
                final as asVar = this.f25296a;
                asVar.f25303b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.gw.am
                    @Override // java.lang.Runnable
                    public final void run() {
                        ai aiVar;
                        final as asVar2 = asVar;
                        if (asVar2.f25304c.isEmpty()) {
                            asVar2.f25307f = null;
                            return;
                        }
                        ai aiVar2 = (ai) asVar2.f25304c.peek();
                        if (aiVar2 == null) {
                            return;
                        }
                        com.google.android.libraries.navigation.internal.mb.b bVar = asVar2.f25305d;
                        final long j8 = aiVar2.f25289a;
                        long jC = bVar.c();
                        if (j8 <= jC) {
                            long j9 = j8;
                            while (j9 <= jC) {
                                asVar2.f25304c.poll();
                                if (asVar2.f25304c.isEmpty() || (aiVar = (ai) asVar2.f25304c.peek()) == null) {
                                    break;
                                } else {
                                    j9 = aiVar.f25289a;
                                }
                            }
                            asVar2.f25302a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.gw.aq
                                @Override // java.lang.Runnable
                                public final void run() {
                                    asVar2.f25306e.c();
                                }
                            });
                            j8 = j9;
                        }
                        if (asVar2.f25304c.isEmpty()) {
                            return;
                        }
                        asVar2.c(j8 - jC);
                    }
                });
            }
        }, j7, TimeUnit.MILLISECONDS);
    }
}
