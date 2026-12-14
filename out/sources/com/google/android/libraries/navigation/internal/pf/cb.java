package com.google.android.libraries.navigation.internal.pf;

import android.content.res.Resources;
import androidx.tracing.Trace;

/* JADX INFO: loaded from: classes4.dex */
public final class cb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f31592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pm.b f31593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ph.a f31594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pk.g f31595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.qi.g f31596e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final av f31597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final as f31598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ph.a f31599h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final af f31600i;

    public cb(com.google.android.libraries.navigation.internal.gb.f fVar, Resources resources, com.google.android.libraries.navigation.internal.pm.b bVar, com.google.android.libraries.navigation.internal.ph.a aVar, com.google.android.libraries.navigation.internal.ph.a aVar2, ad adVar, com.google.android.libraries.navigation.internal.pk.g gVar) {
        this.f31592a = resources;
        this.f31593b = bVar;
        this.f31594c = aVar;
        this.f31599h = aVar2;
        this.f31595d = gVar;
        this.f31597f = new av(fVar, adVar);
        this.f31600i = new af(fVar);
        this.f31598g = new as(fVar);
    }

    public final ah a(ej ejVar, com.google.android.libraries.navigation.internal.ace.ec ecVar, int i7, float f7, com.google.android.libraries.navigation.internal.ace.b bVar, com.google.android.libraries.navigation.internal.ph.d dVar, com.google.android.libraries.navigation.internal.nu.n nVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("LabelFactory.createCalloutLabel");
        try {
            ah ahVarA = this.f31600i.a(ejVar, ecVar, i7, f7, this.f31599h, this.f31595d, this.f31593b, this.f31596e, this.f31592a, bVar, dVar, nVar);
            if (dVarB != null) {
                Trace.endSection();
            }
            return ahVarA;
        } catch (Throwable th) {
            if (dVarB == null) {
                throw th;
            }
            try {
                Trace.endSection();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }
}
