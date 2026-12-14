package com.google.android.libraries.navigation.internal.jx;

import com.google.android.libraries.navigation.internal.kb.l;
import com.google.android.libraries.navigation.internal.kb.m;
import com.google.android.libraries.navigation.internal.kd.q;
import com.google.android.libraries.navigation.internal.yc.ml;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f27204a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f27206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f27207d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f27209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27211h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l f27212i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l f27213j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f27215l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f27216m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f27217n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f27218o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f27219p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f27205b = new int[100];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f27208e = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Set f27214k = ml.h();

    public c(int i7, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.kc.b bVar2) {
        this.f27204a = bVar;
        this.f27219p = i7;
        this.f27212i = ((m) bVar2.a(q.f27548a)).a();
        this.f27213j = ((m) bVar2.a(q.f27549b)).a();
        Thread.currentThread().getName();
    }

    public final void a(a aVar) {
        this.f27214k.add(aVar);
    }
}
