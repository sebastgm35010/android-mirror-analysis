package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class BorderCrossingInfo implements Serializable {

    @NonNull
    private final AdminInfo from;

    @NonNull
    private final String id;

    @NonNull
    private final AdminInfo to;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public BorderCrossingInfo(@NonNull String str, @NonNull AdminInfo adminInfo, @NonNull AdminInfo adminInfo2) {
        this.id = str;
        this.from = adminInfo;
        this.to = adminInfo2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BorderCrossingInfo borderCrossingInfo = (BorderCrossingInfo) obj;
        return Objects.equals(this.id, borderCrossingInfo.id) && Objects.equals(this.from, borderCrossingInfo.from) && Objects.equals(this.to, borderCrossingInfo.to);
    }

    @NonNull
    public AdminInfo getFrom() {
        return this.from;
    }

    @NonNull
    public String getId() {
        return this.id;
    }

    @NonNull
    public AdminInfo getTo() {
        return this.to;
    }

    public int hashCode() {
        return Objects.hash(this.id, this.from, this.to);
    }

    public String toString() {
        return "[id: " + RecordUtils.fieldToString(this.id) + ", from: " + RecordUtils.fieldToString(this.from) + ", to: " + RecordUtils.fieldToString(this.to) + "]";
    }
}
