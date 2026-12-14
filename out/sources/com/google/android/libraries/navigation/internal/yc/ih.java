package com.google.android.libraries.navigation.internal.yc;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
abstract class ih extends ReentrantLock {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final jg f40041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile int f40042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f40043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f40044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile AtomicReferenceArray f40045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final AtomicInteger f40046f = new AtomicInteger();

    public ih(jg jgVar, int i7) {
        this.f40041a = jgVar;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(i7);
        this.f40044d = (atomicReferenceArray.length() * 3) / 4;
        this.f40045e = atomicReferenceArray;
    }

    static boolean n(id idVar) {
        return idVar.d() == null;
    }

    static final void o(ReferenceQueue referenceQueue) {
        while (referenceQueue.poll() != null) {
        }
    }

    final id a(id idVar, id idVar2) {
        return this.f40041a.f40077g.a(d(), idVar, idVar2);
    }

    final id b(Object obj, int i7) {
        if (this.f40042b == 0) {
            return null;
        }
        AtomicReferenceArray atomicReferenceArray = this.f40045e;
        for (id idVarB = (id) atomicReferenceArray.get((atomicReferenceArray.length() - 1) & i7); idVarB != null; idVarB = idVarB.b()) {
            if (idVarB.a() == i7) {
                Object objC = idVarB.c();
                if (objC == null) {
                    m();
                } else if (this.f40041a.f40076f.d(obj, objC)) {
                    return idVarB;
                }
            }
        }
        return null;
    }

    final id c(id idVar, id idVar2) {
        int i7 = this.f40042b;
        id idVarB = idVar2.b();
        while (idVar != idVar2) {
            id idVarA = a(idVar, idVarB);
            if (idVarA != null) {
                idVarB = idVarA;
            } else {
                i7--;
            }
            idVar = idVar.b();
        }
        this.f40042b = i7;
        return idVarB;
    }

    public abstract ih d();

    final Object e(Object obj, int i7, Object obj2, boolean z6) {
        Object obj3;
        lock();
        try {
            k();
            int i8 = this.f40042b + 1;
            if (i8 > this.f40044d) {
                AtomicReferenceArray atomicReferenceArray = this.f40045e;
                int length = atomicReferenceArray.length();
                if (length < 1073741824) {
                    int i9 = this.f40042b;
                    AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(length + length);
                    this.f40044d = (atomicReferenceArray2.length() * 3) / 4;
                    int length2 = atomicReferenceArray2.length() - 1;
                    for (int i10 = 0; i10 < length; i10++) {
                        id idVarB = (id) atomicReferenceArray.get(i10);
                        if (idVarB != null) {
                            id idVarB2 = idVarB.b();
                            int iA = idVarB.a() & length2;
                            if (idVarB2 == null) {
                                atomicReferenceArray2.set(iA, idVarB);
                            } else {
                                id idVar = idVarB;
                                while (idVarB2 != null) {
                                    int iA2 = idVarB2.a() & length2;
                                    int i11 = iA2 != iA ? iA2 : iA;
                                    if (iA2 != iA) {
                                        idVar = idVarB2;
                                    }
                                    idVarB2 = idVarB2.b();
                                    iA = i11;
                                }
                                atomicReferenceArray2.set(iA, idVar);
                                while (idVarB != idVar) {
                                    int iA3 = idVarB.a() & length2;
                                    id idVarA = a(idVarB, (id) atomicReferenceArray2.get(iA3));
                                    if (idVarA != null) {
                                        atomicReferenceArray2.set(iA3, idVarA);
                                    } else {
                                        i9--;
                                    }
                                    idVarB = idVarB.b();
                                }
                            }
                        }
                    }
                    this.f40045e = atomicReferenceArray2;
                    this.f40042b = i9;
                }
                i8 = this.f40042b + 1;
            }
            AtomicReferenceArray atomicReferenceArray3 = this.f40045e;
            int length3 = (atomicReferenceArray3.length() - 1) & i7;
            id idVar2 = (id) atomicReferenceArray3.get(length3);
            id idVarB3 = idVar2;
            while (true) {
                obj3 = null;
                if (idVarB3 == null) {
                    this.f40043c++;
                    id idVarB4 = this.f40041a.f40077g.b(d(), obj, i7, idVar2);
                    l(idVarB4, obj2);
                    atomicReferenceArray3.set(length3, idVarB4);
                    this.f40042b = i8;
                    break;
                }
                Object objC = idVarB3.c();
                if (idVarB3.a() == i7 && objC != null && this.f40041a.f40076f.d(obj, objC)) {
                    Object objD = idVarB3.d();
                    if (objD != null) {
                        if (!z6) {
                            this.f40043c++;
                            l(idVarB3, obj2);
                        }
                        obj3 = objD;
                        break;
                    }
                    this.f40043c++;
                    l(idVarB3, obj2);
                    this.f40042b = this.f40042b;
                    break;
                }
                idVarB3 = idVarB3.b();
            }
            return obj3;
        } finally {
            unlock();
        }
    }

    final void f(ReferenceQueue referenceQueue) {
        int i7 = 0;
        do {
            Object objPoll = referenceQueue.poll();
            if (objPoll == null) {
                return;
            }
            jg jgVar = this.f40041a;
            id idVar = (id) objPoll;
            int iA = idVar.a();
            ih ihVarC = jgVar.c(iA);
            ihVarC.lock();
            try {
                AtomicReferenceArray atomicReferenceArray = ihVarC.f40045e;
                int length = iA & (atomicReferenceArray.length() - 1);
                id idVar2 = (id) atomicReferenceArray.get(length);
                for (id idVarB = idVar2; idVarB != null; idVarB = idVarB.b()) {
                    if (idVarB == idVar) {
                        ihVarC.f40043c++;
                        id idVarC = ihVarC.c(idVar2, idVarB);
                        int i8 = ihVarC.f40042b - 1;
                        atomicReferenceArray.set(length, idVarC);
                        ihVarC.f40042b = i8;
                        break;
                    }
                }
                ihVarC.unlock();
                i7++;
            } catch (Throwable th) {
                ihVarC.unlock();
                throw th;
            }
        } while (i7 != 16);
    }

    final void g(ReferenceQueue referenceQueue) {
        int i7 = 0;
        do {
            Object objPoll = referenceQueue.poll();
            if (objPoll == null) {
                return;
            }
            jg jgVar = this.f40041a;
            jd jdVar = (jd) objPoll;
            id idVarA = jdVar.a();
            int iA = idVarA.a();
            ih ihVarC = jgVar.c(iA);
            Object objC = idVarA.c();
            ihVarC.lock();
            try {
                AtomicReferenceArray atomicReferenceArray = ihVarC.f40045e;
                int length = (atomicReferenceArray.length() - 1) & iA;
                id idVar = (id) atomicReferenceArray.get(length);
                for (id idVarB = idVar; idVarB != null; idVarB = idVarB.b()) {
                    Object objC2 = idVarB.c();
                    if (idVarB.a() == iA && objC2 != null && ihVarC.f40041a.f40076f.d(objC, objC2)) {
                        if (((jc) idVarB).e() != jdVar) {
                            break;
                        }
                        ihVarC.f40043c++;
                        id idVarC = ihVarC.c(idVar, idVarB);
                        int i8 = ihVarC.f40042b - 1;
                        atomicReferenceArray.set(length, idVarC);
                        ihVarC.f40042b = i8;
                        break;
                    }
                }
                ihVarC.unlock();
                i7++;
            } catch (Throwable th) {
                ihVarC.unlock();
                throw th;
            }
        } while (i7 != 16);
    }

    public void h() {
    }

    public void i() {
    }

    final void j() {
        if ((this.f40046f.incrementAndGet() & 63) == 0) {
            k();
        }
    }

    final void k() {
        if (tryLock()) {
            try {
                i();
                this.f40046f.set(0);
            } finally {
                unlock();
            }
        }
    }

    final void l(id idVar, Object obj) {
        this.f40041a.f40077g.f(d(), idVar, obj);
    }

    final void m() {
        if (tryLock()) {
            try {
                i();
            } finally {
                unlock();
            }
        }
    }
}
