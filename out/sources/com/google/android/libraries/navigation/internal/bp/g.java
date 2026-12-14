package com.google.android.libraries.navigation.internal.bp;

/* JADX INFO: loaded from: classes4.dex */
final class g implements com.google.android.libraries.navigation.internal.qi.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.hm.x f20671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.bq.b f20672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ h f20673c;

    public g(h hVar, com.google.android.libraries.navigation.internal.hm.x xVar, com.google.android.libraries.navigation.internal.bq.b bVar) {
        this.f20671a = xVar;
        this.f20672b = bVar;
        this.f20673c = hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qi.g
    public final synchronized void a(com.google.android.libraries.navigation.internal.qi.k kVar) {
        final com.google.android.libraries.navigation.internal.mu.ah ahVarF;
        if (!kVar.o() || (ahVarF = kVar.f(this.f20671a)) == null) {
            return;
        }
        this.f20673c.f20674a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.bp.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f20669a.f20672b.a(ahVarF);
            }
        });
    }
}
