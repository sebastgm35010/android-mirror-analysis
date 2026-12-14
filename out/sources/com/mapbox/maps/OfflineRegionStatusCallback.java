package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.Expected;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public interface OfflineRegionStatusCallback {
    void run(@NonNull Expected<String, OfflineRegionStatus> expected);
}
