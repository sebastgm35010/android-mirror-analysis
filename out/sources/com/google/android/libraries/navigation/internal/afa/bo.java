package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.hj;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class bo extends bw implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bz f19094a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bo(bz bzVar) {
        super(bzVar);
        this.f19094a = bzVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bw
    public final /* bridge */ /* synthetic */ bw a(int i7, int i8, boolean z6) {
        return new bo(this.f19094a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ hj trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bw
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((Consumer) obj).accept(new bt(this.f19094a, i7));
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19113f ? 1 : 65;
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
    public bo(bz bzVar, int i7, int i8, boolean z6) {
        super(bzVar, i7, i8, z6);
        this.f19094a = bzVar;
    }
}
