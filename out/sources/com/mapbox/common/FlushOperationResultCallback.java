package com.mapbox.common;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;

/* JADX INFO: loaded from: classes5.dex */
public interface FlushOperationResultCallback {
    void run(@NonNull Expected<String, None> expected);
}
