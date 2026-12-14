package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gi;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ae extends am implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ aq f19022a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ak f19023h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae(aq aqVar) {
        super(aqVar);
        this.f19022a = aqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.am
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ak akVar = new ak(this.f19022a, i7);
        this.f19023h = akVar;
        ((Consumer) obj).accept(akVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        ak akVar = new ak(this.f19022a, b());
        this.f19023h = akVar;
        return akVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.am, java.util.Iterator
    public final void remove() {
        super.remove();
        this.f19023h.f19030a = -1;
    }
}
