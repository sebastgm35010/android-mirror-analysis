package com.google.android.libraries.navigation.internal.bl;

import com.google.android.libraries.navigation.internal.acn.bc;
import com.google.android.libraries.navigation.internal.aco.lh;
import com.google.android.libraries.navigation.internal.aco.lq;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.aef.hn;
import com.google.android.libraries.navigation.internal.aef.id;
import com.google.android.libraries.navigation.internal.aef.in;
import com.google.android.libraries.navigation.internal.ya.an;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f20549b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.bl.m");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final an f20550a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hc.j f20551c;

    public m(an anVar, com.google.android.libraries.navigation.internal.hc.j jVar) {
        this.f20550a = an.h(anVar.g() ? (com.google.android.libraries.navigation.internal.bc.d) ((com.google.android.libraries.navigation.internal.aff.a) anVar.c()).a() : null);
        this.f20551c = jVar;
    }

    public static boolean b(id idVar) {
        hn hnVar = idVar.f17196c;
        if (hnVar == null) {
            hnVar = hn.f17108a;
        }
        return hnVar.f17111c.size() >= 2;
    }

    public static int c(id idVar) {
        hn hnVar = idVar.f17196c;
        if (hnVar == null) {
            hnVar = hn.f17108a;
        }
        in inVar = hnVar.f17122n;
        if (((inVar == null ? in.f17230a : inVar).f17232b & 1) == 0) {
            return 0;
        }
        if (inVar == null) {
            inVar = in.f17230a;
        }
        int iA = bc.a(inVar.f17233c);
        return iA == 0 ? bc.f13229a : iA;
    }

    private static boolean d(id idVar) {
        hn hnVar = idVar.f17196c;
        if (hnVar == null) {
            hnVar = hn.f17108a;
        }
        Iterator it = hnVar.f17111c.iterator();
        while (it.hasNext()) {
            lh lhVarB = lh.b(((lq) it.next()).f14472k);
            if (lhVarB == null) {
                lhVarB = lh.ENTITY_TYPE_DEFAULT;
            }
            if (lhVarB == lh.ENTITY_TYPE_MY_LOCATION) {
                return true;
            }
        }
        return false;
    }

    public final j a(id idVar, boolean z6, long j7, h hVar, boolean z7) {
        id idVar2;
        com.google.android.libraries.navigation.internal.gt.e eVar;
        a aVar = new a();
        aVar.f20532f = (byte) (aVar.f20532f | 4);
        Objects.requireNonNull(idVar);
        aVar.f20527a = idVar;
        aVar.f20529c = z6;
        byte b7 = aVar.f20532f;
        aVar.f20530d = j7;
        aVar.f20532f = (byte) (b7 | 3);
        com.google.android.libraries.navigation.internal.go.i iVar = new com.google.android.libraries.navigation.internal.gt.e(this.f20551c.b()).f25249a;
        bb bbVar = (bb) iVar.H(5);
        bbVar.z(iVar);
        com.google.android.libraries.navigation.internal.go.f fVar = (com.google.android.libraries.navigation.internal.go.f) bbVar;
        boolean zD = d(idVar);
        if (!fVar.f15117b.G()) {
            fVar.x();
        }
        com.google.android.libraries.navigation.internal.go.i iVar2 = (com.google.android.libraries.navigation.internal.go.i) fVar.f15117b;
        iVar2.f25078b |= 2;
        iVar2.f25080d = zD;
        com.google.android.libraries.navigation.internal.go.i iVar3 = (com.google.android.libraries.navigation.internal.go.i) fVar.v();
        com.google.android.libraries.navigation.internal.gt.c cVar = new com.google.android.libraries.navigation.internal.gt.c();
        com.google.android.libraries.navigation.internal.go.j jVar = (com.google.android.libraries.navigation.internal.go.j) com.google.android.libraries.navigation.internal.go.k.f25088a.q();
        if (!jVar.f15117b.G()) {
            jVar.x();
        }
        com.google.android.libraries.navigation.internal.go.k kVar = (com.google.android.libraries.navigation.internal.go.k) jVar.f15117b;
        kVar.f25090b |= 2;
        kVar.f25092d = 1;
        cVar.a((com.google.android.libraries.navigation.internal.go.k) jVar.v());
        cVar.f25237a = iVar3;
        aVar.f20528b = new com.google.android.libraries.navigation.internal.gt.e(cVar);
        l lVar = new l(this, hVar);
        aVar.f20531e = lVar;
        if (aVar.f20532f != 7 || (idVar2 = aVar.f20527a) == null || (eVar = aVar.f20528b) == null) {
            throw new IllegalStateException();
        }
        return new b(idVar2, eVar, aVar.f20529c, aVar.f20530d, lVar);
    }
}
