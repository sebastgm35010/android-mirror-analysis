package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class cj extends cr implements com.google.android.libraries.navigation.internal.afc.gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cv f19359a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private cp f19360h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(cv cvVar) {
        super(cvVar);
        this.f19359a = cvVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.cr
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        cp cpVar = new cp(this.f19359a, i7);
        this.f19360h = cpVar;
        ((Consumer) obj).accept(cpVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        cp cpVar = new cp(this.f19359a, b());
        this.f19360h = cpVar;
        return cpVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.cr, java.util.Iterator
    public final void remove() {
        super.remove();
        this.f19360h.f19367a = -1;
    }
}
