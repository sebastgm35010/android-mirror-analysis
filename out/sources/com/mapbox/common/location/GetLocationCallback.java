package com.mapbox.common.location;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.Expected;

/* JADX INFO: loaded from: classes5.dex */
public interface GetLocationCallback {
    void run(@NonNull Expected<LocationError, Location> expected);
}
