package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class dn extends dr implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ du f19744a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dn(du duVar) {
        super(duVar);
        this.f19744a = duVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.dr
    public final /* bridge */ /* synthetic */ dr a(int i7, int i8, boolean z6) {
        return new dn(this.f19744a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ hj trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.dr
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((Consumer) obj).accept(this.f19744a.f19762b[i7]);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19758f ? 1 : 65;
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
        return (Spliterator) super.e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dn(du duVar, int i7, int i8, boolean z6) {
        super(duVar, i7, i8, z6);
        this.f19744a = duVar;
    }
}
