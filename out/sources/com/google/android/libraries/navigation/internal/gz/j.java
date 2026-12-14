package com.google.android.libraries.navigation.internal.gz;

import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.gh.aa;
import com.google.android.libraries.navigation.internal.gh.ae;
import com.google.android.libraries.navigation.internal.gh.r;
import com.google.android.libraries.navigation.internal.gy.aj;
import com.google.android.libraries.navigation.internal.ya.an;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gj.f f25614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ae f25615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f25619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.a f25620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.c f25621h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Executor f25622i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f25623j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final an f25624k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ne.a f25625l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final an f25626m;

    public j(com.google.android.libraries.navigation.internal.gj.f fVar, ae aeVar, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.aei.a aVar3, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.kc.a aVar4, com.google.android.libraries.navigation.internal.kc.c cVar, Executor executor, an anVar, an anVar2, com.google.android.libraries.navigation.internal.ne.a aVar5, an anVar3) {
        this.f25614a = fVar;
        this.f25615b = aeVar;
        this.f25616c = aVar;
        this.f25617d = aVar2;
        this.f25618e = aVar3;
        this.f25619f = bVar;
        this.f25620g = aVar4;
        this.f25621h = cVar;
        this.f25622i = executor;
        this.f25623j = (String) anVar.f();
        this.f25624k = anVar2;
        this.f25625l = aVar5;
        this.f25626m = anVar3;
    }

    @Override // com.google.android.libraries.navigation.internal.gz.m
    public final l a(cy cyVar, aj ajVar, com.google.android.libraries.navigation.internal.gt.e eVar) {
        r rVar = new r((aa) this.f25618e.a(), this.f25619f);
        com.google.android.libraries.navigation.internal.mb.b bVar = this.f25619f;
        com.google.android.libraries.navigation.internal.kc.a aVar = this.f25620g;
        com.google.android.libraries.navigation.internal.kc.c cVar = this.f25621h;
        Executor executor = this.f25622i;
        String str = this.f25623j;
        com.google.android.libraries.navigation.internal.ne.a aVar2 = this.f25625l;
        an anVar = this.f25626m;
        return new i(cyVar, this.f25616c, this.f25614a, this.f25615b, ajVar, eVar, this.f25617d, rVar, bVar, aVar, cVar, executor, str, aVar2, anVar);
    }
}
