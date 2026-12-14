package com.google.android.libraries.navigation.internal.afa;

import java.util.NoSuchElementException;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class db extends ej {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dd f19176a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db(dd ddVar, int i7) {
        super(i7);
        this.f19176a = ddVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ej, com.google.android.libraries.navigation.internal.afa.dk
    public final int a() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        dd ddVar = this.f19176a;
        int[] iArr = ddVar.f19178d.f19179a;
        int i7 = this.f19217b - 1;
        this.f19217b = i7;
        this.f19218c = i7;
        return iArr[ddVar.f19284b + i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ei, java.util.PrimitiveIterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        forEachRemaining(intConsumer);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ei
    protected final int g(int i7) {
        dd ddVar = this.f19176a;
        return ddVar.f19178d.f19179a[ddVar.f19284b + i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ei
    protected final int h() {
        dd ddVar = this.f19176a;
        return ddVar.f19285c - ddVar.f19284b;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ej
    protected final void i(int i7, int i8) {
        this.f19176a.r(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ei
    protected final void j(int i7) {
        this.f19176a.o(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ej
    protected final void k(int i7, int i8) {
        this.f19176a.p(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ei, com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt
    public final int nextInt() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        dd ddVar = this.f19176a;
        int[] iArr = ddVar.f19178d.f19179a;
        int i7 = this.f19217b;
        this.f19217b = i7 + 1;
        this.f19218c = i7;
        return iArr[ddVar.f19284b + i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ei, java.util.PrimitiveIterator.OfInt
    /* JADX INFO: renamed from: forEachRemaining, reason: avoid collision after fix types in other method */
    public final void forEachRemaining2(IntConsumer intConsumer) {
        dd ddVar = this.f19176a;
        int i7 = ddVar.f19285c - ddVar.f19284b;
        while (true) {
            int i8 = this.f19217b;
            if (i8 >= i7) {
                return;
            }
            dd ddVar2 = this.f19176a;
            int[] iArr = ddVar2.f19178d.f19179a;
            this.f19217b = i8 + 1;
            this.f19218c = i8;
            intConsumer.accept(iArr[ddVar2.f19284b + i8]);
        }
    }
}
