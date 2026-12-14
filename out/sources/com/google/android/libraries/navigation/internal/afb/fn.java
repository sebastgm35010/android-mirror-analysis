package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class fn extends fl implements com.google.android.libraries.navigation.internal.afc.gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fp f19516a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn(fp fpVar) {
        super(fpVar);
        this.f19516a = fpVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.fl
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ((Consumer) obj).accept(this.f19516a.f19519b[i7]);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f19516a.f19519b[b()];
    }
}
