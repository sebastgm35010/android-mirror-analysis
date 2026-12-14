package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class di extends dq implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ du f19737a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Cdo f19738h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di(du duVar) {
        super(duVar);
        this.f19737a = duVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.dq
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        Cdo cdo = new Cdo(this.f19737a, i7);
        this.f19738h = cdo;
        ((Consumer) obj).accept(cdo);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Cdo cdo = new Cdo(this.f19737a, b());
        this.f19738h = cdo;
        return cdo;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.dq, java.util.Iterator
    public final void remove() {
        super.remove();
        this.f19738h.f19745a = -1;
    }
}
