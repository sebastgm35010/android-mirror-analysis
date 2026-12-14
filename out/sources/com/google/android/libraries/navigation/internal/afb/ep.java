package com.google.android.libraries.navigation.internal.afb;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ep extends en implements com.google.android.libraries.navigation.internal.afc.hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ eq f19476a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep(eq eqVar) {
        super(eqVar);
        this.f19476a = eqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.en
    public final /* bridge */ /* synthetic */ en a(int i7, int i8, boolean z6) {
        return new ep(this.f19476a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.afc.hj trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.en
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((Consumer) obj).accept(this.f19476a.f19478b[i7]);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19473f ? 0 : 64;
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
    public ep(eq eqVar, int i7, int i8, boolean z6) {
        super(eqVar, i7, i8, z6);
        this.f19476a = eqVar;
    }
}
