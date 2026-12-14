package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gi;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class bn extends bv implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bz f19092a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private bt f19093h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn(bz bzVar) {
        super(bzVar);
        this.f19092a = bzVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bv
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        bt btVar = new bt(this.f19092a, i7);
        this.f19093h = btVar;
        ((Consumer) obj).accept(btVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        bt btVar = new bt(this.f19092a, b());
        this.f19093h = btVar;
        return btVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bv, java.util.Iterator
    public final void remove() {
        super.remove();
        this.f19093h.f19100a = -1;
    }
}
