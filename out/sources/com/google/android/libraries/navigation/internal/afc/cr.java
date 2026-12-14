package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class cr implements com.google.android.libraries.navigation.internal.afb.gs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19722a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ct f19723b;

    public cr(ct ctVar) {
        this.f19723b = ctVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        com.google.android.libraries.navigation.internal.afb.gr.c(this, consumer);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19722a < this.f19723b.f19725a.f19728d;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* synthetic */ Long next() {
        return com.google.android.libraries.navigation.internal.afb.gr.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong
    public final long nextLong() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.f19723b.f19725a.f19727c;
        int i7 = this.f19722a;
        this.f19722a = i7 + 1;
        return jArr[i7];
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i7 = this.f19722a;
        if (i7 == 0) {
            throw new IllegalStateException();
        }
        cu cuVar = this.f19723b.f19725a;
        int i8 = cuVar.f19728d - i7;
        Object[] objArr = cuVar.f19726b;
        System.arraycopy(objArr, i7, objArr, i7 - 1, i8);
        long[] jArr = this.f19723b.f19725a.f19727c;
        int i9 = this.f19722a;
        System.arraycopy(jArr, i9, jArr, i9 - 1, i8);
        cu cuVar2 = this.f19723b.f19725a;
        int i10 = cuVar2.f19728d - 1;
        cuVar2.f19728d = i10;
        this.f19722a--;
        cuVar2.f19726b[i10] = null;
    }

    @Override // java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // java.util.PrimitiveIterator
    public final void forEachRemaining(LongConsumer longConsumer) {
        int i7 = this.f19723b.f19725a.f19728d;
        while (true) {
            int i8 = this.f19722a;
            if (i8 >= i7) {
                return;
            }
            long[] jArr = this.f19723b.f19725a.f19727c;
            this.f19722a = i8 + 1;
            longConsumer.accept(jArr[i8]);
        }
    }
}
