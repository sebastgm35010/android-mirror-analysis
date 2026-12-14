package com.google.android.libraries.navigation.internal.cr;

import android.content.Context;
import android.content.res.Resources;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f21866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f21867b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Resources f21870e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.br f21872g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f21868c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f21869d = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final cm f21871f = new cm();

    public w(com.google.android.libraries.navigation.internal.aei.a aVar, final com.google.android.libraries.navigation.internal.no.i iVar, Context context) {
        this.f21866a = aVar;
        this.f21870e = context.getResources();
        this.f21867b = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.cr.q
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return iVar.b().a();
            }
        });
        this.f21872g = com.google.android.libraries.navigation.internal.ya.bw.a(new r(aVar));
    }

    public final com.google.android.libraries.navigation.internal.nu.j a(com.google.android.libraries.geo.mapcore.api.model.r rVar, int i7, int i8) {
        int i9;
        com.google.android.libraries.navigation.internal.ya.br brVarA;
        t tVar = new t(i7, i8);
        u uVar = (u) this.f21869d.get(tVar);
        if (uVar == null) {
            com.google.android.libraries.geo.mapcore.renderer.k kVar = new com.google.android.libraries.geo.mapcore.renderer.k(this.f21870e, i7);
            if (kVar.a() != null) {
                brVarA = com.google.android.libraries.navigation.internal.ya.bw.a(new s(this, kVar, i8));
                i9 = ((com.google.android.libraries.geo.mapcore.renderer.g) kVar.b()).f5082a;
                this.f21869d.put(tVar, new u(brVarA, i9));
            } else {
                brVarA = this.f21872g;
                i9 = 0;
            }
        } else {
            i9 = uVar.f21865b;
            brVarA = uVar.f21864a;
        }
        return ((com.google.android.libraries.navigation.internal.nw.h) this.f21867b.a()).c(rVar.f3765a, rVar.f3766b, 4, i9, true, (com.google.android.libraries.navigation.internal.nu.an) brVarA.a(), true, false, 2);
    }
}
