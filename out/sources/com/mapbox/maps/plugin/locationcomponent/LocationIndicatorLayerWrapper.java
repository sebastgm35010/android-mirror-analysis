package com.mapbox.maps.plugin.locationcomponent;

import com.mapbox.bindgen.Value;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0007J\u0014\u0010\b\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0014\u0010\f\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0003J\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000bJ\u001c\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002J\u0014\u0010\u0015\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u001a\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013J\u000e\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0007J\u0014\u0010\u0019\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\nJ\u000e\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0007J\u000e\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0003J\u000e\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u000bJ\u000e\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0003J\u000e\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u000b¨\u0006!"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/LocationIndicatorLayerWrapper;", "Lcom/mapbox/maps/plugin/locationcomponent/LocationLayerWrapper;", "layerId", "", "(Ljava/lang/String;)V", "accuracyRadius", "", "", "accuracyRadiusBorderColor", "expression", "", "Lcom/mapbox/bindgen/Value;", "accuracyRadiusColor", "bearing", "bearingImage", "bearingImageSize", "bearingImageSizeExpression", "buildTransition", "delay", "", "duration", "emphasisCircleColor", "emphasisCircleColorExpression", "emphasisCircleColorTransition", "emphasisCircleRadius", EasyDriveProp.LOC, "opacity", "shadowImage", "shadowImageSize", "shadowImageSizeExpression", "topImage", "topImageSize", "topImageSizeExpression", "plugin-locationcomponent_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LocationIndicatorLayerWrapper extends LocationLayerWrapper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationIndicatorLayerWrapper(@NotNull String layerId) {
        super(layerId);
        Intrinsics.j(layerId, "layerId");
        getLayerProperties().put("id", new Value(layerId));
        getLayerProperties().put("type", new Value("location-indicator"));
        getLayerProperties().put("location-transition", buildTransition(0L, 0L));
        getLayerProperties().put("bearing-transition", buildTransition(0L, 0L));
        getLayerProperties().put("perspective-compensation", new Value(0.9d));
        getLayerProperties().put("image-pitch-displacement", new Value(4.0d));
    }

    private final Value buildTransition(long delay, long duration) {
        HashMap map = new HashMap();
        map.put("delay", new Value(delay));
        map.put("duration", new Value(duration));
        return new Value((HashMap<String, Value>) map);
    }

    static /* synthetic */ Value buildTransition$default(LocationIndicatorLayerWrapper locationIndicatorLayerWrapper, long j7, long j8, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j7 = 0;
        }
        if ((i7 & 2) != 0) {
            j8 = 0;
        }
        return locationIndicatorLayerWrapper.buildTransition(j7, j8);
    }

    public static /* synthetic */ void emphasisCircleColorTransition$default(LocationIndicatorLayerWrapper locationIndicatorLayerWrapper, long j7, long j8, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j7 = 0;
        }
        if ((i7 & 2) != 0) {
            j8 = 0;
        }
        locationIndicatorLayerWrapper.emphasisCircleColorTransition(j7, j8);
    }

    public final void accuracyRadius(double accuracyRadius) {
        updateProperty("accuracy-radius", new Value(accuracyRadius));
    }

    public final void accuracyRadiusBorderColor(@NotNull List<? extends Value> expression) {
        Intrinsics.j(expression, "expression");
        updateProperty("accuracy-radius-border-color", new Value((List<Value>) expression));
    }

    public final void accuracyRadiusColor(@NotNull List<? extends Value> expression) {
        Intrinsics.j(expression, "expression");
        updateProperty("accuracy-radius-color", new Value((List<Value>) expression));
    }

    public final void bearing(double bearing) {
        updateProperty("bearing", new Value(bearing));
    }

    public final void bearingImage(@NotNull String bearingImage) {
        Intrinsics.j(bearingImage, "bearingImage");
        updateProperty("bearing-image", new Value(bearingImage));
    }

    public final void bearingImageSize(@NotNull Value bearingImageSizeExpression) {
        Intrinsics.j(bearingImageSizeExpression, "bearingImageSizeExpression");
        updateProperty("bearing-image-size", bearingImageSizeExpression);
    }

    public final void emphasisCircleColor(@NotNull List<? extends Value> emphasisCircleColorExpression) {
        Intrinsics.j(emphasisCircleColorExpression, "emphasisCircleColorExpression");
        updateProperty("emphasis-circle-color", new Value((List<Value>) emphasisCircleColorExpression));
    }

    public final void emphasisCircleColorTransition(long delay, long duration) {
        updateProperty("emphasis-circle-color-transition", buildTransition(delay, duration));
    }

    public final void emphasisCircleRadius(double emphasisCircleRadius) {
        updateProperty("emphasis-circle-radius", new Value(emphasisCircleRadius));
    }

    public final void location(@NotNull List<Double> location) {
        Intrinsics.j(location, "location");
        List<Double> list = location;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new Value(((Number) it.next()).doubleValue()));
        }
        updateProperty(EasyDriveProp.LOC, new Value((List<Value>) arrayList));
    }

    public final void opacity(double opacity) {
        updateProperty("location-indicator-opacity", new Value(opacity));
    }

    public final void shadowImage(@NotNull String shadowImage) {
        Intrinsics.j(shadowImage, "shadowImage");
        updateProperty("shadow-image", new Value(shadowImage));
    }

    public final void shadowImageSize(@NotNull Value shadowImageSizeExpression) {
        Intrinsics.j(shadowImageSizeExpression, "shadowImageSizeExpression");
        updateProperty("shadow-image-size", shadowImageSizeExpression);
    }

    public final void topImage(@NotNull String topImage) {
        Intrinsics.j(topImage, "topImage");
        updateProperty("top-image", new Value(topImage));
    }

    public final void topImageSize(@NotNull Value topImageSizeExpression) {
        Intrinsics.j(topImageSizeExpression, "topImageSizeExpression");
        updateProperty("top-image-size", topImageSizeExpression);
    }
}
