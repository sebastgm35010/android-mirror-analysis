package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gi;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class cm extends cu implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cy f19132a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private cs f19133h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm(cy cyVar) {
        super(cyVar);
        this.f19132a = cyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.cu
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        cs csVar = new cs(this.f19132a, i7);
        this.f19133h = csVar;
        ((Consumer) obj).accept(csVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        cs csVar = new cs(this.f19132a, b());
        this.f19133h = csVar;
        return csVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.cu, java.util.Iterator
    public final void remove() {
        super.remove();
        this.f19133h.f19140a = -1;
    }
}
