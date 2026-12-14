package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gi;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class cw extends cu implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cy f19155a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw(cy cyVar) {
        super(cyVar);
        this.f19155a = cyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.cu
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ((Consumer) obj).accept(this.f19155a.f19158b[i7]);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f19155a.f19158b[b()];
    }
}
