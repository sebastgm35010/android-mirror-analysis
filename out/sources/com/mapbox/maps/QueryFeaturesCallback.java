package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.Expected;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface QueryFeaturesCallback {
    void run(@NonNull Expected<String, List<QueriedFeature>> expected);
}
