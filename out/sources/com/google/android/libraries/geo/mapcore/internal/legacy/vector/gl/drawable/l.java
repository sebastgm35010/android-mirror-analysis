package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import com.google.android.libraries.geo.mapcore.renderer.cp;
import com.google.android.libraries.geo.mapcore.renderer.ev;
import com.google.android.libraries.navigation.internal.afc.bs;
import com.google.android.libraries.navigation.internal.afc.cj;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class l extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bs f4174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4175c;

    private l(ev evVar, bs bsVar, int i7) {
        super(evVar);
        this.f4174b = bsVar;
        this.f4175c = i7;
    }

    static l e(List list) {
        float fA = j.a(list);
        cj cjVar = new cj();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            j jVar = (j) it.next();
            if (!cjVar.containsKey(jVar.f4169b)) {
                cjVar.a(jVar.f4169b, cjVar.f19705h);
            }
        }
        return g(cjVar, fA);
    }

    static l g(bs bsVar, float f7) {
        ev evVarF = k.f(bsVar, f7, ((cj) bsVar).f19705h, true);
        cp cpVar = evVarF.f5034b;
        com.google.android.libraries.navigation.internal.ya.ar.q(cpVar);
        return new l(evVarF, bsVar, cpVar.f4802g);
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.k
    public final float a(int i7) {
        return 0.0f;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.k
    public final float b(int i7) {
        return 1.0f;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.k
    public final float c() {
        return 0.0f;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.k
    public final float d(m mVar) {
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f4174b.containsKey(mVar));
        int iO = this.f4174b.o(mVar);
        return ((iO + iO) + 1.0f) / this.f4175c;
    }
}
