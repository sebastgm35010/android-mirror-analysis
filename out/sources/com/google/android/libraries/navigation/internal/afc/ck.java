package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ck implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19709a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19710b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ cn f19711c;

    public ck(cn cnVar) {
        this.f19711c = cnVar;
    }

    @Override // java.util.Iterator
    public final void forEachRemaining(Consumer consumer) {
        int i7 = this.f19711c.f19717a.f19728d;
        while (true) {
            int i8 = this.f19710b;
            if (i8 >= i7) {
                return;
            }
            cu cuVar = this.f19711c.f19717a;
            Object[] objArr = cuVar.f19726b;
            this.f19709a = i8;
            Object obj = objArr[i8];
            long[] jArr = cuVar.f19727c;
            this.f19710b = i8 + 1;
            consumer.accept(new g(obj, jArr[i8]));
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19710b < this.f19711c.f19717a.f19728d;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        cu cuVar = this.f19711c.f19717a;
        Object[] objArr = cuVar.f19726b;
        int i7 = this.f19710b;
        this.f19709a = i7;
        Object obj = objArr[i7];
        long[] jArr = cuVar.f19727c;
        this.f19710b = i7 + 1;
        return new g(obj, jArr[i7]);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f19709a == -1) {
            throw new IllegalStateException();
        }
        this.f19709a = -1;
        cu cuVar = this.f19711c.f19717a;
        int i7 = cuVar.f19728d;
        cuVar.f19728d = i7 - 1;
        int i8 = this.f19710b;
        int i9 = i8 - 1;
        this.f19710b = i9;
        int i10 = i7 - i8;
        Object[] objArr = cuVar.f19726b;
        System.arraycopy(objArr, i8, objArr, i9, i10);
        long[] jArr = this.f19711c.f19717a.f19727c;
        int i11 = this.f19710b;
        System.arraycopy(jArr, i11 + 1, jArr, i11, i10);
        cu cuVar2 = this.f19711c.f19717a;
        cuVar2.f19726b[cuVar2.f19728d] = null;
    }
}
