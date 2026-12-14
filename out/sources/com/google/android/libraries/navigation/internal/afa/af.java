package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.hj;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class af extends an implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ aq f19024a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af(aq aqVar) {
        super(aqVar);
        this.f19024a = aqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.an
    public final /* bridge */ /* synthetic */ an a(int i7, int i8, boolean z6) {
        return new af(this.f19024a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ hj trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.an
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((Consumer) obj).accept(new ak(this.f19024a, i7));
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19043f ? 1 : 65;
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
    public af(aq aqVar, int i7, int i8, boolean z6) {
        super(aqVar, i7, i8, z6);
        this.f19024a = aqVar;
    }
}
