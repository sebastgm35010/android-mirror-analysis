package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class NavigationSessionState implements Serializable {

    @NonNull
    private final List<Byte> serialized;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public NavigationSessionState(@NonNull List<Byte> list) {
        this.serialized = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Objects.equals(this.serialized, ((NavigationSessionState) obj).serialized);
    }

    @NonNull
    public List<Byte> getSerialized() {
        return this.serialized;
    }

    public int hashCode() {
        return Objects.hash(this.serialized);
    }

    public String toString() {
        return "[serialized: " + RecordUtils.fieldToString(this.serialized) + "]";
    }
}
