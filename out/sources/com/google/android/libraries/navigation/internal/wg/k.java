package com.google.android.libraries.navigation.internal.wg;

import com.google.android.libraries.navigation.internal.ys.av;
import com.google.android.libraries.navigation.internal.ys.bc;

/* JADX INFO: loaded from: classes4.dex */
final class k implements com.google.android.libraries.navigation.internal.wi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ av f38670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m f38671b;

    public k(m mVar, av avVar) {
        this.f38670a = avVar;
        this.f38671b = mVar;
    }

    @Override // com.google.android.libraries.navigation.internal.wi.c
    public final void a(com.google.android.libraries.navigation.internal.wi.b bVar) {
        long j7 = ((com.google.android.libraries.navigation.internal.wi.a) bVar).f38683c;
        if (j7 != 0) {
            av avVar = this.f38670a;
            if (!avVar.f15117b.G()) {
                avVar.x();
            }
            bc bcVar = (bc) avVar.f15117b;
            bc bcVar2 = bc.f40705a;
            bcVar.f40707b |= 536870912;
            bcVar.f40728w = j7;
        }
        this.f38671b.f38678a.f((bc) this.f38670a.v());
    }

    @Override // com.google.android.libraries.navigation.internal.wi.c
    public final void b() {
        this.f38671b.f38678a.f((bc) this.f38670a.v());
    }
}
