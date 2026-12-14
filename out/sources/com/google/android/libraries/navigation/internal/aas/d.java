package com.google.android.libraries.navigation.internal.aas;

import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.StreetViewPanoramaOrientation;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.aad.r;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final b f8282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final c f8283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final StreetViewPanoramaOrientation f8284c;

    public d(@Nullable b bVar, @Nullable c cVar, @Nullable StreetViewPanoramaOrientation streetViewPanoramaOrientation) {
        this.f8282a = bVar;
        this.f8283b = cVar;
        this.f8284c = streetViewPanoramaOrientation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return r.a(this.f8282a, dVar.f8282a) && r.a(this.f8283b, dVar.f8283b) && r.a(this.f8284c, dVar.f8284c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8282a, this.f8283b, this.f8284c});
    }

    public final String toString() {
        aj ajVarF = aj.f(this);
        ajVarF.g("pano", this.f8282a);
        ajVarF.g("plane", this.f8283b);
        ajVarF.g("newOrientation", this.f8284c);
        return ajVarF.toString();
    }
}
