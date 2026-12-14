package com.google.android.libraries.navigation.internal.aal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ab implements v, w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final v f7659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f7660b = false;

    public ab(@NonNull v vVar) {
        this.f7659a = vVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final int a() {
        return this.f7659a.a();
    }

    public final void b() {
        this.f7660b = true;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final CameraPosition c(@NonNull be beVar, long j7) {
        CameraPosition cameraPositionC = this.f7659a.c(beVar, j7);
        if (this.f7660b) {
            return null;
        }
        return cameraPositionC;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final CameraPosition d() {
        return this.f7659a.d();
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final /* synthetic */ com.google.android.libraries.navigation.internal.ol.e e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ab)) {
            return false;
        }
        ab abVar = (ab) obj;
        return com.google.android.libraries.navigation.internal.aad.r.a(this.f7659a, abVar.f7659a) && com.google.android.libraries.navigation.internal.aad.r.a(Boolean.valueOf(this.f7660b), Boolean.valueOf(abVar.f7660b));
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final com.google.android.libraries.navigation.internal.aad.q f() {
        return this.f7659a.f();
    }

    @Override // com.google.android.libraries.navigation.internal.aal.w
    @NonNull
    public final v g() {
        return this.f7659a;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final void h(boolean z6) {
        this.f7659a.h(z6);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7659a});
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final boolean i() {
        return this.f7660b || this.f7659a.i();
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final boolean j() {
        return this.f7659a.j();
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final boolean k(@NonNull CameraPosition cameraPosition, @NonNull be beVar) {
        if (this.f7660b) {
            return false;
        }
        return this.f7659a.k(cameraPosition, beVar);
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(this);
        ajVarF.g("animation", this.f7659a);
        return ajVarF.e("isCancelled", this.f7660b).toString();
    }
}
