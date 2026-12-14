package com.mapbox.navigator;

import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class PollingConfig implements Serializable {

    @Nullable
    private Double lookAhead;

    @Nullable
    private Double unconditionalInterval;

    @Nullable
    private Double unconditionalPatience;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public PollingConfig(@Nullable Double d7, @Nullable Double d8, @Nullable Double d9) {
        this.lookAhead = d7;
        this.unconditionalPatience = d8;
        this.unconditionalInterval = d9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PollingConfig pollingConfig = (PollingConfig) obj;
        return Objects.equals(this.lookAhead, pollingConfig.lookAhead) && Objects.equals(this.unconditionalPatience, pollingConfig.unconditionalPatience) && Objects.equals(this.unconditionalInterval, pollingConfig.unconditionalInterval);
    }

    @Nullable
    public Double getLookAhead() {
        return this.lookAhead;
    }

    @Nullable
    public Double getUnconditionalInterval() {
        return this.unconditionalInterval;
    }

    @Nullable
    public Double getUnconditionalPatience() {
        return this.unconditionalPatience;
    }

    public int hashCode() {
        return Objects.hash(this.lookAhead, this.unconditionalPatience, this.unconditionalInterval);
    }

    public void setLookAhead(@Nullable Double d7) {
        this.lookAhead = d7;
    }

    public void setUnconditionalInterval(@Nullable Double d7) {
        this.unconditionalInterval = d7;
    }

    public void setUnconditionalPatience(@Nullable Double d7) {
        this.unconditionalPatience = d7;
    }

    public String toString() {
        return "[lookAhead: " + RecordUtils.fieldToString(this.lookAhead) + ", unconditionalPatience: " + RecordUtils.fieldToString(this.unconditionalPatience) + ", unconditionalInterval: " + RecordUtils.fieldToString(this.unconditionalInterval) + "]";
    }
}
