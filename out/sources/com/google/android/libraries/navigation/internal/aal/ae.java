package com.google.android.libraries.navigation.internal.aal;

import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.CameraPosition;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CameraPosition f7674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f7675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f7676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f7677g;

    public ae(@NonNull ad adVar) {
        boolean z6 = adVar.f7663a;
        boolean z7 = adVar.f7664b;
        CameraPosition cameraPosition = adVar.f7666d;
        boolean z8 = adVar.f7668f;
        boolean z9 = adVar.f7669g;
        boolean z10 = adVar.f7670h;
        this.f7671a = z6;
        this.f7672b = z7;
        this.f7673c = false;
        com.google.android.libraries.navigation.internal.aad.s.k(cameraPosition, "rendererCameraPosition");
        this.f7674d = cameraPosition;
        this.f7675e = z8;
        this.f7676f = z9;
        this.f7677g = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ae)) {
            return false;
        }
        ae aeVar = (ae) obj;
        return this.f7671a == aeVar.f7671a && this.f7672b == aeVar.f7672b && com.google.android.libraries.navigation.internal.aad.r.a(this.f7674d, aeVar.f7674d) && this.f7675e == aeVar.f7675e && this.f7676f == aeVar.f7676f && this.f7677g == aeVar.f7677g;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f7671a), Boolean.valueOf(this.f7672b), Boolean.FALSE, this.f7674d, Boolean.valueOf(this.f7675e), Boolean.valueOf(this.f7676f), Boolean.valueOf(this.f7677g)});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarE = com.google.android.libraries.navigation.internal.aad.aj.f(this).e("isCameraMoving", this.f7671a).e("isUserGesture", this.f7672b).e("isSceneResolved", false);
        ajVarE.g("rendererCameraPosition", this.f7674d);
        return ajVarE.e("wasCameraClamped", this.f7675e).e("wasCameraDiscarded", this.f7676f).e("wasAnimationExhausted", this.f7677g).toString();
    }
}
