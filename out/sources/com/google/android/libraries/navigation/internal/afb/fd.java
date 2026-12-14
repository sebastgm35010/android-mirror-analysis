package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class fd extends fl implements com.google.android.libraries.navigation.internal.afc.gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fp f19493a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private fj f19494h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd(fp fpVar) {
        super(fpVar);
        this.f19493a = fpVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.fl
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        fj fjVar = new fj(this.f19493a, i7);
        this.f19494h = fjVar;
        ((Consumer) obj).accept(fjVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        fj fjVar = new fj(this.f19493a, b());
        this.f19494h = fjVar;
        return fjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.fl, java.util.Iterator
    public final void remove() {
        super.remove();
        this.f19494h.f19501a = -1;
    }
}
