package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class ee extends com.google.android.libraries.navigation.internal.aer.bu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ef f18810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aer.bu f18811b;

    public ee(ef efVar, com.google.android.libraries.navigation.internal.aer.bu buVar) {
        this.f18810a = efVar;
        this.f18811b = buVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.bu
    public final void a(com.google.android.libraries.navigation.internal.aer.cl clVar) {
        this.f18811b.a(clVar);
        this.f18810a.f18814d.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aeu.ed
            @Override // java.lang.Runnable
            public final void run() {
                ef efVar = this.f18809a.f18810a;
                efVar.f18813c.b(new eb(efVar));
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.aer.bu
    public final void b(com.google.android.libraries.navigation.internal.aer.bw bwVar) {
        com.google.android.libraries.navigation.internal.aer.c cVar = bwVar.f18394b;
        com.google.android.libraries.navigation.internal.aer.b bVar = ef.f18812b;
        if (cVar.a(bVar) != null) {
            throw new IllegalStateException("RetryingNameResolver can only be used once to wrap a NameResolver");
        }
        com.google.android.libraries.navigation.internal.aer.bu buVar = this.f18811b;
        com.google.android.libraries.navigation.internal.aer.bv bvVar = new com.google.android.libraries.navigation.internal.aer.bv();
        bvVar.f18390a = bwVar.f18393a;
        com.google.android.libraries.navigation.internal.aer.c cVar2 = bwVar.f18394b;
        bvVar.f18391b = cVar2;
        bvVar.f18392c = bwVar.f18395c;
        com.google.android.libraries.navigation.internal.aer.a aVar = new com.google.android.libraries.navigation.internal.aer.a(cVar2);
        aVar.b(bVar, new ec(this.f18810a));
        bvVar.f18391b = aVar.a();
        buVar.b(bvVar.a());
    }
}
