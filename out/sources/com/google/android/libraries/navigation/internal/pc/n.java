package com.google.android.libraries.navigation.internal.pc;

import android.content.Context;
import android.content.res.Resources;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31192e;

    public n(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5) {
        this.f31188a = aVar;
        this.f31189b = aVar2;
        this.f31190c = aVar3;
        this.f31191d = aVar4;
        this.f31192e = aVar5;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Context context = (Context) ((com.google.android.libraries.navigation.internal.ael.g) this.f31188a).f18183a;
        com.google.android.libraries.navigation.internal.kc.b bVar = (com.google.android.libraries.navigation.internal.kc.b) this.f31189b.a();
        com.google.android.libraries.navigation.internal.my.a aVar = (com.google.android.libraries.navigation.internal.my.a) this.f31190c.a();
        com.google.android.libraries.navigation.internal.nv.p pVar = (com.google.android.libraries.navigation.internal.nv.p) this.f31191d.a();
        Resources resources = (Resources) this.f31192e.a();
        Objects.requireNonNull(pVar);
        return new com.google.android.libraries.geo.mapcore.renderer.ax(context, bVar, aVar, new i(pVar), resources);
    }
}
