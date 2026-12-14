package com.google.android.libraries.navigation.internal.gz;

import com.google.android.libraries.navigation.internal.hb.r;
import com.google.android.libraries.navigation.internal.wn.x;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.ez;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f25641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f25642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f25643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f25644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f25645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gx.c f25646f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.wn.h f25647g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f25648h = new AtomicBoolean(true);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f25649i = new AtomicBoolean(false);

    public o(final com.google.android.libraries.navigation.internal.aei.a aVar, j jVar, com.google.android.libraries.navigation.internal.aei.a aVar2, r rVar, x xVar, com.google.android.libraries.navigation.internal.gx.c cVar, com.google.android.libraries.navigation.internal.wn.h hVar) {
        this.f25641a = com.google.android.libraries.navigation.internal.iv.a.b(new br() { // from class: com.google.android.libraries.navigation.internal.gz.n
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return ez.j((Map) aVar.a());
            }
        });
        this.f25642b = jVar;
        this.f25643c = aVar2;
        this.f25644d = rVar;
        this.f25645e = xVar;
        this.f25646f = cVar;
        this.f25647g = hVar;
    }
}
