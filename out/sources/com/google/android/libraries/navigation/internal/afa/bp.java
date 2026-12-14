package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gi;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class bp extends bv implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bz f19095a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final bt f19096h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp(bz bzVar) {
        super(bzVar);
        this.f19095a = bzVar;
        this.f19096h = new bt(bzVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bv
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        bt btVar = this.f19096h;
        btVar.f19100a = i7;
        ((Consumer) obj).accept(btVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        bt btVar = this.f19096h;
        btVar.f19100a = b();
        return btVar;
    }
}
