package com.google.android.libraries.navigation.internal.aaf;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6227a = "af";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Executor f6228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aad.z f6229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.lq.z f6234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.lq.ab f6235i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.lq.ad f6236j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final CopyOnWriteArraySet f6237k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.lq.x f6238l;

    public af() {
        Executor executorA = com.google.android.libraries.navigation.internal.aad.ah.a();
        com.google.android.libraries.navigation.internal.aad.z zVar = com.google.android.libraries.navigation.internal.aad.z.f6127a;
        this.f6228b = executorA;
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, "uiThreadChecker");
        this.f6229c = zVar;
        this.f6230d = false;
        this.f6231e = false;
        this.f6232f = -1;
        synchronized (this) {
            this.f6233g = 0;
        }
        this.f6238l = null;
        this.f6234h = null;
        this.f6235i = null;
        this.f6236j = null;
        this.f6237k = new CopyOnWriteArraySet();
    }

    public final void a() {
        if (f()) {
            return;
        }
        this.f6232f = -1;
        com.google.android.libraries.navigation.internal.lq.x xVar = this.f6238l;
        if (xVar != null) {
            try {
                ((com.google.android.gms.maps.w) xVar).f3607a.onCameraIdle();
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        }
    }

    public final void b(@Nullable com.google.android.libraries.navigation.internal.lq.x xVar) {
        this.f6229c.a();
        this.f6238l = xVar;
    }

    public final void c(@Nullable com.google.android.libraries.navigation.internal.lq.z zVar) {
        this.f6229c.a();
        this.f6234h = zVar;
    }

    public final void d(@Nullable com.google.android.libraries.navigation.internal.lq.ab abVar) {
        this.f6229c.a();
        this.f6235i = abVar;
    }

    public final void e(@Nullable com.google.android.libraries.navigation.internal.lq.ad adVar) {
        this.f6229c.a();
        this.f6236j = adVar;
    }

    public final boolean f() {
        return this.f6230d || this.f6231e;
    }
}
