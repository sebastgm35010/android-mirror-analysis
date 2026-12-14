package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class eo extends em implements com.google.android.libraries.navigation.internal.afc.gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ eq f19475a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo(eq eqVar) {
        super(eqVar);
        this.f19475a = eqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.em
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ((Consumer) obj).accept(this.f19475a.f19478b[i7]);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f19475a.f19478b[b()];
    }
}
