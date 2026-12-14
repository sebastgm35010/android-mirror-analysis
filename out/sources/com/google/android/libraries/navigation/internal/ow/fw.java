package com.google.android.libraries.navigation.internal.ow;

import android.content.Context;
import android.content.ContextWrapper;
import android.util.DisplayMetrics;
import androidx.tracing.Trace;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class fw implements com.google.android.libraries.navigation.internal.ya.br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ gi f30769a;

    public fw(gi giVar) {
        this.f30769a = giVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.br
    public final /* bridge */ /* synthetic */ Object a() {
        gi giVar = this.f30769a;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("PhoenixGoogleMapActivityEnvironment.createGmmCamera");
        try {
            DisplayMetrics displayMetrics = giVar.f30801n.getDisplayMetrics();
            com.google.android.libraries.navigation.internal.np.f fVar = (com.google.android.libraries.navigation.internal.np.f) giVar.f30796i.a();
            final com.google.android.libraries.geo.mapcore.renderer.ax axVar = (com.google.android.libraries.geo.mapcore.renderer.ax) giVar.f30797j.a();
            com.google.android.libraries.navigation.internal.oj.k kVar = new com.google.android.libraries.navigation.internal.oj.k(displayMetrics.widthPixels, displayMetrics.heightPixels);
            if (giVar.f30801n.getDisplayMetrics().widthPixels > 0 && giVar.f30801n.getDisplayMetrics().heightPixels > 0) {
                com.google.android.libraries.navigation.internal.ol.d dVarC = fVar.c();
                int i7 = displayMetrics.widthPixels;
                int i8 = displayMetrics.heightPixels;
                float f7 = displayMetrics.density;
                Objects.requireNonNull(axVar);
                com.google.android.libraries.navigation.internal.oj.t tVar = new com.google.android.libraries.navigation.internal.oj.t(dVarC, i7, i8, f7, new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.fm
                    @Override // java.lang.Runnable
                    public final void run() {
                        axVar.o();
                    }
                }, giVar.f30805r, kVar);
                tVar.f5173i = true;
                if (dVarB != null) {
                    Trace.endSection();
                }
                return tVar;
            }
            String strConcat = String.format("Resources.size=%sx%s; ActivityContext.Resources.size=%sx%s; ApplicationContext.Resources.size=%sx%s", Integer.valueOf(giVar.f30801n.getDisplayMetrics().widthPixels), Integer.valueOf(giVar.f30801n.getDisplayMetrics().heightPixels), Integer.valueOf(giVar.f30792e.getResources().getDisplayMetrics().widthPixels), Integer.valueOf(giVar.f30792e.getResources().getDisplayMetrics().heightPixels), Integer.valueOf(giVar.f30790c.getResources().getDisplayMetrics().widthPixels), Integer.valueOf(giVar.f30790c.getResources().getDisplayMetrics().heightPixels));
            Context baseContext = giVar.f30792e;
            while (baseContext instanceof ContextWrapper) {
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
                strConcat = String.valueOf(strConcat).concat(String.format("; ActivityContext.base.Resources.size=%s.%s", Integer.valueOf(baseContext.getResources().getDisplayMetrics().widthPixels), Integer.valueOf(baseContext.getResources().getDisplayMetrics().heightPixels)));
            }
            throw new IllegalStateException(strConcat);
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
