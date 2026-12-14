package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ManufacturerData implements Serializable {

    @NonNull
    private final byte[] data;
    private final int id;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public ManufacturerData(int i7, @NonNull byte[] bArr) {
        this.id = i7;
        this.data = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ManufacturerData manufacturerData = (ManufacturerData) obj;
        return this.id == manufacturerData.id && Objects.equals(this.data, manufacturerData.data);
    }

    @NonNull
    public byte[] getData() {
        return this.data;
    }

    public int getId() {
        return this.id;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.id), this.data);
    }

    public String toString() {
        return "[id: " + RecordUtils.fieldToString(Integer.valueOf(this.id)) + ", data: " + RecordUtils.fieldToString(this.data) + "]";
    }
}
