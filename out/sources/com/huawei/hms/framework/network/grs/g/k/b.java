package com.huawei.hms.framework.network.grs.g.k;

import android.os.SystemClock;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Future<com.huawei.hms.framework.network.grs.g.d> f43308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f43309b = SystemClock.elapsedRealtime();

    public b(Future<com.huawei.hms.framework.network.grs.g.d> future) {
        this.f43308a = future;
    }

    public Future<com.huawei.hms.framework.network.grs.g.d> a() {
        return this.f43308a;
    }

    public boolean b() {
        return SystemClock.elapsedRealtime() - this.f43309b <= 300000;
    }
}
