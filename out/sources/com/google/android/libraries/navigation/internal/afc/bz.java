package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class bz extends cf implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cj f19676a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final cd f19677h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bz(cj cjVar) {
        super(cjVar);
        this.f19676a = cjVar;
        this.f19677h = new cd(cjVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.cf
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        cd cdVar = this.f19677h;
        cdVar.f19681a = i7;
        ((Consumer) obj).accept(cdVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        cd cdVar = this.f19677h;
        cdVar.f19681a = b();
        return cdVar;
    }
}
