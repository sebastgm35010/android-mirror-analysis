package com.google.android.libraries.navigation.internal.afb;

import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class ad extends ho implements hl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f19293a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad(ae aeVar, int i7, int i8) {
        super(i7, i8);
        this.f19293a = aeVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm
    protected final long b(int i7) {
        return this.f19293a.f19294a.f19299b[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm
    protected final /* bridge */ /* synthetic */ hl c(int i7, int i8) {
        return new ad(this.f19293a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm, java.util.Spliterator
    public final int characteristics() {
        return 16721;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm, java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining(longConsumer);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm, java.util.Spliterator.OfLong
    /* JADX INFO: renamed from: forEachRemaining, reason: avoid collision after fix types in other method */
    public final void forEachRemaining2(LongConsumer longConsumer) {
        int i7 = this.f19293a.f19294a.f19301d;
        while (true) {
            int i8 = this.f19587b;
            if (i8 >= i7) {
                return;
            }
            long[] jArr = this.f19293a.f19294a.f19299b;
            this.f19587b = i8 + 1;
            longConsumer.accept(jArr[i8]);
        }
    }
}
