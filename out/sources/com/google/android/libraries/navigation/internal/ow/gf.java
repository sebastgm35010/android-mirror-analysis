package com.google.android.libraries.navigation.internal.ow;

/* JADX INFO: loaded from: classes4.dex */
final class gf implements com.google.android.libraries.navigation.internal.ya.br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ gi f30785a;

    public gf(gi giVar) {
        this.f30785a = giVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.br
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.libraries.geo.mapcore.renderer.ax axVar = (com.google.android.libraries.geo.mapcore.renderer.ax) this.f30785a.f30797j.a();
        com.google.android.libraries.navigation.internal.ya.br brVarA = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.gc
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Boolean.valueOf(((com.google.android.libraries.navigation.internal.nv.l) this.f30782a.f30785a.f30788a.a()).g());
            }
        });
        com.google.android.libraries.navigation.internal.ya.br brVarA2 = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.gd
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Boolean.valueOf(((com.google.android.libraries.navigation.internal.nv.l) this.f30783a.f30785a.f30788a.a()).z());
            }
        });
        com.google.android.libraries.navigation.internal.ya.br brVarA3 = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.ge
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Boolean.valueOf(((com.google.android.libraries.navigation.internal.nv.l) this.f30784a.f30785a.f30788a.a()).B());
            }
        });
        gi giVar = this.f30785a;
        return new com.google.android.libraries.navigation.internal.po.c(axVar, new com.google.android.libraries.navigation.internal.po.a(giVar.f30794g, giVar.f30791d, giVar.f30810w, giVar.f30801n, giVar.f30808u, giVar.f30803p, giVar.f30804q, giVar.f30809v, false, brVarA, brVarA2, brVarA3), this.f30785a.h(), this.f30785a.f30800m);
    }
}
