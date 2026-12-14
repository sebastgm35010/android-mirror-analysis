package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.aco.ft;

/* JADX INFO: loaded from: classes4.dex */
public final class bj {
    public static boolean a(ft ftVar) {
        int i7 = ftVar.f13898b;
        if ((i7 & 2) == 0 || (i7 & 4) == 0) {
            return false;
        }
        com.google.android.libraries.navigation.internal.aco.ah ahVar = ftVar.f13900d;
        if (ahVar == null) {
            ahVar = com.google.android.libraries.navigation.internal.aco.ah.f13348a;
        }
        return ((ahVar.f13350b & 2) == 0 || (i7 & 1) == 0) ? false : true;
    }
}
