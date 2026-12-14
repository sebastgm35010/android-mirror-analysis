package com.mapbox.navigator;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class AltimeterData implements Serializable {
    private final long monotonicTimestampNanoseconds;
    private final float pressure;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public AltimeterData(float f7, long j7) {
        this.pressure = f7;
        this.monotonicTimestampNanoseconds = j7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AltimeterData altimeterData = (AltimeterData) obj;
        return Double.compare((double) this.pressure, (double) altimeterData.pressure) == 0 && this.monotonicTimestampNanoseconds == altimeterData.monotonicTimestampNanoseconds;
    }

    public long getMonotonicTimestampNanoseconds() {
        return this.monotonicTimestampNanoseconds;
    }

    public float getPressure() {
        return this.pressure;
    }

    public int hashCode() {
        return Objects.hash(Float.valueOf(this.pressure), Long.valueOf(this.monotonicTimestampNanoseconds));
    }

    public String toString() {
        return "[pressure: " + RecordUtils.fieldToString(Float.valueOf(this.pressure)) + ", monotonicTimestampNanoseconds: " + RecordUtils.fieldToString(Long.valueOf(this.monotonicTimestampNanoseconds)) + "]";
    }
}
