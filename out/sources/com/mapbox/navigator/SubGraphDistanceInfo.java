package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class SubGraphDistanceInfo implements Serializable {

    @NonNull
    private final List<Gate> entrances;

    @NonNull
    private final List<Gate> exits;
    private final boolean inside;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public SubGraphDistanceInfo(boolean z6, @NonNull List<Gate> list, @NonNull List<Gate> list2) {
        this.inside = z6;
        this.entrances = list;
        this.exits = list2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SubGraphDistanceInfo subGraphDistanceInfo = (SubGraphDistanceInfo) obj;
        return this.inside == subGraphDistanceInfo.inside && Objects.equals(this.entrances, subGraphDistanceInfo.entrances) && Objects.equals(this.exits, subGraphDistanceInfo.exits);
    }

    @NonNull
    public List<Gate> getEntrances() {
        return this.entrances;
    }

    @NonNull
    public List<Gate> getExits() {
        return this.exits;
    }

    public boolean getInside() {
        return this.inside;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.inside), this.entrances, this.exits);
    }

    public String toString() {
        return "[inside: " + RecordUtils.fieldToString(Boolean.valueOf(this.inside)) + ", entrances: " + RecordUtils.fieldToString(this.entrances) + ", exits: " + RecordUtils.fieldToString(this.exits) + "]";
    }
}
