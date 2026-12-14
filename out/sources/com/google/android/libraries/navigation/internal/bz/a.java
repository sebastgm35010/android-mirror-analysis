package com.google.android.libraries.navigation.internal.bz;

import com.google.android.libraries.geo.mapcore.api.model.an;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bn;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    static boolean a(bd bdVar, bd bdVar2, z zVar) {
        an anVarB = bdVar.B(zVar, zVar.e() * 100.0d);
        int i7 = anVarB != null ? anVarB.f3648c : -1;
        bn[] bnVarArr = bdVar.f20982j;
        for (int length = bnVarArr.length - 2; length >= 0; length--) {
            int i8 = (bnVarArr[length].f21043k + bnVarArr[length + 1].f21043k) / 2;
            if (i8 < i7) {
                return true;
            }
            z zVar2 = (z) bdVar.L().get(i8);
            if (bdVar2.B(zVar2, zVar2.e() * 10.0d) == null) {
                return false;
            }
        }
        return true;
    }

    public static final boolean b(bd bdVar, bd bdVar2, z zVar) {
        return a(bdVar, bdVar2, zVar) && a(bdVar2, bdVar, zVar);
    }
}
