package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class eg extends em implements com.google.android.libraries.navigation.internal.afc.gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ eq f19455a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ek f19456h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg(eq eqVar) {
        super(eqVar);
        this.f19455a = eqVar;
        this.f19456h = new ek(eqVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.em
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ek ekVar = this.f19456h;
        ekVar.f19460a = i7;
        ((Consumer) obj).accept(ekVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        ek ekVar = this.f19456h;
        ekVar.f19460a = b();
        return ekVar;
    }
}
