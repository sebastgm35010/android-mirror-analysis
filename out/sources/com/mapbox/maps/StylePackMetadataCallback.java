package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;

/* JADX INFO: loaded from: classes3.dex */
public interface StylePackMetadataCallback {
    void run(@NonNull Expected<StylePackError, Value> expected);
}
