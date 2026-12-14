package com.google.android.libraries.navigation.internal.gy;

import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.bl;
import com.google.android.libraries.navigation.internal.ze.by;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f25555a = TimeUnit.SECONDS.toMillis(25);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.gt.b f25556b = new com.google.android.libraries.navigation.internal.gt.a("LowPrioritySend", "true");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bl f25558d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f25557c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public by f25559e = new by();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public bh f25560f = ax.g(f25556b);

    public u(bl blVar) {
        this.f25558d = blVar;
    }

    public final void a() {
        by byVar;
        synchronized (this.f25557c) {
            byVar = this.f25559e;
        }
        byVar.d(f25556b);
    }
}
