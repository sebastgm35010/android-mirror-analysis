package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class LocalizedString implements Serializable {

    @NonNull
    private final String language;

    @NonNull
    private final String value;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public LocalizedString(@NonNull String str, @NonNull String str2) {
        this.language = str;
        this.value = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LocalizedString localizedString = (LocalizedString) obj;
        return Objects.equals(this.language, localizedString.language) && Objects.equals(this.value, localizedString.value);
    }

    @NonNull
    public String getLanguage() {
        return this.language;
    }

    @NonNull
    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        return Objects.hash(this.language, this.value);
    }

    public String toString() {
        return "[language: " + RecordUtils.fieldToString(this.language) + ", value: " + RecordUtils.fieldToString(this.value) + "]";
    }
}
