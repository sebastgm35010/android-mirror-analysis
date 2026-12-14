package com.google.android.libraries.navigation.internal.pf;

import com.google.android.libraries.navigation.internal.afc.ey;
import com.google.android.libraries.navigation.internal.afc.ge;
import com.google.android.libraries.navigation.internal.afc.kk;

/* JADX INFO: loaded from: classes4.dex */
public final class eg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.afa.bj f31773a = new com.google.android.libraries.navigation.internal.afa.be();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.afb.ea f31774b = new com.google.android.libraries.navigation.internal.afb.du();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ey f31775c = new com.google.android.libraries.navigation.internal.afc.et();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.afa.bj f31776d = new com.google.android.libraries.navigation.internal.afa.be();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.afb.ea f31777e = new com.google.android.libraries.navigation.internal.afb.du();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ey f31778f = new com.google.android.libraries.navigation.internal.afc.et();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kk f31779g = new kk();

    public static com.google.android.libraries.navigation.internal.ya.an a(int i7, long j7, String str, com.google.android.libraries.navigation.internal.afa.bj bjVar, com.google.android.libraries.navigation.internal.afb.ea eaVar, ey eyVar) {
        ea eaVar2;
        ea eaVar3 = (ea) bjVar.p(i7);
        if (eaVar3 != null) {
            return com.google.android.libraries.navigation.internal.ya.an.i(eaVar3);
        }
        if (j7 != 0) {
            ea eaVar4 = (ea) eaVar.aN(j7);
            if (eaVar4 != null) {
                return com.google.android.libraries.navigation.internal.ya.an.i(eaVar4);
            }
        } else if (!str.isEmpty() && (eaVar2 = (ea) eyVar.get(str)) != null) {
            return com.google.android.libraries.navigation.internal.ya.an.i(eaVar2);
        }
        return com.google.android.libraries.navigation.internal.ya.a.f39427a;
    }

    final com.google.android.libraries.navigation.internal.ya.an b(int i7, long j7, String str) {
        return a(i7, j7, str, this.f31776d, this.f31777e, this.f31778f);
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.google.android.libraries.navigation.internal.pf.ai, java.lang.Object] */
    final void c() {
        ge geVarListIterator = ((com.google.android.libraries.navigation.internal.afa.bb) ((com.google.android.libraries.navigation.internal.afa.be) this.f31773a).l()).listIterator();
        while (geVarListIterator.hasNext()) {
            com.google.android.libraries.navigation.internal.afa.bh bhVar = (com.google.android.libraries.navigation.internal.afa.bh) geVarListIterator.next();
            if (!this.f31776d.c(bhVar.a())) {
                ((ea) bhVar.getValue()).c().c().D(2);
            }
        }
        this.f31773a.clear();
        this.f31774b.clear();
        this.f31775c.clear();
        ge geVarListIterator2 = ((com.google.android.libraries.navigation.internal.afa.bb) ((com.google.android.libraries.navigation.internal.afa.be) this.f31776d).l()).listIterator();
        while (geVarListIterator2.hasNext()) {
            ((ea) ((com.google.android.libraries.navigation.internal.afa.bh) geVarListIterator2.next()).getValue()).c().c().D(2);
        }
        this.f31776d.clear();
        this.f31777e.clear();
        this.f31778f.clear();
        this.f31779g.clear();
    }
}
