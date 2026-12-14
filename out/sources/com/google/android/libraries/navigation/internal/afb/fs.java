package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class fs extends gu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fu f19537a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs(fu fuVar, int i7) {
        super(i7);
        this.f19537a = fuVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gu, com.google.android.libraries.navigation.internal.afb.gb
    public final long a() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        fu fuVar = this.f19537a;
        long[] jArr = fuVar.f19539d.f19540a;
        int i7 = this.f19561b - 1;
        this.f19561b = i7;
        this.f19562c = i7;
        return jArr[fuVar.f19609b + i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gt, java.util.PrimitiveIterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining(longConsumer);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gt
    protected final int g() {
        fu fuVar = this.f19537a;
        return fuVar.f19610c - fuVar.f19609b;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gt
    protected final long h(int i7) {
        fu fuVar = this.f19537a;
        return fuVar.f19539d.f19540a[fuVar.f19609b + i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gu
    protected final void i(int i7, long j7) {
        this.f19537a.q(i7, j7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gt
    protected final void j(int i7) {
        this.f19537a.n(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gu
    protected final void k(int i7, long j7) {
        this.f19537a.o(i7, j7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gt, com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong
    public final long nextLong() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        fu fuVar = this.f19537a;
        long[] jArr = fuVar.f19539d.f19540a;
        int i7 = this.f19561b;
        this.f19561b = i7 + 1;
        this.f19562c = i7;
        return jArr[fuVar.f19609b + i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gt, java.util.PrimitiveIterator.OfLong
    /* JADX INFO: renamed from: forEachRemaining, reason: avoid collision after fix types in other method */
    public final void forEachRemaining2(LongConsumer longConsumer) {
        fu fuVar = this.f19537a;
        int i7 = fuVar.f19610c - fuVar.f19609b;
        while (true) {
            int i8 = this.f19561b;
            if (i8 >= i7) {
                return;
            }
            fu fuVar2 = this.f19537a;
            long[] jArr = fuVar2.f19539d.f19540a;
            this.f19561b = i8 + 1;
            this.f19562c = i8;
            longConsumer.accept(jArr[fuVar2.f19609b + i8]);
        }
    }
}
