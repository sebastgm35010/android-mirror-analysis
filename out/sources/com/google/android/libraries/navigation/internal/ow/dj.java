package com.google.android.libraries.navigation.internal.ow;

import android.graphics.Color;

/* JADX INFO: loaded from: classes4.dex */
public final class dj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pl.x f30600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qe.k f30601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dk f30602c;

    public dj(com.google.android.libraries.navigation.internal.pl.x xVar, com.google.android.libraries.navigation.internal.qe.k kVar, dk dkVar) {
        this.f30600a = xVar;
        this.f30601b = kVar;
        this.f30602c = dkVar;
    }

    public final void a(float f7) {
        com.google.android.libraries.navigation.internal.ya.ar.b(f7 >= 0.0f && f7 <= 1.0f, "opacity not in range [0.0f, 1.0f]");
        dk dkVar = this.f30602c;
        com.google.android.libraries.navigation.internal.ya.ar.b(f7 >= 0.0f && f7 <= 1.0f, "opacity not in range [0.0f, 1.0f]");
        synchronized (dkVar.f30604b) {
            dkVar.f30603a = Math.round(f7 * 255.0f);
            com.google.android.libraries.navigation.internal.ps.ai aiVarD = dkVar.f30604b.d();
            int i7 = dkVar.f30603a;
            int iArgb = Color.argb(i7, i7, i7, i7);
            synchronized (aiVarD.J) {
                aiVarD.F = iArgb;
            }
            aiVarD.S = null;
        }
        this.f30600a.F();
    }

    public final void b(boolean z6) {
        this.f30600a.w(z6);
    }
}
