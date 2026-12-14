package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class OpenHours implements Serializable {

    @NonNull
    private final OpenMode mode;

    @NonNull
    private final List<OpenPeriod> periods;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public OpenHours(@NonNull OpenMode openMode, @NonNull List<OpenPeriod> list) {
        this.mode = openMode;
        this.periods = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        OpenHours openHours = (OpenHours) obj;
        return Objects.equals(this.mode, openHours.mode) && Objects.equals(this.periods, openHours.periods);
    }

    @NonNull
    public OpenMode getMode() {
        return this.mode;
    }

    @NonNull
    public List<OpenPeriod> getPeriods() {
        return this.periods;
    }

    public int hashCode() {
        return Objects.hash(this.mode, this.periods);
    }

    public String toString() {
        return "[mode: " + RecordUtils.fieldToString(this.mode) + ", periods: " + RecordUtils.fieldToString(this.periods) + "]";
    }
}
