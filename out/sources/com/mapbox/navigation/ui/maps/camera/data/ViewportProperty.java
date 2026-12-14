package com.mapbox.navigation.ui.maps.camera.data;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.geojson.Point;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0004\u000e\u000f\u0010\u0011B\u0019\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0002\u0010\u0005J\u000b\u0010\r\u001a\u00028\u0000¢\u0006\u0002\u0010\u0007R\u001c\u0010\u0004\u001a\u00028\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u0003\u001a\u0004\u0018\u00018\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t\u0082\u0001\u0004\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/data/ViewportProperty;", ExifInterface.GPS_DIRECTION_TRUE, "", "override", "fallback", "(Ljava/lang/Object;Ljava/lang/Object;)V", "getFallback", "()Ljava/lang/Object;", "setFallback", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "getOverride", "setOverride", "get", "BearingProperty", "CenterProperty", "PitchProperty", "ZoomProperty", "Lcom/mapbox/navigation/ui/maps/camera/data/ViewportProperty$CenterProperty;", "Lcom/mapbox/navigation/ui/maps/camera/data/ViewportProperty$ZoomProperty;", "Lcom/mapbox/navigation/ui/maps/camera/data/ViewportProperty$BearingProperty;", "Lcom/mapbox/navigation/ui/maps/camera/data/ViewportProperty$PitchProperty;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class ViewportProperty<T> {
    private T fallback;

    @Nullable
    private T override;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/data/ViewportProperty$BearingProperty;", "Lcom/mapbox/navigation/ui/maps/camera/data/ViewportProperty;", "", "override", "fallback", "(Ljava/lang/Double;D)V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class BearingProperty extends ViewportProperty<Double> {
        public BearingProperty(@Nullable Double d7, double d8) {
            super(d7, Double.valueOf(d8), null);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/data/ViewportProperty$CenterProperty;", "Lcom/mapbox/navigation/ui/maps/camera/data/ViewportProperty;", "Lcom/mapbox/geojson/Point;", "override", "fallback", "(Lcom/mapbox/geojson/Point;Lcom/mapbox/geojson/Point;)V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class CenterProperty extends ViewportProperty<Point> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CenterProperty(@Nullable Point point, @NotNull Point fallback) {
            super(point, fallback, null);
            Intrinsics.j(fallback, "fallback");
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/data/ViewportProperty$PitchProperty;", "Lcom/mapbox/navigation/ui/maps/camera/data/ViewportProperty;", "", "override", "fallback", "(Ljava/lang/Double;D)V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class PitchProperty extends ViewportProperty<Double> {
        public PitchProperty(@Nullable Double d7, double d8) {
            super(d7, Double.valueOf(d8), null);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/data/ViewportProperty$ZoomProperty;", "Lcom/mapbox/navigation/ui/maps/camera/data/ViewportProperty;", "", "override", "fallback", "(Ljava/lang/Double;D)V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class ZoomProperty extends ViewportProperty<Double> {
        public ZoomProperty(@Nullable Double d7, double d8) {
            super(d7, Double.valueOf(d8), null);
        }
    }

    public /* synthetic */ ViewportProperty(Object obj, Object obj2, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, obj2);
    }

    public final T get() {
        T t6 = this.override;
        return t6 == null ? this.fallback : t6;
    }

    public final T getFallback() {
        return this.fallback;
    }

    @Nullable
    public final T getOverride() {
        return this.override;
    }

    public final void setFallback(T t6) {
        this.fallback = t6;
    }

    public final void setOverride(@Nullable T t6) {
        this.override = t6;
    }

    private ViewportProperty(T t6, T t7) {
        this.override = t6;
        this.fallback = t7;
    }
}
