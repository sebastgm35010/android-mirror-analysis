package com.google.android.libraries.navigation.internal.aaf;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class fy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mb.b f6725a = new com.google.android.libraries.navigation.internal.mc.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Context f6726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f6727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final gx f6728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ExecutorService f6729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f6730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Cif f6731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f6733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.vg.e f6734j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f6735k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @VisibleForTesting
    int f6739o = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @VisibleForTesting
    boolean f6736l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @VisibleForTesting
    boolean f6737m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @VisibleForTesting
    boolean f6738n = false;

    @VisibleForTesting
    public fy(com.google.android.libraries.navigation.internal.ya.br brVar, gx gxVar, ExecutorService executorService, com.google.android.libraries.navigation.internal.mb.b bVar, Cif cif, Context context, com.google.android.libraries.navigation.internal.vg.e eVar) {
        this.f6727c = brVar;
        this.f6728d = gxVar;
        this.f6729e = executorService;
        this.f6730f = bVar;
        this.f6731g = cif;
        this.f6726b = context;
        this.f6734j = eVar;
    }

    public final void a() {
        if (this.f6736l && this.f6737m && this.f6738n) {
            this.f6739o = 1;
            this.f6736l = false;
            this.f6737m = false;
            this.f6738n = false;
        }
    }
}
