package com.google.android.libraries.navigation.internal.xi;

import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Executor f39273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.wz.f f39274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.xo.a f39275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.xm.a f39276d = com.google.android.libraries.navigation.internal.xm.a.f39295a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap f39277e = new HashMap();

    public final p a() {
        return new p(this.f39273a, this.f39274b, this.f39276d, this.f39277e, this.f39275c);
    }

    public final void b(au auVar) {
        String strB = auVar.b(d.ALLOWED);
        com.google.android.libraries.navigation.internal.ya.ar.f(!this.f39277e.containsKey(strB), "There is already a factory registered for the ID %s", strB);
        this.f39277e.put(strB, auVar);
    }
}
