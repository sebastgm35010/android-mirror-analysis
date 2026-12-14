package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.Expected;

/* JADX INFO: loaded from: classes5.dex */
public interface SetRouteCallback {
    void run(@NonNull Expected<String, SetRoutesResult> expected);
}
