package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;

/* JADX INFO: loaded from: classes3.dex */
public interface AsyncOperationResultCallback {
    void run(@NonNull Expected<String, None> expected);
}
