package com.google.android.libraries.navigation.internal.yb;

import com.google.android.libraries.navigation.internal.ze.ci;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
final class ao extends ReentrantLock {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final bi f39590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile int f39591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f39592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f39593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f39594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile AtomicReferenceArray f39595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final long f39596g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final ReferenceQueue f39597h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final ReferenceQueue f39598i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Queue f39599j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final AtomicInteger f39600k = new AtomicInteger();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final Queue f39601l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final Queue f39602m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final a f39603n;

    public ao(bi biVar, int i7, long j7, a aVar) {
        this.f39590a = biVar;
        this.f39596g = j7;
        com.google.android.libraries.navigation.internal.ya.ar.q(aVar);
        this.f39603n = aVar;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(i7);
        this.f39594e = (atomicReferenceArray.length() * 3) / 4;
        if (!biVar.h()) {
            int i8 = this.f39594e;
            if (i8 == j7) {
                this.f39594e = i8 + 1;
            }
        }
        this.f39595f = atomicReferenceArray;
        this.f39597h = biVar.o() ? new ReferenceQueue() : null;
        this.f39598i = biVar.p() ? new ReferenceQueue() : null;
        this.f39599j = biVar.n() ? new ConcurrentLinkedQueue() : bi.f39652c;
        this.f39601l = biVar.k() ? new bg() : bi.f39652c;
        this.f39602m = biVar.n() ? new t() : bi.f39652c;
    }

    static final Object A(Object obj) {
        return obj;
    }

    final bj a(bj bjVar, bj bjVar2) {
        Object objJ = bjVar.j();
        if (objJ == null) {
            return null;
        }
        ax axVarD = bjVar.d();
        Object obj = axVarD.get();
        if (obj == null && axVarD.f()) {
            return null;
        }
        bj bjVarA = this.f39590a.f39668r.a(this, bjVar, bjVar2, objJ);
        bjVarA.p(axVarD.b(this.f39598i, obj, bjVarA));
        return bjVarA;
    }

    final bj b(Object obj, int i7) {
        AtomicReferenceArray atomicReferenceArray = this.f39595f;
        for (bj bjVarE = (bj) atomicReferenceArray.get((atomicReferenceArray.length() - 1) & i7); bjVarE != null; bjVarE = bjVarE.e()) {
            if (bjVarE.a() == i7) {
                Object objJ = bjVarE.j();
                if (objJ == null) {
                    w();
                } else if (this.f39590a.f39658h.d(obj, objJ)) {
                    return bjVarE;
                }
            }
        }
        return null;
    }

    final bj c(Object obj, int i7, long j7) {
        bj bjVarB = b(obj, i7);
        if (bjVarB == null) {
            return null;
        }
        if (!this.f39590a.l(bjVarB, j7)) {
            return bjVarB;
        }
        x(j7);
        return null;
    }

    final bj d(Object obj, int i7, bj bjVar) {
        aa aaVar = this.f39590a.f39668r;
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        return aaVar.b(this, obj, i7, bjVar);
    }

    final bj e(bj bjVar, bj bjVar2) {
        int i7 = this.f39591b;
        bj bjVarE = bjVar2.e();
        while (bjVar != bjVar2) {
            bj bjVarA = a(bjVar, bjVarE);
            if (bjVarA != null) {
                bjVarE = bjVarA;
            } else {
                s(bjVar);
                i7--;
            }
            bjVar = bjVar.e();
        }
        this.f39591b = i7;
        return bjVarE;
    }

    final bj f(bj bjVar, bj bjVar2, Object obj, int i7, Object obj2, ax axVar, bk bkVar) {
        z(obj, obj2, axVar.a(), bkVar);
        this.f39601l.remove(bjVar2);
        this.f39602m.remove(bjVar2);
        if (!axVar.g()) {
            return e(bjVar, bjVar2);
        }
        axVar.e(null);
        return bjVar;
    }

    final Object g(Object obj, int i7, ai aiVar, com.google.android.libraries.navigation.internal.ze.bh bhVar) throws Throwable {
        Object obj2 = null;
        try {
            Object objA = ci.a(bhVar);
            try {
                if (objA == null) {
                    throw new i(com.google.android.libraries.navigation.internal.b.b.e(obj, "CacheLoader returned null for key ", FileUtils.FILE_EXTENSION_SEPARATOR));
                }
                a aVar = this.f39603n;
                aiVar.h();
                aVar.d();
                lock();
                try {
                    long jA = this.f39590a.f39667q.a();
                    t(jA);
                    int i8 = this.f39591b + 1;
                    if (i8 > this.f39594e) {
                        n();
                        i8 = this.f39591b + 1;
                    }
                    AtomicReferenceArray atomicReferenceArray = this.f39595f;
                    int length = i7 & (atomicReferenceArray.length() - 1);
                    bj bjVar = (bj) atomicReferenceArray.get(length);
                    for (bj bjVarE = bjVar; bjVarE != null; bjVarE = bjVarE.e()) {
                        Object objJ = bjVarE.j();
                        if (bjVarE.a() == i7 && objJ != null && this.f39590a.f39658h.d(obj, objJ)) {
                            ax axVarD = bjVarE.d();
                            Object obj3 = axVarD.get();
                            if (aiVar != axVarD) {
                                if (obj3 != null || axVarD == bi.f39651b) {
                                    z(obj, objA, 0, bk.REPLACED);
                                    unlock();
                                }
                                return objA;
                            }
                            obj2 = obj3;
                            this.f39593d++;
                            if (aiVar.f()) {
                                z(obj, obj2, aiVar.a(), obj2 == null ? bk.COLLECTED : bk.REPLACED);
                                i8--;
                            }
                            v(bjVarE, obj, objA, jA);
                            this.f39591b = i8;
                            m(bjVarE);
                            unlock();
                            return objA;
                        }
                    }
                    this.f39593d++;
                    bj bjVarD = d(obj, i7, bjVar);
                    v(bjVarD, obj, objA, jA);
                    atomicReferenceArray.set(length, bjVarD);
                    this.f39591b = i8;
                    m(bjVarD);
                    unlock();
                    return objA;
                } finally {
                    unlock();
                    u();
                }
            } catch (Throwable th) {
                th = th;
                obj2 = objA;
                if (obj2 == null) {
                    a aVar2 = this.f39603n;
                    aiVar.h();
                    aVar2.c();
                    lock();
                    try {
                        AtomicReferenceArray atomicReferenceArray2 = this.f39595f;
                        int length2 = (atomicReferenceArray2.length() - 1) & i7;
                        bj bjVar2 = (bj) atomicReferenceArray2.get(length2);
                        for (bj bjVarE2 = bjVar2; bjVarE2 != null; bjVarE2 = bjVarE2.e()) {
                            Object objJ2 = bjVarE2.j();
                            if (bjVarE2.a() == i7 && objJ2 != null && this.f39590a.f39658h.d(obj, objJ2)) {
                                if (bjVarE2.d() != aiVar) {
                                    break;
                                }
                                if (!aiVar.f()) {
                                    atomicReferenceArray2.set(length2, e(bjVar2, bjVarE2));
                                    break;
                                }
                                bjVarE2.p(aiVar.f39570a);
                                break;
                            }
                        }
                    } finally {
                        unlock();
                        u();
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    final Object h(bj bjVar, long j7) {
        if (bjVar.j() == null) {
            w();
            return null;
        }
        Object obj = bjVar.d().get();
        if (obj == null) {
            w();
            return null;
        }
        if (!this.f39590a.l(bjVar, j7)) {
            return obj;
        }
        x(j7);
        return null;
    }

    final Object i(Object obj, int i7, Object obj2, boolean z6) {
        Object obj3;
        int i8;
        lock();
        try {
            long jA = this.f39590a.f39667q.a();
            t(jA);
            if (this.f39591b + 1 > this.f39594e) {
                n();
            }
            AtomicReferenceArray atomicReferenceArray = this.f39595f;
            int length = i7 & (atomicReferenceArray.length() - 1);
            bj bjVar = (bj) atomicReferenceArray.get(length);
            bj bjVarE = bjVar;
            while (true) {
                obj3 = null;
                if (bjVarE == null) {
                    this.f39593d++;
                    bj bjVarD = d(obj, i7, bjVar);
                    v(bjVarD, obj, obj2, jA);
                    atomicReferenceArray.set(length, bjVarD);
                    this.f39591b++;
                    m(bjVarD);
                    break;
                }
                Object objJ = bjVarE.j();
                if (bjVarE.a() == i7 && objJ != null && this.f39590a.f39658h.d(obj, objJ)) {
                    ax axVarD = bjVarE.d();
                    Object obj4 = axVarD.get();
                    if (obj4 != null) {
                        if (z6) {
                            q(bjVarE, jA);
                        } else {
                            this.f39593d++;
                            z(obj, obj4, axVarD.a(), bk.REPLACED);
                            v(bjVarE, obj, obj2, jA);
                            m(bjVarE);
                        }
                        obj3 = obj4;
                        break;
                    }
                    this.f39593d++;
                    if (axVarD.f()) {
                        z(obj, null, axVarD.a(), bk.COLLECTED);
                        v(bjVarE, obj, obj2, jA);
                        i8 = this.f39591b;
                    } else {
                        v(bjVarE, obj, obj2, jA);
                        i8 = this.f39591b + 1;
                    }
                    this.f39591b = i8;
                    m(bjVarE);
                    break;
                }
                bjVarE = bjVarE.e();
            }
            return obj3;
        } finally {
            unlock();
            u();
        }
    }

    final Object j(bj bjVar, Object obj, ax axVar) throws ExecutionException {
        if (!axVar.g()) {
            throw new AssertionError();
        }
        com.google.android.libraries.navigation.internal.ya.ar.o(!Thread.holdsLock(bjVar), "Recursive load of: %s", obj);
        try {
            Object objD = axVar.d();
            if (objD == null) {
                throw new i(com.google.android.libraries.navigation.internal.b.b.e(obj, "CacheLoader returned null for key ", FileUtils.FILE_EXTENSION_SEPARATOR));
            }
            r(bjVar, this.f39590a.f39667q.a());
            this.f39603n.e();
            return objD;
        } catch (Throwable th) {
            this.f39603n.e();
            throw th;
        }
    }

    final void k() {
        while (true) {
            bj bjVar = (bj) this.f39599j.poll();
            if (bjVar == null) {
                return;
            }
            if (this.f39602m.contains(bjVar)) {
                this.f39602m.add(bjVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00f4 A[EDGE_INSN: B:39:0x00f4->B:50:0x0113 BREAK  A[LOOP:3: B:28:0x00b3->B:45:0x0104]] */
    final void l() {
        int i7 = 0;
        if (this.f39590a.o()) {
            int i8 = 0;
            do {
                Object objPoll = this.f39597h.poll();
                if (objPoll == null) {
                    break;
                }
                bi biVar = this.f39590a;
                bj bjVar = (bj) objPoll;
                int iA = bjVar.a();
                ao aoVarB = biVar.b(iA);
                aoVarB.lock();
                try {
                    AtomicReferenceArray atomicReferenceArray = aoVarB.f39595f;
                    int length = iA & (atomicReferenceArray.length() - 1);
                    bj bjVar2 = (bj) atomicReferenceArray.get(length);
                    for (bj bjVarE = bjVar2; bjVarE != null; bjVarE = bjVarE.e()) {
                        if (bjVarE == bjVar) {
                            aoVarB.f39593d++;
                            bj bjVarF = aoVarB.f(bjVar2, bjVarE, bjVarE.j(), iA, bjVarE.d().get(), bjVarE.d(), bk.COLLECTED);
                            int i9 = aoVarB.f39591b - 1;
                            atomicReferenceArray.set(length, bjVarF);
                            aoVarB.f39591b = i9;
                            break;
                        }
                    }
                    aoVarB.unlock();
                    aoVarB.u();
                    i8++;
                } catch (Throwable th) {
                    aoVarB.unlock();
                    aoVarB.u();
                    throw th;
                }
            } while (i8 != 16);
        }
        if (this.f39590a.p()) {
            do {
                Object objPoll2 = this.f39598i.poll();
                if (objPoll2 == null) {
                    return;
                }
                bi biVar2 = this.f39590a;
                ax axVar = (ax) objPoll2;
                bj bjVarC = axVar.c();
                int iA2 = bjVarC.a();
                ao aoVarB2 = biVar2.b(iA2);
                Object objJ = bjVarC.j();
                aoVarB2.lock();
                try {
                    AtomicReferenceArray atomicReferenceArray2 = aoVarB2.f39595f;
                    int length2 = iA2 & (atomicReferenceArray2.length() - 1);
                    bj bjVar3 = (bj) atomicReferenceArray2.get(length2);
                    bj bjVarE2 = bjVar3;
                    while (true) {
                        if (bjVarE2 == null) {
                            aoVarB2.unlock();
                            if (!aoVarB2.isHeldByCurrentThread()) {
                                aoVarB2.u();
                                break;
                            }
                            break;
                        }
                        Object objJ2 = bjVarE2.j();
                        if (bjVarE2.a() == iA2 && objJ2 != null && aoVarB2.f39590a.f39658h.d(objJ, objJ2)) {
                            if (bjVarE2.d() != axVar) {
                                aoVarB2.unlock();
                                if (!aoVarB2.isHeldByCurrentThread()) {
                                    aoVarB2.u();
                                    break;
                                }
                                break;
                            }
                            aoVarB2.f39593d++;
                            bj bjVarF2 = aoVarB2.f(bjVar3, bjVarE2, objJ2, iA2, axVar.get(), axVar, bk.COLLECTED);
                            int i10 = aoVarB2.f39591b - 1;
                            atomicReferenceArray2.set(length2, bjVarF2);
                            aoVarB2.f39591b = i10;
                            aoVarB2.unlock();
                            if (!aoVarB2.isHeldByCurrentThread()) {
                                aoVarB2.u();
                                break;
                            }
                            break;
                        }
                        bjVarE2 = bjVarE2.e();
                    }
                    i7++;
                } catch (Throwable th2) {
                    aoVarB2.unlock();
                    if (!aoVarB2.isHeldByCurrentThread()) {
                        aoVarB2.u();
                    }
                    throw th2;
                }
            } while (i7 != 16);
        }
    }

    final void m(bj bjVar) {
        bj bjVar2;
        if (this.f39590a.i()) {
            k();
            if (bjVar.d().a() > this.f39596g && !y(bjVar, bjVar.a(), bk.SIZE)) {
                throw new AssertionError();
            }
            while (this.f39592c > this.f39596g) {
                Iterator it = this.f39602m.iterator();
                do {
                    if (!it.hasNext()) {
                        throw new AssertionError();
                    }
                    bjVar2 = (bj) it.next();
                } while (bjVar2.d().a() <= 0);
                if (!y(bjVar2, bjVar2.a(), bk.SIZE)) {
                    throw new AssertionError();
                }
            }
        }
    }

    final void n() {
        AtomicReferenceArray atomicReferenceArray = this.f39595f;
        int length = atomicReferenceArray.length();
        if (length >= 1073741824) {
            return;
        }
        int i7 = this.f39591b;
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(length + length);
        this.f39594e = (atomicReferenceArray2.length() * 3) / 4;
        int length2 = atomicReferenceArray2.length() - 1;
        for (int i8 = 0; i8 < length; i8++) {
            bj bjVarE = (bj) atomicReferenceArray.get(i8);
            if (bjVarE != null) {
                bj bjVarE2 = bjVarE.e();
                int iA = bjVarE.a() & length2;
                if (bjVarE2 == null) {
                    atomicReferenceArray2.set(iA, bjVarE);
                } else {
                    bj bjVar = bjVarE;
                    while (bjVarE2 != null) {
                        int iA2 = bjVarE2.a() & length2;
                        int i9 = iA2 != iA ? iA2 : iA;
                        if (iA2 != iA) {
                            bjVar = bjVarE2;
                        }
                        bjVarE2 = bjVarE2.e();
                        iA = i9;
                    }
                    atomicReferenceArray2.set(iA, bjVar);
                    while (bjVarE != bjVar) {
                        int iA3 = bjVarE.a() & length2;
                        bj bjVarA = a(bjVarE, (bj) atomicReferenceArray2.get(iA3));
                        if (bjVarA != null) {
                            atomicReferenceArray2.set(iA3, bjVarA);
                        } else {
                            s(bjVarE);
                            i7--;
                        }
                        bjVarE = bjVarE.e();
                    }
                }
            }
        }
        this.f39595f = atomicReferenceArray2;
        this.f39591b = i7;
    }

    final void o(long j7) {
        bj bjVar;
        bj bjVar2;
        k();
        do {
            bjVar = (bj) this.f39601l.peek();
            if (bjVar == null || !this.f39590a.l(bjVar, j7)) {
                do {
                    bjVar2 = (bj) this.f39602m.peek();
                    if (bjVar2 == null || !this.f39590a.l(bjVar2, j7)) {
                        return;
                    }
                } while (y(bjVar2, bjVar2.a(), bk.EXPIRED));
                throw new AssertionError();
            }
        } while (y(bjVar, bjVar.a(), bk.EXPIRED));
        throw new AssertionError();
    }

    final void p() {
        if ((this.f39600k.incrementAndGet() & 63) == 0) {
            t(this.f39590a.f39667q.a());
            u();
        }
    }

    final void q(bj bjVar, long j7) {
        if (this.f39590a.j()) {
            bjVar.k(j7);
        }
        this.f39602m.add(bjVar);
    }

    final void r(bj bjVar, long j7) {
        if (this.f39590a.j()) {
            bjVar.k(j7);
        }
        this.f39599j.add(bjVar);
    }

    final void s(bj bjVar) {
        Object objJ = bjVar.j();
        bjVar.a();
        z(objJ, bjVar.d().get(), bjVar.d().a(), bk.COLLECTED);
        this.f39601l.remove(bjVar);
        this.f39602m.remove(bjVar);
    }

    final void t(long j7) {
        if (tryLock()) {
            try {
                l();
                o(j7);
                this.f39600k.set(0);
            } finally {
                unlock();
            }
        }
    }

    final void u() {
        if (isHeldByCurrentThread()) {
            return;
        }
        while (((bl) this.f39590a.f39666p.poll()) != null) {
        }
    }

    final void v(bj bjVar, Object obj, Object obj2, long j7) {
        ax auVar;
        bi biVar = this.f39590a;
        ax axVarD = bjVar.d();
        g gVar = biVar.f39673w;
        com.google.android.libraries.navigation.internal.ya.ar.l(true, "Weights must be non-negative");
        int iOrdinal = this.f39590a.f39661k.ordinal();
        if (iOrdinal == 0) {
            auVar = new au(obj2);
        } else if (iOrdinal == 1) {
            auVar = new ap(this.f39598i, obj2, bjVar);
        } else {
            if (iOrdinal != 2) {
                throw null;
            }
            auVar = new bc(this.f39598i, obj2, bjVar);
        }
        bjVar.p(auVar);
        k();
        this.f39592c++;
        if (this.f39590a.j()) {
            bjVar.k(j7);
        }
        if (this.f39590a.m()) {
            bjVar.q(j7);
        }
        this.f39602m.add(bjVar);
        this.f39601l.add(bjVar);
        axVarD.e(obj2);
    }

    final void w() {
        if (tryLock()) {
            try {
                l();
            } finally {
                unlock();
            }
        }
    }

    final void x(long j7) {
        if (tryLock()) {
            try {
                o(j7);
            } finally {
                unlock();
            }
        }
    }

    final boolean y(bj bjVar, int i7, bk bkVar) {
        AtomicReferenceArray atomicReferenceArray = this.f39595f;
        int length = (atomicReferenceArray.length() - 1) & i7;
        bj bjVar2 = (bj) atomicReferenceArray.get(length);
        for (bj bjVarE = bjVar2; bjVarE != null; bjVarE = bjVarE.e()) {
            if (bjVarE == bjVar) {
                this.f39593d++;
                bj bjVarF = f(bjVar2, bjVarE, bjVarE.j(), i7, bjVarE.d().get(), bjVarE.d(), bkVar);
                int i8 = this.f39591b - 1;
                atomicReferenceArray.set(length, bjVarF);
                this.f39591b = i8;
                return true;
            }
        }
        return false;
    }

    final void z(Object obj, Object obj2, int i7, bk bkVar) {
        this.f39592c -= (long) i7;
        int iOrdinal = bkVar.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 4) {
                throw null;
            }
            this.f39603n.a();
        }
        if (this.f39590a.f39666p != bi.f39652c) {
            this.f39590a.f39666p.offer(new bl(obj, obj2, bkVar));
        }
    }
}
