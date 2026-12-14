package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.geojson.Point;

/* JADX INFO: loaded from: classes5.dex */
public interface IMUService {
    int registerAltimeterUpdateCallback(@NonNull AltimeterUpdateCallback altimeterUpdateCallback);

    int registerCompassUpdateCallback(@NonNull CompassUpdateCallback compassUpdateCallback);

    int registerIMUUpdateCallback(@NonNull IMUUpdateCallback iMUUpdateCallback);

    void unregisterCallback(int i7);

    void update(@NonNull Point point, @Nullable Float f7);
}
