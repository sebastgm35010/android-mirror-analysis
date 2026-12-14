package com.google.android.libraries.navigation.internal.ro;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.libraries.navigation.internal.ro.do, reason: invalid class name */
/* JADX INFO: loaded from: classes4.dex */
final class Cdo implements com.google.android.libraries.navigation.internal.ze.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f34492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ dp f34493b;

    public Cdo(dp dpVar, c cVar) {
        this.f34492a = cVar;
        this.f34493b = dpVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1422)).p("VoiceGuidance-error");
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        du duVar = (du) obj;
        if (duVar.f34497a) {
            am amVar = duVar.f34498b;
            Objects.requireNonNull(amVar);
            if (amVar == am.NEVER_PLAY_ALERT) {
                this.f34493b.f34494a.d();
                return;
            } else if (amVar == am.WAIT_TO_PLAY_ALERT) {
                return;
            }
        }
        dp dpVar = this.f34493b;
        c cVar = this.f34492a;
        com.google.android.libraries.navigation.internal.sl.c cVarH = dpVar.f34494a.f34515p.h();
        int iE = cVar.e();
        int i7 = iE - 1;
        if (iE == 0) {
            throw null;
        }
        if (i7 == 0) {
            cVarH.e();
        } else if (i7 == 1) {
            cVarH.f();
        } else if (i7 == 4) {
            cVarH.c();
        } else if (i7 == 5) {
            cVarH.d();
        }
        this.f34492a.c(this.f34493b.f34494a.f34520u);
        cVarH.b();
    }
}
