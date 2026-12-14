package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class cl extends cr implements com.google.android.libraries.navigation.internal.afc.gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cv f19362a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final cp f19363h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl(cv cvVar) {
        super(cvVar);
        this.f19362a = cvVar;
        this.f19363h = new cp(cvVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.cr
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        cp cpVar = this.f19363h;
        cpVar.f19367a = i7;
        ((Consumer) obj).accept(cpVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        cp cpVar = this.f19363h;
        cpVar.f19367a = b();
        return cpVar;
    }
}
