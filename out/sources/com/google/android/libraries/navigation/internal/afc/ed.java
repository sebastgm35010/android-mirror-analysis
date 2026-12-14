package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ed extends hm implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ee f19788a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed(ee eeVar, int i7, int i8) {
        super(i7, i8);
        this.f19788a = eeVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final /* bridge */ /* synthetic */ hj a(int i7, int i8) {
        return new ed(this.f19788a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final Object c(int i7) {
        return this.f19788a.f19789a.f19791b[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk, java.util.Spliterator
    public final int characteristics() {
        return 16464;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk, java.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        int i7 = this.f19788a.f19789a.f19792c;
        while (true) {
            int i8 = this.f19939b;
            if (i8 >= i7) {
                return;
            }
            Object[] objArr = this.f19788a.f19789a.f19791b;
            this.f19939b = i8 + 1;
            consumer.accept(objArr[i8]);
        }
    }
}
