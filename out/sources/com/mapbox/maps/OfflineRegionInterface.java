package com.mapbox.maps;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public interface OfflineRegionInterface {
    @Nullable
    OfflineRegionGeometryDefinition getGeometryDefinition();

    long getIdentifier();

    @NonNull
    byte[] getMetadata();

    void getStatus(@NonNull OfflineRegionStatusCallback offlineRegionStatusCallback);

    @Nullable
    OfflineRegionTilePyramidDefinition getTilePyramidDefinition();

    void invalidate(@NonNull AsyncOperationResultCallback asyncOperationResultCallback);

    void purge(@NonNull AsyncOperationResultCallback asyncOperationResultCallback);

    void setMetadata(@NonNull byte[] bArr, @NonNull AsyncOperationResultCallback asyncOperationResultCallback);

    void setOfflineRegionDownloadState(@NonNull OfflineRegionDownloadState offlineRegionDownloadState);

    void setOfflineRegionObserver(@NonNull OfflineRegionObserver offlineRegionObserver);
}
