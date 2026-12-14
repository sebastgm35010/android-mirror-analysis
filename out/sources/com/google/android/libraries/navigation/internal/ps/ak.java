package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.ace.ds;
import com.google.android.libraries.navigation.internal.ace.dv;
import com.google.android.libraries.navigation.internal.ace.ec;
import com.google.android.libraries.navigation.internal.ace.em;
import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
public final class ak {
    public static er a(em emVar) {
        com.google.android.libraries.navigation.internal.yc.em emVar2 = new com.google.android.libraries.navigation.internal.yc.em();
        for (dv dvVar : emVar.f11928w) {
            ec ecVarB = ec.b(dvVar.f11825b);
            if (ecVarB == null) {
                ecVarB = ec.CENTER_LEFT_TO_CENTER_RIGHT;
            }
            int iC = ds.c(dvVar.f11826c);
            if (iC == 0) {
                iC = ds.f11812b;
            }
            emVar2.h(new k(ecVarB, iC));
        }
        return emVar2.g();
    }
}
