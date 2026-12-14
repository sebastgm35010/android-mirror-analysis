package com.google.android.libraries.navigation.internal.aal;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final class t extends com.google.android.libraries.navigation.internal.lq.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f7872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final av f7873b;

    public t(u uVar, com.google.android.libraries.navigation.internal.lq.g gVar) {
        this.f7872a = uVar;
        com.google.android.libraries.navigation.internal.aad.s.k(gVar, "Attempted to create no-op CameraAnimation.");
        this.f7873b = new av(gVar);
    }

    @Override // com.google.android.libraries.navigation.internal.lq.g
    public final void a() {
        this.f7872a.f7877e = true;
        try {
            this.f7873b.a();
        } finally {
            this.f7872a.f7877e = false;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.g
    public final void b() {
        this.f7873b.b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f7872a == tVar.f7872a && com.google.android.libraries.navigation.internal.aad.r.a(this.f7873b, tVar.f7873b);
    }

    public final int hashCode() {
        return this.f7873b.hashCode();
    }
}
