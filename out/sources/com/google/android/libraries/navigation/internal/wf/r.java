package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.internal.aco.hq;
import com.google.android.libraries.navigation.internal.aco.hs;

/* JADX INFO: loaded from: classes4.dex */
final class r extends o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final hs f38631d;

    public r(com.google.android.libraries.navigation.internal.zp.l lVar, hq hqVar, hs hsVar, int i7) {
        super(com.google.android.libraries.navigation.internal.zp.l.ROUNDABOUT_ENTER_AND_EXIT, hqVar, i7);
        this.f38631d = hsVar;
        this.f38628a = lVar;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.o
    public final boolean a(com.google.android.libraries.navigation.internal.bs.bn bnVar) {
        com.google.android.libraries.navigation.internal.zp.l lVar = bnVar.f21036d;
        if (lVar == com.google.android.libraries.navigation.internal.zp.l.ROUNDABOUT_EXIT) {
            return lVar == this.f38628a;
        }
        return lVar == this.f38628a && bnVar.f21038f == this.f38631d && bnVar.f21037e == this.f38629b;
    }

    public r(hq hqVar, hs hsVar, int i7) {
        this(com.google.android.libraries.navigation.internal.zp.l.ROUNDABOUT_ENTER_AND_EXIT, hqVar, hsVar, i7);
    }
}
