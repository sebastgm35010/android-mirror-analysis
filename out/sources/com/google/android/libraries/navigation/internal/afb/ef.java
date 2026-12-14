package com.google.android.libraries.navigation.internal.afb;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ef extends en implements com.google.android.libraries.navigation.internal.afc.hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ eq f19454a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef(eq eqVar) {
        super(eqVar);
        this.f19454a = eqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.en
    public final /* bridge */ /* synthetic */ en a(int i7, int i8, boolean z6) {
        return new ef(this.f19454a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.afc.hj trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.en
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((Consumer) obj).accept(new ek(this.f19454a, i7));
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19473f ? 1 : 65;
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
    public ef(eq eqVar, int i7, int i8, boolean z6) {
        super(eqVar, i7, i8, z6);
        this.f19454a = eqVar;
    }
}
