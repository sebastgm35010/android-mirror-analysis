package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ih extends im implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ iq f19965a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih(iq iqVar) {
        super(iqVar);
        this.f19965a = iqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.im
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ((Consumer) obj).accept(this.f19965a.f19985a[i7]);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f19965a.f19985a[c()];
    }
}
