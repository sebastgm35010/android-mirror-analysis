package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class ViewAnnotationPositionDescriptor implements Serializable {
    private final int height;

    @NonNull
    private final String identifier;

    @NonNull
    private final ScreenCoordinate leftTopCoordinate;
    private final int width;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public ViewAnnotationPositionDescriptor(@NonNull String str, int i7, int i8, @NonNull ScreenCoordinate screenCoordinate) {
        this.identifier = str;
        this.width = i7;
        this.height = i8;
        this.leftTopCoordinate = screenCoordinate;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ViewAnnotationPositionDescriptor.class != obj.getClass()) {
            return false;
        }
        ViewAnnotationPositionDescriptor viewAnnotationPositionDescriptor = (ViewAnnotationPositionDescriptor) obj;
        return Objects.equals(this.identifier, viewAnnotationPositionDescriptor.identifier) && this.width == viewAnnotationPositionDescriptor.width && this.height == viewAnnotationPositionDescriptor.height && Objects.equals(this.leftTopCoordinate, viewAnnotationPositionDescriptor.leftTopCoordinate);
    }

    public int getHeight() {
        return this.height;
    }

    @NonNull
    public String getIdentifier() {
        return this.identifier;
    }

    @NonNull
    public ScreenCoordinate getLeftTopCoordinate() {
        return this.leftTopCoordinate;
    }

    public int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Objects.hash(this.identifier, Integer.valueOf(this.width), Integer.valueOf(this.height), this.leftTopCoordinate);
    }

    public String toString() {
        return "[identifier: " + RecordUtils.fieldToString(this.identifier) + ", width: " + RecordUtils.fieldToString(Integer.valueOf(this.width)) + ", height: " + RecordUtils.fieldToString(Integer.valueOf(this.height)) + ", leftTopCoordinate: " + RecordUtils.fieldToString(this.leftTopCoordinate) + "]";
    }
}
