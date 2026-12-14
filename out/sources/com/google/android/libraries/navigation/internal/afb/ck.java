package com.google.android.libraries.navigation.internal.afb;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ck extends cs implements com.google.android.libraries.navigation.internal.afc.hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cv f19361a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck(cv cvVar) {
        super(cvVar);
        this.f19361a = cvVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.cs
    public final /* bridge */ /* synthetic */ cs a(int i7, int i8, boolean z6) {
        return new ck(this.f19361a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.afc.hj trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.cs
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((Consumer) obj).accept(new cp(this.f19361a, i7));
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19380f ? 1 : 65;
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
    public ck(cv cvVar, int i7, int i8, boolean z6) {
        super(cvVar, i7, i8, z6);
        this.f19361a = cvVar;
    }
}
