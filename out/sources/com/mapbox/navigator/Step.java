package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class Step implements Serializable {
    private final double distance;
    private final double distanceRemaining;
    private final double duration;
    private final double durationRemaining;

    @NonNull
    private final String previousInstruction;

    @NonNull
    private final String previousModifier;

    @NonNull
    private final String previousName;

    @NonNull
    private final String previousType;

    @NonNull
    private final String upcomingInstruction;

    @NonNull
    private final String upcomingModifier;

    @NonNull
    private final String upcomingName;

    @NonNull
    private final String upcomingType;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public Step(double d7, double d8, double d9, double d10, @NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull String str5, @NonNull String str6, @NonNull String str7, @NonNull String str8) {
        this.distance = d7;
        this.distanceRemaining = d8;
        this.duration = d9;
        this.durationRemaining = d10;
        this.upcomingName = str;
        this.upcomingType = str2;
        this.upcomingModifier = str3;
        this.upcomingInstruction = str4;
        this.previousName = str5;
        this.previousType = str6;
        this.previousModifier = str7;
        this.previousInstruction = str8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Step step = (Step) obj;
        return Double.compare(this.distance, step.distance) == 0 && Double.compare(this.distanceRemaining, step.distanceRemaining) == 0 && Double.compare(this.duration, step.duration) == 0 && Double.compare(this.durationRemaining, step.durationRemaining) == 0 && Objects.equals(this.upcomingName, step.upcomingName) && Objects.equals(this.upcomingType, step.upcomingType) && Objects.equals(this.upcomingModifier, step.upcomingModifier) && Objects.equals(this.upcomingInstruction, step.upcomingInstruction) && Objects.equals(this.previousName, step.previousName) && Objects.equals(this.previousType, step.previousType) && Objects.equals(this.previousModifier, step.previousModifier) && Objects.equals(this.previousInstruction, step.previousInstruction);
    }

    public double getDistance() {
        return this.distance;
    }

    public double getDistanceRemaining() {
        return this.distanceRemaining;
    }

    public double getDuration() {
        return this.duration;
    }

    public double getDurationRemaining() {
        return this.durationRemaining;
    }

    @NonNull
    public String getPreviousInstruction() {
        return this.previousInstruction;
    }

    @NonNull
    public String getPreviousModifier() {
        return this.previousModifier;
    }

    @NonNull
    public String getPreviousName() {
        return this.previousName;
    }

    @NonNull
    public String getPreviousType() {
        return this.previousType;
    }

    @NonNull
    public String getUpcomingInstruction() {
        return this.upcomingInstruction;
    }

    @NonNull
    public String getUpcomingModifier() {
        return this.upcomingModifier;
    }

    @NonNull
    public String getUpcomingName() {
        return this.upcomingName;
    }

    @NonNull
    public String getUpcomingType() {
        return this.upcomingType;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.distance), Double.valueOf(this.distanceRemaining), Double.valueOf(this.duration), Double.valueOf(this.durationRemaining), this.upcomingName, this.upcomingType, this.upcomingModifier, this.upcomingInstruction, this.previousName, this.previousType, this.previousModifier, this.previousInstruction);
    }

    public String toString() {
        return "[distance: " + RecordUtils.fieldToString(Double.valueOf(this.distance)) + ", distanceRemaining: " + RecordUtils.fieldToString(Double.valueOf(this.distanceRemaining)) + ", duration: " + RecordUtils.fieldToString(Double.valueOf(this.duration)) + ", durationRemaining: " + RecordUtils.fieldToString(Double.valueOf(this.durationRemaining)) + ", upcomingName: " + RecordUtils.fieldToString(this.upcomingName) + ", upcomingType: " + RecordUtils.fieldToString(this.upcomingType) + ", upcomingModifier: " + RecordUtils.fieldToString(this.upcomingModifier) + ", upcomingInstruction: " + RecordUtils.fieldToString(this.upcomingInstruction) + ", previousName: " + RecordUtils.fieldToString(this.previousName) + ", previousType: " + RecordUtils.fieldToString(this.previousType) + ", previousModifier: " + RecordUtils.fieldToString(this.previousModifier) + ", previousInstruction: " + RecordUtils.fieldToString(this.previousInstruction) + "]";
    }

    public Step(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull String str5, @NonNull String str6, @NonNull String str7, @NonNull String str8) {
        this.upcomingName = str;
        this.upcomingType = str2;
        this.upcomingModifier = str3;
        this.upcomingInstruction = str4;
        this.previousName = str5;
        this.previousType = str6;
        this.previousModifier = str7;
        this.previousInstruction = str8;
        this.distance = 0.0d;
        this.distanceRemaining = 0.0d;
        this.duration = 0.0d;
        this.durationRemaining = 0.0d;
    }
}
