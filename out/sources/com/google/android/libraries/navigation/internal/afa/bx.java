package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gi;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class bx extends bv implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bz f19115a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx(bz bzVar) {
        super(bzVar);
        this.f19115a = bzVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bv
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ((Consumer) obj).accept(this.f19115a.f19118b[i7]);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f19115a.f19118b[b()];
    }
}
