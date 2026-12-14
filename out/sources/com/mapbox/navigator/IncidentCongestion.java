package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class IncidentCongestion implements Serializable {

    @NonNull
    private final IncidentCongestionDescription description;

    @Nullable
    private final Integer value;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public IncidentCongestion(@Nullable Integer num, @NonNull IncidentCongestionDescription incidentCongestionDescription) {
        this.value = num;
        this.description = incidentCongestionDescription;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        IncidentCongestion incidentCongestion = (IncidentCongestion) obj;
        return Objects.equals(this.value, incidentCongestion.value) && Objects.equals(this.description, incidentCongestion.description);
    }

    @NonNull
    public IncidentCongestionDescription getDescription() {
        return this.description;
    }

    @Nullable
    public Integer getValue() {
        return this.value;
    }

    public int hashCode() {
        return Objects.hash(this.value, this.description);
    }

    public String toString() {
        return "[value: " + RecordUtils.fieldToString(this.value) + ", description: " + RecordUtils.fieldToString(this.description) + "]";
    }
}
