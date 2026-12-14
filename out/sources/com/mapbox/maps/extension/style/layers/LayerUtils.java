package com.mapbox.maps.extension.style.layers;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.StyleManagerInterface;
import com.mapbox.maps.StylePropertyValue;
import com.mapbox.maps.extension.style.StyleContract;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.extension.style.layers.generated.BackgroundLayer;
import com.mapbox.maps.extension.style.layers.generated.CircleLayer;
import com.mapbox.maps.extension.style.layers.generated.FillExtrusionLayer;
import com.mapbox.maps.extension.style.layers.generated.FillLayer;
import com.mapbox.maps.extension.style.layers.generated.HeatmapLayer;
import com.mapbox.maps.extension.style.layers.generated.HillshadeLayer;
import com.mapbox.maps.extension.style.layers.generated.LineLayer;
import com.mapbox.maps.extension.style.layers.generated.LocationIndicatorLayer;
import com.mapbox.maps.extension.style.layers.generated.ModelLayer;
import com.mapbox.maps.extension.style.layers.generated.RasterLayer;
import com.mapbox.maps.extension.style.layers.generated.SkyLayer;
import com.mapbox.maps.extension.style.layers.generated.SymbolLayer;
import com.mapbox.maps.extension.style.utils.TypeUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b\u001a\u001c\u0010\t\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001\u001a!\u0010\u000b\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000e\u001a\u001c\u0010\u000f\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001\u001a \u0010\u0011\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007\u001a \u0010\u0015\u001a\u00020\u0005*\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0000\u001a\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u0012*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0001\u001a(\u0010\u001a\u001a\u0004\u0018\u0001H\u001b\"\n\b\u0000\u0010\u001b\u0018\u0001*\u00020\u0012*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0001H\u0086\b¢\u0006\u0002\u0010\u001c\u001a\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001e*\u00020\u0012¢\u0006\u0002\u0010\u001f\"\u0016\u0010\u0000\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003¨\u0006 ²\u0006\n\u0010!\u001a\u00020\u0001X\u008a\u0084\u0002"}, d2 = {"TAG", "", "getTAG$annotations", "()V", "addLayer", "", "Lcom/mapbox/maps/extension/style/StyleInterface;", "layer", "Lcom/mapbox/maps/extension/style/StyleContract$StyleLayerExtension;", "addLayerAbove", "above", "addLayerAt", "index", "", "(Lcom/mapbox/maps/extension/style/StyleInterface;Lcom/mapbox/maps/extension/style/StyleContract$StyleLayerExtension;Ljava/lang/Integer;)V", "addLayerBelow", "below", "addPersistentLayer", "Lcom/mapbox/maps/extension/style/layers/Layer;", "position", "Lcom/mapbox/maps/LayerPosition;", "bindPersistentlyTo", TtmlNode.TAG_STYLE, "getLayer", "Lcom/mapbox/maps/StyleManagerInterface;", "layerId", "getLayerAs", ExifInterface.GPS_DIRECTION_TRUE, "(Lcom/mapbox/maps/StyleManagerInterface;Ljava/lang/String;)Lcom/mapbox/maps/extension/style/layers/Layer;", "isPersistent", "", "(Lcom/mapbox/maps/extension/style/layers/Layer;)Ljava/lang/Boolean;", "extension-style_publicRelease", "source"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "LayerUtils")
public final class LayerUtils {

    @NotNull
    public static final String TAG = "Mbgl-LayerUtils";

    public static final void addLayer(@NotNull StyleInterface styleInterface, @NotNull StyleContract.StyleLayerExtension layer) {
        Intrinsics.j(styleInterface, "<this>");
        Intrinsics.j(layer, "layer");
        StyleContract.StyleLayerExtension.DefaultImpls.bindTo$default(layer, styleInterface, null, 2, null);
    }

    public static final void addLayerAbove(@NotNull StyleInterface styleInterface, @NotNull StyleContract.StyleLayerExtension layer, @Nullable String str) {
        Intrinsics.j(styleInterface, "<this>");
        Intrinsics.j(layer, "layer");
        layer.bindTo(styleInterface, new LayerPosition(str, null, null));
    }

    public static final void addLayerAt(@NotNull StyleInterface styleInterface, @NotNull StyleContract.StyleLayerExtension layer, @Nullable Integer num) {
        Intrinsics.j(styleInterface, "<this>");
        Intrinsics.j(layer, "layer");
        layer.bindTo(styleInterface, new LayerPosition(null, null, num));
    }

    public static final void addLayerBelow(@NotNull StyleInterface styleInterface, @NotNull StyleContract.StyleLayerExtension layer, @Nullable String str) {
        Intrinsics.j(styleInterface, "<this>");
        Intrinsics.j(layer, "layer");
        layer.bindTo(styleInterface, new LayerPosition(null, str, null));
    }

    @JvmOverloads
    public static final void addPersistentLayer(@NotNull StyleInterface styleInterface, @NotNull Layer layer) {
        Intrinsics.j(styleInterface, "<this>");
        Intrinsics.j(layer, "layer");
        addPersistentLayer$default(styleInterface, layer, null, 2, null);
    }

    public static /* synthetic */ void addPersistentLayer$default(StyleInterface styleInterface, Layer layer, LayerPosition layerPosition, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            layerPosition = null;
        }
        addPersistentLayer(styleInterface, layer, layerPosition);
    }

    public static final void bindPersistentlyTo(@NotNull Layer layer, @NotNull StyleInterface style, @Nullable LayerPosition layerPosition) {
        Intrinsics.j(layer, "<this>");
        Intrinsics.j(style, "style");
        layer.setDelegate$extension_style_publicRelease(style);
        Expected<String, None> expectedAddPersistentStyleLayer = style.addPersistentStyleLayer(layer.getCachedLayerProperties$extension_style_publicRelease(), layerPosition);
        Intrinsics.i(expectedAddPersistentStyleLayer, "style.addPersistentStyle…erProperties(), position)");
        String error = expectedAddPersistentStyleLayer.getError();
        if (error != null) {
            throw new MapboxStyleException(Intrinsics.s("Add persistent layer failed: ", error));
        }
    }

    public static /* synthetic */ void bindPersistentlyTo$default(Layer layer, StyleInterface styleInterface, LayerPosition layerPosition, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            layerPosition = null;
        }
        bindPersistentlyTo(layer, styleInterface, layerPosition);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:92:0x0207  */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x0207, please report this as an issue */
    @Nullable
    public static final Layer getLayer(@NotNull final StyleManagerInterface styleManagerInterface, @NotNull final String layerId) {
        Object objUnwrapToAny;
        Layer backgroundLayer;
        Layer circleLayer;
        Intrinsics.j(styleManagerInterface, "<this>");
        Intrinsics.j(layerId, "layerId");
        Lazy lazyB = LazyKt__LazyJVMKt.b(new Function0<String>() { // from class: com.mapbox.maps.extension.style.layers.LayerUtils$getLayer$source$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                Object objUnwrapToAny2;
                StylePropertyValue styleLayerProperty = styleManagerInterface.getStyleLayerProperty(layerId, "source");
                Intrinsics.i(styleLayerProperty, "getStyleLayerProperty(layerId, \"source\")");
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleLayerProperty.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny2 = TypeUtilsKt.unwrapToAny(value);
                    if (!(objUnwrapToAny2 instanceof String)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny2.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleLayerProperty.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny2 = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (!(objUnwrapToAny2 instanceof String)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny2.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
                    }
                    Value value3 = styleLayerProperty.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny2 = TypeUtilsKt.unwrapToExpression(value3);
                    if (!(objUnwrapToAny2 instanceof String)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny2.getClass().getSimpleName()));
                    }
                }
                return (String) objUnwrapToAny2;
            }
        });
        StylePropertyValue styleLayerProperty = styleManagerInterface.getStyleLayerProperty(layerId, "type");
        Intrinsics.i(styleLayerProperty, "getStyleLayerProperty(layerId, \"type\")");
        try {
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleLayerProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleLayerProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleLayerProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException unused) {
            objUnwrapToAny = null;
        }
        String str = (String) objUnwrapToAny;
        if (str != null) {
            switch (str) {
                case "circle":
                    circleLayer = new CircleLayer(layerId, m1846getLayer$lambda0(lazyB));
                    backgroundLayer = circleLayer;
                    break;
                case "background":
                    backgroundLayer = new BackgroundLayer(layerId);
                    break;
                case "fill-extrusion":
                    circleLayer = new FillExtrusionLayer(layerId, m1846getLayer$lambda0(lazyB));
                    backgroundLayer = circleLayer;
                    break;
                case "raster":
                    circleLayer = new RasterLayer(layerId, m1846getLayer$lambda0(lazyB));
                    backgroundLayer = circleLayer;
                    break;
                case "symbol":
                    circleLayer = new SymbolLayer(layerId, m1846getLayer$lambda0(lazyB));
                    backgroundLayer = circleLayer;
                    break;
                case "hillshade":
                    circleLayer = new HillshadeLayer(layerId, m1846getLayer$lambda0(lazyB));
                    backgroundLayer = circleLayer;
                    break;
                case "sky":
                    backgroundLayer = new SkyLayer(layerId);
                    break;
                case "fill":
                    circleLayer = new FillLayer(layerId, m1846getLayer$lambda0(lazyB));
                    backgroundLayer = circleLayer;
                    break;
                case "line":
                    circleLayer = new LineLayer(layerId, m1846getLayer$lambda0(lazyB));
                    backgroundLayer = circleLayer;
                    break;
                case "model":
                    circleLayer = new ModelLayer(layerId, m1846getLayer$lambda0(lazyB));
                    backgroundLayer = circleLayer;
                    break;
                case "heatmap":
                    circleLayer = new HeatmapLayer(layerId, m1846getLayer$lambda0(lazyB));
                    backgroundLayer = circleLayer;
                    break;
                case "location-indicator":
                    backgroundLayer = new LocationIndicatorLayer(layerId);
                    break;
                default:
                    MapboxLogger.logE(TAG, "Layer type: " + ((Object) str) + " unknown.");
                    backgroundLayer = null;
                    break;
            }
        } else {
            MapboxLogger.logE(TAG, "Layer type: " + ((Object) str) + " unknown.");
            backgroundLayer = null;
        }
        if (backgroundLayer == null) {
            return null;
        }
        backgroundLayer.setDelegate$extension_style_publicRelease(styleManagerInterface);
        backgroundLayer.setAppliedLayerPropertiesValue$extension_style_publicRelease(styleManagerInterface.getStyleLayerProperties(layerId).getValue());
        return backgroundLayer;
    }

    /* JADX INFO: renamed from: getLayer$lambda-0, reason: not valid java name */
    private static final String m1846getLayer$lambda0(Lazy<String> lazy) {
        return (String) lazy.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    public static final /* synthetic */ <T extends Layer> T getLayerAs(StyleManagerInterface styleManagerInterface, String layerId) {
        Intrinsics.j(styleManagerInterface, "<this>");
        Intrinsics.j(layerId, "layerId");
        T t6 = (T) getLayer(styleManagerInterface, layerId);
        Intrinsics.p(2, ExifInterface.GPS_DIRECTION_TRUE);
        if (t6 != null) {
            return t6;
        }
        MapboxLogger.logE(TAG, "Given layerId = " + layerId + " is not requested type in Layer");
        return null;
    }

    @PublishedApi
    public static /* synthetic */ void getTAG$annotations() {
    }

    @Nullable
    public static final Boolean isPersistent(@NotNull Layer layer) {
        Expected<String, Boolean> expectedIsStyleLayerPersistent;
        Intrinsics.j(layer, "<this>");
        StyleManagerInterface delegate = layer.getDelegate();
        if (delegate == null || (expectedIsStyleLayerPersistent = delegate.isStyleLayerPersistent(layer.getLayerId())) == null) {
            return null;
        }
        return expectedIsStyleLayerPersistent.getValue();
    }

    @JvmOverloads
    public static final void addPersistentLayer(@NotNull StyleInterface styleInterface, @NotNull Layer layer, @Nullable LayerPosition layerPosition) {
        Intrinsics.j(styleInterface, "<this>");
        Intrinsics.j(layer, "layer");
        bindPersistentlyTo(layer, styleInterface, layerPosition);
    }
}
