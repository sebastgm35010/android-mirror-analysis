package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
final class cj extends dd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterator f39797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ cm f39798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private kp f39799c;

    public cj(cm cmVar, Iterator it) {
        this.f39797a = it;
        this.f39798b = cmVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dd
    protected final Iterator a() {
        return this.f39797a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dd, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f39797a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dd, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        kp kpVar = (kp) super.next();
        this.f39799c = kpVar;
        return kpVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dd, java.util.Iterator
    public final void remove() {
        int i7;
        com.google.android.libraries.navigation.internal.ya.ar.l(this.f39799c != null, "no calls to next() since the last call to remove()");
        Object objB = this.f39799c.b();
        com.google.android.libraries.navigation.internal.ya.ar.q(objB);
        bo.d(0, "count");
        cm cmVar = this.f39798b;
        AtomicInteger atomicInteger = (AtomicInteger) jy.e(cmVar.countMap, objB);
        if (atomicInteger != null) {
            do {
                i7 = atomicInteger.get();
                if (i7 == 0) {
                }
            } while (!atomicInteger.compareAndSet(i7, 0));
            cmVar.countMap.remove(objB, atomicInteger);
        }
        this.f39799c = null;
    }
}
