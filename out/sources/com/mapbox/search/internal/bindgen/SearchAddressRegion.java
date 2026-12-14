package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class SearchAddressRegion implements Serializable {

    @NonNull
    private final String name;

    @Nullable
    private final String regionCode;

    @Nullable
    private final String regionCodeFull;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public SearchAddressRegion(@NonNull String str, @Nullable String str2, @Nullable String str3) {
        this.name = str;
        this.regionCode = str2;
        this.regionCodeFull = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SearchAddressRegion searchAddressRegion = (SearchAddressRegion) obj;
        return Objects.equals(this.name, searchAddressRegion.name) && Objects.equals(this.regionCode, searchAddressRegion.regionCode) && Objects.equals(this.regionCodeFull, searchAddressRegion.regionCodeFull);
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    @Nullable
    public String getRegionCode() {
        return this.regionCode;
    }

    @Nullable
    public String getRegionCodeFull() {
        return this.regionCodeFull;
    }

    public int hashCode() {
        return Objects.hash(this.name, this.regionCode, this.regionCodeFull);
    }

    public String toString() {
        return "[name: " + RecordUtils.fieldToString(this.name) + ", regionCode: " + RecordUtils.fieldToString(this.regionCode) + ", regionCodeFull: " + RecordUtils.fieldToString(this.regionCodeFull) + "]";
    }
}
