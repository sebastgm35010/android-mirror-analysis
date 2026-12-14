package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class ac implements gs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19291a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ae f19292b;

    public ac(ae aeVar) {
        this.f19292b = aeVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        gr.c(this, consumer);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19291a < this.f19292b.f19294a.f19301d;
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
        long[] jArr = this.f19292b.f19294a.f19299b;
        int i7 = this.f19291a;
        this.f19291a = i7 + 1;
        return jArr[i7];
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i7 = this.f19291a;
        if (i7 == 0) {
            throw new IllegalStateException();
        }
        ai aiVar = this.f19292b.f19294a;
        int i8 = aiVar.f19301d - i7;
        long[] jArr = aiVar.f19299b;
        System.arraycopy(jArr, i7, jArr, i7 - 1, i8);
        double[] dArr = this.f19292b.f19294a.f19300c;
        int i9 = this.f19291a;
        System.arraycopy(dArr, i9, dArr, i9 - 1, i8);
        this.f19292b.f19294a.f19301d--;
        this.f19291a--;
    }

    @Override // java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // java.util.PrimitiveIterator
    public final void forEachRemaining(LongConsumer longConsumer) {
        int i7 = this.f19292b.f19294a.f19301d;
        while (true) {
            int i8 = this.f19291a;
            if (i8 >= i7) {
                return;
            }
            long[] jArr = this.f19292b.f19294a.f19299b;
            this.f19291a = i8 + 1;
            longConsumer.accept(jArr[i8]);
        }
    }
}
