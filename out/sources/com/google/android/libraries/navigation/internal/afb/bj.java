package com.google.android.libraries.navigation.internal.afb;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class bj extends br implements com.google.android.libraries.navigation.internal.afc.hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bu f19316a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj(bu buVar) {
        super(buVar);
        this.f19316a = buVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.br
    public final /* bridge */ /* synthetic */ br a(int i7, int i8, boolean z6) {
        return new bj(this.f19316a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.afc.hj trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.br
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((Consumer) obj).accept(new bo(this.f19316a, i7));
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19335f ? 1 : 65;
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
    public bj(bu buVar, int i7, int i8, boolean z6) {
        super(buVar, i7, i8, z6);
        this.f19316a = buVar;
    }
}
