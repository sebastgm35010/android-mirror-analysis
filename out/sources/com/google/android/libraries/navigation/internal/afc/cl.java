package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class cl implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19712a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19713b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final g f19714c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ cn f19715d;

    public cl(cn cnVar) {
        this.f19715d = cnVar;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final dc next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        g gVar = this.f19714c;
        cu cuVar = this.f19715d.f19717a;
        Object[] objArr = cuVar.f19726b;
        int i7 = this.f19712a;
        this.f19713b = i7;
        gVar.f19880a = objArr[i7];
        long[] jArr = cuVar.f19727c;
        this.f19712a = i7 + 1;
        gVar.f19881b = jArr[i7];
        return gVar;
    }

    @Override // java.util.Iterator
    public final void forEachRemaining(Consumer consumer) {
        int i7 = this.f19715d.f19717a.f19728d;
        while (true) {
            int i8 = this.f19712a;
            if (i8 >= i7) {
                return;
            }
            g gVar = this.f19714c;
            cu cuVar = this.f19715d.f19717a;
            Object[] objArr = cuVar.f19726b;
            this.f19713b = i8;
            gVar.f19880a = objArr[i8];
            long[] jArr = cuVar.f19727c;
            this.f19712a = i8 + 1;
            gVar.f19881b = jArr[i8];
            consumer.accept(gVar);
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19712a < this.f19715d.f19717a.f19728d;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f19713b == -1) {
            throw new IllegalStateException();
        }
        this.f19713b = -1;
        cu cuVar = this.f19715d.f19717a;
        int i7 = cuVar.f19728d;
        cuVar.f19728d = i7 - 1;
        int i8 = this.f19712a;
        int i9 = i8 - 1;
        this.f19712a = i9;
        int i10 = i7 - i8;
        Object[] objArr = cuVar.f19726b;
        System.arraycopy(objArr, i8, objArr, i9, i10);
        long[] jArr = this.f19715d.f19717a.f19727c;
        int i11 = this.f19712a;
        System.arraycopy(jArr, i11 + 1, jArr, i11, i10);
        cu cuVar2 = this.f19715d.f19717a;
        cuVar2.f19726b[cuVar2.f19728d] = null;
    }
}
