package com.google.android.libraries.navigation.internal.bg;

import android.app.Application;
import com.google.android.libraries.navigation.internal.jp.n;
import com.google.android.libraries.navigation.internal.p003if.h;
import com.google.android.libraries.navigation.internal.ye.j;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f20474a = j.e("com.google.android.libraries.navigation.internal.bg.c");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Application f20475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f20476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.b f20477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f20478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.bq.d f20479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f20480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f20481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f20482i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final bl f20483j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f20484k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public g f20485l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f20486m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.dd.a f20487n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f20488o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final h f20489p;

    public c(Application application, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.kc.b bVar, com.google.android.libraries.navigation.internal.mb.b bVar2, com.google.android.libraries.navigation.internal.bq.d dVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.dd.a aVar2, com.google.android.libraries.navigation.internal.aei.a aVar3, n nVar, h hVar, Executor executor, bl blVar, com.google.android.libraries.navigation.internal.aei.a aVar4) {
        a aVar5 = new a();
        aVar5.f20464b = (byte) (aVar5.f20464b | 8);
        aVar5.c(f.INITIALIZING);
        aVar5.b();
        aVar5.f20463a = false;
        aVar5.f20464b = (byte) (aVar5.f20464b | 2);
        aVar5.d(false);
        this.f20485l = aVar5.a();
        this.f20486m = 0L;
        this.f20475b = application;
        this.f20476c = aVar;
        this.f20477d = bVar;
        this.f20478e = bVar2;
        this.f20479f = dVar;
        this.f20480g = eVar;
        this.f20487n = aVar2;
        this.f20488o = aVar3;
        this.f20481h = nVar;
        this.f20489p = hVar;
        this.f20482i = executor;
        this.f20483j = blVar;
        this.f20484k = aVar4;
    }
}
