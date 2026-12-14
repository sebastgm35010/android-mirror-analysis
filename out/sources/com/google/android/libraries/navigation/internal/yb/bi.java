package com.google.android.libraries.navigation.internal.yb;

import com.google.android.libraries.navigation.internal.ya.bv;
import com.google.android.libraries.navigation.internal.ya.bz;
import com.google.android.libraries.navigation.internal.ze.ch;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
final class bi extends AbstractMap implements ConcurrentMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Logger f39650a = Logger.getLogger(bi.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final ax f39651b = new n();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Queue f39652c = new o();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f39653y = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f39654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f39655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final ao[] f39656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f39657g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ya.y f39658h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ya.y f39659i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final aq f39660j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final aq f39661k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final long f39662l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final long f39663m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final long f39664n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final long f39665o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final Queue f39666p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final bz f39667q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final aa f39668r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final j f39669s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Set f39670t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Collection f39671u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    Set f39672v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final g f39673w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final f f39674x;

    public bi(h hVar, j jVar) {
        long j7;
        int i7 = hVar.f39690e;
        this.f39657g = Math.min(i7 == -1 ? 4 : i7, 65536);
        aq aqVarD = hVar.d();
        this.f39660j = aqVarD;
        this.f39661k = hVar.e();
        this.f39658h = (com.google.android.libraries.navigation.internal.ya.y) com.google.android.libraries.navigation.internal.ya.al.c(hVar.f39698m, hVar.d().a());
        this.f39659i = (com.google.android.libraries.navigation.internal.ya.y) com.google.android.libraries.navigation.internal.ya.al.c(hVar.f39699n, hVar.e().a());
        if (hVar.f39695j == 0 || hVar.f39696k == 0) {
            j7 = 0;
        } else {
            j7 = hVar.f39702q == null ? hVar.f39691f : hVar.f39692g;
        }
        this.f39662l = j7;
        this.f39673w = (g) com.google.android.libraries.navigation.internal.ya.al.c(hVar.f39702q, g.INSTANCE);
        long j8 = hVar.f39696k;
        this.f39663m = j8 == -1 ? 0L : j8;
        long j9 = hVar.f39695j;
        this.f39664n = j9 == -1 ? 0L : j9;
        this.f39665o = 0L;
        f fVar = hVar.f39703r;
        f fVar2 = f.INSTANCE;
        f fVar3 = (f) com.google.android.libraries.navigation.internal.ya.al.c(fVar, fVar2);
        this.f39674x = fVar3;
        this.f39666p = fVar3 == fVar2 ? f39652c : new ConcurrentLinkedQueue();
        int i8 = 1;
        boolean z6 = m() || j();
        bz bzVar = hVar.f39700o;
        if (bzVar == null) {
            bzVar = z6 ? bz.f39521a : h.f39687b;
        }
        this.f39667q = bzVar;
        char c7 = (n() || j()) ? (char) 1 : (char) 0;
        boolean z7 = k() || m();
        aa aaVar = aa.f39548a;
        this.f39668r = aa.f39556i[(aqVarD != aq.WEAK ? (char) 0 : (char) 4) | c7 | (true != z7 ? 0 : 2)];
        this.f39669s = jVar;
        int iMin = Math.min(16, 1073741824);
        if (i() && !h()) {
            iMin = (int) Math.min(iMin, j7);
        }
        int i9 = 0;
        int i10 = 1;
        while (i10 < this.f39657g && (!i() || ((long) i10) * 20 <= this.f39662l)) {
            i9++;
            i10 += i10;
        }
        this.f39655e = 32 - i9;
        this.f39654d = i10 - 1;
        this.f39656f = new ao[i10];
        int i11 = iMin / i10;
        while (i8 < (i11 * i10 < iMin ? i11 + 1 : i11)) {
            i8 += i8;
        }
        if (i()) {
            long j10 = i10;
            long j11 = this.f39662l;
            long j12 = j11 % j10;
            long j13 = (j11 / j10) + 1;
            int i12 = 0;
            while (true) {
                ao[] aoVarArr = this.f39656f;
                if (i12 >= aoVarArr.length) {
                    return;
                }
                if (i12 == j12) {
                    j13--;
                }
                long j14 = j13;
                aoVarArr[i12] = new ao(this, i8, j14, (a) ((bv) hVar.f39701p).f39519a);
                i12++;
                j13 = j14;
            }
        } else {
            int i13 = 0;
            while (true) {
                ao[] aoVarArr2 = this.f39656f;
                if (i13 >= aoVarArr2.length) {
                    return;
                }
                aoVarArr2[i13] = new ao(this, i8, -1L, (a) ((bv) hVar.f39701p).f39519a);
                i13++;
            }
        }
    }

    static void d(bj bjVar, bj bjVar2) {
        bjVar.l(bjVar2);
        bjVar2.n(bjVar);
    }

    static void e(bj bjVar, bj bjVar2) {
        bjVar.m(bjVar2);
        bjVar2.o(bjVar);
    }

    static void f(bj bjVar) {
        an anVar = an.INSTANCE;
        bjVar.l(anVar);
        bjVar.n(anVar);
    }

    static void g(bj bjVar) {
        an anVar = an.INSTANCE;
        bjVar.m(anVar);
        bjVar.o(anVar);
    }

    final int a(Object obj) {
        int iC = this.f39658h.c(obj);
        int i7 = iC + ((iC << 15) ^ (-12931));
        int i8 = i7 ^ (i7 >>> 10);
        int i9 = i8 + (i8 << 3);
        int i10 = i9 ^ (i9 >>> 6);
        int i11 = i10 + (i10 << 2) + (i10 << 14);
        return i11 ^ (i11 >>> 16);
    }

    final ao b(int i7) {
        return this.f39656f[(i7 >>> this.f39655e) & this.f39654d];
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0051 A[Catch: all -> 0x003b, ExecutionException -> 0x003e, TRY_LEAVE, TryCatch #3 {ExecutionException -> 0x003e, blocks: (B:3:0x0015, B:5:0x0019, B:7:0x001f, B:9:0x002d, B:14:0x0041, B:16:0x004b, B:17:0x0051, B:49:0x00f8, B:55:0x010c, B:63:0x011c, B:61:0x0116, B:62:0x011b, B:40:0x00d2, B:66:0x0124, B:67:0x012a), top: B:84:0x0015, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0076 A[Catch: all -> 0x00a8, TryCatch #2 {all -> 0x00a8, blocks: (B:18:0x0054, B:21:0x0076, B:24:0x0082, B:26:0x008c, B:45:0x00e3, B:47:0x00ea, B:48:0x00f5, B:29:0x0098, B:31:0x009e, B:37:0x00bc, B:34:0x00ab, B:36:0x00b3, B:39:0x00ca, B:42:0x00da), top: B:83:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e3 A[Catch: all -> 0x00a8, TryCatch #2 {all -> 0x00a8, blocks: (B:18:0x0054, B:21:0x0076, B:24:0x0082, B:26:0x008c, B:45:0x00e3, B:47:0x00ea, B:48:0x00f5, B:29:0x0098, B:31:0x009e, B:37:0x00bc, B:34:0x00ab, B:36:0x00b3, B:39:0x00ca, B:42:0x00da), top: B:83:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ea A[Catch: all -> 0x00a8, TryCatch #2 {all -> 0x00a8, blocks: (B:18:0x0054, B:21:0x0076, B:24:0x0082, B:26:0x008c, B:45:0x00e3, B:47:0x00ea, B:48:0x00f5, B:29:0x0098, B:31:0x009e, B:37:0x00bc, B:34:0x00ab, B:36:0x00b3, B:39:0x00ca, B:42:0x00da), top: B:83:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f5 A[Catch: all -> 0x00a8, TRY_LEAVE, TryCatch #2 {all -> 0x00a8, blocks: (B:18:0x0054, B:21:0x0076, B:24:0x0082, B:26:0x008c, B:45:0x00e3, B:47:0x00ea, B:48:0x00f5, B:29:0x0098, B:31:0x009e, B:37:0x00bc, B:34:0x00ab, B:36:0x00b3, B:39:0x00ca, B:42:0x00da), top: B:83:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0101  */
    /* JADX WARN: Code duplicated, block: B:63:0x011c A[Catch: all -> 0x003b, ExecutionException -> 0x003e, TRY_LEAVE, TryCatch #3 {ExecutionException -> 0x003e, blocks: (B:3:0x0015, B:5:0x0019, B:7:0x001f, B:9:0x002d, B:14:0x0041, B:16:0x004b, B:17:0x0051, B:49:0x00f8, B:55:0x010c, B:63:0x011c, B:61:0x0116, B:62:0x011b, B:40:0x00d2, B:66:0x0124, B:67:0x012a), top: B:84:0x0015, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00df A[SYNTHETIC] */
    final Object c(Object obj, j jVar) throws ExecutionException {
        AtomicReferenceArray atomicReferenceArray;
        int length;
        bj bjVar;
        bj bjVarD;
        ai aiVar;
        ax axVarD;
        boolean z6;
        Object objG;
        bj bjVarB;
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        int iA = a(obj);
        ao aoVarB = b(iA);
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        com.google.android.libraries.navigation.internal.ya.ar.q(jVar);
        try {
            try {
                if (aoVarB.f39591b == 0 || (bjVarB = aoVarB.b(obj, iA)) == null) {
                    aoVarB.lock();
                    try {
                        long jA = aoVarB.f39590a.f39667q.a();
                        aoVarB.t(jA);
                        int i7 = aoVarB.f39591b - 1;
                        atomicReferenceArray = aoVarB.f39595f;
                        length = (atomicReferenceArray.length() - 1) & iA;
                        bjVar = (bj) atomicReferenceArray.get(length);
                        bjVarD = bjVar;
                        while (true) {
                            aiVar = null;
                            if (bjVarD != null) {
                                Object objJ = bjVarD.j();
                                if (bjVarD.a() == iA || objJ == null || !aoVarB.f39590a.f39658h.d(obj, objJ)) {
                                    bjVarD = bjVarD.e();
                                } else {
                                    axVarD = bjVarD.d();
                                    if (axVarD.g()) {
                                        z6 = false;
                                        break;
                                    }
                                    Object obj2 = axVarD.get();
                                    if (obj2 == null) {
                                        aoVarB.z(objJ, null, axVarD.a(), bk.COLLECTED);
                                    } else if (aoVarB.f39590a.l(bjVarD, jA)) {
                                        aoVarB.z(objJ, obj2, axVarD.a(), bk.EXPIRED);
                                    } else {
                                        aoVarB.q(bjVarD, jA);
                                        aoVarB.f39603n.b();
                                        aoVarB.unlock();
                                        aoVarB.u();
                                        objG = obj2;
                                    }
                                    aoVarB.f39601l.remove(bjVarD);
                                    aoVarB.f39602m.remove(bjVarD);
                                    aoVarB.f39591b = i7;
                                }
                            } else {
                                axVarD = null;
                            }
                            z6 = true;
                            break;
                        }
                        if (z6) {
                            aiVar = new ai();
                            if (bjVarD == null) {
                                bjVarD = aoVarB.d(obj, iA, bjVar);
                                bjVarD.p(aiVar);
                                atomicReferenceArray.set(length, bjVarD);
                            } else {
                                bjVarD.p(aiVar);
                            }
                        }
                        aoVarB.unlock();
                        aoVarB.u();
                        if (z6) {
                            try {
                                synchronized (bjVarD) {
                                    objG = aoVarB.g(obj, iA, aiVar, aiVar.i(obj, jVar));
                                }
                                aoVarB.f39603n.e();
                            } catch (Throwable th) {
                                aoVarB.f39603n.e();
                                throw th;
                            }
                        } else {
                            objG = aoVarB.j(bjVarD, obj, axVarD);
                        }
                    } catch (Throwable th2) {
                        aoVarB.unlock();
                        aoVarB.u();
                        throw th2;
                    }
                } else {
                    long jA2 = aoVarB.f39590a.f39667q.a();
                    Object objH = aoVarB.h(bjVarB, jA2);
                    if (objH != null) {
                        aoVarB.r(bjVarB, jA2);
                        aoVarB.f39603n.b();
                        objG = ao.A(objH);
                    } else {
                        ax axVarD2 = bjVarB.d();
                        if (axVarD2.g()) {
                            objG = aoVarB.j(bjVarB, obj, axVarD2);
                        } else {
                            aoVarB.lock();
                            long jA3 = aoVarB.f39590a.f39667q.a();
                            aoVarB.t(jA3);
                            int i8 = aoVarB.f39591b - 1;
                            atomicReferenceArray = aoVarB.f39595f;
                            length = (atomicReferenceArray.length() - 1) & iA;
                            bjVar = (bj) atomicReferenceArray.get(length);
                            bjVarD = bjVar;
                            while (true) {
                                aiVar = null;
                                if (bjVarD != null) {
                                    Object objJ2 = bjVarD.j();
                                    if (bjVarD.a() == iA) {
                                    }
                                    bjVarD = bjVarD.e();
                                } else {
                                    axVarD = null;
                                }
                                z6 = true;
                                break;
                            }
                            if (z6) {
                                aiVar = new ai();
                                if (bjVarD == null) {
                                    bjVarD = aoVarB.d(obj, iA, bjVar);
                                    bjVarD.p(aiVar);
                                    atomicReferenceArray.set(length, bjVarD);
                                } else {
                                    bjVarD.p(aiVar);
                                }
                            }
                            aoVarB.unlock();
                            aoVarB.u();
                            if (z6) {
                                synchronized (bjVarD) {
                                    objG = aoVarB.g(obj, iA, aiVar, aiVar.i(obj, jVar));
                                    aoVarB.f39603n.e();
                                }
                            } else {
                                objG = aoVarB.j(bjVarD, obj, axVarD);
                            }
                        }
                    }
                }
                aoVarB.p();
                return objG;
            } catch (ExecutionException e7) {
                Throwable cause = e7.getCause();
                if (cause instanceof Error) {
                    throw new com.google.android.libraries.navigation.internal.ze.ad((Error) cause);
                }
                if (cause instanceof RuntimeException) {
                    throw new ch(cause);
                }
                throw e7;
            }
        } catch (Throwable th3) {
            aoVarB.p();
            throw th3;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        for (ao aoVar : this.f39656f) {
            if (aoVar.f39591b != 0) {
                aoVar.lock();
                try {
                    aoVar.t(aoVar.f39590a.f39667q.a());
                    AtomicReferenceArray atomicReferenceArray = aoVar.f39595f;
                    for (int i7 = 0; i7 < atomicReferenceArray.length(); i7++) {
                        for (bj bjVarE = (bj) atomicReferenceArray.get(i7); bjVarE != null; bjVarE = bjVarE.e()) {
                            if (bjVarE.d().f()) {
                                Object objJ = bjVarE.j();
                                Object obj = bjVarE.d().get();
                                bk bkVar = (objJ == null || obj == null) ? bk.COLLECTED : bk.EXPLICIT;
                                bjVarE.a();
                                aoVar.z(objJ, obj, bjVarE.d().a(), bkVar);
                            }
                        }
                    }
                    for (int i8 = 0; i8 < atomicReferenceArray.length(); i8++) {
                        atomicReferenceArray.set(i8, null);
                    }
                    if (aoVar.f39590a.o()) {
                        while (aoVar.f39597h.poll() != null) {
                        }
                    }
                    if (aoVar.f39590a.p()) {
                        while (aoVar.f39598i.poll() != null) {
                        }
                    }
                    aoVar.f39601l.clear();
                    aoVar.f39602m.clear();
                    aoVar.f39600k.set(0);
                    aoVar.f39593d++;
                    aoVar.f39591b = 0;
                    aoVar.unlock();
                    aoVar.u();
                } catch (Throwable th) {
                    aoVar.unlock();
                    aoVar.u();
                    throw th;
                }
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        bj bjVarC;
        boolean z6 = false;
        if (obj == null) {
            return false;
        }
        int iA = a(obj);
        ao aoVarB = b(iA);
        try {
            if (aoVarB.f39591b != 0 && (bjVarC = aoVarB.c(obj, iA, aoVarB.f39590a.f39667q.a())) != null && bjVarC.d().get() != null) {
                z6 = true;
            }
            return z6;
        } finally {
            aoVarB.p();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.util.concurrent.atomic.AtomicReferenceArray] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        boolean z6 = false;
        if (obj == null) {
            return false;
        }
        bz bzVar = this.f39667q;
        ao[] aoVarArr = this.f39656f;
        long jA = bzVar.a();
        long j7 = -1;
        int i7 = 0;
        while (i7 < 3) {
            int length = aoVarArr.length;
            long j8 = 0;
            for (?? r12 = z6; r12 < length; r12++) {
                ao aoVar = aoVarArr[r12];
                int i8 = aoVar.f39591b;
                ?? r14 = aoVar.f39595f;
                for (?? r15 = z6; r15 < r14.length(); r15++) {
                    bj bjVarE = (bj) r14.get(r15);
                    while (true) {
                        ao[] aoVarArr2 = aoVarArr;
                        if (bjVarE != null) {
                            Object objH = aoVar.h(bjVarE, jA);
                            long j9 = jA;
                            if (objH != null && this.f39659i.d(obj, objH)) {
                                return true;
                            }
                            bjVarE = bjVarE.e();
                            aoVarArr = aoVarArr2;
                            jA = j9;
                        }
                    }
                }
                j8 += (long) aoVar.f39593d;
                aoVarArr = aoVarArr;
                jA = jA;
                z6 = false;
            }
            ao[] aoVarArr3 = aoVarArr;
            long j10 = jA;
            if (j8 == j7) {
                return false;
            }
            i7++;
            j7 = j8;
            aoVarArr = aoVarArr3;
            jA = j10;
            z6 = false;
        }
        return z6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f39672v;
        if (set != null) {
            return set;
        }
        ac acVar = new ac(this);
        this.f39672v = acVar;
        return acVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        long jA;
        bj bjVarC;
        Object objA = null;
        if (obj == null) {
            return null;
        }
        int iA = a(obj);
        ao aoVarB = b(iA);
        try {
            if (aoVarB.f39591b != 0 && (bjVarC = aoVarB.c(obj, iA, (jA = aoVarB.f39590a.f39667q.a()))) != null) {
                Object obj2 = bjVarC.d().get();
                if (obj2 != null) {
                    aoVarB.r(bjVarC, jA);
                    bjVarC.j();
                    j jVar = aoVarB.f39590a.f39669s;
                    objA = ao.A(obj2);
                } else {
                    aoVarB.w();
                }
            }
            return objA;
        } finally {
            aoVarB.p();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    final boolean h() {
        return this.f39673w != g.INSTANCE;
    }

    final boolean i() {
        return this.f39662l >= 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        ao[] aoVarArr = this.f39656f;
        long j7 = 0;
        for (ao aoVar : aoVarArr) {
            if (aoVar.f39591b != 0) {
                return false;
            }
            j7 += (long) aoVar.f39593d;
        }
        if (j7 == 0) {
            return true;
        }
        for (ao aoVar2 : aoVarArr) {
            if (aoVar2.f39591b != 0) {
                return false;
            }
            j7 -= (long) aoVar2.f39593d;
        }
        return j7 == 0;
    }

    final boolean j() {
        return this.f39663m > 0;
    }

    final boolean k() {
        return this.f39664n > 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.f39670t;
        if (set != null) {
            return set;
        }
        af afVar = new af(this);
        this.f39670t = afVar;
        return afVar;
    }

    final boolean l(bj bjVar, long j7) {
        com.google.android.libraries.navigation.internal.ya.ar.q(bjVar);
        if (!j() || j7 - bjVar.b() < this.f39663m) {
            return k() && j7 - bjVar.c() >= this.f39664n;
        }
        return true;
    }

    final boolean m() {
        return k();
    }

    final boolean n() {
        return j() || i();
    }

    final boolean o() {
        return this.f39660j != aq.STRONG;
    }

    final boolean p() {
        return this.f39661k != aq.STRONG;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        com.google.android.libraries.navigation.internal.ya.ar.q(obj2);
        int iA = a(obj);
        return b(iA).i(obj, iA, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object putIfAbsent(Object obj, Object obj2) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        com.google.android.libraries.navigation.internal.ya.ar.q(obj2);
        int iA = a(obj);
        return b(iA).i(obj, iA, obj2, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        bk bkVar;
        Object obj2 = null;
        if (obj == null) {
            return null;
        }
        int iA = a(obj);
        ao aoVarB = b(iA);
        aoVarB.lock();
        try {
            aoVarB.t(aoVarB.f39590a.f39667q.a());
            AtomicReferenceArray atomicReferenceArray = aoVarB.f39595f;
            int length = iA & (atomicReferenceArray.length() - 1);
            bj bjVar = (bj) atomicReferenceArray.get(length);
            for (bj bjVarE = bjVar; bjVarE != null; bjVarE = bjVarE.e()) {
                Object objJ = bjVarE.j();
                if (bjVarE.a() == iA && objJ != null && aoVarB.f39590a.f39658h.d(obj, objJ)) {
                    ax axVarD = bjVarE.d();
                    Object obj3 = axVarD.get();
                    if (obj3 == null) {
                        if (!axVarD.f()) {
                            break;
                        }
                        bkVar = bk.COLLECTED;
                    } else {
                        bkVar = bk.EXPLICIT;
                    }
                    bk bkVar2 = bkVar;
                    aoVarB.f39593d++;
                    bj bjVarF = aoVarB.f(bjVar, bjVarE, objJ, iA, obj3, axVarD, bkVar2);
                    int i7 = aoVarB.f39591b - 1;
                    atomicReferenceArray.set(length, bjVarF);
                    aoVarB.f39591b = i7;
                    obj2 = obj3;
                    break;
                }
            }
            return obj2;
        } finally {
            aoVarB.unlock();
            aoVarB.u();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object replace(Object obj, Object obj2) {
        Object obj3;
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        com.google.android.libraries.navigation.internal.ya.ar.q(obj2);
        int iA = a(obj);
        ao aoVarB = b(iA);
        aoVarB.lock();
        try {
            long jA = aoVarB.f39590a.f39667q.a();
            aoVarB.t(jA);
            AtomicReferenceArray atomicReferenceArray = aoVarB.f39595f;
            int length = iA & (atomicReferenceArray.length() - 1);
            bj bjVar = (bj) atomicReferenceArray.get(length);
            bj bjVarE = bjVar;
            while (true) {
                obj3 = null;
                if (bjVarE == null) {
                    break;
                }
                Object objJ = bjVarE.j();
                if (bjVarE.a() == iA && objJ != null && aoVarB.f39590a.f39658h.d(obj, objJ)) {
                    ax axVarD = bjVarE.d();
                    Object obj4 = axVarD.get();
                    if (obj4 != null) {
                        aoVarB.f39593d++;
                        aoVarB.z(obj, obj4, axVarD.a(), bk.REPLACED);
                        aoVarB.v(bjVarE, obj, obj2, jA);
                        aoVarB.m(bjVarE);
                        obj3 = obj4;
                        break;
                    }
                    if (!axVarD.f()) {
                        break;
                    }
                    aoVarB.f39593d++;
                    bj bjVarF = aoVarB.f(bjVar, bjVarE, objJ, iA, null, axVarD, bk.COLLECTED);
                    int i7 = aoVarB.f39591b - 1;
                    atomicReferenceArray.set(length, bjVarF);
                    aoVarB.f39591b = i7;
                    break;
                }
                bjVarE = bjVarE.e();
            }
            return obj3;
        } finally {
            aoVarB.unlock();
            aoVarB.u();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        long jMax = 0;
        for (ao aoVar : this.f39656f) {
            jMax += (long) Math.max(0, aoVar.f39591b);
        }
        return com.google.android.libraries.navigation.internal.za.i.e(jMax);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.f39671u;
        if (collection != null) {
            return collection;
        }
        ay ayVar = new ay(this);
        this.f39671u = ayVar;
        return ayVar;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean remove(Object obj, Object obj2) {
        bk bkVar;
        boolean z6 = false;
        if (obj == null || obj2 == null) {
            return false;
        }
        int iA = a(obj);
        ao aoVarB = b(iA);
        aoVarB.lock();
        try {
            aoVarB.t(aoVarB.f39590a.f39667q.a());
            AtomicReferenceArray atomicReferenceArray = aoVarB.f39595f;
            int length = iA & (atomicReferenceArray.length() - 1);
            bj bjVar = (bj) atomicReferenceArray.get(length);
            for (bj bjVarE = bjVar; bjVarE != null; bjVarE = bjVarE.e()) {
                Object objJ = bjVarE.j();
                if (bjVarE.a() == iA && objJ != null && aoVarB.f39590a.f39658h.d(obj, objJ)) {
                    ax axVarD = bjVarE.d();
                    Object obj3 = axVarD.get();
                    if (aoVarB.f39590a.f39659i.d(obj2, obj3)) {
                        bkVar = bk.EXPLICIT;
                    } else {
                        if (obj3 != null || !axVarD.f()) {
                            break;
                            break;
                        }
                        bkVar = bk.COLLECTED;
                        obj3 = null;
                    }
                    Object obj4 = obj3;
                    aoVarB.f39593d++;
                    bj bjVarF = aoVarB.f(bjVar, bjVarE, objJ, iA, obj4, axVarD, bkVar);
                    int i7 = aoVarB.f39591b - 1;
                    atomicReferenceArray.set(length, bjVarF);
                    aoVarB.f39591b = i7;
                    if (bkVar != bk.EXPLICIT) {
                        break;
                    }
                    z6 = true;
                    break;
                }
            }
            return z6;
        } finally {
            aoVarB.unlock();
            aoVarB.u();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        com.google.android.libraries.navigation.internal.ya.ar.q(obj3);
        boolean z6 = false;
        if (obj2 == null) {
            return false;
        }
        int iA = a(obj);
        ao aoVarB = b(iA);
        aoVarB.lock();
        try {
            long jA = aoVarB.f39590a.f39667q.a();
            aoVarB.t(jA);
            AtomicReferenceArray atomicReferenceArray = aoVarB.f39595f;
            int length = iA & (atomicReferenceArray.length() - 1);
            bj bjVar = (bj) atomicReferenceArray.get(length);
            for (bj bjVarE = bjVar; bjVarE != null; bjVarE = bjVarE.e()) {
                Object objJ = bjVarE.j();
                if (bjVarE.a() == iA && objJ != null && aoVarB.f39590a.f39658h.d(obj, objJ)) {
                    ax axVarD = bjVarE.d();
                    Object obj4 = axVarD.get();
                    if (obj4 == null) {
                        if (!axVarD.f()) {
                            break;
                        }
                        aoVarB.f39593d++;
                        bj bjVarF = aoVarB.f(bjVar, bjVarE, objJ, iA, null, axVarD, bk.COLLECTED);
                        int i7 = aoVarB.f39591b - 1;
                        atomicReferenceArray.set(length, bjVarF);
                        aoVarB.f39591b = i7;
                        break;
                    }
                    if (aoVarB.f39590a.f39659i.d(obj2, obj4)) {
                        aoVarB.f39593d++;
                        aoVarB.z(obj, obj4, axVarD.a(), bk.REPLACED);
                        aoVarB.v(bjVarE, obj, obj3, jA);
                        aoVarB.m(bjVarE);
                        z6 = true;
                        break;
                    }
                    aoVarB.q(bjVarE, jA);
                    break;
                }
            }
            return z6;
        } finally {
            aoVarB.unlock();
            aoVarB.u();
        }
    }
}
