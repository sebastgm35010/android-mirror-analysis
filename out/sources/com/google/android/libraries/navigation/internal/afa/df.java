package com.google.android.libraries.navigation.internal.afa;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class df implements eh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19181a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ dh f19182b;

    public df(dh dhVar) {
        this.f19182b = dhVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        eg.c(this, consumer);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19181a < this.f19182b.f19188b;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt, java.util.Iterator
    public final /* synthetic */ Integer next() {
        return eg.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt
    public final int nextInt() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int[] iArr = this.f19182b.f19187a;
        int i7 = this.f19181a;
        this.f19181a = i7 + 1;
        return iArr[i7];
    }

    @Override // java.util.Iterator
    public final void remove() {
        dh dhVar = this.f19182b;
        int i7 = dhVar.f19188b;
        dhVar.f19188b = i7 - 1;
        int i8 = this.f19181a;
        int i9 = i8 - 1;
        this.f19181a = i9;
        int[] iArr = dhVar.f19187a;
        System.arraycopy(iArr, i8, iArr, i9, i7 - i8);
    }

    @Override // java.util.PrimitiveIterator.OfInt, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }
}
