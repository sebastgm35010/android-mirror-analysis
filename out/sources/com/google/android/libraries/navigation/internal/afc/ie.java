package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ie extends im implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ iq f19960a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ik f19961h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie(iq iqVar) {
        super(iqVar);
        this.f19960a = iqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.im
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ik ikVar = new ik(this.f19960a, i7);
        this.f19961h = ikVar;
        ((Consumer) obj).accept(ikVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        ik ikVar = new ik(this.f19960a, c());
        this.f19961h = ikVar;
        return ikVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.im, java.util.Iterator
    public final void remove() {
        super.remove();
        this.f19961h.f19968a = -1;
    }
}
