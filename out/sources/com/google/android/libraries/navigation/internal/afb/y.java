package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class y implements com.google.android.libraries.navigation.internal.afc.gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19611a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19612b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ab f19613c;

    public y(ab abVar) {
        this.f19613c = abVar;
    }

    @Override // java.util.Iterator
    public final void forEachRemaining(Consumer consumer) {
        int i7 = this.f19613c.f19290a.f19301d;
        while (true) {
            int i8 = this.f19612b;
            if (i8 >= i7) {
                return;
            }
            ai aiVar = this.f19613c.f19290a;
            long[] jArr = aiVar.f19299b;
            this.f19611a = i8;
            long j7 = jArr[i8];
            double[] dArr = aiVar.f19300c;
            this.f19612b = i8 + 1;
            consumer.accept(new b(j7, dArr[i8]));
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19612b < this.f19613c.f19290a.f19301d;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        ai aiVar = this.f19613c.f19290a;
        long[] jArr = aiVar.f19299b;
        int i7 = this.f19612b;
        this.f19611a = i7;
        long j7 = jArr[i7];
        double[] dArr = aiVar.f19300c;
        this.f19612b = i7 + 1;
        return new b(j7, dArr[i7]);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f19611a == -1) {
            throw new IllegalStateException();
        }
        this.f19611a = -1;
        ai aiVar = this.f19613c.f19290a;
        int i7 = aiVar.f19301d;
        aiVar.f19301d = i7 - 1;
        int i8 = this.f19612b;
        int i9 = i8 - 1;
        this.f19612b = i9;
        int i10 = i7 - i8;
        long[] jArr = aiVar.f19299b;
        System.arraycopy(jArr, i8, jArr, i9, i10);
        double[] dArr = this.f19613c.f19290a.f19300c;
        int i11 = this.f19612b;
        System.arraycopy(dArr, i11 + 1, dArr, i11, i10);
    }
}
