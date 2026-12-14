package com.google.android.libraries.navigation.internal.mz;

import com.google.android.libraries.navigation.internal.ze.bl;
import com.google.android.libraries.navigation.internal.ze.br;
import com.google.android.libraries.navigation.internal.ze.ca;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29134b;

    public d(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f29133a = aVar;
        this.f29134b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.libraries.navigation.internal.md.a aVarA = ((com.google.android.libraries.navigation.internal.md.b) this.f29133a).a();
        ((p) this.f29134b.a()).a();
        ca caVar = new ca();
        caVar.b();
        caVar.f42353a = "Background-%d";
        bl blVarA = aVarA.a(br.a(Executors.newScheduledThreadPool(4, new com.google.android.libraries.navigation.internal.me.b(10, ca.a(caVar)))));
        com.google.android.libraries.navigation.internal.ael.j.d(blVarA);
        return blVarA;
    }
}
