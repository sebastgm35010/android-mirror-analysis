package com.google.android.libraries.navigation.internal.il;

import android.content.Context;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ze.bl;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26506e;

    public h(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5) {
        this.f26502a = aVar;
        this.f26503b = aVar2;
        this.f26504c = aVar3;
        this.f26505d = aVar4;
        this.f26506e = aVar5;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Context context = (Context) this.f26502a.a();
        com.google.android.libraries.navigation.internal.mb.b bVar = (com.google.android.libraries.navigation.internal.mb.b) this.f26503b.a();
        com.google.android.libraries.navigation.internal.aei.a aVarC = com.google.android.libraries.navigation.internal.ael.e.c(this.f26504c);
        bl blVarA = ((com.google.android.libraries.navigation.internal.mz.b) this.f26505d).a();
        com.google.android.libraries.navigation.internal.hp.q qVarA = ((com.google.android.libraries.navigation.internal.hp.r) this.f26506e).a();
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("create ClientParametersCache");
        try {
            d dVar = new d(context, bVar, aVarC, blVarA, an.i(qVarA));
            if (dVarB != null) {
                Trace.endSection();
            }
            return dVar;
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
