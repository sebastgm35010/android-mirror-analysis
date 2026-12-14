package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class bx extends cf implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cj f19673a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private cd f19674h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx(cj cjVar) {
        super(cjVar);
        this.f19673a = cjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.cf
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        cd cdVar = new cd(this.f19673a, i7);
        this.f19674h = cdVar;
        ((Consumer) obj).accept(cdVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        cd cdVar = new cd(this.f19673a, b());
        this.f19674h = cdVar;
        return cdVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.cf, java.util.Iterator
    public final void remove() {
        super.remove();
        this.f19674h.f19681a = -1;
    }
}
