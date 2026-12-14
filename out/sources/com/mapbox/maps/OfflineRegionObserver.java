package com.mapbox.maps;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public interface OfflineRegionObserver {
    void mapboxTileCountLimitExceeded(long j7);

    void responseError(@NonNull ResponseError responseError);

    void statusChanged(@NonNull OfflineRegionStatus offlineRegionStatus);
}
