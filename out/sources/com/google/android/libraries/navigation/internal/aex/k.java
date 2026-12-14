package com.google.android.libraries.navigation.internal.aex;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class k implements ap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f18942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f18943b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f18944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ p f18945d;

    public k(p pVar, int i7) {
        this.f18944c = i7;
        this.f18945d = pVar;
        this.f18942a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ap
    public final /* synthetic */ Byte a() {
        return aj.a(this);
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        g((Byte) obj);
    }

    @Override // java.util.PrimitiveIterator
    /* JADX INFO: renamed from: b */
    public final void forEachRemaining(ah ahVar) {
        while (true) {
            int i7 = this.f18942a;
            p pVar = this.f18945d;
            if (i7 >= pVar.f18954b) {
                return;
            }
            byte[] bArr = pVar.f18953a;
            this.f18942a = i7 + 1;
            this.f18943b = i7;
            ahVar.c(bArr[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ak
    public final byte c() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        byte[] bArr = this.f18945d.f18953a;
        int i7 = this.f18942a;
        this.f18942a = i7 + 1;
        this.f18943b = i7;
        return bArr[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.aex.s
    public final byte d() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        byte[] bArr = this.f18945d.f18953a;
        int i7 = this.f18942a - 1;
        this.f18942a = i7;
        this.f18943b = i7;
        return bArr[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ap
    public final /* synthetic */ Byte e() {
        return r.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ap
    public final void f(byte b7) {
        int i7 = this.f18942a;
        this.f18942a = i7 + 1;
        this.f18945d.p(i7, b7);
        this.f18943b = -1;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        aj.d(this, consumer);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ap
    public final /* synthetic */ void g(Byte b7) {
        ao.c(this, b7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ap
    public final void h(byte b7) {
        int i7 = this.f18943b;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        this.f18945d.n(i7, b7);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f18942a < this.f18945d.f18954b;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f18942a > 0;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ap
    public final /* synthetic */ void i(Byte b7) {
        ao.e(this, b7);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return a();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f18942a;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        return e();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f18942a - 1;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ap, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i7 = this.f18943b;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        this.f18945d.m(i7);
        int i8 = this.f18943b;
        int i9 = this.f18942a;
        if (i8 < i9) {
            this.f18942a = i9 - 1;
        }
        this.f18943b = -1;
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        i((Byte) obj);
    }
}
