package com.google.android.libraries.navigation.internal.gb;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f24629a;

    public d(f fVar) {
        this.f24629a = fVar;
    }

    public final /* bridge */ /* synthetic */ void a() {
        f fVar = this.f24629a;
        Runtime runtime = fVar.f24641a;
        if ((runtime.totalMemory() - runtime.freeMemory()) / fVar.f24641a.maxMemory() > 0.5f) {
            fVar.b(e.THRESHOLD_REACHED);
        }
        com.google.android.libraries.navigation.internal.io.k.a("CacheManager.timeSinceTrim", fVar.f24644d >= 0 ? Long.toString(SystemClock.elapsedRealtime() - fVar.f24644d) : "never");
    }
}
