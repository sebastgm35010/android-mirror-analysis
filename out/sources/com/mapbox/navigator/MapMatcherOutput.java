package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class MapMatcherOutput implements Serializable {
    private final boolean isTeleport;

    @NonNull
    private final List<MapMatch> matches;
    private final int totalCandidatesCount;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public MapMatcherOutput(@NonNull List<MapMatch> list, boolean z6, int i7) {
        this.matches = list;
        this.isTeleport = z6;
        this.totalCandidatesCount = i7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MapMatcherOutput mapMatcherOutput = (MapMatcherOutput) obj;
        return Objects.equals(this.matches, mapMatcherOutput.matches) && this.isTeleport == mapMatcherOutput.isTeleport && this.totalCandidatesCount == mapMatcherOutput.totalCandidatesCount;
    }

    public boolean getIsTeleport() {
        return this.isTeleport;
    }

    @NonNull
    public List<MapMatch> getMatches() {
        return this.matches;
    }

    public int getTotalCandidatesCount() {
        return this.totalCandidatesCount;
    }

    public int hashCode() {
        return Objects.hash(this.matches, Boolean.valueOf(this.isTeleport), Integer.valueOf(this.totalCandidatesCount));
    }

    public String toString() {
        return "[matches: " + RecordUtils.fieldToString(this.matches) + ", isTeleport: " + RecordUtils.fieldToString(Boolean.valueOf(this.isTeleport)) + ", totalCandidatesCount: " + RecordUtils.fieldToString(Integer.valueOf(this.totalCandidatesCount)) + "]";
    }
}
