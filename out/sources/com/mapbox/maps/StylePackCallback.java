package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.Expected;

/* JADX INFO: loaded from: classes3.dex */
public interface StylePackCallback {
    void run(@NonNull Expected<StylePackError, StylePack> expected);
}
