package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes4.dex */
abstract class ic implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f40032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f40033b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ih f40034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    AtomicReferenceArray f40035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    id f40036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    jf f40037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    jf f40038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ jg f40039h;

    public ic(jg jgVar) {
        this.f40039h = jgVar;
        this.f40032a = jgVar.f40074d.length - 1;
        b();
    }

    final jf a() {
        jf jfVar = this.f40037f;
        if (jfVar == null) {
            throw new NoSuchElementException();
        }
        this.f40038g = jfVar;
        b();
        return this.f40038g;
    }

    final void b() {
        this.f40037f = null;
        if (d() || e()) {
            return;
        }
        while (true) {
            int i7 = this.f40032a;
            if (i7 < 0) {
                return;
            }
            jg jgVar = this.f40039h;
            this.f40032a = i7 - 1;
            ih ihVar = jgVar.f40074d[i7];
            this.f40034c = ihVar;
            if (ihVar.f40042b != 0) {
                AtomicReferenceArray atomicReferenceArray = this.f40034c.f40045e;
                this.f40035d = atomicReferenceArray;
                this.f40033b = atomicReferenceArray.length() - 1;
                if (e()) {
                    return;
                }
            }
        }
    }

    final boolean c(id idVar) {
        boolean z6;
        try {
            Object objC = idVar.c();
            Object objD = idVar.c() == null ? null : idVar.d();
            if (objD != null) {
                this.f40037f = new jf(this.f40039h, objC, objD);
                z6 = true;
            } else {
                z6 = false;
            }
            return z6;
        } finally {
            this.f40034c.j();
        }
    }

    final boolean d() {
        id idVar = this.f40036e;
        if (idVar == null) {
            return false;
        }
        while (true) {
            this.f40036e = idVar.b();
            id idVar2 = this.f40036e;
            if (idVar2 == null) {
                return false;
            }
            if (c(idVar2)) {
                return true;
            }
            idVar = this.f40036e;
        }
    }

    final boolean e() {
        while (true) {
            int i7 = this.f40033b;
            if (i7 < 0) {
                return false;
            }
            AtomicReferenceArray atomicReferenceArray = this.f40035d;
            this.f40033b = i7 - 1;
            id idVar = (id) atomicReferenceArray.get(i7);
            this.f40036e = idVar;
            if (idVar != null && (c(idVar) || d())) {
                return true;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f40037f != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        bo.c(this.f40038g != null);
        this.f40039h.remove(this.f40038g.f40068a);
        this.f40038g = null;
    }
}
