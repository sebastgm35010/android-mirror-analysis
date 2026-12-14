package com.google.android.libraries.navigation.internal.to;

import com.google.android.libraries.navigation.internal.aef.hu;
import com.google.android.libraries.navigation.internal.cs.bc;
import com.google.android.libraries.navigation.internal.ya.br;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p f36704a;

    public n(p pVar) {
        this.f36704a = pVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.br
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bc a() {
        p pVar = this.f36704a;
        com.google.android.libraries.navigation.internal.tp.a aVar = pVar.f36715j;
        if (aVar == null) {
            return bc.TIME;
        }
        bc bcVar = pVar.f36712g;
        if (bcVar != null) {
            return bcVar;
        }
        com.google.android.libraries.navigation.internal.sn.h hVar = aVar.f36738h;
        if (hVar != null) {
            int iA = hu.a(hVar.b().e(0).N.f17157m);
            if (iA == 0) {
                iA = hu.f17140b;
            }
            if (iA == hu.f17141c) {
                return bc.DISTANCE;
            }
        }
        return bc.TIME;
    }
}
