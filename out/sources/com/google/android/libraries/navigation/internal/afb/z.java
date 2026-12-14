package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class z implements com.google.android.libraries.navigation.internal.afc.gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19614a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19615b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final b f19616c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ ab f19617d;

    public z(ab abVar) {
        this.f19617d = abVar;
    }

    @Override // java.util.Iterator
    public final void forEachRemaining(Consumer consumer) {
        int i7 = this.f19617d.f19290a.f19301d;
        while (true) {
            int i8 = this.f19614a;
            if (i8 >= i7) {
                return;
            }
            b bVar = this.f19616c;
            ai aiVar = this.f19617d.f19290a;
            long[] jArr = aiVar.f19299b;
            this.f19615b = i8;
            bVar.f19309a = jArr[i8];
            double[] dArr = aiVar.f19300c;
            this.f19614a = i8 + 1;
            bVar.f19310b = dArr[i8];
            consumer.accept(bVar);
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19614a < this.f19617d.f19290a.f19301d;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        b bVar = this.f19616c;
        ai aiVar = this.f19617d.f19290a;
        long[] jArr = aiVar.f19299b;
        int i7 = this.f19614a;
        this.f19615b = i7;
        bVar.f19309a = jArr[i7];
        double[] dArr = aiVar.f19300c;
        this.f19614a = i7 + 1;
        bVar.f19310b = dArr[i7];
        return bVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f19615b == -1) {
            throw new IllegalStateException();
        }
        this.f19615b = -1;
        ai aiVar = this.f19617d.f19290a;
        int i7 = aiVar.f19301d;
        aiVar.f19301d = i7 - 1;
        int i8 = this.f19614a;
        int i9 = i8 - 1;
        this.f19614a = i9;
        int i10 = i7 - i8;
        long[] jArr = aiVar.f19299b;
        System.arraycopy(jArr, i8, jArr, i9, i10);
        double[] dArr = this.f19617d.f19290a.f19300c;
        int i11 = this.f19614a;
        System.arraycopy(dArr, i11 + 1, dArr, i11, i10);
    }
}
