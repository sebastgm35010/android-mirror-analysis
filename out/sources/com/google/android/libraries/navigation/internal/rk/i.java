package com.google.android.libraries.navigation.internal.rk;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.nh.t;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
final class i implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f34084a;

    public i(j jVar) {
        this.f34084a = jVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
        ap.UI_THREAD.f();
        com.google.android.libraries.navigation.internal.no.i iVar = this.f34084a.f34086b;
        if (iVar != null) {
            Boolean bool = (Boolean) mVar.c();
            ar.q(bool);
            iVar.b().A(bool.booleanValue());
        }
    }
}
