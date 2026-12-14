package com.google.android.libraries.navigation.internal.rk;

import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.nh.t;

/* JADX INFO: loaded from: classes4.dex */
final class m implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p f34100a;

    public m(p pVar) {
        this.f34100a = pVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
        com.google.android.libraries.navigation.internal.rl.e eVar;
        com.google.android.libraries.navigation.internal.ux.a aVar = (com.google.android.libraries.navigation.internal.ux.a) mVar.c();
        p pVar = this.f34100a;
        if (aVar == null || (eVar = aVar.f37798a) == com.google.android.libraries.navigation.internal.rl.e.f34120a) {
            pVar.f34105b = null;
            pVar.f34104a = be.f21000c;
        } else {
            pVar.f34105b = eVar.f34124e;
            pVar.f34104a = eVar.f34121b;
            pVar.f34106c = aVar.f37799b;
        }
        if (pVar.f34113j) {
            return;
        }
        pVar.a();
    }
}
