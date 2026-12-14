package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ff extends fl implements com.google.android.libraries.navigation.internal.afc.gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fp f19496a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final fj f19497h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff(fp fpVar) {
        super(fpVar);
        this.f19496a = fpVar;
        this.f19497h = new fj(fpVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.fl
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        fj fjVar = this.f19497h;
        fjVar.f19501a = i7;
        ((Consumer) obj).accept(fjVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        fj fjVar = this.f19497h;
        fjVar.f19501a = b();
        return fjVar;
    }
}
