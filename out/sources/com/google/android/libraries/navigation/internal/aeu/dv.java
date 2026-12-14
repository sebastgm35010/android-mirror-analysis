package com.google.android.libraries.navigation.internal.aeu;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class dv implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dx f18788a;

    public dv(dx dxVar) {
        this.f18788a = dxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dx dxVar = this.f18788a;
        if (!dxVar.f18794e) {
            dxVar.f18795f = null;
            return;
        }
        long jA = dxVar.a();
        dx dxVar2 = this.f18788a;
        if (dxVar2.f18793d - jA > 0) {
            dxVar2.f18795f = dxVar2.f18790a.schedule(new dw(dxVar2), this.f18788a.f18793d - jA, TimeUnit.NANOSECONDS);
            return;
        }
        dxVar2.f18794e = false;
        dxVar2.f18795f = null;
        dxVar2.f18792c.run();
    }
}
