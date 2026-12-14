package com.mapbox.maps.plugin.locationcomponent.animators;

import com.mapbox.geojson.Point;
import com.mapbox.maps.plugin.locationcomponent.LocationLayerRenderer;
import com.mapbox.maps.plugin.locationcomponent.OnIndicatorPositionChangedListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/animators/PuckPositionAnimator;", "Lcom/mapbox/maps/plugin/locationcomponent/animators/PuckAnimator;", "Lcom/mapbox/geojson/Point;", "indicatorPositionChangedListener", "Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorPositionChangedListener;", "(Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorPositionChangedListener;)V", "updateLayer", "", "fraction", "", EasyDriveProp.VALUE, "plugin-locationcomponent_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PuckPositionAnimator extends PuckAnimator<Point> {

    @NotNull
    private final OnIndicatorPositionChangedListener indicatorPositionChangedListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PuckPositionAnimator(@NotNull OnIndicatorPositionChangedListener indicatorPositionChangedListener) {
        super(Evaluators.INSTANCE.getPOINT());
        Intrinsics.j(indicatorPositionChangedListener, "indicatorPositionChangedListener");
        this.indicatorPositionChangedListener = indicatorPositionChangedListener;
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.animators.PuckAnimator
    public void updateLayer(float fraction, @NotNull Point value) {
        Intrinsics.j(value, "value");
        LocationLayerRenderer locationRenderer = getLocationRenderer();
        if (locationRenderer != null) {
            locationRenderer.setLatLng(value);
        }
        this.indicatorPositionChangedListener.onIndicatorPositionChanged(value);
    }
}
