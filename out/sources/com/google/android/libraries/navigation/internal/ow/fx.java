package com.google.android.libraries.navigation.internal.ow;

import androidx.tracing.Trace;

/* JADX INFO: loaded from: classes4.dex */
final class fx implements com.google.android.libraries.navigation.internal.ya.br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ gi f30770a;

    public fx(gi giVar) {
        this.f30770a = giVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.br
    public final /* bridge */ /* synthetic */ Object a() {
        gi giVar = this.f30770a;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("PhoenixGoogleMapActivityEnvironment.createStylesImpl");
        try {
            he heVar = new he(giVar.f30810w, giVar.f30800m, ((com.google.android.libraries.navigation.internal.nv.l) giVar.f30788a.a()).F(), com.google.android.libraries.geo.mapcore.renderer.bp.a().a(true), giVar.f30791d, giVar.f30802o);
            if (dVarB != null) {
                Trace.endSection();
            }
            return heVar;
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
