package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.hj;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class cn extends cv implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cy f19134a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn(cy cyVar) {
        super(cyVar);
        this.f19134a = cyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.cv
    public final /* bridge */ /* synthetic */ cv a(int i7, int i8, boolean z6) {
        return new cn(this.f19134a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ hj trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.cv
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((Consumer) obj).accept(new cs(this.f19134a, i7));
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19153f ? 1 : 65;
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
    public cn(cy cyVar, int i7, int i8, boolean z6) {
        super(cyVar, i7, i8, z6);
        this.f19134a = cyVar;
    }
}
