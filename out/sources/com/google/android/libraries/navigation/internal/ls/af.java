package com.google.android.libraries.navigation.internal.ls;

import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.kw.bl;

/* JADX INFO: loaded from: classes4.dex */
final class af extends com.google.android.libraries.navigation.internal.lt.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.lw.r f28486a;

    public af(com.google.android.libraries.navigation.internal.lw.r rVar) {
        this.f28486a = rVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lt.d
    public final void a(com.google.android.libraries.navigation.internal.kv.ac acVar, byte[] bArr) {
        if (!acVar.b()) {
            bl.b(acVar, null, this.f28486a);
            return;
        }
        try {
            bi biVarV = bi.v(com.google.android.libraries.navigation.internal.wt.t.f38949a, bArr, 0, bArr.length, ar.b());
            bi.I(biVarV);
            bl.b(acVar, (com.google.android.libraries.navigation.internal.wt.t) biVarV, this.f28486a);
        } catch (cc e7) {
            this.f28486a.a(e7);
        }
    }
}
