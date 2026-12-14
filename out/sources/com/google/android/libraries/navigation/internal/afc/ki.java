package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ki extends kg implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f20065a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki(kk kkVar) {
        super(kkVar);
        this.f20065a = kkVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.afc.kg
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        obj.accept(this.f20065a.f20068b[i7]);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.c(consumer);
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f20065a.f20068b[b()];
    }
}
