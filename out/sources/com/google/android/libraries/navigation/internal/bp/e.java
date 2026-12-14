package com.google.android.libraries.navigation.internal.bp;

import android.graphics.drawable.Drawable;
import androidx.tracing.Trace;

/* JADX INFO: loaded from: classes4.dex */
final class e implements com.google.android.libraries.navigation.internal.qi.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f20667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.bu.u f20668b;

    public e(h hVar, com.google.android.libraries.navigation.internal.bu.u uVar) {
        this.f20668b = uVar;
        this.f20667a = hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qi.g
    public final void a(com.google.android.libraries.navigation.internal.qi.k kVar) {
        com.google.android.libraries.navigation.internal.mu.ah ahVarF = kVar.f(com.google.android.libraries.navigation.internal.hm.x.f26013c);
        if (!kVar.o() || ahVarF == null) {
            return;
        }
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("DirectionsIconManagerImpl.createDrawable - onIconAvailable");
        try {
            final Drawable drawableA = ahVarF.a(this.f20667a.f20675b);
            this.f20667a.f20674a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.bp.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f20665a.f20668b.a(drawableA);
                }
            });
            if (dVarB != null) {
                Trace.endSection();
            }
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
