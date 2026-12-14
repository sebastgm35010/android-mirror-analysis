package com.mapbox.maps;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class GlyphsRasterizationOptions implements Serializable {

    @Nullable
    private final String fontFamily;

    @NonNull
    private final GlyphsRasterizationMode rasterizationMode;

    public static final class Builder {

        @Nullable
        private String fontFamily;

        @NonNull
        private GlyphsRasterizationMode rasterizationMode;

        public GlyphsRasterizationOptions build() {
            if (this.rasterizationMode != null) {
                return new GlyphsRasterizationOptions(this.rasterizationMode, this.fontFamily);
            }
            throw new NullPointerException("rasterizationMode shouldn't be null");
        }

        public Builder fontFamily(@Nullable String str) {
            this.fontFamily = str;
            return this;
        }

        public Builder rasterizationMode(@NonNull GlyphsRasterizationMode glyphsRasterizationMode) {
            this.rasterizationMode = glyphsRasterizationMode;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || GlyphsRasterizationOptions.class != obj.getClass()) {
            return false;
        }
        GlyphsRasterizationOptions glyphsRasterizationOptions = (GlyphsRasterizationOptions) obj;
        return Objects.equals(this.rasterizationMode, glyphsRasterizationOptions.rasterizationMode) && Objects.equals(this.fontFamily, glyphsRasterizationOptions.fontFamily);
    }

    @Nullable
    public String getFontFamily() {
        return this.fontFamily;
    }

    @NonNull
    public GlyphsRasterizationMode getRasterizationMode() {
        return this.rasterizationMode;
    }

    public int hashCode() {
        return Objects.hash(this.rasterizationMode, this.fontFamily);
    }

    public Builder toBuilder() {
        return new Builder().rasterizationMode(this.rasterizationMode).fontFamily(this.fontFamily);
    }

    public String toString() {
        return "[rasterizationMode: " + RecordUtils.fieldToString(this.rasterizationMode) + ", fontFamily: " + RecordUtils.fieldToString(this.fontFamily) + "]";
    }

    private GlyphsRasterizationOptions(@NonNull GlyphsRasterizationMode glyphsRasterizationMode, @Nullable String str) {
        this.rasterizationMode = glyphsRasterizationMode;
        this.fontFamily = str;
    }
}
