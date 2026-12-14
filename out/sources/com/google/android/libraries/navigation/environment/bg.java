package com.google.android.libraries.navigation.environment;

import android.content.Context;
import com.google.android.libraries.navigation.internal.aaf.Cif;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class bg implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5798b;

    public bg(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f5797a = aVar;
        this.f5798b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Context context = (Context) ((com.google.android.libraries.navigation.internal.ael.g) this.f5797a).f18183a;
        com.google.android.libraries.navigation.internal.vg.e eVar = (com.google.android.libraries.navigation.internal.vg.e) this.f5798b.a();
        com.google.android.libraries.navigation.internal.vy.a aVar = new com.google.android.libraries.navigation.internal.vy.a();
        Cif cif = new Cif(0);
        com.google.android.libraries.navigation.internal.aaf.i iVar = com.google.android.libraries.navigation.internal.aaf.i.f6968a;
        ExecutorService executorService = com.google.android.libraries.navigation.internal.aad.ah.f6073a;
        return com.google.android.libraries.navigation.internal.aaf.m.c(context, cif, null, iVar, eVar, aVar);
    }
}
