package com.google.android.libraries.navigation.internal.uk;

import com.google.android.libraries.navigation.internal.abd.fc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bt;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.hi.t;
import com.google.android.libraries.navigation.internal.hi.y;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f37567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f37568b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ScheduledFuture f37569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f37570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f37571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final bl f37572f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f37573g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f37574h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f37575i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final PriorityQueue f37576j;

    public e(com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.gk.d dVar2, bl blVar) {
        PriorityQueue priorityQueue = new PriorityQueue();
        this.f37576j = priorityQueue;
        this.f37569c = null;
        fc fcVarE = dVar2.u().e();
        this.f37567a = bVar;
        this.f37571e = eVar;
        this.f37570d = dVar;
        long j7 = fcVarE.f10339c;
        this.f37574h = j7;
        this.f37575i = fcVarE.f10340d;
        this.f37572f = blVar;
        long j8 = fcVarE.f10338b;
        if (j8 >= j7) {
            this.f37573g = j8;
        } else {
            this.f37573g = j7;
        }
        t tVar = y.bJ;
        com.google.android.libraries.navigation.internal.uo.b bVar2 = com.google.android.libraries.navigation.internal.uo.b.f37648a;
        com.google.android.libraries.navigation.internal.uo.b bVar3 = (com.google.android.libraries.navigation.internal.uo.b) dVar.f(tVar, (dg) bVar2.H(7), bVar2);
        priorityQueue.clear();
        priorityQueue.addAll(bVar3.f37650b);
        while (this.f37576j.size() > this.f37575i) {
            this.f37576j.poll();
        }
        long jC = this.f37567a.c();
        Iterator it = this.f37576j.iterator();
        if (!it.hasNext() || jC >= ((Long) it.next()).longValue()) {
            a(jC);
        } else {
            this.f37576j.clear();
        }
    }

    private final synchronized long c(long j7) {
        Iterator it = this.f37576j.iterator();
        while (this.f37576j.size() >= this.f37575i) {
            long jLongValue = (((Long) it.next()).longValue() + this.f37573g) - j7;
            if (jLongValue > 0) {
                return jLongValue;
            }
            it.remove();
        }
        return 0L;
    }

    public final synchronized void a(long j7) {
        try {
            long jC = c(j7);
            boolean z6 = jC > 0;
            if (z6 == this.f37568b) {
                if (!z6) {
                }
            }
            this.f37568b = z6;
            this.f37571e.a(new com.google.android.libraries.navigation.internal.ul.c(z6));
            if (z6) {
                ScheduledFuture scheduledFuture = this.f37569c;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.f37569c = this.f37572f.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.uk.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        e eVar = this.f37566a;
                        eVar.f37569c = null;
                        eVar.a(eVar.f37567a.c());
                    }
                }, jC, TimeUnit.MILLISECONDS);
                return;
            }
            Iterator it = this.f37576j.iterator();
            while (it.hasNext() && j7 >= ((Long) it.next()).longValue() + this.f37574h) {
                it.remove();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean b() {
        long jC = this.f37567a.c();
        if (c(jC) > 0) {
            return false;
        }
        this.f37576j.add(Long.valueOf(jC));
        a(jC);
        com.google.android.libraries.navigation.internal.hi.d dVar = this.f37570d;
        t tVar = y.bJ;
        com.google.android.libraries.navigation.internal.uo.a aVar = (com.google.android.libraries.navigation.internal.uo.a) com.google.android.libraries.navigation.internal.uo.b.f37648a.q();
        PriorityQueue priorityQueue = this.f37576j;
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        com.google.android.libraries.navigation.internal.uo.b bVar = (com.google.android.libraries.navigation.internal.uo.b) aVar.f15117b;
        bt btVar = bVar.f37650b;
        if (!btVar.c()) {
            bVar.f37650b = bi.x(btVar);
        }
        com.google.android.libraries.navigation.internal.adh.b.n(priorityQueue, bVar.f37650b);
        dVar.r(tVar, aVar.v());
        return true;
    }
}
