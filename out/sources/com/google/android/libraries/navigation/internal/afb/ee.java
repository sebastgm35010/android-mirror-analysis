package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ee extends em implements com.google.android.libraries.navigation.internal.afc.gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ eq f19452a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ek f19453h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee(eq eqVar) {
        super(eqVar);
        this.f19452a = eqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.em
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ek ekVar = new ek(this.f19452a, i7);
        this.f19453h = ekVar;
        ((Consumer) obj).accept(ekVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        ek ekVar = new ek(this.f19452a, b());
        this.f19453h = ekVar;
        return ekVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.em, java.util.Iterator
    public final void remove() {
        super.remove();
        this.f19453h.f19460a = -1;
    }
}
