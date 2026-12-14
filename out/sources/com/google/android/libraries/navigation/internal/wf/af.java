package com.google.android.libraries.navigation.internal.wf;

import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes4.dex */
public final class af {
    public static CameraPosition a(com.google.android.libraries.navigation.internal.ol.d dVar) {
        CameraPosition.Builder builder = CameraPosition.builder();
        builder.bearing(dVar.f30064m);
        builder.tilt(dVar.f30063l);
        builder.zoom(dVar.f30062k);
        com.google.android.libraries.geo.mapcore.api.model.r rVar = dVar.f30060i;
        builder.target(new LatLng(rVar.f3765a, rVar.f3766b));
        return builder.build();
    }
}
