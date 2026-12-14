package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ax extends bf implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bi f19631a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax(bi biVar) {
        super(biVar);
        this.f19631a = biVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bf
    public final /* bridge */ /* synthetic */ bf aS(int i7, int i8, boolean z6) {
        return new ax(this.f19631a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ hj trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bf
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((Consumer) obj).accept(new bc(this.f19631a, i7));
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19650f ? 1 : 65;
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return super.tryAdvance((Object) consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator trySplit() {
        return (Spliterator) super.d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax(bi biVar, int i7, int i8, boolean z6) {
        super(biVar, i7, i8, z6);
        this.f19631a = biVar;
    }
}
