package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class cc extends cg implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cj f19680a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(cj cjVar) {
        super(cjVar);
        this.f19680a = cjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.cg
    public final /* bridge */ /* synthetic */ cg a(int i7, int i8, boolean z6) {
        return new cc(this.f19680a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ hj trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.cg
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((Consumer) obj).accept(this.f19680a.f19698a[i7]);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19694f ? 1 : 65;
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
    public cc(cj cjVar, int i7, int i8, boolean z6) {
        super(cjVar, i7, i8, z6);
        this.f19680a = cjVar;
    }
}
