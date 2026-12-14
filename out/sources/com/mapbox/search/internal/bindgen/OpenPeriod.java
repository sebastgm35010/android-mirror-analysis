package com.mapbox.search.internal.bindgen;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class OpenPeriod implements Serializable {
    private final byte closedD;
    private final byte closedH;
    private final byte closedM;
    private final byte openD;
    private final byte openH;
    private final byte openM;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public OpenPeriod(byte b7, byte b8, byte b9, byte b10, byte b11, byte b12) {
        this.openD = b7;
        this.openH = b8;
        this.openM = b9;
        this.closedD = b10;
        this.closedH = b11;
        this.closedM = b12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        OpenPeriod openPeriod = (OpenPeriod) obj;
        return this.openD == openPeriod.openD && this.openH == openPeriod.openH && this.openM == openPeriod.openM && this.closedD == openPeriod.closedD && this.closedH == openPeriod.closedH && this.closedM == openPeriod.closedM;
    }

    public byte getClosedD() {
        return this.closedD;
    }

    public byte getClosedH() {
        return this.closedH;
    }

    public byte getClosedM() {
        return this.closedM;
    }

    public byte getOpenD() {
        return this.openD;
    }

    public byte getOpenH() {
        return this.openH;
    }

    public byte getOpenM() {
        return this.openM;
    }

    public int hashCode() {
        return Objects.hash(Byte.valueOf(this.openD), Byte.valueOf(this.openH), Byte.valueOf(this.openM), Byte.valueOf(this.closedD), Byte.valueOf(this.closedH), Byte.valueOf(this.closedM));
    }

    public String toString() {
        return "[openD: " + RecordUtils.fieldToString(Byte.valueOf(this.openD)) + ", openH: " + RecordUtils.fieldToString(Byte.valueOf(this.openH)) + ", openM: " + RecordUtils.fieldToString(Byte.valueOf(this.openM)) + ", closedD: " + RecordUtils.fieldToString(Byte.valueOf(this.closedD)) + ", closedH: " + RecordUtils.fieldToString(Byte.valueOf(this.closedH)) + ", closedM: " + RecordUtils.fieldToString(Byte.valueOf(this.closedM)) + "]";
    }
}
