package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class kj extends kh implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f20066a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj(kk kkVar) {
        super(kkVar);
        this.f20066a = kkVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.kh
    public final /* bridge */ /* synthetic */ kh a(int i7, int i8, boolean z6) {
        return new kj(this.f20066a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ hj trySplit() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.afc.kh
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        obj.accept(this.f20066a.f20068b[i7]);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f20063f ? 0 : 64;
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.e(consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return super.f(consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator trySplit() {
        return (Spliterator) super.d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj(kk kkVar, int i7, int i8, boolean z6) {
        super(kkVar, i7, i8, z6);
        this.f20066a = kkVar;
    }
}
