package com.google.android.libraries.navigation.internal.rk;

import com.google.android.libraries.navigation.internal.aef.hu;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.cs.bc;
import com.google.android.libraries.navigation.internal.ya.br;

/* JADX INFO: loaded from: classes4.dex */
final class n implements br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p f34101a;

    public n(p pVar) {
        this.f34101a = pVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.br
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bc a() {
        p pVar = this.f34101a;
        bd bdVar = pVar.f34105b;
        bc bcVar = pVar.f34107d;
        if (bcVar != null) {
            return bcVar;
        }
        if (bdVar != null) {
            int iA = hu.a(bdVar.N.f17157m);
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
