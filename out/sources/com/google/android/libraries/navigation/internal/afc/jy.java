package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class jy extends kg implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f20042a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ke f20043h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy(kk kkVar) {
        super(kkVar);
        this.f20042a = kkVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.afc.kg
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ke keVar = new ke(this.f20042a, i7);
        this.f20043h = keVar;
        obj.accept(keVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.c(consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        ke keVar = new ke(this.f20042a, b());
        this.f20043h = keVar;
        return keVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.kg, java.util.Iterator
    public final void remove() {
        super.remove();
        this.f20043h.f20050a = -1;
    }
}
