package com.google.android.libraries.navigation.internal.wp;

import android.util.Base64;
import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.di;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class ad extends ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.ks.u f38798a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad(ae aeVar, String str, Object obj, com.google.android.libraries.navigation.internal.ks.u uVar) {
        super(aeVar, str, obj);
        this.f38798a = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.wp.ag
    public final Object a(Object obj) {
        try {
            byte[] bArrDecode = Base64.decode((String) obj, 3);
            com.google.android.libraries.navigation.internal.aee.q qVar = com.google.android.libraries.navigation.internal.aee.q.f16131a;
            int length = bArrDecode.length;
            ar arVar = ar.f15069a;
            di diVar = di.f15213a;
            bi biVarV = bi.v(qVar, bArrDecode, 0, length, ar.f15069a);
            bi.I(biVarV);
            return (com.google.android.libraries.navigation.internal.aee.q) biVarV;
        } catch (IOException | IllegalArgumentException unused) {
            return null;
        }
    }
}
