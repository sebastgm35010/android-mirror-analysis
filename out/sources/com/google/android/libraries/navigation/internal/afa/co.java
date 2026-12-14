package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gi;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class co extends cu implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cy f19135a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final cs f19136h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co(cy cyVar) {
        super(cyVar);
        this.f19135a = cyVar;
        this.f19136h = new cs(cyVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.cu
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        cs csVar = this.f19136h;
        csVar.f19140a = i7;
        ((Consumer) obj).accept(csVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        cs csVar = this.f19136h;
        csVar.f19140a = b();
        return csVar;
    }
}
