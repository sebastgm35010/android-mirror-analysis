package com.google.android.libraries.navigation.internal.afc;

import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class cs extends com.google.android.libraries.navigation.internal.afb.ho implements com.google.android.libraries.navigation.internal.afb.hl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ct f19724a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cs(ct ctVar, int i7, int i8) {
        super(i7, i8);
        this.f19724a = ctVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm
    protected final long b(int i7) {
        return this.f19724a.f19725a.f19727c[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm
    protected final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.afb.hl c(int i7, int i8) {
        return new cs(this.f19724a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm, java.util.Spliterator
    public final int characteristics() {
        return 16720;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm, java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining(longConsumer);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm, java.util.Spliterator.OfLong
    /* JADX INFO: renamed from: forEachRemaining, reason: avoid collision after fix types in other method */
    public final void forEachRemaining2(LongConsumer longConsumer) {
        int i7 = this.f19724a.f19725a.f19728d;
        while (true) {
            int i8 = this.f19587b;
            if (i8 >= i7) {
                return;
            }
            long[] jArr = this.f19724a.f19725a.f19727c;
            this.f19587b = i8 + 1;
            longConsumer.accept(jArr[i8]);
        }
    }
}
