package com.mapbox.maps;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.geojson.Point;

/* JADX INFO: loaded from: classes3.dex */
public interface MapSnapshotterInterface extends CameraManagerInterface {
    void cancel();

    @Nullable
    Double getElevation(@NonNull Point point);

    @NonNull
    Size getSize();

    @Deprecated
    boolean isInTileMode();

    void reduceMemoryUse();

    void setSize(@NonNull Size size);

    @Deprecated
    void setTileMode(boolean z6);

    void start(@NonNull SnapshotCompleteCallback snapshotCompleteCallback);
}
