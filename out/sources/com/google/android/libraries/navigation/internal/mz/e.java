package com.google.android.libraries.navigation.internal.mz;

import com.google.android.libraries.navigation.internal.ze.bl;
import com.google.android.libraries.navigation.internal.ze.br;
import com.google.android.libraries.navigation.internal.ze.ca;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29136b;

    public e(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f29135a = aVar;
        this.f29136b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.libraries.navigation.internal.md.a aVarA = ((com.google.android.libraries.navigation.internal.md.b) this.f29135a).a();
        ((p) this.f29136b.a()).a();
        ca caVar = new ca();
        caVar.b();
        caVar.f42353a = "Blocking-%d";
        bl blVarA = aVarA.a(br.a(new ScheduledThreadPoolExecutor(0, new com.google.android.libraries.navigation.internal.me.b(11, ca.a(caVar)))));
        com.google.android.libraries.navigation.internal.ael.j.d(blVarA);
        return blVarA;
    }
}
