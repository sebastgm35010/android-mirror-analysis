package com.google.android.libraries.navigation.internal.hb;

import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.gh.aa;
import com.google.android.libraries.navigation.internal.gy.aj;
import com.google.android.libraries.navigation.internal.ya.an;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements com.google.android.libraries.navigation.internal.gz.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f25714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f25717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.a f25718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.c f25719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f25720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f25721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f25722i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gq.b f25723j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final an f25724k;

    public r(g gVar, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.kc.a aVar3, com.google.android.libraries.navigation.internal.kc.c cVar, Executor executor, com.google.android.libraries.navigation.internal.aff.a aVar4, an anVar, com.google.android.libraries.navigation.internal.gq.b bVar2, an anVar2) {
        this.f25714a = gVar;
        this.f25715b = aVar;
        this.f25716c = aVar2;
        this.f25717d = bVar;
        this.f25718e = aVar3;
        this.f25719f = cVar;
        this.f25720g = executor;
        this.f25721h = aVar4;
        this.f25722i = (String) anVar.f();
        this.f25723j = bVar2;
        this.f25724k = anVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.gz.m
    public final com.google.android.libraries.navigation.internal.gz.l a(cy cyVar, aj ajVar, com.google.android.libraries.navigation.internal.gt.e eVar) {
        return new q(cyVar, this.f25715b, this.f25714a, ajVar, new com.google.android.libraries.navigation.internal.gh.r((aa) this.f25716c.a(), this.f25717d), this.f25717d, this.f25718e, this.f25719f, this.f25720g, this.f25721h, this.f25722i, this.f25723j, eVar);
    }
}
