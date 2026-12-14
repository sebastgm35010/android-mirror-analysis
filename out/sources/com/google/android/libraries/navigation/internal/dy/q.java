package com.google.android.libraries.navigation.internal.dy;

import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
final class q implements com.google.android.libraries.navigation.internal.nh.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ z f23420a;

    public q(z zVar) {
        this.f23420a = zVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
        com.google.android.libraries.navigation.internal.ye.j jVar = z.f23431a;
        if (mVar != null) {
            mVar.c();
        }
        z zVar = this.f23420a;
        Boolean bool = (Boolean) mVar.c();
        ar.q(bool);
        boolean zBooleanValue = bool.booleanValue();
        m mVar2 = zVar.f23443m;
        if (mVar2.f23387m == com.google.android.libraries.navigation.internal.ec.c.NAVIGATION && mVar2.f23388n != zBooleanValue) {
            mVar2.f23388n = zBooleanValue;
            if (mVar2.f23385k == null) {
                mVar2.f23385k = mVar2.b();
            } else {
                mVar2.f23385k.f(mVar2.a());
            }
        }
    }
}
