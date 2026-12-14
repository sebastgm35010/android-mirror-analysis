package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class Gate implements Serializable {
    private final double distance;
    private final int id;

    @NonNull
    private final Position position;
    private final double probability;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public Gate(int i7, @NonNull Position position, double d7, double d8) {
        this.id = i7;
        this.position = position;
        this.probability = d7;
        this.distance = d8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Gate gate = (Gate) obj;
        return this.id == gate.id && Objects.equals(this.position, gate.position) && Double.compare(this.probability, gate.probability) == 0 && Double.compare(this.distance, gate.distance) == 0;
    }

    public double getDistance() {
        return this.distance;
    }

    public int getId() {
        return this.id;
    }

    @NonNull
    public Position getPosition() {
        return this.position;
    }

    public double getProbability() {
        return this.probability;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.id), this.position, Double.valueOf(this.probability), Double.valueOf(this.distance));
    }

    public String toString() {
        return "[id: " + RecordUtils.fieldToString(Integer.valueOf(this.id)) + ", position: " + RecordUtils.fieldToString(this.position) + ", probability: " + RecordUtils.fieldToString(Double.valueOf(this.probability)) + ", distance: " + RecordUtils.fieldToString(Double.valueOf(this.distance)) + "]";
    }
}
