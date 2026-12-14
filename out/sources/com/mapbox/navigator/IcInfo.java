package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class IcInfo implements Serializable {

    @NonNull
    private final String id;

    @NonNull
    private final List<LocalizedString> name;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public IcInfo(@NonNull String str, @NonNull List<LocalizedString> list) {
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
        IcInfo icInfo = (IcInfo) obj;
        return Objects.equals(this.id, icInfo.id) && Objects.equals(this.name, icInfo.name);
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
