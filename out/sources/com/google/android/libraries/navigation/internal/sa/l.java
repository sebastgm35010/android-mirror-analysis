package com.google.android.libraries.navigation.internal.sa;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements com.google.android.libraries.navigation.internal.ru.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f35057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ak f35058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.au.k f35059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.sc.ah f35060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.sh.x f35061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Executor f35062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f35063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final bi f35064h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f35065i;

    public l(com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.aei.a aVar, ak akVar, com.google.android.libraries.navigation.internal.au.k kVar, com.google.android.libraries.navigation.internal.sc.ah ahVar, bi biVar, com.google.android.libraries.navigation.internal.sh.x xVar, Executor executor, c cVar) {
        this.f35065i = eVar;
        this.f35057a = aVar;
        this.f35058b = akVar;
        this.f35059c = kVar;
        this.f35060d = ahVar;
        this.f35064h = biVar;
        this.f35061e = xVar;
        this.f35062f = executor;
        this.f35063g = cVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void a(com.google.android.libraries.navigation.internal.ru.c cVar) {
        this.f35063g.b(this.f35065i);
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void b(boolean z6) {
        c cVar = this.f35063g;
        if (cVar.f35025c.compareAndSet(true, false)) {
            this.f35065i.e(cVar);
        }
    }
}
