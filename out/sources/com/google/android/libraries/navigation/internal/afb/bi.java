package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class bi extends bq implements com.google.android.libraries.navigation.internal.afc.gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bu f19314a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private bo f19315h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bu buVar) {
        super(buVar);
        this.f19314a = buVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.bq
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        bo boVar = new bo(this.f19314a, i7);
        this.f19315h = boVar;
        ((Consumer) obj).accept(boVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        bo boVar = new bo(this.f19314a, b());
        this.f19315h = boVar;
        return boVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.bq, java.util.Iterator
    public final void remove() {
        super.remove();
        this.f19315h.f19322a = -1;
    }
}
