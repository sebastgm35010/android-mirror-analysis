package com.google.android.libraries.navigation.internal.rm;

import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.rc.s;
import com.google.android.libraries.navigation.internal.rc.u;
import com.google.android.libraries.navigation.internal.rc.w;
import com.google.android.libraries.navigation.internal.wf.fd;
import com.google.android.libraries.navigation.internal.wf.ff;

/* JADX INFO: loaded from: classes4.dex */
final class h implements s, w, u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f34154a;

    public h(j jVar) {
        this.f34154a = jVar;
    }

    private final void c(com.google.android.libraries.navigation.internal.sn.m mVar) {
        synchronized (this.f34154a) {
            j jVar = this.f34154a;
            bd bdVar = jVar.f34166k.f34124e;
            jVar.s(mVar.f35882a);
            j jVar2 = this.f34154a;
            jVar2.q(jVar2.f34166k, bdVar, jVar2.f34168m);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.rc.w
    public final void av(com.google.android.libraries.navigation.internal.sn.m mVar, int i7, boolean z6) {
        fd fdVar;
        c(mVar);
        if (!z6 || (fdVar = this.f34154a.f34176u) == null) {
            return;
        }
        fdVar.a(mVar.f35882a.f());
    }

    @Override // com.google.android.libraries.navigation.internal.rc.s
    public final void b(int i7) {
    }

    @Override // com.google.android.libraries.navigation.internal.rc.u
    public final void d(com.google.android.libraries.navigation.internal.sn.m mVar) {
        c(mVar);
        ff ffVar = this.f34154a.f34177v;
        if (ffVar != null) {
            ffVar.a();
        }
    }
}
