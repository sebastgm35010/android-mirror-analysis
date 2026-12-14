package com.mapbox.common.location;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mapbox/common/location/IncompatibleGooglePlayServicesLocationVersion;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class IncompatibleGooglePlayServicesLocationVersion extends Exception {
    public IncompatibleGooglePlayServicesLocationVersion() {
        super("Incompatible Google Play Services location version found. Please check https://docs.mapbox.com/android/maps/guides/user-location/ for more details. You can add <meta-data android:name=\"com.mapbox.maps.location.gms.SKIP_IF_INVALID_VERSION\" android:value=\"true\"/> to your AndroidManifest to skip it and use Android platform location APIs.");
    }
}
