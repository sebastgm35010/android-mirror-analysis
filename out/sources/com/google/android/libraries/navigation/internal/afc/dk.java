package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class dk extends dq implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ du f19740a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Cdo f19741h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk(du duVar) {
        super(duVar);
        this.f19740a = duVar;
        this.f19741h = new Cdo(duVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.dq
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        Cdo cdo = this.f19741h;
        cdo.f19745a = i7;
        ((Consumer) obj).accept(cdo);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Cdo cdo = this.f19741h;
        cdo.f19745a = b();
        return cdo;
    }
}
