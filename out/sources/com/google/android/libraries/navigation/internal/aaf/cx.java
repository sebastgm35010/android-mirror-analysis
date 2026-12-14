package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class cx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Executor f6478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final hw f6479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public dm f6480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.lq.aj f6481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.aak.af f6482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final cw f6483f;

    public cx(@NonNull hw hwVar) {
        Executor executorA = com.google.android.libraries.navigation.internal.aad.ah.a();
        cw cwVar = cw.f6477a;
        this.f6479b = hwVar;
        this.f6478a = executorA;
        this.f6483f = cwVar;
        synchronized (this) {
            this.f6480c = null;
            this.f6481d = null;
            this.f6482e = null;
        }
    }

    public final synchronized void a(@NonNull com.google.android.libraries.navigation.internal.aak.af afVar) {
        this.f6482e = afVar;
    }
}
