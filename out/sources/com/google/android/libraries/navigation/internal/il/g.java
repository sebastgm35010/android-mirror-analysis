package com.google.android.libraries.navigation.internal.il;

import androidx.tracing.Trace;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26501d;

    public g(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4) {
        this.f26498a = aVar;
        this.f26499b = aVar2;
        this.f26500c = aVar3;
        this.f26501d = aVar4;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.libraries.navigation.internal.aei.a aVarC = com.google.android.libraries.navigation.internal.ael.e.c(this.f26498a);
        com.google.android.libraries.navigation.internal.aei.a aVarC2 = com.google.android.libraries.navigation.internal.ael.e.c(this.f26499b);
        com.google.android.libraries.navigation.internal.mb.b bVar = (com.google.android.libraries.navigation.internal.mb.b) this.f26500c.a();
        Set setA = ((com.google.android.libraries.navigation.internal.ael.p) this.f26501d).a();
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("create ClientParametersBlockingReference");
        try {
            com.google.android.libraries.navigation.internal.ie.c cVar = new com.google.android.libraries.navigation.internal.ie.c(aVarC, aVarC2, bVar, setA);
            if (dVarB != null) {
                Trace.endSection();
            }
            return cVar;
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
