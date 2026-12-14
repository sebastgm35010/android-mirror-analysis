package com.google.android.libraries.navigation.internal.wf;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class fs implements com.google.android.libraries.navigation.internal.gs.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.aeg.b f38524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f38525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ft f38526c;

    public fs(ft ftVar, com.google.android.libraries.navigation.internal.aeg.b bVar, int i7) {
        this.f38524a = bVar;
        this.f38525b = i7;
        this.f38526c = ftVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final void a(com.google.android.libraries.navigation.internal.gs.i iVar, com.google.android.libraries.navigation.internal.gs.o oVar) {
        if (com.google.android.libraries.navigation.internal.aeq.g.c() && Objects.equals(oVar, com.google.android.libraries.navigation.internal.gs.o.f25220h)) {
            ft ftVar = this.f38526c;
            com.google.android.libraries.navigation.internal.aeg.d dVarB = com.google.android.libraries.navigation.internal.aeg.d.b(((com.google.android.libraries.navigation.internal.aeg.e) this.f38524a.f15117b).f18030c);
            if (dVarB == null) {
                dVarB = com.google.android.libraries.navigation.internal.aeg.d.UNKNOWN_EVENT_TYPE;
            }
            ftVar.f38531c.put(dVarB, null);
            com.google.android.libraries.navigation.internal.aeg.d dVarB2 = com.google.android.libraries.navigation.internal.aeg.d.b(((com.google.android.libraries.navigation.internal.aeg.e) this.f38524a.f15117b).f18030c);
            if (dVarB2 == null) {
                dVarB2 = com.google.android.libraries.navigation.internal.aeg.d.UNKNOWN_EVENT_TYPE;
            }
            if (dVarB2 != com.google.android.libraries.navigation.internal.aeg.d.NAVIGATION_INIT) {
                this.f38526c.d();
                return;
            }
            return;
        }
        ft ftVar2 = this.f38526c;
        com.google.android.libraries.navigation.internal.aeg.d dVarB3 = com.google.android.libraries.navigation.internal.aeg.d.b(((com.google.android.libraries.navigation.internal.aeg.e) this.f38524a.f15117b).f18030c);
        if (dVarB3 == null) {
            dVarB3 = com.google.android.libraries.navigation.internal.aeg.d.UNKNOWN_EVENT_TYPE;
        }
        ftVar2.e(dVarB3, false);
        int i7 = this.f38525b;
        if (i7 + 1 < 8) {
            this.f38526c.f38530b.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wf.fr
                @Override // java.lang.Runnable
                public final void run() {
                    this.f38523a.c();
                }
            }, (long) Math.pow(2.0d, i7), TimeUnit.SECONDS);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final /* bridge */ /* synthetic */ void b(com.google.android.libraries.navigation.internal.gs.i iVar, Object obj) {
        int iA = com.google.android.libraries.navigation.internal.aeg.i.a(((com.google.android.libraries.navigation.internal.aeg.j) obj).f18048c);
        if (iA == 0) {
            iA = com.google.android.libraries.navigation.internal.aeg.i.f18041a;
        }
        ft ftVar = this.f38526c;
        com.google.android.libraries.navigation.internal.aeg.d dVarB = com.google.android.libraries.navigation.internal.aeg.d.b(((com.google.android.libraries.navigation.internal.aeg.e) this.f38524a.f15117b).f18030c);
        if (dVarB == null) {
            dVarB = com.google.android.libraries.navigation.internal.aeg.d.UNKNOWN_EVENT_TYPE;
        }
        ftVar.e(dVarB, iA == com.google.android.libraries.navigation.internal.aeg.i.f18041a);
    }

    final /* synthetic */ void c() {
        this.f38526c.g(this.f38524a, this.f38525b + 1);
    }
}
