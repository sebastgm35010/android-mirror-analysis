package com.google.android.libraries.navigation.internal.adh;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class dw implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dy f15248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15249b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Iterator f15251d;

    public dw(dy dyVar) {
        this.f15248a = dyVar;
    }

    private final Iterator a() {
        if (this.f15251d == null) {
            this.f15251d = this.f15248a.f15254b.entrySet().iterator();
        }
        return this.f15251d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f15249b + 1 >= this.f15248a.f15253a.size()) {
            return !this.f15248a.f15254b.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f15250c = true;
        int i7 = this.f15249b + 1;
        this.f15249b = i7;
        return i7 < this.f15248a.f15253a.size() ? (Map.Entry) this.f15248a.f15253a.get(this.f15249b) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f15250c) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f15250c = false;
        this.f15248a.f();
        if (this.f15249b >= this.f15248a.f15253a.size()) {
            a().remove();
            return;
        }
        dy dyVar = this.f15248a;
        int i7 = this.f15249b;
        this.f15249b = i7 - 1;
        dyVar.d(i7);
    }
}
