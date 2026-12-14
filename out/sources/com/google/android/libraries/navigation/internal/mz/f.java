package com.google.android.libraries.navigation.internal.mz;

import com.google.android.libraries.navigation.internal.ze.bl;
import com.google.android.libraries.navigation.internal.ze.br;
import com.google.android.libraries.navigation.internal.ze.ca;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29138b;

    public f(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f29137a = aVar;
        this.f29138b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.libraries.navigation.internal.md.a aVarA = ((com.google.android.libraries.navigation.internal.md.b) this.f29137a).a();
        ((p) this.f29138b.a()).a();
        int iMax = Math.max(2, Runtime.getRuntime().availableProcessors() - 2);
        ca caVar = new ca();
        caVar.b();
        caVar.f42353a = "Lite-%d";
        bl blVarA = aVarA.a(br.a(Executors.newScheduledThreadPool(iMax, new com.google.android.libraries.navigation.internal.me.b(0, ca.a(caVar)))));
        com.google.android.libraries.navigation.internal.ael.j.d(blVarA);
        return blVarA;
    }
}
