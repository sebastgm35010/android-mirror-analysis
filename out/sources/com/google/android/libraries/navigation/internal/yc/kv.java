package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class kv implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kq f40109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Iterator f40110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private kp f40111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f40112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f40113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f40114f;

    public kv(kq kqVar, Iterator it) {
        this.f40109a = kqVar;
        this.f40110b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f40112d > 0 || this.f40110b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int iA = this.f40112d;
        if (iA == 0) {
            kp kpVar = (kp) this.f40110b.next();
            this.f40111c = kpVar;
            iA = kpVar.a();
            this.f40113e = iA;
        }
        this.f40112d = iA - 1;
        this.f40114f = true;
        kp kpVar2 = this.f40111c;
        Objects.requireNonNull(kpVar2);
        return kpVar2.b();
    }

    @Override // java.util.Iterator
    public final void remove() {
        bo.c(this.f40114f);
        if (this.f40113e == 1) {
            this.f40110b.remove();
        } else {
            kq kqVar = this.f40109a;
            kp kpVar = this.f40111c;
            Objects.requireNonNull(kpVar);
            kqVar.remove(kpVar.b());
        }
        this.f40113e--;
        this.f40114f = false;
    }
}
