package com.google.android.libraries.navigation.internal.ju;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.ys.cc;
import com.google.android.libraries.navigation.internal.ys.cd;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class q implements Serializable {
    protected q() {
    }

    public abstract int a();

    public final cd b() {
        cc ccVar = (cc) cd.f40812a.q();
        int iA = a();
        if (!ccVar.f15117b.G()) {
            ccVar.x();
        }
        cd cdVar = (cd) ccVar.f15117b;
        bq bqVar = cdVar.f40814b;
        if (!bqVar.c()) {
            cdVar.f40814b = bi.w(bqVar);
        }
        cdVar.f40814b.h(iA);
        return (cd) ccVar.v();
    }
}
