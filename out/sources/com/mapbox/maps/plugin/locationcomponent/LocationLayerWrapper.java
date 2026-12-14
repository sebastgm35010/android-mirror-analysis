package com.mapbox.maps.plugin.locationcomponent;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxLocationComponentException;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.StyleManagerInterface;
import com.mapbox.maps.extension.style.StyleInterface;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0010\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0006\u0010\u0015\u001a\u00020\tJ\u0018\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\tH\u0004J\u000e\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R6\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t`\nX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/LocationLayerWrapper;", "", "layerId", "", "(Ljava/lang/String;)V", "getLayerId", "()Ljava/lang/String;", "layerProperties", "Ljava/util/HashMap;", "Lcom/mapbox/bindgen/Value;", "Lkotlin/collections/HashMap;", "getLayerProperties", "()Ljava/util/HashMap;", "setLayerProperties", "(Ljava/util/HashMap;)V", "mapStyleDelegate", "Lcom/mapbox/maps/StyleManagerInterface;", "bindTo", "", "position", "Lcom/mapbox/maps/LayerPosition;", "toValue", "updateProperty", "propertyName", EasyDriveProp.VALUE, "updateStyle", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/extension/style/StyleInterface;", "visibility", "", "Companion", "plugin-locationcomponent_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class LocationLayerWrapper {

    @NotNull
    private static final String TAG = "MapboxLocationLayerWrapper";

    @NotNull
    private final String layerId;

    @NotNull
    private HashMap<String, Value> layerProperties;

    @Nullable
    private StyleManagerInterface mapStyleDelegate;

    public LocationLayerWrapper(@NotNull String layerId) {
        Intrinsics.j(layerId, "layerId");
        this.layerId = layerId;
        this.layerProperties = new HashMap<>();
    }

    public static /* synthetic */ void bindTo$default(LocationLayerWrapper locationLayerWrapper, StyleManagerInterface styleManagerInterface, LayerPosition layerPosition, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bindTo");
        }
        if ((i7 & 2) != 0) {
            layerPosition = null;
        }
        locationLayerWrapper.bindTo(styleManagerInterface, layerPosition);
    }

    public final void bindTo(@NotNull StyleManagerInterface mapStyleDelegate, @Nullable LayerPosition position) {
        Intrinsics.j(mapStyleDelegate, "mapStyleDelegate");
        this.mapStyleDelegate = mapStyleDelegate;
        Expected<String, None> expectedAddPersistentStyleLayer = mapStyleDelegate.addPersistentStyleLayer(toValue(), position);
        Intrinsics.i(expectedAddPersistentStyleLayer, "mapStyleDelegate.addPers…ayer(toValue(), position)");
        String error = expectedAddPersistentStyleLayer.getError();
        if (error != null) {
            throw new MapboxLocationComponentException(Intrinsics.s("Add layer failed: ", error));
        }
    }

    @NotNull
    public final String getLayerId() {
        return this.layerId;
    }

    @NotNull
    protected final HashMap<String, Value> getLayerProperties() {
        return this.layerProperties;
    }

    protected final void setLayerProperties(@NotNull HashMap<String, Value> map) {
        Intrinsics.j(map, "<set-?>");
        this.layerProperties = map;
    }

    @NotNull
    public final Value toValue() {
        return new Value(this.layerProperties);
    }

    protected final void updateProperty(@NotNull String propertyName, @NotNull Value value) {
        Intrinsics.j(propertyName, "propertyName");
        Intrinsics.j(value, "value");
        this.layerProperties.put(propertyName, value);
        StyleManagerInterface styleManagerInterface = this.mapStyleDelegate;
        if (styleManagerInterface == null) {
            return;
        }
        Expected<String, None> styleLayerProperty = styleManagerInterface.setStyleLayerProperty(getLayerId(), propertyName, value);
        Intrinsics.i(styleLayerProperty, "styleDelegate.setStyleLa…rId, propertyName, value)");
        String error = styleLayerProperty.getError();
        if (error == null) {
            return;
        }
        MapboxLogger.logE(TAG, "Set layer property \"" + propertyName + "\" failed:\nError: " + error + "\nValue set: " + value);
    }

    public final void updateStyle(@NotNull StyleInterface style) {
        Intrinsics.j(style, "style");
        this.mapStyleDelegate = style;
    }

    public final void visibility(boolean visibility) {
        updateProperty("visibility", new Value(visibility ? "visible" : "none"));
    }
}
