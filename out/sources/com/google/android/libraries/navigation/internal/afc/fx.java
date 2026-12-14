package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class fx extends ho {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fy f19876a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx(fy fyVar) {
        super(fyVar.f20106b);
        this.f19876a = fyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final /* bridge */ /* synthetic */ hj a(int i7, int i8) {
        return new fx(this.f19876a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final Object c(int i7) {
        return this.f19876a.f19877d.f19878a[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ho
    protected final int d() {
        return this.f19876a.f20107c;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk, java.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        int iE = e();
        while (true) {
            int i7 = this.f19939b;
            if (i7 >= iE) {
                return;
            }
            Object[] objArr = this.f19876a.f19877d.f19878a;
            this.f19939b = i7 + 1;
            consumer.accept(objArr[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk, java.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        if (this.f19939b >= e()) {
            return false;
        }
        Object[] objArr = this.f19876a.f19877d.f19878a;
        int i7 = this.f19939b;
        this.f19939b = i7 + 1;
        consumer.accept(objArr[i7]);
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private fx(fy fyVar, int i7, int i8) {
        super(i7, i8);
        this.f19876a = fyVar;
    }
}
