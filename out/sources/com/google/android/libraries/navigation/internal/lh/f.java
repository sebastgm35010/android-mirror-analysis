package com.google.android.libraries.navigation.internal.lh;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
final class f implements m {
    @Override // com.google.android.libraries.navigation.internal.lh.m
    public final l a(Context context, k kVar) throws j {
        int iB;
        l lVar = new l();
        int iA = kVar.a(context);
        lVar.f28305a = iA;
        int i7 = 1;
        if (iA != 0) {
            iB = kVar.b(context, false);
            lVar.f28306b = iB;
        } else {
            iB = kVar.b(context, true);
            lVar.f28306b = iB;
        }
        int i8 = lVar.f28305a;
        if (i8 == 0 && iB == 0) {
            i7 = 0;
        } else if (i8 >= iB) {
            i7 = -1;
        }
        lVar.f28307c = i7;
        return lVar;
    }
}
