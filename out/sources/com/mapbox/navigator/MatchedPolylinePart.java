package com.mapbox.navigator;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class MatchedPolylinePart implements Serializable {
    private final int amountOfKeypoints;
    private final int beginIndex;
    private final int endIndex;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public MatchedPolylinePart(int i7, int i8, int i9) {
        this.beginIndex = i7;
        this.endIndex = i8;
        this.amountOfKeypoints = i9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MatchedPolylinePart matchedPolylinePart = (MatchedPolylinePart) obj;
        return this.beginIndex == matchedPolylinePart.beginIndex && this.endIndex == matchedPolylinePart.endIndex && this.amountOfKeypoints == matchedPolylinePart.amountOfKeypoints;
    }

    public int getAmountOfKeypoints() {
        return this.amountOfKeypoints;
    }

    public int getBeginIndex() {
        return this.beginIndex;
    }

    public int getEndIndex() {
        return this.endIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.beginIndex), Integer.valueOf(this.endIndex), Integer.valueOf(this.amountOfKeypoints));
    }

    public String toString() {
        return "[beginIndex: " + RecordUtils.fieldToString(Integer.valueOf(this.beginIndex)) + ", endIndex: " + RecordUtils.fieldToString(Integer.valueOf(this.endIndex)) + ", amountOfKeypoints: " + RecordUtils.fieldToString(Integer.valueOf(this.amountOfKeypoints)) + "]";
    }
}
