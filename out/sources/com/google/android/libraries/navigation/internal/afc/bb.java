package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class bb extends bf implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bi f19636a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb(bi biVar) {
        super(biVar);
        this.f19636a = biVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bf
    public final /* bridge */ /* synthetic */ bf aS(int i7, int i8, boolean z6) {
        return new bb(this.f19636a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ hj trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bf
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((Consumer) obj).accept(this.f19636a.f19654a[i7]);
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
    public bb(bi biVar, int i7, int i8, boolean z6) {
        super(biVar, i7, i8, z6);
        this.f19636a = biVar;
    }
}
