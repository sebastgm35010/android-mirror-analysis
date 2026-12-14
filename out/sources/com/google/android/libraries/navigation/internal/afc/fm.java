package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class fm extends fk implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fo f19854a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm(fo foVar) {
        super(foVar);
        this.f19854a = foVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.afc.fk
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        obj.accept(this.f19854a.f19857b[i7]);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.c(consumer);
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f19854a.f19857b[b()];
    }
}
