package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class fh extends fl implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fo f19838a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh(fo foVar) {
        super(foVar);
        this.f19838a = foVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.fl
    public final /* bridge */ /* synthetic */ fl a(int i7, int i8, boolean z6) {
        return new fh(this.f19838a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ hj trySplit() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.afc.fl
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        obj.accept(this.f19838a.f19856a[i7]);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19852f ? 1 : 65;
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
    public fh(fo foVar, int i7, int i8, boolean z6) {
        super(foVar, i7, i8, z6);
        this.f19838a = foVar;
    }
}
