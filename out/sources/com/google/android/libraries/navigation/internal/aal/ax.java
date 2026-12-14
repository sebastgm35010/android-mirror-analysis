package com.google.android.libraries.navigation.internal.aal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ax implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final CameraPosition f7768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f7769b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f7771d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f7770c = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7773f = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CameraPosition f7772e = null;

    public ax(@NonNull CameraPosition cameraPosition, boolean z6, int i7) {
        this.f7768a = cameraPosition;
        this.f7769b = z6;
        this.f7771d = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final int a() {
        return this.f7771d;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final CameraPosition c(@NonNull be beVar, long j7) {
        CameraPosition cameraPositionF = beVar.f();
        this.f7772e = cameraPositionF;
        if (com.google.android.libraries.navigation.internal.aad.r.a(cameraPositionF, this.f7768a)) {
            this.f7773f = true;
        }
        return this.f7768a;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final CameraPosition d() {
        return this.f7768a;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final /* synthetic */ com.google.android.libraries.navigation.internal.ol.e e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ax)) {
            return false;
        }
        ax axVar = (ax) obj;
        return com.google.android.libraries.navigation.internal.aad.r.a(this.f7768a, axVar.f7768a) && this.f7769b == axVar.f7769b && this.f7771d == axVar.f7771d;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final com.google.android.libraries.navigation.internal.aad.q f() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final void h(boolean z6) {
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7768a, Boolean.valueOf(this.f7769b), Boolean.TRUE, Integer.valueOf(this.f7771d)});
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final boolean i() {
        return this.f7773f;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final boolean j() {
        return this.f7769b;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final boolean k(@NonNull CameraPosition cameraPosition, @NonNull be beVar) {
        if (com.google.android.libraries.navigation.internal.aeo.d.k() && com.google.android.libraries.navigation.internal.aad.r.a(this.f7772e, cameraPosition)) {
            this.f7773f = true;
        }
        return true;
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(this);
        ajVarF.g(RouteLayerConstants.WAYPOINT_DESTINATION_VALUE, this.f7768a);
        return ajVarF.e("isUserGesture", this.f7769b).e("allowClamp", true).c("animationReason", this.f7771d).toString();
    }
}
