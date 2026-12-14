package com.google.android.libraries.navigation.internal.ij;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ze.bl;

/* JADX INFO: loaded from: classes4.dex */
public final class t implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26448i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26449j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26450k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26451l;

    public t(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5, com.google.android.libraries.navigation.internal.aff.a aVar6, com.google.android.libraries.navigation.internal.aff.a aVar7, com.google.android.libraries.navigation.internal.aff.a aVar8, com.google.android.libraries.navigation.internal.aff.a aVar9, com.google.android.libraries.navigation.internal.aff.a aVar10, com.google.android.libraries.navigation.internal.aff.a aVar11, com.google.android.libraries.navigation.internal.aff.a aVar12) {
        this.f26440a = aVar;
        this.f26441b = aVar2;
        this.f26442c = aVar3;
        this.f26443d = aVar4;
        this.f26444e = aVar5;
        this.f26445f = aVar6;
        this.f26446g = aVar7;
        this.f26447h = aVar8;
        this.f26448i = aVar9;
        this.f26449j = aVar10;
        this.f26450k = aVar11;
        this.f26451l = aVar12;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        b bVar = (b) this.f26440a.a();
        an anVar = (an) ((com.google.android.libraries.navigation.internal.ael.g) this.f26441b).f18183a;
        bl blVarA = ((com.google.android.libraries.navigation.internal.mz.b) this.f26443d).a();
        com.google.android.libraries.navigation.internal.mb.b bVar2 = (com.google.android.libraries.navigation.internal.mb.b) this.f26444e.a();
        com.google.android.libraries.navigation.internal.aei.a aVarC = com.google.android.libraries.navigation.internal.ael.e.c(this.f26445f);
        com.google.android.libraries.navigation.internal.aei.a aVarC2 = com.google.android.libraries.navigation.internal.ael.e.c(this.f26446g);
        com.google.android.libraries.navigation.internal.ie.c cVar = (com.google.android.libraries.navigation.internal.ie.c) this.f26447h.a();
        com.google.android.libraries.navigation.internal.aei.a aVarC3 = com.google.android.libraries.navigation.internal.ael.e.c(this.f26448i);
        com.google.android.libraries.navigation.internal.aei.a aVarC4 = com.google.android.libraries.navigation.internal.ael.e.c(this.f26449j);
        com.google.android.libraries.navigation.internal.aei.a aVarC5 = com.google.android.libraries.navigation.internal.ael.e.c(this.f26450k);
        v vVarA = ((w) this.f26451l).a();
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("create ClientParametersUpdater");
        try {
            o oVar = new o(bVar, anVar, blVarA, bVar2, aVarC, aVarC2, cVar, aVarC3, aVarC4, aVarC5, vVarA);
            if (dVarB != null) {
                Trace.endSection();
            }
            return oVar;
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
