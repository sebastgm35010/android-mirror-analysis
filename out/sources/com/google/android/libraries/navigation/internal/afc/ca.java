package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ca extends cf implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cj f19678a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca(cj cjVar) {
        super(cjVar);
        this.f19678a = cjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.cf
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ((Consumer) obj).accept(this.f19678a.f19698a[i7]);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f19678a.f19698a[b()];
    }
}
