package com.google.android.libraries.navigation.internal.aak;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.aaf.hq;
import com.google.android.libraries.navigation.internal.aaf.hr;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class dr implements hq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.nu.y f7521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final hr f7522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aad.z f7523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final f f7524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f7525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    public com.google.android.libraries.navigation.internal.ow.dj f7526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f7527g;

    public dr(@NonNull com.google.android.libraries.navigation.internal.nu.y yVar, @NonNull hr hrVar, int i7) {
        com.google.android.libraries.navigation.internal.aad.z zVar = com.google.android.libraries.navigation.internal.aad.z.f6127a;
        f fVar = f.f7530a;
        ExecutorService executorServiceC = com.google.android.libraries.navigation.internal.aad.ah.c("tileoverlay", 3);
        com.google.android.libraries.navigation.internal.aad.s.k(yVar, "phoenixGoogleMap");
        this.f7521a = yVar;
        this.f7522b = hrVar;
        com.google.android.libraries.navigation.internal.aad.s.k(hrVar.f6935c, "getTileProvider()");
        this.f7527g = i7;
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, "uiThreadChecker");
        this.f7523c = zVar;
        this.f7524d = fVar;
        com.google.android.libraries.navigation.internal.aad.s.k(executorServiceC, "tileOverlayExecutor");
        this.f7525e = executorServiceC;
    }

    public final void a() {
        if (this.f7522b.q()) {
            this.f7526f.b(true);
            this.f7526f.a(this.f7522b.n());
        } else {
            this.f7526f.b(false);
            this.f7526f.a(0.0f);
        }
    }

    public final void b() {
        hr hrVar = this.f7522b;
        com.google.android.libraries.navigation.internal.ow.dj djVar = this.f7526f;
        djVar.f30600a.E(new com.google.android.libraries.navigation.internal.nu.v(this.f7524d.b(hrVar.o()), this.f7527g));
        djVar.f30600a.F();
    }
}
