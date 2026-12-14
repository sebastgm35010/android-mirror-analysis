package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.google.android.libraries.navigation.internal.afc.if, reason: invalid class name */
/* JADX INFO: loaded from: classes4.dex */
final class Cif extends in implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ iq f19962a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cif(iq iqVar) {
        super(iqVar);
        this.f19962a = iqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.in
    public final /* bridge */ /* synthetic */ in a(int i7, int i8, boolean z6) {
        return new Cif(this.f19962a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ hj trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.in
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((Consumer) obj).accept(new ik(this.f19962a, i7));
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19981f ? 1 : 65;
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
    public Cif(iq iqVar, int i7, int i8, boolean z6) {
        super(iqVar, i7, i8, z6);
        this.f19962a = iqVar;
    }
}
