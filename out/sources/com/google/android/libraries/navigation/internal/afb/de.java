package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class de extends com.google.android.libraries.navigation.internal.afc.hm implements com.google.android.libraries.navigation.internal.afc.hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ df f19410a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de(df dfVar, int i7, int i8) {
        super(i7, i8);
        this.f19410a = dfVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.afc.hj a(int i7, int i8) {
        return new de(this.f19410a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final Object c(int i7) {
        return this.f19410a.f19411a.f19413b[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk, java.util.Spliterator
    public final int characteristics() {
        return 16464;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk, java.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        int i7 = this.f19410a.f19411a.f19414c;
        while (true) {
            int i8 = this.f19939b;
            if (i8 >= i7) {
                return;
            }
            Object[] objArr = this.f19410a.f19411a.f19413b;
            this.f19939b = i8 + 1;
            consumer.accept(objArr[i8]);
        }
    }
}
