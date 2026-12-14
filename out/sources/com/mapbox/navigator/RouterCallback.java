package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.Expected;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public interface RouterCallback {
    void run(@NonNull Expected<RouterError, String> expected, @NonNull RouterOrigin routerOrigin);
}
