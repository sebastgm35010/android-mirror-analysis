package com.google.android.libraries.navigation.internal.ij;

import androidx.tracing.Trace;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26458g;

    public u(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5, com.google.android.libraries.navigation.internal.aff.a aVar6, com.google.android.libraries.navigation.internal.aff.a aVar7) {
        this.f26452a = aVar;
        this.f26453b = aVar2;
        this.f26454c = aVar3;
        this.f26455d = aVar4;
        this.f26456e = aVar5;
        this.f26457f = aVar6;
        this.f26458g = aVar7;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.libraries.navigation.internal.hi.d dVar = (com.google.android.libraries.navigation.internal.hi.d) this.f26452a.a();
        com.google.android.libraries.navigation.internal.im.a aVar = (com.google.android.libraries.navigation.internal.im.a) this.f26454c.a();
        com.google.android.libraries.navigation.internal.aff.a aVar2 = this.f26457f;
        com.google.android.libraries.navigation.internal.aff.a aVar3 = this.f26456e;
        Object objA = this.f26455d.a();
        com.google.android.libraries.navigation.internal.aei.a aVarC = com.google.android.libraries.navigation.internal.ael.e.c(aVar3);
        com.google.android.libraries.navigation.internal.ael.e.c(aVar2);
        com.google.android.libraries.navigation.internal.aei.a aVarC2 = com.google.android.libraries.navigation.internal.ael.e.c(this.f26458g);
        o oVar = (o) objA;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("create ClientParametersUpdaterController");
        try {
            r rVar = new r(aVar, oVar, aVarC, aVarC2, dVar);
            if (dVarB != null) {
                Trace.endSection();
            }
            return rVar;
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
