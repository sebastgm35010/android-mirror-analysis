package com.google.android.libraries.navigation.internal.ij;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class l implements com.google.android.libraries.navigation.internal.gs.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ m f26385a;

    public l(m mVar) {
        this.f26385a = mVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final void a(com.google.android.libraries.navigation.internal.gs.i iVar, com.google.android.libraries.navigation.internal.gs.o oVar) {
        com.google.android.libraries.navigation.internal.ye.j jVar = o.f26394a;
        synchronized (this.f26385a.f26392g.f26406k) {
            this.f26385a.f26392g.f26406k.putIfAbsent(oVar, 0);
            Map map = this.f26385a.f26392g.f26406k;
            map.put(oVar, Integer.valueOf(((Integer) map.get(oVar)).intValue() + 1));
        }
        Throwable th = oVar.f25231r;
        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 664)).s("Failed to get a successful parameters response, %s", oVar);
        m mVar = this.f26385a;
        mVar.f26392g.f(mVar, null, oVar);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final /* bridge */ /* synthetic */ void b(com.google.android.libraries.navigation.internal.gs.i iVar, Object obj) {
        com.google.android.libraries.navigation.internal.ye.j jVar = o.f26394a;
        m mVar = this.f26385a;
        mVar.f26392g.f(mVar, (com.google.android.libraries.navigation.internal.aef.y) obj, null);
    }
}
