package com.google.android.libraries.navigation.internal.ow;

/* JADX INFO: loaded from: classes4.dex */
final class fz implements com.google.android.libraries.navigation.internal.ya.br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.nv.p f30772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.hi.d f30773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.ih.e f30774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.mb.b f30775d;

    public fz(com.google.android.libraries.navigation.internal.nv.p pVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.ih.e eVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f30772a = pVar;
        this.f30773b = dVar;
        this.f30774c = eVar;
        this.f30775d = bVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.br
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.libraries.navigation.internal.aff.a aVar = new com.google.android.libraries.navigation.internal.aff.a() { // from class: com.google.android.libraries.navigation.internal.ow.fy
            @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
            public final Object a() {
                return this.f30771a.f30773b.i(com.google.android.libraries.navigation.internal.hi.y.B, "");
            }
        };
        com.google.android.libraries.navigation.internal.iv.a aVarC = com.google.android.libraries.navigation.internal.iv.a.c(new com.google.android.libraries.navigation.internal.ql.f(this.f30774c, this.f30775d));
        com.google.android.libraries.navigation.internal.yc.fu fuVar = com.google.android.libraries.navigation.internal.oh.d.f29904a;
        com.google.android.libraries.navigation.internal.nv.p pVar = this.f30772a;
        boolean z6 = false;
        if (((com.google.android.libraries.navigation.internal.nv.d) pVar.b()).f29556b && !((com.google.android.libraries.navigation.internal.nv.f) pVar.c()).f29603a) {
            z6 = true;
        }
        return new com.google.android.libraries.navigation.internal.oh.d(z6, pVar.c(), aVar, aVarC);
    }
}
