package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class bg extends be implements com.google.android.libraries.navigation.internal.aez.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bi f19652a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg(bi biVar) {
        super(biVar);
        this.f19652a = biVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.v
    public final float a() {
        return this.f19652a.f19655b[d()];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.be
    public final /* bridge */ /* synthetic */ void aR(Object obj, int i7) {
        ((com.google.android.libraries.navigation.internal.aez.s) obj).c(this.f19652a.f19655b[i7]);
    }

    @Override // com.google.android.libraries.navigation.internal.aez.v
    public final /* synthetic */ Float b() {
        return com.google.android.libraries.navigation.internal.aez.u.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aez.v
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ void forEachRemaining(com.google.android.libraries.navigation.internal.aez.s sVar) {
        super.forEachRemaining((Object) sVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aez.v, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        com.google.android.libraries.navigation.internal.aez.u.e(this, consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return b();
    }
}
