package com.google.android.libraries.navigation.internal.ow;

/* JADX INFO: loaded from: classes4.dex */
final class ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ az f30357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.o f30358b;

    public ay(az azVar, com.google.android.libraries.geo.mapcore.api.model.o oVar) {
        this.f30357a = azVar;
        this.f30358b = oVar;
    }

    public final gs a(com.google.android.libraries.navigation.internal.ox.h hVar) {
        az azVar = this.f30357a;
        gr avVar = azVar.f30370n ? new av(azVar) : new aw(azVar);
        az azVar2 = this.f30357a;
        int i7 = azVar2.f30369m ? 2 : 1;
        com.google.android.libraries.geo.mapcore.api.model.o oVar = this.f30358b;
        int i8 = az.f30359c;
        az.f30359c = i8 + 1;
        return new gs(hVar, avVar, oVar, i7, azVar2.f30363g, i8, new com.google.android.libraries.navigation.internal.pz.d(azVar2.f30371o, gs.b(i8)));
    }
}
