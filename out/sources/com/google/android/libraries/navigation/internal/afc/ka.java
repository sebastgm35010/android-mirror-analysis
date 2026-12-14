package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ka extends kg implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f20045a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ke f20046h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka(kk kkVar) {
        super(kkVar);
        this.f20045a = kkVar;
        this.f20046h = new ke(kkVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.afc.kg
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ke keVar = this.f20046h;
        keVar.f20050a = i7;
        obj.accept(keVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.c(consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        ke keVar = this.f20046h;
        keVar.f20050a = b();
        return keVar;
    }
}
