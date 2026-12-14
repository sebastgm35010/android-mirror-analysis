package com.mapbox.maps;

import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class StylePackLoadOptions implements Serializable {
    private final boolean acceptExpired;

    @Nullable
    private final GlyphsRasterizationMode glyphsRasterizationMode;

    @Nullable
    private final Value metadata;

    public static final class Builder {
        private boolean acceptExpired = false;

        @Nullable
        private GlyphsRasterizationMode glyphsRasterizationMode;

        @Nullable
        private Value metadata;

        public Builder acceptExpired(boolean z6) {
            this.acceptExpired = z6;
            return this;
        }

        public StylePackLoadOptions build() {
            return new StylePackLoadOptions(this.glyphsRasterizationMode, this.metadata, this.acceptExpired);
        }

        public Builder glyphsRasterizationMode(@Nullable GlyphsRasterizationMode glyphsRasterizationMode) {
            this.glyphsRasterizationMode = glyphsRasterizationMode;
            return this;
        }

        public Builder metadata(@Nullable Value value) {
            this.metadata = value;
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
        if (obj == null || StylePackLoadOptions.class != obj.getClass()) {
            return false;
        }
        StylePackLoadOptions stylePackLoadOptions = (StylePackLoadOptions) obj;
        return Objects.equals(this.glyphsRasterizationMode, stylePackLoadOptions.glyphsRasterizationMode) && Objects.equals(this.metadata, stylePackLoadOptions.metadata) && this.acceptExpired == stylePackLoadOptions.acceptExpired;
    }

    public boolean getAcceptExpired() {
        return this.acceptExpired;
    }

    @Nullable
    public GlyphsRasterizationMode getGlyphsRasterizationMode() {
        return this.glyphsRasterizationMode;
    }

    @Nullable
    public Value getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        return Objects.hash(this.glyphsRasterizationMode, this.metadata, Boolean.valueOf(this.acceptExpired));
    }

    public Builder toBuilder() {
        return new Builder().glyphsRasterizationMode(this.glyphsRasterizationMode).metadata(this.metadata).acceptExpired(this.acceptExpired);
    }

    public String toString() {
        return "[glyphsRasterizationMode: " + RecordUtils.fieldToString(this.glyphsRasterizationMode) + ", metadata: " + RecordUtils.fieldToString(this.metadata) + ", acceptExpired: " + RecordUtils.fieldToString(Boolean.valueOf(this.acceptExpired)) + "]";
    }

    private StylePackLoadOptions(@Nullable GlyphsRasterizationMode glyphsRasterizationMode, @Nullable Value value, boolean z6) {
        this.glyphsRasterizationMode = glyphsRasterizationMode;
        this.metadata = value;
        this.acceptExpired = z6;
    }

    private StylePackLoadOptions(@Nullable GlyphsRasterizationMode glyphsRasterizationMode, @Nullable Value value) {
        this.glyphsRasterizationMode = glyphsRasterizationMode;
        this.metadata = value;
        this.acceptExpired = false;
    }
}
