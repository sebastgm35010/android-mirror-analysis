package com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl;

import com.google.android.libraries.navigation.internal.ps.ai;
import com.google.android.libraries.navigation.internal.ps.bm;

/* JADX INFO: loaded from: classes4.dex */
abstract class n {
    public abstract bm[] a(ai aiVar);

    final int b(ai aiVar) {
        return a(aiVar).length;
    }

    final bm c(ai aiVar, int i7) {
        bm[] bmVarArrA = a(aiVar);
        return bmVarArrA.length > i7 ? bmVarArrA[i7] : bm.f32539a;
    }
}
