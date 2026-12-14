package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class ImageContent implements Serializable {
    private final float bottom;
    private final float left;
    private final float right;

    /* JADX INFO: renamed from: top, reason: collision with root package name */
    private final float f45028top;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public ImageContent(float f7, float f8, float f9, float f10) {
        this.left = f7;
        this.f45028top = f8;
        this.right = f9;
        this.bottom = f10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ImageContent.class != obj.getClass()) {
            return false;
        }
        ImageContent imageContent = (ImageContent) obj;
        return Double.compare((double) this.left, (double) imageContent.left) == 0 && Double.compare((double) this.f45028top, (double) imageContent.f45028top) == 0 && Double.compare((double) this.right, (double) imageContent.right) == 0 && Double.compare((double) this.bottom, (double) imageContent.bottom) == 0;
    }

    public float getBottom() {
        return this.bottom;
    }

    public float getLeft() {
        return this.left;
    }

    public float getRight() {
        return this.right;
    }

    public float getTop() {
        return this.f45028top;
    }

    public int hashCode() {
        return Objects.hash(Float.valueOf(this.left), Float.valueOf(this.f45028top), Float.valueOf(this.right), Float.valueOf(this.bottom));
    }

    public String toString() {
        return "[left: " + RecordUtils.fieldToString(Float.valueOf(this.left)) + ", top: " + RecordUtils.fieldToString(Float.valueOf(this.f45028top)) + ", right: " + RecordUtils.fieldToString(Float.valueOf(this.right)) + ", bottom: " + RecordUtils.fieldToString(Float.valueOf(this.bottom)) + "]";
    }
}
