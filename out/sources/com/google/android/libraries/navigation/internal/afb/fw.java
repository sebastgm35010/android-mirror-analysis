package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class fw implements gs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19542a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ fy f19543b;

    public fw(fy fyVar) {
        this.f19543b = fyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        gr.c(this, consumer);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19542a < this.f19543b.f19549b;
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
        long[] jArr = this.f19543b.f19548a;
        int i7 = this.f19542a;
        this.f19542a = i7 + 1;
        return jArr[i7];
    }

    @Override // java.util.Iterator
    public final void remove() {
        fy fyVar = this.f19543b;
        int i7 = fyVar.f19549b;
        fyVar.f19549b = i7 - 1;
        int i8 = this.f19542a;
        int i9 = i8 - 1;
        this.f19542a = i9;
        long[] jArr = fyVar.f19548a;
        System.arraycopy(jArr, i8, jArr, i9, i7 - i8);
    }

    @Override // java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }
}
