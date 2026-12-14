package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class jm extends jk implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ jn f20026a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm(jn jnVar) {
        super(jnVar);
        this.f20026a = jnVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.jk
    public final /* bridge */ /* synthetic */ jk a(int i7, int i8, boolean z6) {
        return new jm(this.f20026a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ hj trySplit() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.afc.jk
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        obj.accept(this.f20026a.f20028b[i7]);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f20023f ? 0 : 64;
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.e(consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return super.f(consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator trySplit() {
        return (Spliterator) super.d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm(jn jnVar, int i7, int i8, boolean z6) {
        super(jnVar, i7, i8, z6);
        this.f20026a = jnVar;
    }
}
