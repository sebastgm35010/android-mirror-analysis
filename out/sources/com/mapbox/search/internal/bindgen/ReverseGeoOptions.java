package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class ReverseGeoOptions implements Serializable {

    @Nullable
    private final List<String> countries;

    @Nullable
    private final List<String> language;

    @Nullable
    private final Integer limit;

    @NonNull
    private final Point point;

    @Nullable
    private final ReverseMode reverseMode;

    @Nullable
    private final List<QueryType> types;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public ReverseGeoOptions(@NonNull Point point, @Nullable ReverseMode reverseMode, @Nullable List<String> list, @Nullable List<String> list2, @Nullable Integer num, @Nullable List<QueryType> list3) {
        this.point = point;
        this.reverseMode = reverseMode;
        this.countries = list;
        this.language = list2;
        this.limit = num;
        this.types = list3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ReverseGeoOptions reverseGeoOptions = (ReverseGeoOptions) obj;
        return Objects.equals(this.point, reverseGeoOptions.point) && Objects.equals(this.reverseMode, reverseGeoOptions.reverseMode) && Objects.equals(this.countries, reverseGeoOptions.countries) && Objects.equals(this.language, reverseGeoOptions.language) && Objects.equals(this.limit, reverseGeoOptions.limit) && Objects.equals(this.types, reverseGeoOptions.types);
    }

    @Nullable
    public List<String> getCountries() {
        return this.countries;
    }

    @Nullable
    public List<String> getLanguage() {
        return this.language;
    }

    @Nullable
    public Integer getLimit() {
        return this.limit;
    }

    @NonNull
    public Point getPoint() {
        return this.point;
    }

    @Nullable
    public ReverseMode getReverseMode() {
        return this.reverseMode;
    }

    @Nullable
    public List<QueryType> getTypes() {
        return this.types;
    }

    public int hashCode() {
        return Objects.hash(this.point, this.reverseMode, this.countries, this.language, this.limit, this.types);
    }

    public String toString() {
        return "[point: " + RecordUtils.fieldToString(this.point) + ", reverseMode: " + RecordUtils.fieldToString(this.reverseMode) + ", countries: " + RecordUtils.fieldToString(this.countries) + ", language: " + RecordUtils.fieldToString(this.language) + ", limit: " + RecordUtils.fieldToString(this.limit) + ", types: " + RecordUtils.fieldToString(this.types) + "]";
    }
}
