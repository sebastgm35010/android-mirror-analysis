package com.google.android.libraries.navigation.internal.afb;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class fo extends fm implements com.google.android.libraries.navigation.internal.afc.hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fp f19517a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo(fp fpVar) {
        super(fpVar);
        this.f19517a = fpVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.fm
    public final /* bridge */ /* synthetic */ fm a(int i7, int i8, boolean z6) {
        return new fo(this.f19517a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.afc.hj trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.fm
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((Consumer) obj).accept(this.f19517a.f19519b[i7]);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19514f ? 0 : 64;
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
    public fo(fp fpVar, int i7, int i8, boolean z6) {
        super(fpVar, i7, i8, z6);
        this.f19517a = fpVar;
    }
}
