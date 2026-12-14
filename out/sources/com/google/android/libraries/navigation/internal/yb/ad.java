package com.google.android.libraries.navigation.internal.yb;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes4.dex */
abstract class ad implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f39559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f39560b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ao f39561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    AtomicReferenceArray f39562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    bj f39563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    bh f39564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    bh f39565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ bi f39566h;

    public ad(bi biVar) {
        this.f39566h = biVar;
        this.f39559a = biVar.f39656f.length - 1;
        b();
    }

    final bh a() {
        bh bhVar = this.f39564f;
        if (bhVar == null) {
            throw new NoSuchElementException();
        }
        this.f39565g = bhVar;
        b();
        return this.f39565g;
    }

    final void b() {
        this.f39564f = null;
        if (d() || e()) {
            return;
        }
        while (true) {
            int i7 = this.f39559a;
            if (i7 < 0) {
                return;
            }
            bi biVar = this.f39566h;
            this.f39559a = i7 - 1;
            ao aoVar = biVar.f39656f[i7];
            this.f39561c = aoVar;
            if (aoVar.f39591b != 0) {
                AtomicReferenceArray atomicReferenceArray = this.f39561c.f39595f;
                this.f39562d = atomicReferenceArray;
                this.f39560b = atomicReferenceArray.length() - 1;
                if (e()) {
                    return;
                }
            }
        }
    }

    final boolean c(bj bjVar) {
        Object obj;
        boolean z6;
        try {
            long jA = this.f39566h.f39667q.a();
            Object objJ = bjVar.j();
            bi biVar = this.f39566h;
            Object obj2 = null;
            if (bjVar.j() != null && (obj = bjVar.d().get()) != null && !biVar.l(bjVar, jA)) {
                obj2 = obj;
            }
            if (obj2 != null) {
                this.f39564f = new bh(this.f39566h, objJ, obj2);
                z6 = true;
            } else {
                z6 = false;
            }
            return z6;
        } finally {
            this.f39561c.p();
        }
    }

    final boolean d() {
        bj bjVar = this.f39563e;
        if (bjVar == null) {
            return false;
        }
        while (true) {
            this.f39563e = bjVar.e();
            bj bjVar2 = this.f39563e;
            if (bjVar2 == null) {
                return false;
            }
            if (c(bjVar2)) {
                return true;
            }
            bjVar = this.f39563e;
        }
    }

    final boolean e() {
        while (true) {
            int i7 = this.f39560b;
            if (i7 < 0) {
                return false;
            }
            AtomicReferenceArray atomicReferenceArray = this.f39562d;
            this.f39560b = i7 - 1;
            bj bjVar = (bj) atomicReferenceArray.get(i7);
            this.f39563e = bjVar;
            if (bjVar != null && (c(bjVar) || d())) {
                return true;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f39564f != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f39565g != null);
        this.f39566h.remove(this.f39565g.f39647a);
        this.f39565g = null;
    }
}
