package com.google.android.libraries.navigation.internal.so;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.NotificationManagerCompat;

/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f35996a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.so.p");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f35997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final long[] f35998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Service f35999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.sr.m f36000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final NotificationManagerCompat f36001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.tx.l f36002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.au.k f36003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PendingIntent f36004i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final PendingIntent f36005j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ep.a f36007l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.eq.d f36008m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final e f36009n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f36010o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ua.d f36011p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Runnable f36012q = new o(this);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Handler f36006k = new Handler(Looper.getMainLooper());

    static {
        f35997b = Build.VERSION.SDK_INT >= 26 ? 201326592 : 134217728;
        f35998c = new long[]{0};
    }

    public p(com.google.android.libraries.navigation.internal.sr.m mVar, com.google.android.libraries.navigation.internal.tx.l lVar, com.google.android.libraries.navigation.internal.au.k kVar, Service service, com.google.android.libraries.navigation.internal.ep.a aVar, com.google.android.libraries.navigation.internal.eq.d dVar, e eVar) {
        this.f36000e = mVar;
        this.f36002g = lVar;
        this.f36003h = kVar;
        this.f35999d = service;
        this.f36007l = aVar;
        this.f36008m = dVar;
        this.f36009n = eVar;
        this.f36001f = NotificationManagerCompat.from(service);
        Intent intentPutExtra = new Intent(service.getApplicationContext(), service.getClass()).putExtra("acceptsuggestion", true);
        int i7 = f35997b;
        this.f36004i = PendingIntent.getService(service, 1, intentPutExtra, i7);
        this.f36005j = PendingIntent.getService(service, 2, new Intent(service.getApplicationContext(), service.getClass()).putExtra("declinesuggestion", true), i7);
    }

    public final void a() {
        this.f36001f.cancel(com.google.android.libraries.navigation.internal.acr.m.NAVIGATION_PROMPTS.eP);
        this.f36011p = null;
    }

    public final void b(com.google.android.libraries.navigation.internal.ua.d.b bVar, boolean z6) {
        if (bVar == null) {
            return;
        }
        bVar.c();
        a();
        Intent intent = this.f36009n.f35966c;
        if (!z6 || intent == null) {
            return;
        }
        this.f35999d.startActivity(intent);
    }
}
