package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class RoadName implements Serializable {

    @Nullable
    private final String imageBaseUrl;

    @NonNull
    private final String language;

    @Nullable
    private final Shield shield;

    @NonNull
    private final String text;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public RoadName(@NonNull String str, @NonNull String str2, @Nullable String str3, @Nullable Shield shield) {
        this.text = str;
        this.language = str2;
        this.imageBaseUrl = str3;
        this.shield = shield;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RoadName roadName = (RoadName) obj;
        return Objects.equals(this.text, roadName.text) && Objects.equals(this.language, roadName.language) && Objects.equals(this.imageBaseUrl, roadName.imageBaseUrl) && Objects.equals(this.shield, roadName.shield);
    }

    @Nullable
    public String getImageBaseUrl() {
        return this.imageBaseUrl;
    }

    @NonNull
    public String getLanguage() {
        return this.language;
    }

    @Nullable
    public Shield getShield() {
        return this.shield;
    }

    @NonNull
    public String getText() {
        return this.text;
    }

    public int hashCode() {
        return Objects.hash(this.text, this.language, this.imageBaseUrl, this.shield);
    }

    public String toString() {
        return "[text: " + RecordUtils.fieldToString(this.text) + ", language: " + RecordUtils.fieldToString(this.language) + ", imageBaseUrl: " + RecordUtils.fieldToString(this.imageBaseUrl) + ", shield: " + RecordUtils.fieldToString(this.shield) + "]";
    }
}
