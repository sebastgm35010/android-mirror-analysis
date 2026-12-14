package com.google.android.libraries.navigation.internal.fw;

import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.ya.br;

/* JADX INFO: loaded from: classes4.dex */
final class s implements br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.dv.s f24594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ byte[] f24595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.mb.b f24596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ t f24597d;

    public s(t tVar, com.google.android.libraries.navigation.internal.dv.s sVar, byte[] bArr, com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f24594a = sVar;
        this.f24595b = bArr;
        this.f24596c = bVar;
        this.f24597d = tVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.br
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.libraries.navigation.internal.dv.s sVar = this.f24594a;
        int i7 = sVar.f23225b & 256;
        t tVar = this.f24597d;
        int i8 = i7 != 0 ? sVar.f23234k : tVar.f24530b;
        com.google.android.apps.gmm.offline.routing.a aVar = tVar.f24598c;
        byte[] bArr = this.f24595b;
        long jC = tVar.f24600e.c(an.GMM_ROAD_GRAPH, this.f24596c);
        aVar.b(bArr, i8, jC == -1 ? Long.MAX_VALUE : (jC + 999) / 1000);
        this.f24597d.f24599d.a();
        return null;
    }
}
