package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class SensorData implements Serializable {
    private final long monotonicTimestampNanoseconds;

    @NonNull
    private final SensorType sensorType;

    @NonNull
    private final Value value;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public SensorData(@NonNull SensorType sensorType, long j7, @NonNull Value value) {
        this.sensorType = sensorType;
        this.monotonicTimestampNanoseconds = j7;
        this.value = value;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SensorData sensorData = (SensorData) obj;
        return Objects.equals(this.sensorType, sensorData.sensorType) && this.monotonicTimestampNanoseconds == sensorData.monotonicTimestampNanoseconds && Objects.equals(this.value, sensorData.value);
    }

    public long getMonotonicTimestampNanoseconds() {
        return this.monotonicTimestampNanoseconds;
    }

    @NonNull
    public SensorType getSensorType() {
        return this.sensorType;
    }

    @NonNull
    public Value getValue() {
        return this.value;
    }

    public int hashCode() {
        return Objects.hash(this.sensorType, Long.valueOf(this.monotonicTimestampNanoseconds), this.value);
    }

    public String toString() {
        return "[sensorType: " + RecordUtils.fieldToString(this.sensorType) + ", monotonicTimestampNanoseconds: " + RecordUtils.fieldToString(Long.valueOf(this.monotonicTimestampNanoseconds)) + ", value: " + RecordUtils.fieldToString(this.value) + "]";
    }
}
