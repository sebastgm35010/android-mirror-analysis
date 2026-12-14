package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class SetRoutesResult implements Serializable {

    @NonNull
    private final List<RouteAlternative> alternatives;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public SetRoutesResult(@NonNull List<RouteAlternative> list) {
        this.alternatives = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Objects.equals(this.alternatives, ((SetRoutesResult) obj).alternatives);
    }

    @NonNull
    public List<RouteAlternative> getAlternatives() {
        return this.alternatives;
    }

    public int hashCode() {
        return Objects.hash(this.alternatives);
    }

    public String toString() {
        return "[alternatives: " + RecordUtils.fieldToString(this.alternatives) + "]";
    }
}
