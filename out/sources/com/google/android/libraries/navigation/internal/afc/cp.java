package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class cp extends hm implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cq f19720a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cp(cq cqVar, int i7, int i8) {
        super(i7, i8);
        this.f19720a = cqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final /* bridge */ /* synthetic */ hj a(int i7, int i8) {
        return new cp(this.f19720a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final Object c(int i7) {
        return this.f19720a.f19721a.f19726b[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk, java.util.Spliterator
    public final int characteristics() {
        return 16465;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk, java.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        int i7 = this.f19720a.f19721a.f19728d;
        while (true) {
            int i8 = this.f19939b;
            if (i8 >= i7) {
                return;
            }
            Object[] objArr = this.f19720a.f19721a.f19726b;
            this.f19939b = i8 + 1;
            consumer.accept(objArr[i8]);
        }
    }
}
