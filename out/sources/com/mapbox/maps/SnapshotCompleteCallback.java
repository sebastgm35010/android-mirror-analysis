package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.Expected;

/* JADX INFO: loaded from: classes3.dex */
public interface SnapshotCompleteCallback {
    void run(@NonNull Expected<String, MapSnapshot> expected);
}
