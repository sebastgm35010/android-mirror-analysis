package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class CategoryOptions implements Serializable {

    @NonNull
    private final String language;

    @Nullable
    private final Integer limit;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public CategoryOptions(@NonNull String str, @Nullable Integer num) {
        this.language = str;
        this.limit = num;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CategoryOptions categoryOptions = (CategoryOptions) obj;
        return Objects.equals(this.language, categoryOptions.language) && Objects.equals(this.limit, categoryOptions.limit);
    }

    @NonNull
    public String getLanguage() {
        return this.language;
    }

    @Nullable
    public Integer getLimit() {
        return this.limit;
    }

    public int hashCode() {
        return Objects.hash(this.language, this.limit);
    }

    public String toString() {
        return "[language: " + RecordUtils.fieldToString(this.language) + ", limit: " + RecordUtils.fieldToString(this.limit) + "]";
    }
}
