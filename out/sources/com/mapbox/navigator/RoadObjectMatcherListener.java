package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.Expected;

/* JADX INFO: loaded from: classes5.dex */
public interface RoadObjectMatcherListener {
    void onMatchingCancelled(@NonNull String str);

    void onRoadObjectMatched(@NonNull Expected<RoadObjectMatcherError, RoadObject> expected);
}
