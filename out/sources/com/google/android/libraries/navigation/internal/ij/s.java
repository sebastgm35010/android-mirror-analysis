package com.google.android.libraries.navigation.internal.ij;

import android.content.Context;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.ze.bl;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26438i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26439j;

    public s(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5, com.google.android.libraries.navigation.internal.aff.a aVar6, com.google.android.libraries.navigation.internal.aff.a aVar7, com.google.android.libraries.navigation.internal.aff.a aVar8, com.google.android.libraries.navigation.internal.aff.a aVar9, com.google.android.libraries.navigation.internal.aff.a aVar10) {
        this.f26430a = aVar;
        this.f26431b = aVar2;
        this.f26432c = aVar3;
        this.f26433d = aVar4;
        this.f26434e = aVar5;
        this.f26435f = aVar6;
        this.f26436g = aVar7;
        this.f26437h = aVar8;
        this.f26438i = aVar9;
        this.f26439j = aVar10;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Context context = (Context) this.f26430a.a();
        com.google.android.libraries.navigation.internal.aei.a aVarC = com.google.android.libraries.navigation.internal.ael.e.c(this.f26432c);
        com.google.android.libraries.navigation.internal.aei.a aVarC2 = com.google.android.libraries.navigation.internal.ael.e.c(this.f26433d);
        com.google.android.libraries.navigation.internal.aei.a aVarC3 = com.google.android.libraries.navigation.internal.ael.e.c(this.f26434e);
        com.google.android.libraries.navigation.internal.aei.a aVarC4 = com.google.android.libraries.navigation.internal.ael.e.c(this.f26435f);
        com.google.android.libraries.navigation.internal.ael.e.c(this.f26436g);
        com.google.android.libraries.navigation.internal.ie.c cVar = (com.google.android.libraries.navigation.internal.ie.c) this.f26437h.a();
        v vVarA = ((w) this.f26438i).a();
        bl blVarA = ((com.google.android.libraries.navigation.internal.mz.b) this.f26439j).a();
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("create ClientParametersFetcher");
        try {
            b bVar = new b(context, aVarC, aVarC2, aVarC3, aVarC4, cVar, vVarA, blVarA);
            if (dVarB != null) {
                Trace.endSection();
            }
            return bVar;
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
