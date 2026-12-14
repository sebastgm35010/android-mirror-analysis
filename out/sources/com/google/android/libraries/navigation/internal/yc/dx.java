package com.google.android.libraries.navigation.internal.yc;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class dx implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dy f39827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f39828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f39829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f39830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f39831e;

    public dx(dy dyVar) {
        this.f39827a = dyVar;
        dz dzVar = dyVar.f39832b;
        this.f39828b = dzVar.f39837e;
        this.f39829c = -1;
        this.f39830d = dzVar.f39836d;
        this.f39831e = dzVar.f39835c;
    }

    private final void a() {
        if (this.f39827a.f39832b.f39836d != this.f39830d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.f39828b != -2 && this.f39831e > 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = this.f39827a.a(this.f39828b);
        int i7 = this.f39828b;
        this.f39829c = i7;
        this.f39828b = this.f39827a.f39832b.f39838f[i7];
        this.f39831e--;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        a();
        bo.c(this.f39829c != -1);
        dz dzVar = this.f39827a.f39832b;
        int i7 = this.f39829c;
        dzVar.i(i7, ed.b(dzVar.f39833a[i7]));
        int i8 = this.f39828b;
        dz dzVar2 = this.f39827a.f39832b;
        if (i8 == dzVar2.f39835c) {
            this.f39828b = this.f39829c;
        }
        this.f39829c = -1;
        this.f39830d = dzVar2.f39836d;
    }
}
