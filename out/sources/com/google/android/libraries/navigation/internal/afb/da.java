package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class da implements gs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19404a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ dc f19405b;

    public da(dc dcVar) {
        this.f19405b = dcVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        gr.c(this, consumer);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19404a < this.f19405b.f19407a.f19414c;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* synthetic */ Long next() {
        return gr.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong
    public final long nextLong() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.f19405b.f19407a.f19412a;
        int i7 = this.f19404a;
        this.f19404a = i7 + 1;
        return jArr[i7];
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i7 = this.f19404a;
        if (i7 == 0) {
            throw new IllegalStateException();
        }
        dg dgVar = this.f19405b.f19407a;
        int i8 = dgVar.f19414c - i7;
        long[] jArr = dgVar.f19412a;
        System.arraycopy(jArr, i7, jArr, i7 - 1, i8);
        Object[] objArr = this.f19405b.f19407a.f19413b;
        int i9 = this.f19404a;
        System.arraycopy(objArr, i9, objArr, i9 - 1, i8);
        dg dgVar2 = this.f19405b.f19407a;
        int i10 = dgVar2.f19414c - 1;
        dgVar2.f19414c = i10;
        this.f19404a--;
        dgVar2.f19413b[i10] = null;
    }

    @Override // java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // java.util.PrimitiveIterator
    public final void forEachRemaining(LongConsumer longConsumer) {
        int i7 = this.f19405b.f19407a.f19414c;
        while (true) {
            int i8 = this.f19404a;
            if (i8 >= i7) {
                return;
            }
            long[] jArr = this.f19405b.f19407a.f19412a;
            this.f19404a = i8 + 1;
            longConsumer.accept(jArr[i8]);
        }
    }
}
