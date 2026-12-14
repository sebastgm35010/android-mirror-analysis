package com.google.android.libraries.navigation.internal.aak;

import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f7530a = new f();

    private f() {
    }

    public static CameraPosition c(com.google.android.libraries.navigation.internal.ol.d dVar) {
        CameraPosition.Builder builder = new CameraPosition.Builder();
        builder.target(d(dVar.f30060i));
        builder.zoom(dVar.f30062k);
        builder.tilt(dVar.f30063l);
        builder.bearing(dVar.f30064m);
        return builder.build();
    }

    public static LatLng d(com.google.android.libraries.geo.mapcore.api.model.r rVar) {
        return new LatLng(rVar.f3765a, rVar.f3766b);
    }

    public static com.google.android.libraries.geo.mapcore.api.model.r e(LatLng latLng) {
        return new com.google.android.libraries.geo.mapcore.api.model.r(latLng.latitude, latLng.longitude);
    }

    public static com.google.android.libraries.navigation.internal.ol.d f(CameraPosition cameraPosition) {
        return g(cameraPosition, null);
    }

    public static com.google.android.libraries.navigation.internal.ol.d g(CameraPosition cameraPosition, @Nullable com.google.android.libraries.navigation.internal.ol.e eVar) {
        com.google.android.libraries.navigation.internal.ol.a aVar = new com.google.android.libraries.navigation.internal.ol.a();
        aVar.d(e(cameraPosition.target));
        aVar.f30041c = cameraPosition.zoom;
        aVar.f30042d = cameraPosition.tilt;
        aVar.f30043e = cameraPosition.bearing;
        if (eVar == null) {
            eVar = com.google.android.libraries.navigation.internal.ol.e.f30068a;
        }
        aVar.f30044f = eVar;
        return aVar.a();
    }

    public final int a(float f7, float f8) {
        return Math.round((f7 / f8) * 8.0f);
    }

    public final int b(float f7) {
        int iFloatToIntBits = Float.floatToIntBits(f7);
        if (iFloatToIntBits == Float.floatToIntBits(0.0f)) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        return iFloatToIntBits < 0 ? iFloatToIntBits ^ Integer.MAX_VALUE : iFloatToIntBits;
    }
}
