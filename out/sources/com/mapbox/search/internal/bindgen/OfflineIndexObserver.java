package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public interface OfflineIndexObserver {
    void onError(@NonNull OfflineIndexError offlineIndexError);

    void onIndexChanged(@NonNull OfflineIndexChangeEvent offlineIndexChangeEvent);
}
