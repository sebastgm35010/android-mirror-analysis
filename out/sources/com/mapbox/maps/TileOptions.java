package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;
import net.easyconn.carman.utils.Protocol;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class TileOptions implements Serializable {
    private final short buffer;
    private final boolean clip;
    private final short tileSize;
    private final double tolerance;
    private final boolean wrap;

    public static final class Builder {
        private double tolerance = 0.375d;
        private short tileSize = NTLMConstants.TARGET_INFORMATION_SUBBLOCK_DOMAIN_TYPE;
        private short buffer = Protocol.REQ_START_H264;
        private boolean clip = false;
        private boolean wrap = false;

        public Builder buffer(short s6) {
            this.buffer = s6;
            return this;
        }

        public TileOptions build() {
            return new TileOptions(this.tolerance, this.tileSize, this.buffer, this.clip, this.wrap);
        }

        public Builder clip(boolean z6) {
            this.clip = z6;
            return this;
        }

        public Builder tileSize(short s6) {
            this.tileSize = s6;
            return this;
        }

        public Builder tolerance(double d7) {
            this.tolerance = d7;
            return this;
        }

        public Builder wrap(boolean z6) {
            this.wrap = z6;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TileOptions.class != obj.getClass()) {
            return false;
        }
        TileOptions tileOptions = (TileOptions) obj;
        return Double.compare(this.tolerance, tileOptions.tolerance) == 0 && this.tileSize == tileOptions.tileSize && this.buffer == tileOptions.buffer && this.clip == tileOptions.clip && this.wrap == tileOptions.wrap;
    }

    public short getBuffer() {
        return this.buffer;
    }

    public boolean getClip() {
        return this.clip;
    }

    public short getTileSize() {
        return this.tileSize;
    }

    public double getTolerance() {
        return this.tolerance;
    }

    public boolean getWrap() {
        return this.wrap;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.tolerance), Short.valueOf(this.tileSize), Short.valueOf(this.buffer), Boolean.valueOf(this.clip), Boolean.valueOf(this.wrap));
    }

    public Builder toBuilder() {
        return new Builder().tolerance(this.tolerance).tileSize(this.tileSize).buffer(this.buffer).clip(this.clip).wrap(this.wrap);
    }

    public String toString() {
        return "[tolerance: " + RecordUtils.fieldToString(Double.valueOf(this.tolerance)) + ", tileSize: " + RecordUtils.fieldToString(Short.valueOf(this.tileSize)) + ", buffer: " + RecordUtils.fieldToString(Short.valueOf(this.buffer)) + ", clip: " + RecordUtils.fieldToString(Boolean.valueOf(this.clip)) + ", wrap: " + RecordUtils.fieldToString(Boolean.valueOf(this.wrap)) + "]";
    }

    private TileOptions(double d7, short s6, short s7, boolean z6, boolean z7) {
        this.tolerance = d7;
        this.tileSize = s6;
        this.buffer = s7;
        this.clip = z6;
        this.wrap = z7;
    }

    private TileOptions() {
        this.tolerance = 0.375d;
        this.tileSize = NTLMConstants.TARGET_INFORMATION_SUBBLOCK_DOMAIN_TYPE;
        this.buffer = Protocol.REQ_START_H264;
        this.clip = false;
        this.wrap = false;
    }
}
