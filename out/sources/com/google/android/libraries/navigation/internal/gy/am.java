package com.google.android.libraries.navigation.internal.gy;

import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.by;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class am implements com.google.android.libraries.navigation.internal.gt.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public by f25502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gh.e f25503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f25504c = new AtomicBoolean(false);

    public am(com.google.android.libraries.navigation.internal.gh.e eVar) {
        this.f25503b = eVar;
    }

    private final synchronized void c() {
        if (this.f25504c.getAndSet(true)) {
            return;
        }
        this.f25503b.c();
    }

    @Override // com.google.android.libraries.navigation.internal.gt.f
    public final synchronized bh a() {
        com.google.android.libraries.navigation.internal.gt.b bVarB = b();
        if (bVarB != null) {
            return ax.g(bVarB);
        }
        if (this.f25502a == null) {
            this.f25502a = new by();
        }
        return ax.h(this.f25502a);
    }

    public final synchronized com.google.android.libraries.navigation.internal.gt.b b() {
        c();
        if (!this.f25503b.d()) {
            return null;
        }
        return new com.google.android.libraries.navigation.internal.gt.a("ZwiebackCookie", this.f25503b.a());
    }
}
