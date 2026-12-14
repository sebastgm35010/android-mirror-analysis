package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class JctInfo implements Serializable {

    @NonNull
    private final String id;

    @NonNull
    private final List<LocalizedString> name;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public JctInfo(@NonNull String str, @NonNull List<LocalizedString> list) {
        this.id = str;
        this.name = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        JctInfo jctInfo = (JctInfo) obj;
        return Objects.equals(this.id, jctInfo.id) && Objects.equals(this.name, jctInfo.name);
    }

    @NonNull
    public String getId() {
        return this.id;
    }

    @NonNull
    public List<LocalizedString> getName() {
        return this.name;
    }

    public int hashCode() {
        return Objects.hash(this.id, this.name);
    }

    public String toString() {
        return "[id: " + RecordUtils.fieldToString(this.id) + ", name: " + RecordUtils.fieldToString(this.name) + "]";
    }
}
