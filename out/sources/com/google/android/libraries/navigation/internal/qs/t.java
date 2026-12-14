package com.google.android.libraries.navigation.internal.qs;

import com.google.android.libraries.navigation.internal.ace.Cdo;
import com.google.android.libraries.navigation.internal.ace.dp;
import com.google.android.libraries.navigation.internal.ace.dq;
import com.google.android.libraries.navigation.internal.ace.dt;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.ep;
import com.google.android.libraries.navigation.internal.ace.eq;
import com.google.android.libraries.navigation.internal.ace.er;

/* JADX INFO: loaded from: classes4.dex */
public final class t implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final eq f33869a;

    public t(int i7) {
        ep epVar = (ep) eq.f11935a.q();
        if (!epVar.f15117b.G()) {
            epVar.x();
        }
        eq eqVar = (eq) epVar.f15117b;
        eqVar.f11937b |= 1;
        eqVar.f11938c = i7;
        this.f33869a = (eq) epVar.v();
    }

    @Override // com.google.android.libraries.navigation.internal.qs.c
    public final Cdo a() {
        Cdo cdo = (Cdo) dp.f11800a.q();
        cdo.E(er.f11943e, this.f33869a);
        return cdo;
    }

    @Override // com.google.android.libraries.navigation.internal.qs.c
    public final dq b() {
        dq dqVar = (dq) dt.f11815a.q();
        dqVar.E(er.f11942d, this.f33869a);
        return dqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qs.c
    public final dw c() {
        dw dwVar = (dw) ed.f11866a.q();
        dwVar.E(er.f11941c, this.f33869a);
        return dwVar;
    }
}
