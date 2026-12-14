package com.mapbox.maps;

import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class RenderCacheOptions implements Serializable {

    @Nullable
    private final Integer size;

    public static final class Builder {

        @Nullable
        private Integer size;

        public RenderCacheOptions build() {
            return new RenderCacheOptions(this.size);
        }

        public Builder size(@Nullable Integer num) {
            this.size = num;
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
        return obj != null && RenderCacheOptions.class == obj.getClass() && Objects.equals(this.size, ((RenderCacheOptions) obj).size);
    }

    @Nullable
    public Integer getSize() {
        return this.size;
    }

    public int hashCode() {
        return Objects.hash(this.size);
    }

    public Builder toBuilder() {
        return new Builder().size(this.size);
    }

    public String toString() {
        return "[size: " + RecordUtils.fieldToString(this.size) + "]";
    }

    private RenderCacheOptions(@Nullable Integer num) {
        this.size = num;
    }
}
