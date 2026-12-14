package com.google.android.libraries.navigation.internal.aal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements v, w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final v f7781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final av f7782b;

    public b(@NonNull v vVar, @NonNull com.google.android.libraries.navigation.internal.lq.g gVar) {
        this.f7781a = vVar;
        this.f7782b = new av(gVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final int a() {
        return this.f7781a.a();
    }

    @NonNull
    public final com.google.android.libraries.navigation.internal.lq.g b() {
        return this.f7782b.f7765a;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final CameraPosition c(@NonNull be beVar, long j7) {
        return this.f7781a.c(beVar, j7);
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final CameraPosition d() {
        return this.f7781a.d();
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final /* synthetic */ com.google.android.libraries.navigation.internal.ol.e e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return com.google.android.libraries.navigation.internal.aad.r.a(this.f7781a, bVar.f7781a) && com.google.android.libraries.navigation.internal.aad.r.a(b(), bVar.b());
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final com.google.android.libraries.navigation.internal.aad.q f() {
        return this.f7781a.f();
    }

    @Override // com.google.android.libraries.navigation.internal.aal.w
    @NonNull
    public final v g() {
        return this.f7781a;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final void h(boolean z6) {
        this.f7781a.h(z6);
        if (z6) {
            this.f7782b.a();
        } else {
            this.f7782b.b();
        }
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7781a, this.f7782b});
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final boolean i() {
        return this.f7781a.i();
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final boolean j() {
        return this.f7781a.j();
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final boolean k(@NonNull CameraPosition cameraPosition, @NonNull be beVar) {
        return this.f7781a.k(cameraPosition, beVar);
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(this);
        ajVarF.g("animation", this.f7781a);
        ajVarF.g("callback", b());
        return ajVarF.toString();
    }
}
