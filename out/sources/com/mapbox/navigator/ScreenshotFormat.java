package com.mapbox.navigator;

import androidx.annotation.Nullable;
import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ScreenshotFormat implements Serializable {

    @Nullable
    private final String base64;

    @Nullable
    private final DataRef jpeg;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public ScreenshotFormat(@Nullable DataRef dataRef, @Nullable String str) {
        this.jpeg = dataRef;
        this.base64 = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ScreenshotFormat screenshotFormat = (ScreenshotFormat) obj;
        return Objects.equals(this.jpeg, screenshotFormat.jpeg) && Objects.equals(this.base64, screenshotFormat.base64);
    }

    @Nullable
    public String getBase64() {
        return this.base64;
    }

    @Nullable
    public DataRef getJpeg() {
        return this.jpeg;
    }

    public int hashCode() {
        return Objects.hash(this.jpeg, this.base64);
    }

    public String toString() {
        return "[jpeg: " + RecordUtils.fieldToString(this.jpeg) + ", base64: " + RecordUtils.fieldToString(this.base64) + "]";
    }
}
