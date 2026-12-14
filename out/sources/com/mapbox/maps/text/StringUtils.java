package com.mapbox.maps.text;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import java.text.Normalizer;

/* JADX INFO: loaded from: classes6.dex */
@Keep
class StringUtils {
    StringUtils() {
    }

    @NonNull
    @Keep
    static String unaccent(@NonNull String str) {
        return Normalizer.normalize(str, Normalizer.Form.NFD).replaceAll("(\\p{InCombiningDiacriticalMarks}|\\p{InCombiningDiacriticalMarksForSymbols}|\\p{InCombiningDiacriticalMarksSupplement})+", "");
    }
}
