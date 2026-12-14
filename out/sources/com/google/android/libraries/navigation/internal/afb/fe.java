package com.google.android.libraries.navigation.internal.afb;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class fe extends fm implements com.google.android.libraries.navigation.internal.afc.hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fp f19495a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe(fp fpVar) {
        super(fpVar);
        this.f19495a = fpVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.fm
    public final /* bridge */ /* synthetic */ fm a(int i7, int i8, boolean z6) {
        return new fe(this.f19495a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.afc.hj trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.fm
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((Consumer) obj).accept(new fj(this.f19495a, i7));
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19514f ? 1 : 65;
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
    public fe(fp fpVar, int i7, int i8, boolean z6) {
        super(fpVar, i7, i8, z6);
        this.f19495a = fpVar;
    }
}
