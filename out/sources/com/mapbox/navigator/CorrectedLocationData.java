package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class CorrectedLocationData implements Serializable {

    @Nullable
    private final IMUDerivedData imuData;
    private final boolean isDeadReckoning;
    private final boolean isStill;

    @NonNull
    private final FixLocation location;

    @Nullable
    private final Integer satellitesCount;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public CorrectedLocationData(@NonNull FixLocation fixLocation, boolean z6, @Nullable IMUDerivedData iMUDerivedData, boolean z7, @Nullable Integer num) {
        this.location = fixLocation;
        this.isStill = z6;
        this.imuData = iMUDerivedData;
        this.isDeadReckoning = z7;
        this.satellitesCount = num;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CorrectedLocationData correctedLocationData = (CorrectedLocationData) obj;
        return Objects.equals(this.location, correctedLocationData.location) && this.isStill == correctedLocationData.isStill && Objects.equals(this.imuData, correctedLocationData.imuData) && this.isDeadReckoning == correctedLocationData.isDeadReckoning && Objects.equals(this.satellitesCount, correctedLocationData.satellitesCount);
    }

    @Nullable
    public IMUDerivedData getImuData() {
        return this.imuData;
    }

    public boolean getIsDeadReckoning() {
        return this.isDeadReckoning;
    }

    public boolean getIsStill() {
        return this.isStill;
    }

    @NonNull
    public FixLocation getLocation() {
        return this.location;
    }

    @Nullable
    public Integer getSatellitesCount() {
        return this.satellitesCount;
    }

    public int hashCode() {
        return Objects.hash(this.location, Boolean.valueOf(this.isStill), this.imuData, Boolean.valueOf(this.isDeadReckoning), this.satellitesCount);
    }

    public String toString() {
        return "[location: " + RecordUtils.fieldToString(this.location) + ", isStill: " + RecordUtils.fieldToString(Boolean.valueOf(this.isStill)) + ", imuData: " + RecordUtils.fieldToString(this.imuData) + ", isDeadReckoning: " + RecordUtils.fieldToString(Boolean.valueOf(this.isDeadReckoning)) + ", satellitesCount: " + RecordUtils.fieldToString(this.satellitesCount) + "]";
    }
}
