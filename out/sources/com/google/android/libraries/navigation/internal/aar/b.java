package com.google.android.libraries.navigation.internal.aar;

import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.StreetViewPanoramaLink;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.aad.s;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends StreetViewPanoramaLink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8194a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NonNull String str, float f7, int i7) {
        super(str, f7);
        s.k(str, "panoId");
        this.f8194a = i7;
    }

    @Override // com.google.android.gms.maps.model.StreetViewPanoramaLink
    public final String toString() {
        aj ajVarF = aj.f(this);
        ajVarF.g("panoId", this.panoId);
        return ajVarF.b("bearing", this.bearing).c("linkARGB", this.f8194a).toString();
    }
}
