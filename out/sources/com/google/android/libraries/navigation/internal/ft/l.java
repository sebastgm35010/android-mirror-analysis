package com.google.android.libraries.navigation.internal.ft;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ze.bh;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements com.google.android.libraries.navigation.internal.ir.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f24479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f24480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f24481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile com.google.android.libraries.navigation.internal.ir.b f24482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ir.a f24483f;

    public l(Context context, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.ie.i iVar, com.google.android.libraries.navigation.internal.aei.a aVar, Executor executor) {
        this.f24478a = com.google.android.libraries.navigation.internal.ib.a.b(context);
        this.f24479b = bVar;
        bh bhVarD = iVar.a().d();
        this.f24481d = aVar;
        this.f24482e = new com.google.android.libraries.navigation.internal.kh.h();
        this.f24483f = com.google.android.libraries.navigation.internal.ir.a.DEFAULT;
        this.f24480c = dVar;
        com.google.android.libraries.navigation.internal.xw.c.c(bhVarD, new k(this), executor);
    }

    public final synchronized void a(com.google.android.libraries.navigation.internal.gk.d dVar) {
        j jVarF;
        try {
            if (dVar.b().f25036a.aT) {
                com.google.android.libraries.navigation.internal.ir.a aVar = com.google.android.libraries.navigation.internal.ir.a.EXTERNAL;
                this.f24483f = aVar;
                jVarF = j.f(this.f24478a, 2, this.f24479b, aVar);
            } else {
                jVarF = j.f(this.f24478a, 1, this.f24479b, this.f24483f);
            }
            ((com.google.android.libraries.navigation.internal.gb.f) this.f24481d.a()).d(jVarF, "EventTrack");
            this.f24482e = jVarF;
            if (this.f24480c.x(com.google.android.libraries.navigation.internal.hi.y.aC, false)) {
                d(com.google.android.libraries.navigation.internal.ir.a.EV_IDAT);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ir.b
    public final String b() {
        return this.f24482e.b();
    }

    @Override // com.google.android.libraries.navigation.internal.ir.b
    public final void c(com.google.android.libraries.navigation.internal.it.a aVar) {
        this.f24482e.c(aVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ir.b
    public final synchronized void d(com.google.android.libraries.navigation.internal.ir.a aVar) {
        this.f24483f = aVar;
        this.f24482e.d(aVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ir.b
    public final boolean e() {
        return this.f24482e.e();
    }

    @Override // com.google.android.libraries.navigation.internal.ir.b
    public final synchronized void g(int i7) {
        this.f24482e.g(i7);
    }
}
