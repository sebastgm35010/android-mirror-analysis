package com.mapbox.android.core.location;

import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class LocationEngineRequest {
    public static final int PRIORITY_BALANCED_POWER_ACCURACY = 1;
    public static final int PRIORITY_HIGH_ACCURACY = 0;
    public static final int PRIORITY_LOW_POWER = 2;
    public static final int PRIORITY_NO_POWER = 3;
    private final com.mapbox.common.location.compat.LocationEngineRequest compatRequest;

    public static final class Builder {
        private final long interval;
        private int priority = 0;
        private float displacement = 0.0f;
        private long maxWaitTime = 0;
        private long fastestInterval = 0;

        public Builder(long j7) {
            this.interval = j7;
        }

        public LocationEngineRequest build() {
            return new LocationEngineRequest(this);
        }

        public Builder setDisplacement(float f7) {
            this.displacement = f7;
            return this;
        }

        public Builder setFastestInterval(long j7) {
            this.fastestInterval = j7;
            return this;
        }

        public Builder setMaxWaitTime(long j7) {
            this.maxWaitTime = j7;
            return this;
        }

        public Builder setPriority(int i7) {
            this.priority = i7;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.compatRequest, ((LocationEngineRequest) obj).compatRequest);
    }

    public float getDisplacement() {
        return this.compatRequest.getDisplacement();
    }

    public long getFastestInterval() {
        return this.compatRequest.getFastestInterval();
    }

    public long getInterval() {
        return this.compatRequest.getInterval();
    }

    public long getMaxWaitTime() {
        return this.compatRequest.getMaxWaitTime();
    }

    public int getPriority() {
        return this.compatRequest.getPriority();
    }

    public int hashCode() {
        return Objects.hash(this.compatRequest);
    }

    private LocationEngineRequest(Builder builder) {
        this.compatRequest = new com.mapbox.common.location.compat.LocationEngineRequest.Builder(builder.interval).setPriority(builder.priority).setDisplacement(builder.displacement).setMaxWaitTime(builder.maxWaitTime).setFastestInterval(builder.fastestInterval).build();
    }
}
