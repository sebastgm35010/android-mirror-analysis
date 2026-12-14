package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.Expected;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface StylePacksCallback {
    void run(@NonNull Expected<StylePackError, List<StylePack>> expected);
}
