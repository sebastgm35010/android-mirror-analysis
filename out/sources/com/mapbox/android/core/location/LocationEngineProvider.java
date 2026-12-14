package com.mapbox.android.core.location;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public final class LocationEngineProvider {
    private LocationEngineProvider() {
    }

    @NonNull
    @Deprecated
    public static LocationEngine getBestLocationEngine(Context context, boolean z6) {
        return getBestLocationEngine(context);
    }

    @NonNull
    public static LocationEngine getBestLocationEngine(@NonNull Context context) {
        return new LocationEngineCommonCompat(com.mapbox.common.location.compat.LocationEngineProvider.getBestLocationEngine(context));
    }
}
