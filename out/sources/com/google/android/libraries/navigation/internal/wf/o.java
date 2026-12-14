package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.internal.aco.hq;

/* JADX INFO: loaded from: classes4.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.zp.l f38628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final hq f38629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f38630c;

    public o(com.google.android.libraries.navigation.internal.zp.l lVar, hq hqVar, int i7) {
        this.f38628a = lVar;
        this.f38629b = hqVar;
        this.f38630c = i7;
    }

    public boolean a(com.google.android.libraries.navigation.internal.bs.bn bnVar) {
        if (this.f38628a != bnVar.f21036d) {
            return false;
        }
        hq hqVar = this.f38629b;
        return hqVar == hq.SIDE_UNSPECIFIED || hqVar == bnVar.f21037e;
    }
}
