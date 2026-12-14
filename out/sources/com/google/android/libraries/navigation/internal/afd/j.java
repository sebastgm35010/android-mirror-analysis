package com.google.android.libraries.navigation.internal.afd;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class j implements ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f20142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f20143b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f20144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ o f20145d;

    public j(o oVar, int i7) {
        this.f20144c = i7;
        this.f20145d = oVar;
        this.f20142a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ao
    public final /* synthetic */ Short a() {
        return ai.a(this);
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        f((Short) obj);
    }

    @Override // java.util.PrimitiveIterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void forEachRemaining(ag agVar) {
        while (true) {
            int i7 = this.f20142a;
            o oVar = this.f20145d;
            if (i7 >= oVar.f20154b) {
                return;
            }
            short[] sArr = oVar.f20153a;
            this.f20142a = i7 + 1;
            this.f20143b = i7;
            agVar.d(sArr[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ao
    public final /* synthetic */ Short c() {
        return q.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.aj
    public final short d() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        short[] sArr = this.f20145d.f20153a;
        int i7 = this.f20142a;
        this.f20142a = i7 + 1;
        this.f20143b = i7;
        return sArr[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afd.r
    public final short e() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        short[] sArr = this.f20145d.f20153a;
        int i7 = this.f20142a - 1;
        this.f20142a = i7;
        this.f20143b = i7;
        return sArr[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ao
    public final /* synthetic */ void f(Short sh) {
        an.d(this, sh);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        ai.c(this, consumer);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ao
    public final void g(short s6) {
        int i7 = this.f20142a;
        this.f20142a = i7 + 1;
        this.f20145d.o(i7, s6);
        this.f20143b = -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ao
    public final /* synthetic */ void h(Short sh) {
        an.f(this, sh);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f20142a < this.f20145d.f20154b;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f20142a > 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ao
    public final void i(short s6) {
        int i7 = this.f20143b;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        this.f20145d.n(i7, s6);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return a();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f20142a;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        return c();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f20142a - 1;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ao, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i7 = this.f20143b;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        this.f20145d.m(i7);
        int i8 = this.f20143b;
        int i9 = this.f20142a;
        if (i8 < i9) {
            this.f20142a = i9 - 1;
        }
        this.f20143b = -1;
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        h((Short) obj);
    }
}
