package com.google.android.libraries.navigation.internal.sa;

import com.google.android.libraries.navigation.internal.yu.cg;

/* JADX INFO: loaded from: classes4.dex */
final class aa implements com.google.android.libraries.navigation.internal.ze.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ag f34884a;

    public aa(ag agVar) {
        this.f34884a = agVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        this.f34884a.R = null;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        final com.google.android.libraries.navigation.internal.sc.ae aeVar = (com.google.android.libraries.navigation.internal.sc.ae) obj;
        final ag agVar = this.f34884a;
        agVar.E.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.sa.v
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.libraries.navigation.internal.sh.ad adVar;
                cg cgVar = aeVar.f35156d;
                if (cgVar == null || (adVar = agVar.D.f35589b) == null) {
                    return;
                }
                adVar.f35425d.add(cgVar);
            }
        });
        if (aeVar.f35156d == cg.OKAY) {
            agVar.f34918v = -1L;
            if (!aeVar.f35154b.l()) {
                agVar.F.c(aeVar.f35154b, false, false, com.google.android.libraries.navigation.internal.rc.v.f33986a, null);
            }
        } else {
            if (agVar.f34918v == -1) {
                agVar.H(com.google.android.libraries.geo.navcore.guidance.impl.aq.f5261c, null);
            }
            agVar.f34918v = agVar.f34900d.c();
        }
        this.f34884a.R = null;
    }
}
