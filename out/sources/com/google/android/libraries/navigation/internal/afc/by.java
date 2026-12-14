package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class by extends cg implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cj f19675a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public by(cj cjVar) {
        super(cjVar);
        this.f19675a = cjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.cg
    public final /* bridge */ /* synthetic */ cg a(int i7, int i8, boolean z6) {
        return new by(this.f19675a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ hj trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.cg
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((Consumer) obj).accept(new cd(this.f19675a, i7));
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
    public by(cj cjVar, int i7, int i8, boolean z6) {
        super(cjVar, i7, i8, z6);
        this.f19675a = cjVar;
    }
}
