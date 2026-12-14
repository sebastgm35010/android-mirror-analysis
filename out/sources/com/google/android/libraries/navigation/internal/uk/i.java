package com.google.android.libraries.navigation.internal.uk;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import com.google.android.libraries.navigation.internal.cs.t;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.nu.ag;
import com.google.android.libraries.navigation.internal.nu.n;
import com.google.android.libraries.navigation.internal.pt.ah;
import com.google.android.libraries.navigation.internal.pt.r;
import com.google.android.libraries.navigation.internal.pt.v;
import com.google.android.libraries.navigation.internal.pt.w;
import com.google.android.libraries.navigation.internal.to.s;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.ys.cf;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements com.google.android.libraries.navigation.internal.to.c, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cf f37585a = com.google.android.libraries.navigation.internal.adz.i.A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.no.i f37586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f37587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ag f37588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pt.h f37589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f37590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f37591g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f37592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gk.d f37593i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f37594j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.eg.h f37595k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f37596l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public t f37597m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f37598n;

    public i(com.google.android.libraries.navigation.internal.no.i iVar, Context context, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.gk.d dVar2, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.eg.h hVar) {
        this.f37586b = iVar;
        this.f37587c = context;
        this.f37588d = iVar.b().T();
        this.f37589e = iVar.b().b();
        ah.a aVar = new ah.a();
        aVar.c(new w());
        aVar.d(10, new com.google.android.libraries.navigation.internal.pt.s());
        aVar.e(1, new v());
        this.f37590f = new com.google.android.libraries.navigation.internal.gg.a(aVar.a());
        this.f37598n = iVar.C();
        this.f37591g = eVar;
        this.f37592h = dVar;
        this.f37593i = dVar2;
        this.f37594j = bVar;
        this.f37595k = hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void aA() {
        fv fvVar = new fv();
        fvVar.b(com.google.android.libraries.navigation.internal.ul.a.class, new j(com.google.android.libraries.navigation.internal.ul.a.class, this, ap.UI_THREAD));
        this.f37591g.c(this, fvVar.a());
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void aB() {
        this.f37591g.e(this);
        for (n nVar : this.f37596l) {
            this.f37588d.h(nVar);
            this.f37588d.f(nVar);
        }
        this.f37596l.clear();
        t tVar = this.f37597m;
        if (tVar != null) {
            tVar.e();
            this.f37597m = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.to.s
    public final void aE(com.google.android.libraries.navigation.internal.tp.a aVar, com.google.android.libraries.navigation.internal.tp.a aVar2) {
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void ax(Configuration configuration) {
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void az(Bundle bundle) {
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final /* synthetic */ void d(Bundle bundle) {
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void e() {
    }
}
