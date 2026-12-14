package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class je extends jj implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ jn f20007a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je(jn jnVar) {
        super(jnVar);
        this.f20007a = jnVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.afc.jj
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        obj.accept(this.f20007a.f20027a[i7]);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.d(consumer);
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f20007a.f20027a[c()];
    }
}
