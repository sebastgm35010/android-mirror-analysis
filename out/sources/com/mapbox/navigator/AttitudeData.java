package com.mapbox.navigator;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class AttitudeData implements Serializable {
    private final float pitch;
    private final float roll;
    private final float yaw;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public AttitudeData(float f7, float f8, float f9) {
        this.pitch = f7;
        this.yaw = f8;
        this.roll = f9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AttitudeData attitudeData = (AttitudeData) obj;
        return Double.compare((double) this.pitch, (double) attitudeData.pitch) == 0 && Double.compare((double) this.yaw, (double) attitudeData.yaw) == 0 && Double.compare((double) this.roll, (double) attitudeData.roll) == 0;
    }

    public float getPitch() {
        return this.pitch;
    }

    public float getRoll() {
        return this.roll;
    }

    public float getYaw() {
        return this.yaw;
    }

    public int hashCode() {
        return Objects.hash(Float.valueOf(this.pitch), Float.valueOf(this.yaw), Float.valueOf(this.roll));
    }

    public String toString() {
        return "[pitch: " + RecordUtils.fieldToString(Float.valueOf(this.pitch)) + ", yaw: " + RecordUtils.fieldToString(Float.valueOf(this.yaw)) + ", roll: " + RecordUtils.fieldToString(Float.valueOf(this.roll)) + "]";
    }
}
