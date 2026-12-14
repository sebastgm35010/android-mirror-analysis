package com.google.android.libraries.navigation.internal.xf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.android.libraries.navigation.internal.wz.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.xb.a[] f39184a;

    @Override // com.google.android.libraries.navigation.internal.wz.e
    public final /* bridge */ /* synthetic */ Object a(com.google.android.libraries.navigation.internal.wz.d dVar) throws IOException {
        List listA = dVar.a(dVar.f39135a.j(dVar.f39139e));
        com.google.android.libraries.navigation.internal.xb.a[] aVarArr = this.f39184a;
        if (aVarArr != null) {
            for (int i7 = 0; i7 <= 0; i7++) {
                aVarArr[i7].b(listA);
            }
        }
        return (OutputStream) listA.get(0);
    }
}
