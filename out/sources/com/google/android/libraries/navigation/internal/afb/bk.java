package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class bk extends bq implements com.google.android.libraries.navigation.internal.afc.gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bu f19317a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final bo f19318h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(bu buVar) {
        super(buVar);
        this.f19317a = buVar;
        this.f19318h = new bo(buVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.bq
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        bo boVar = this.f19318h;
        boVar.f19322a = i7;
        ((Consumer) obj).accept(boVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        bo boVar = this.f19318h;
        boVar.f19322a = b();
        return boVar;
    }
}
