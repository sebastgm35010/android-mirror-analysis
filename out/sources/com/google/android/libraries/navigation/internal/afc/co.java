package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class co implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19718a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ cq f19719b;

    public co(cq cqVar) {
        this.f19719b = cqVar;
    }

    @Override // java.util.Iterator
    public final void forEachRemaining(Consumer consumer) {
        int i7 = this.f19719b.f19721a.f19728d;
        while (true) {
            int i8 = this.f19718a;
            if (i8 >= i7) {
                return;
            }
            Object[] objArr = this.f19719b.f19721a.f19726b;
            this.f19718a = i8 + 1;
            consumer.accept(objArr[i8]);
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19718a < this.f19719b.f19721a.f19728d;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.f19719b.f19721a.f19726b;
        int i7 = this.f19718a;
        this.f19718a = i7 + 1;
        return objArr[i7];
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i7 = this.f19718a;
        if (i7 == 0) {
            throw new IllegalStateException();
        }
        cu cuVar = this.f19719b.f19721a;
        int i8 = cuVar.f19728d - i7;
        Object[] objArr = cuVar.f19726b;
        System.arraycopy(objArr, i7, objArr, i7 - 1, i8);
        long[] jArr = this.f19719b.f19721a.f19727c;
        int i9 = this.f19718a;
        System.arraycopy(jArr, i9, jArr, i9 - 1, i8);
        cu cuVar2 = this.f19719b.f19721a;
        int i10 = cuVar2.f19728d - 1;
        cuVar2.f19728d = i10;
        this.f19718a--;
        cuVar2.f19726b[i10] = null;
    }
}
