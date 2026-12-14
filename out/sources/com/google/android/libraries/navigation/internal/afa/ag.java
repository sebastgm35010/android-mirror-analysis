package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gi;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ag extends am implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ aq f19025a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ak f19026h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag(aq aqVar) {
        super(aqVar);
        this.f19025a = aqVar;
        this.f19026h = new ak(aqVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.am
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ak akVar = this.f19026h;
        akVar.f19030a = i7;
        ((Consumer) obj).accept(akVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        ak akVar = this.f19026h;
        akVar.f19030a = b();
        return akVar;
    }
}
