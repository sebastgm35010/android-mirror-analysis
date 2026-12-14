package com.google.android.libraries.navigation.internal.wn;

import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.gy.aj;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements com.google.android.libraries.navigation.internal.gz.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e6.b f38742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f38743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f38744c;

    public h(e6.b bVar, com.google.android.libraries.navigation.internal.mb.b bVar2, Executor executor) {
        this.f38742a = bVar;
        this.f38743b = bVar2;
        this.f38744c = executor;
    }

    @Override // com.google.android.libraries.navigation.internal.gz.m
    public final com.google.android.libraries.navigation.internal.gz.l a(cy cyVar, aj ajVar, com.google.android.libraries.navigation.internal.gt.e eVar) {
        return com.google.android.libraries.navigation.internal.go.a.MAPS_MOBILE_SDKS.equals(eVar.f25256h) ? new g(this.f38743b, this.f38742a, this.f38744c, ajVar) : new a();
    }
}
