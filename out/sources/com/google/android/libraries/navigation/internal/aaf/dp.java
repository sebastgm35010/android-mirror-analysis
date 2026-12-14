package com.google.android.libraries.navigation.internal.aaf;

import android.os.Looper;
import android.os.WorkSource;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
public final class dp extends dn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    static final com.google.android.libraries.navigation.internal.lm.z f6517a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f6518c = "dp";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.lq.ar f6519b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.lm.m f6520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.lm.x f6522f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final Cif f6523g;

    static {
        com.google.android.libraries.navigation.internal.lm.z zVar = new com.google.android.libraries.navigation.internal.lm.z(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, false, new WorkSource(), null);
        com.google.android.libraries.navigation.internal.kz.ba.b(true, "intervalMillis must be greater than or equal to 0");
        long j7 = zVar.f28397c;
        long j8 = zVar.f28396b;
        if (j7 == j8 / 6) {
            zVar.f28397c = 833L;
        }
        if (zVar.f28403i == j8) {
            zVar.f28403i = 5000L;
        }
        zVar.f28396b = 5000L;
        com.google.android.libraries.navigation.internal.kz.ba.c(true, "illegal fastest interval: %d", 16L);
        zVar.f28397c = 16L;
        f6517a = zVar;
    }

    @VisibleForTesting
    public dp(@NonNull com.google.android.libraries.navigation.internal.lm.m mVar, @NonNull Cif cif) {
        this.f6520d = mVar;
        com.google.android.libraries.navigation.internal.aad.s.k(cif, "versionManager");
        this.f6523g = cif;
        this.f6522f = new Cdo(this);
    }

    private final void e() {
        try {
            this.f6520d.b(f6517a, this.f6522f, Looper.getMainLooper());
        } catch (SecurityException e7) {
            com.google.android.libraries.navigation.internal.aad.p.f(f6518c, 6);
            throw e7;
        }
    }

    private final void f() {
        this.f6520d.a(this.f6522f);
    }

    @Override // com.google.android.libraries.navigation.internal.lq.o
    public final void a(com.google.android.libraries.navigation.internal.lq.ar arVar) {
        com.google.android.libraries.navigation.internal.aad.s.d(this.f6519b == null, "already activated");
        this.f6519b = arVar;
        if (this.f6521e) {
            e();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.o
    public final void b() {
        com.google.android.libraries.navigation.internal.aad.s.d(this.f6519b != null, "already activated");
        this.f6519b = null;
        if (this.f6521e) {
            f();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.dn
    public final void c() {
        if (this.f6519b != null) {
            f();
        }
        this.f6521e = false;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.dn
    public final void d() {
        this.f6521e = true;
        if (this.f6519b != null) {
            e();
        }
    }
}
