package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class Category implements Serializable {

    @NonNull
    private final String icon;

    @NonNull
    private final String id;

    @NonNull
    private final String name;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public Category(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        this.id = str;
        this.icon = str2;
        this.name = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Category category = (Category) obj;
        return Objects.equals(this.id, category.id) && Objects.equals(this.icon, category.icon) && Objects.equals(this.name, category.name);
    }

    @NonNull
    public String getIcon() {
        return this.icon;
    }

    @NonNull
    public String getId() {
        return this.id;
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return Objects.hash(this.id, this.icon, this.name);
    }

    public String toString() {
        return "[id: " + RecordUtils.fieldToString(this.id) + ", icon: " + RecordUtils.fieldToString(this.icon) + ", name: " + RecordUtils.fieldToString(this.name) + "]";
    }
}
