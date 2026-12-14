package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ElectronicHorizonEdge implements Serializable {
    private final long id;
    private final boolean isOnRoute;
    private final byte level;

    @NonNull
    private final List<ElectronicHorizonEdge> out;
    private final double probability;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public ElectronicHorizonEdge(long j7, byte b7, double d7, boolean z6, @NonNull List<ElectronicHorizonEdge> list) {
        this.id = j7;
        this.level = b7;
        this.probability = d7;
        this.isOnRoute = z6;
        this.out = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ElectronicHorizonEdge electronicHorizonEdge = (ElectronicHorizonEdge) obj;
        return this.id == electronicHorizonEdge.id && this.level == electronicHorizonEdge.level && Double.compare(this.probability, electronicHorizonEdge.probability) == 0 && this.isOnRoute == electronicHorizonEdge.isOnRoute && Objects.equals(this.out, electronicHorizonEdge.out);
    }

    public long getId() {
        return this.id;
    }

    public boolean getIsOnRoute() {
        return this.isOnRoute;
    }

    public byte getLevel() {
        return this.level;
    }

    @NonNull
    public List<ElectronicHorizonEdge> getOut() {
        return this.out;
    }

    public double getProbability() {
        return this.probability;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.id), Byte.valueOf(this.level), Double.valueOf(this.probability), Boolean.valueOf(this.isOnRoute), this.out);
    }

    public String toString() {
        return "[id: " + RecordUtils.fieldToString(Long.valueOf(this.id)) + ", level: " + RecordUtils.fieldToString(Byte.valueOf(this.level)) + ", probability: " + RecordUtils.fieldToString(Double.valueOf(this.probability)) + ", isOnRoute: " + RecordUtils.fieldToString(Boolean.valueOf(this.isOnRoute)) + ", out: " + RecordUtils.fieldToString(this.out) + "]";
    }
}
