package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class kr extends ho {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ks f20087a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr(ks ksVar) {
        super(ksVar.f19623b);
        this.f20087a = ksVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final /* bridge */ /* synthetic */ hj a(int i7, int i8) {
        return new kr(this.f20087a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final Object c(int i7) {
        return this.f20087a.f20088d.f20089a[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ho
    protected final int d() {
        return this.f20087a.f19624c;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk, java.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        int iE = e();
        while (true) {
            int i7 = this.f19939b;
            if (i7 >= iE) {
                return;
            }
            Object[] objArr = this.f20087a.f20088d.f20089a;
            this.f19939b = i7 + 1;
            consumer.accept(objArr[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk, java.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        if (this.f19939b >= e()) {
            return false;
        }
        Object[] objArr = this.f20087a.f20088d.f20089a;
        int i7 = this.f19939b;
        this.f19939b = i7 + 1;
        consumer.accept(objArr[i7]);
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private kr(ks ksVar, int i7, int i8) {
        super(i7, i8);
        this.f20087a = ksVar;
    }
}
