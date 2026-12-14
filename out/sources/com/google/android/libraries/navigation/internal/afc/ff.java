package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ff extends fk implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fo f19836a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff(fo foVar) {
        super(foVar);
        this.f19836a = foVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.afc.fk
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        obj.accept(this.f19836a.f19856a[i7]);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.c(consumer);
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f19836a.f19856a[b()];
    }
}
