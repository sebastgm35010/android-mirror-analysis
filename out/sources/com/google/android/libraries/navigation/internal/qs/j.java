package com.google.android.libraries.navigation.internal.qs;

import com.google.android.libraries.navigation.internal.ace.Cdo;
import com.google.android.libraries.navigation.internal.ace.dp;
import com.google.android.libraries.navigation.internal.ace.dq;
import com.google.android.libraries.navigation.internal.ace.dt;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;

/* JADX INFO: loaded from: classes4.dex */
final class j implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33843a;

    public j(int i7) {
        this.f33843a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.qs.c
    public final Cdo a() {
        Cdo cdo = (Cdo) dp.f11800a.q();
        if (!cdo.f15117b.G()) {
            cdo.x();
        }
        int i7 = this.f33843a;
        dp dpVar = (dp) cdo.f15117b;
        dpVar.f11802b |= 2;
        dpVar.f11804d = i7;
        return cdo;
    }

    @Override // com.google.android.libraries.navigation.internal.qs.c
    public final dq b() {
        dq dqVar = (dq) dt.f11815a.q();
        if (!dqVar.f15117b.G()) {
            dqVar.x();
        }
        int i7 = this.f33843a;
        dt dtVar = (dt) dqVar.f15117b;
        dtVar.f11817b |= 1;
        dtVar.f11819d = i7;
        return dqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qs.c
    public final dw c() {
        dw dwVar = (dw) ed.f11866a.q();
        if (!dwVar.f15117b.G()) {
            dwVar.x();
        }
        int i7 = this.f33843a;
        ed edVar = (ed) dwVar.f15117b;
        edVar.f11868b |= 8192;
        edVar.f11878l = i7;
        return dwVar;
    }
}
