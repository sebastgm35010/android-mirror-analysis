package com.google.android.libraries.navigation.internal.ve;

import com.google.android.libraries.navigation.internal.nh.m;
import com.google.android.libraries.navigation.internal.nh.t;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.internal.ui.b f37952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.th.h f37953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f37954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f37955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f37956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f37957f = new b(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t f37958g = new c(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f37959h;

    public d(com.google.android.libraries.geo.mapcore.internal.ui.b bVar, com.google.android.libraries.navigation.internal.th.h hVar, m mVar, m mVar2, Executor executor) {
        ar.q(bVar);
        this.f37952a = bVar;
        this.f37953b = hVar;
        this.f37954c = mVar;
        this.f37955d = mVar2;
        this.f37956e = executor;
    }

    public final void a() {
        this.f37952a.setNeedleDrawableId(com.google.android.libraries.navigation.internal.ef.c.f23749h);
        this.f37952a.setNorthDrawableId(this.f37959h ? com.google.android.libraries.navigation.internal.ef.c.f23751j : com.google.android.libraries.navigation.internal.ef.c.f23750i);
        this.f37952a.setBackgroundDrawableId(this.f37959h ? com.google.android.libraries.navigation.internal.ed.c.B : com.google.android.libraries.navigation.internal.ed.c.C);
    }
}
