package com.google.android.libraries.navigation.internal.afb;

import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class ft extends hq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fu f19538a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft(fu fuVar) {
        super(fuVar.f19609b);
        this.f19538a = fuVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hq
    protected final int a() {
        return this.f19538a.f19610c;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm
    protected final long b(int i7) {
        return this.f19538a.f19539d.f19540a[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm
    protected final /* bridge */ /* synthetic */ hl c(int i7, int i8) {
        return new ft(this.f19538a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm, java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining(longConsumer);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm, java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return tryAdvance(longConsumer);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ft(fu fuVar, int i7, int i8) {
        super(i7, i8);
        this.f19538a = fuVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm, java.util.Spliterator.OfLong
    /* JADX INFO: renamed from: forEachRemaining, reason: avoid collision after fix types in other method */
    public final void forEachRemaining2(LongConsumer longConsumer) {
        int iE = e();
        while (true) {
            int i7 = this.f19587b;
            if (i7 >= iE) {
                return;
            }
            long[] jArr = this.f19538a.f19539d.f19540a;
            this.f19587b = i7 + 1;
            longConsumer.accept(jArr[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm, java.util.Spliterator.OfLong
    /* JADX INFO: renamed from: tryAdvance, reason: avoid collision after fix types in other method */
    public final boolean tryAdvance2(LongConsumer longConsumer) {
        if (this.f19587b >= e()) {
            return false;
        }
        long[] jArr = this.f19538a.f19539d.f19540a;
        int i7 = this.f19587b;
        this.f19587b = i7 + 1;
        longConsumer.accept(jArr[i7]);
        return true;
    }
}
