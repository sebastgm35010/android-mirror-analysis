package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class dl extends dq implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ du f19742a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl(du duVar) {
        super(duVar);
        this.f19742a = duVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.dq
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ((Consumer) obj).accept(this.f19742a.f19762b[i7]);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f19742a.f19762b[b()];
    }
}
