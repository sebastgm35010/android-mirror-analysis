package com.google.android.libraries.navigation.internal.ow;

import com.google.android.libraries.navigation.internal.yc.ml;

/* JADX INFO: loaded from: classes4.dex */
public final class bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.nu.u f30401a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.nu.u f30402b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.nu.u f30403c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final bg f30404d;

    public bf(bg bgVar) {
        this.f30404d = bgVar;
    }

    public final void a() {
        synchronized (this.f30404d) {
            this.f30404d.c(this);
        }
        for (com.google.android.libraries.navigation.internal.nu.u uVar : ml.e(this.f30401a, this.f30402b, this.f30403c)) {
            if (uVar != null) {
                uVar.l();
            }
        }
        this.f30403c = null;
        this.f30402b = null;
        this.f30401a = null;
    }

    public final void b() {
        com.google.android.libraries.navigation.internal.nu.u uVar = this.f30403c;
        com.google.android.libraries.navigation.internal.nu.u uVar2 = this.f30402b;
        if (uVar == uVar2) {
            return;
        }
        this.f30403c = uVar2;
        if (uVar2 != null) {
            uVar2.q();
        }
        if (uVar != null) {
            uVar.l();
        }
    }

    public final void c(com.google.android.libraries.navigation.internal.nu.u uVar) {
        synchronized (this.f30404d) {
            try {
                com.google.android.libraries.navigation.internal.nu.u uVar2 = this.f30401a;
                if (uVar == uVar2) {
                    return;
                }
                if (uVar2 != null && uVar2 != this.f30402b && uVar2 != this.f30403c) {
                    uVar2.l();
                }
                this.f30401a = uVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
