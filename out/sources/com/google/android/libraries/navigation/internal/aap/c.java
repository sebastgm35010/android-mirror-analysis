package com.google.android.libraries.navigation.internal.aap;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.google.android.libraries.navigation.internal.aao.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StreetViewPanoramaCamera f8023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f8024b;

    public c(@NonNull StreetViewPanoramaCamera streetViewPanoramaCamera) {
        s.k(streetViewPanoramaCamera, "StreetViewPanoramaCamera");
        this.f8023a = streetViewPanoramaCamera;
        this.f8024b = false;
    }

    @Override // com.google.android.libraries.navigation.internal.aao.b
    @Nullable
    public final StreetViewPanoramaCamera a(@NonNull StreetViewPanoramaCamera streetViewPanoramaCamera, @NonNull com.google.android.libraries.navigation.internal.aff.a aVar, int i7, double d7) {
        return this.f8023a;
    }

    @Override // com.google.android.libraries.navigation.internal.aao.b
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof c) && r.a(this.f8023a, ((c) obj).f8023a)) {
            Boolean bool = Boolean.FALSE;
            if (r.a(bool, bool)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8023a, Boolean.FALSE});
    }

    public final String toString() {
        aj ajVarF = aj.f(this);
        ajVarF.g("destCamera", this.f8023a);
        return ajVarF.e("isUserGesture", false).toString();
    }
}
