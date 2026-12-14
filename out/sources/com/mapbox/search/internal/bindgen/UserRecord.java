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
public class UserRecord implements Serializable {

    @Nullable
    private final SearchAddress address;

    @Nullable
    private final List<String> categories;

    @Nullable
    private final Point center;

    @NonNull
    private final ResultType fromType;

    @NonNull
    private final String id;

    @Nullable
    private final List<String> indexTokens;

    @NonNull
    private final String name;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public UserRecord(@NonNull String str, @NonNull String str2, @Nullable Point point, @Nullable SearchAddress searchAddress, @Nullable List<String> list, @Nullable List<String> list2, @NonNull ResultType resultType) {
        this.id = str;
        this.name = str2;
        this.center = point;
        this.address = searchAddress;
        this.categories = list;
        this.indexTokens = list2;
        this.fromType = resultType;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UserRecord userRecord = (UserRecord) obj;
        return Objects.equals(this.id, userRecord.id) && Objects.equals(this.name, userRecord.name) && Objects.equals(this.center, userRecord.center) && Objects.equals(this.address, userRecord.address) && Objects.equals(this.categories, userRecord.categories) && Objects.equals(this.indexTokens, userRecord.indexTokens) && Objects.equals(this.fromType, userRecord.fromType);
    }

    @Nullable
    public SearchAddress getAddress() {
        return this.address;
    }

    @Nullable
    public List<String> getCategories() {
        return this.categories;
    }

    @Nullable
    public Point getCenter() {
        return this.center;
    }

    @NonNull
    public ResultType getFromType() {
        return this.fromType;
    }

    @NonNull
    public String getId() {
        return this.id;
    }

    @Nullable
    public List<String> getIndexTokens() {
        return this.indexTokens;
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return Objects.hash(this.id, this.name, this.center, this.address, this.categories, this.indexTokens, this.fromType);
    }

    public String toString() {
        return "[id: " + RecordUtils.fieldToString(this.id) + ", name: " + RecordUtils.fieldToString(this.name) + ", center: " + RecordUtils.fieldToString(this.center) + ", address: " + RecordUtils.fieldToString(this.address) + ", categories: " + RecordUtils.fieldToString(this.categories) + ", indexTokens: " + RecordUtils.fieldToString(this.indexTokens) + ", fromType: " + RecordUtils.fieldToString(this.fromType) + "]";
    }

    public UserRecord(@NonNull String str, @NonNull String str2, @Nullable Point point, @Nullable SearchAddress searchAddress, @Nullable List<String> list, @Nullable List<String> list2) {
        this.id = str;
        this.name = str2;
        this.center = point;
        this.address = searchAddress;
        this.categories = list;
        this.indexTokens = list2;
        this.fromType = ResultType.UNKNOWN;
    }
}
