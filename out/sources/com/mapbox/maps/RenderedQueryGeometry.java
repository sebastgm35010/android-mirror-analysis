package com.mapbox.maps;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class RenderedQueryGeometry {
    private Type type;
    private Object value;

    public enum Type {
        SCREEN_BOX,
        SCREEN_COORDINATE,
        LIST
    }

    public RenderedQueryGeometry(@NonNull ScreenBox screenBox) {
        this.type = Type.SCREEN_BOX;
        this.value = screenBox;
    }

    public static RenderedQueryGeometry valueOf(@NonNull ScreenBox screenBox) {
        return new RenderedQueryGeometry(screenBox);
    }

    @NonNull
    public List<ScreenCoordinate> getList() {
        if (isList()) {
            return (List) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (List<ScreenCoordinate>)");
    }

    @NonNull
    public ScreenBox getScreenBox() {
        if (isScreenBox()) {
            return (ScreenBox) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (ScreenBox)");
    }

    @NonNull
    public ScreenCoordinate getScreenCoordinate() {
        if (isScreenCoordinate()) {
            return (ScreenCoordinate) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (ScreenCoordinate)");
    }

    public Type getTypeInfo() {
        return this.type;
    }

    public boolean isList() {
        return this.type == Type.LIST;
    }

    public boolean isScreenBox() {
        return this.type == Type.SCREEN_BOX;
    }

    public boolean isScreenCoordinate() {
        return this.type == Type.SCREEN_COORDINATE;
    }

    public static RenderedQueryGeometry valueOf(@NonNull ScreenCoordinate screenCoordinate) {
        return new RenderedQueryGeometry(screenCoordinate);
    }

    public static RenderedQueryGeometry valueOf(@NonNull List<ScreenCoordinate> list) {
        return new RenderedQueryGeometry(list);
    }

    public RenderedQueryGeometry(@NonNull ScreenCoordinate screenCoordinate) {
        this.type = Type.SCREEN_COORDINATE;
        this.value = screenCoordinate;
    }

    public RenderedQueryGeometry(@NonNull List<ScreenCoordinate> list) {
        this.type = Type.LIST;
        this.value = list;
    }
}
