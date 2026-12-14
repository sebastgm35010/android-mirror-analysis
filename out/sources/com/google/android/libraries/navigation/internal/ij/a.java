package com.google.android.libraries.navigation.internal.ij;

import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
final class a implements com.google.android.libraries.navigation.internal.gs.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.kb.l f26342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.gs.e f26343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Locale f26344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ b f26345d;

    public a(b bVar, com.google.android.libraries.navigation.internal.kb.l lVar, com.google.android.libraries.navigation.internal.gs.e eVar, Locale locale) {
        this.f26342a = lVar;
        this.f26343b = eVar;
        this.f26344c = locale;
        this.f26345d = bVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final void a(com.google.android.libraries.navigation.internal.gs.i iVar, com.google.android.libraries.navigation.internal.gs.o oVar) {
        this.f26342a.a();
        com.google.android.libraries.navigation.internal.nk.e.h("ClientParametersFetcher.fetch");
        this.f26343b.a(iVar, oVar);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final /* bridge */ /* synthetic */ void b(com.google.android.libraries.navigation.internal.gs.i iVar, Object obj) {
        this.f26342a.a();
        com.google.android.libraries.navigation.internal.nk.e.h("ClientParametersFetcher.fetch");
        this.f26343b.b(iVar, (com.google.android.libraries.navigation.internal.aef.y) obj);
    }
}
