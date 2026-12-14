package com.mapbox.maps.extension.style.sources.generated;

import android.util.Log;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.StyleManager;
import com.mapbox.maps.StylePropertyValue;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.extension.style.layers.properties.PropertyValue;
import com.mapbox.maps.extension.style.sources.Source;
import com.mapbox.maps.extension.style.sources.TileSet;
import com.mapbox.maps.extension.style.types.SourceDsl;
import com.mapbox.maps.extension.style.utils.TypeUtils;
import com.mapbox.maps.extension.style.utils.TypeUtilsKt;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.m;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 12\u00020\u0001:\u000201B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\r\u0010-\u001a\u00020\u0006H\u0010¢\u0006\u0002\b.J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010/\u001a\u00020\u000fJ\u0010\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\u000fJ\u0010\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\u000bJ\u0010\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\u000fJ\u0010\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\u000fJ\u0010\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\u000bJ\u0010\u0010!\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\u000bJ\u0014\u0010%\u001a\u00020\u00002\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060\nJ\u000e\u0010'\u001a\u00020\u00002\u0006\u0010/\u001a\u00020\u0006J\u0010\u0010)\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020*R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b \u0010\u0016R\u0013\u0010!\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0016R\u0013\u0010#\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b$\u0010\u0011R\u0019\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b&\u0010\rR\u0013\u0010'\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b(\u0010\bR\u0013\u0010)\u001a\u0004\u0018\u00010*8F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u00062"}, d2 = {"Lcom/mapbox/maps/extension/style/sources/generated/RasterSource;", "Lcom/mapbox/maps/extension/style/sources/Source;", "builder", "Lcom/mapbox/maps/extension/style/sources/generated/RasterSource$Builder;", "(Lcom/mapbox/maps/extension/style/sources/generated/RasterSource$Builder;)V", "attribution", "", "getAttribution", "()Ljava/lang/String;", "bounds", "", "", "getBounds", "()Ljava/util/List;", "maxOverscaleFactorForParentTiles", "", "getMaxOverscaleFactorForParentTiles", "()Ljava/lang/Long;", "maxzoom", "getMaxzoom", "minimumTileUpdateInterval", "getMinimumTileUpdateInterval", "()Ljava/lang/Double;", "minzoom", "getMinzoom", "prefetchZoomDelta", "getPrefetchZoomDelta", "scheme", "Lcom/mapbox/maps/extension/style/sources/generated/Scheme;", "getScheme", "()Lcom/mapbox/maps/extension/style/sources/generated/Scheme;", "tileNetworkRequestsDelay", "getTileNetworkRequestsDelay", "tileRequestsDelay", "getTileRequestsDelay", "tileSize", "getTileSize", "tiles", "getTiles", "url", "getUrl", "volatile", "", "getVolatile", "()Ljava/lang/Boolean;", "getType", "getType$extension_style_publicRelease", EasyDriveProp.VALUE, "Builder", "Companion", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RasterSource extends Source {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u0013\u0010\r\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\nR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\nR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/mapbox/maps/extension/style/sources/generated/RasterSource$Companion;", "", "()V", "defaultMaxzoom", "", "getDefaultMaxzoom", "()Ljava/lang/Long;", "defaultMinimumTileUpdateInterval", "", "getDefaultMinimumTileUpdateInterval", "()Ljava/lang/Double;", "defaultMinzoom", "getDefaultMinzoom", "defaultPrefetchZoomDelta", "getDefaultPrefetchZoomDelta", "defaultScheme", "Lcom/mapbox/maps/extension/style/sources/generated/Scheme;", "getDefaultScheme", "()Lcom/mapbox/maps/extension/style/sources/generated/Scheme;", "defaultTileNetworkRequestsDelay", "getDefaultTileNetworkRequestsDelay", "defaultTileRequestsDelay", "getDefaultTileRequestsDelay", "defaultVolatile", "", "getDefaultVolatile", "()Ljava/lang/Boolean;", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final Long getDefaultMaxzoom() {
            Object objUnwrapToAny;
            StylePropertyValue styleSourcePropertyDefaultValue = StyleManager.getStyleSourcePropertyDefaultValue("raster", "maxzoom");
            Intrinsics.i(styleSourcePropertyDefaultValue, "getStyleSourcePropertyDe…alue(\"raster\", \"maxzoom\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourcePropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleSourcePropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Long) objUnwrapToAny;
        }

        @Nullable
        public final Double getDefaultMinimumTileUpdateInterval() {
            Object objUnwrapToAny;
            StylePropertyValue styleSourcePropertyDefaultValue = StyleManager.getStyleSourcePropertyDefaultValue("raster", "minimum-tile-update-interval");
            Intrinsics.i(styleSourcePropertyDefaultValue, "getStyleSourcePropertyDe…um-tile-update-interval\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourcePropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleSourcePropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Double) objUnwrapToAny;
        }

        @Nullable
        public final Long getDefaultMinzoom() {
            Object objUnwrapToAny;
            StylePropertyValue styleSourcePropertyDefaultValue = StyleManager.getStyleSourcePropertyDefaultValue("raster", "minzoom");
            Intrinsics.i(styleSourcePropertyDefaultValue, "getStyleSourcePropertyDe…alue(\"raster\", \"minzoom\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourcePropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleSourcePropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Long) objUnwrapToAny;
        }

        @Nullable
        public final Long getDefaultPrefetchZoomDelta() {
            Object objUnwrapToAny;
            StylePropertyValue styleSourcePropertyDefaultValue = StyleManager.getStyleSourcePropertyDefaultValue("raster", "prefetch-zoom-delta");
            Intrinsics.i(styleSourcePropertyDefaultValue, "getStyleSourcePropertyDe…\", \"prefetch-zoom-delta\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourcePropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleSourcePropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Long) objUnwrapToAny;
        }

        @Nullable
        public final Scheme getDefaultScheme() {
            Object objUnwrapToAny;
            StylePropertyValue styleSourcePropertyDefaultValue = StyleManager.getStyleSourcePropertyDefaultValue("raster", "scheme");
            Intrinsics.i(styleSourcePropertyDefaultValue, "getStyleSourcePropertyDe…Value(\"raster\", \"scheme\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourcePropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleSourcePropertyDefaultValue.getValue();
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
                        throw new UnsupportedOperationException("parsing " + styleSourcePropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleSourcePropertyDefaultValue.getValue();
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
            if (str == null) {
                return null;
            }
            Locale US = Locale.US;
            Intrinsics.i(US, "US");
            String upperCase = str.toUpperCase(US);
            Intrinsics.i(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            return Scheme.valueOf(m.D(upperCase, '-', '_', false, 4, null));
        }

        @Nullable
        public final Double getDefaultTileNetworkRequestsDelay() {
            Object objUnwrapToAny;
            StylePropertyValue styleSourcePropertyDefaultValue = StyleManager.getStyleSourcePropertyDefaultValue("raster", "tile-network-requests-delay");
            Intrinsics.i(styleSourcePropertyDefaultValue, "getStyleSourcePropertyDe…-network-requests-delay\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourcePropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleSourcePropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Double) objUnwrapToAny;
        }

        @Nullable
        public final Double getDefaultTileRequestsDelay() {
            Object objUnwrapToAny;
            StylePropertyValue styleSourcePropertyDefaultValue = StyleManager.getStyleSourcePropertyDefaultValue("raster", "tile-requests-delay");
            Intrinsics.i(styleSourcePropertyDefaultValue, "getStyleSourcePropertyDe…\", \"tile-requests-delay\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourcePropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleSourcePropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Double) objUnwrapToAny;
        }

        @Nullable
        public final Boolean getDefaultVolatile() {
            Object objUnwrapToAny;
            StylePropertyValue styleSourcePropertyDefaultValue = StyleManager.getStyleSourcePropertyDefaultValue("raster", "volatile");
            Intrinsics.i(styleSourcePropertyDefaultValue, "getStyleSourcePropertyDe…lue(\"raster\", \"volatile\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourcePropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleSourcePropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Boolean) objUnwrapToAny;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RasterSource(@NotNull Builder builder) {
        super(builder.getSourceId());
        Intrinsics.j(builder, "builder");
        getSourceProperties$extension_style_publicRelease().putAll(builder.getProperties$extension_style_publicRelease());
        getVolatileSourceProperties$extension_style_publicRelease().putAll(builder.getVolatileProperties$extension_style_publicRelease());
    }

    public static /* synthetic */ RasterSource maxzoom$default(RasterSource rasterSource, long j7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j7 = 22;
        }
        return rasterSource.maxzoom(j7);
    }

    public static /* synthetic */ RasterSource minimumTileUpdateInterval$default(RasterSource rasterSource, double d7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            d7 = 0.0d;
        }
        return rasterSource.minimumTileUpdateInterval(d7);
    }

    public static /* synthetic */ RasterSource minzoom$default(RasterSource rasterSource, long j7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j7 = 0;
        }
        return rasterSource.minzoom(j7);
    }

    public static /* synthetic */ RasterSource prefetchZoomDelta$default(RasterSource rasterSource, long j7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j7 = 4;
        }
        return rasterSource.prefetchZoomDelta(j7);
    }

    public static /* synthetic */ RasterSource tileNetworkRequestsDelay$default(RasterSource rasterSource, double d7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            d7 = 0.0d;
        }
        return rasterSource.tileNetworkRequestsDelay(d7);
    }

    public static /* synthetic */ RasterSource tileRequestsDelay$default(RasterSource rasterSource, double d7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            d7 = 0.0d;
        }
        return rasterSource.tileRequestsDelay(d7);
    }

    public static /* synthetic */ RasterSource volatile$default(RasterSource rasterSource, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        return rasterSource.m1852volatile(z6);
    }

    @Nullable
    public final String getAttribution() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get attribution: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate.getStyleSourceProperty(getSourceId(), "attribution");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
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
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property attribution failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate.getStyleSourceProperty(getSourceId(), "attribution")));
            objUnwrapToAny = null;
        }
        return (String) objUnwrapToAny;
    }

    @Nullable
    public final List<Double> getBounds() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get bounds: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate.getStyleSourceProperty(getSourceId(), "bounds");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property bounds failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate.getStyleSourceProperty(getSourceId(), "bounds")));
            objUnwrapToAny = null;
        }
        return (List) objUnwrapToAny;
    }

    @Nullable
    public final Long getMaxOverscaleFactorForParentTiles() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get max-overscale-factor-for-parent-tiles: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate.getStyleSourceProperty(getSourceId(), "max-overscale-factor-for-parent-tiles");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property max-overscale-factor-for-parent-tiles failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate.getStyleSourceProperty(getSourceId(), "max-overscale-factor-for-parent-tiles")));
            objUnwrapToAny = null;
        }
        return (Long) objUnwrapToAny;
    }

    @Nullable
    public final Long getMaxzoom() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get maxzoom: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate.getStyleSourceProperty(getSourceId(), "maxzoom");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property maxzoom failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate.getStyleSourceProperty(getSourceId(), "maxzoom")));
            objUnwrapToAny = null;
        }
        return (Long) objUnwrapToAny;
    }

    @Nullable
    public final Double getMinimumTileUpdateInterval() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get minimum-tile-update-interval: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate.getStyleSourceProperty(getSourceId(), "minimum-tile-update-interval");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property minimum-tile-update-interval failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate.getStyleSourceProperty(getSourceId(), "minimum-tile-update-interval")));
            objUnwrapToAny = null;
        }
        return (Double) objUnwrapToAny;
    }

    @Nullable
    public final Long getMinzoom() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get minzoom: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate.getStyleSourceProperty(getSourceId(), "minzoom");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property minzoom failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate.getStyleSourceProperty(getSourceId(), "minzoom")));
            objUnwrapToAny = null;
        }
        return (Long) objUnwrapToAny;
    }

    @Nullable
    public final Long getPrefetchZoomDelta() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get prefetch-zoom-delta: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate.getStyleSourceProperty(getSourceId(), "prefetch-zoom-delta");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property prefetch-zoom-delta failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate.getStyleSourceProperty(getSourceId(), "prefetch-zoom-delta")));
            objUnwrapToAny = null;
        }
        return (Long) objUnwrapToAny;
    }

    @Nullable
    public final Scheme getScheme() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get scheme: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate.getStyleSourceProperty(getSourceId(), "scheme");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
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
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property scheme failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate.getStyleSourceProperty(getSourceId(), "scheme")));
            objUnwrapToAny = null;
        }
        String str = (String) objUnwrapToAny;
        if (str == null) {
            return null;
        }
        Locale US = Locale.US;
        Intrinsics.i(US, "US");
        String upperCase = str.toUpperCase(US);
        Intrinsics.i(upperCase, "(this as java.lang.String).toUpperCase(locale)");
        return Scheme.valueOf(m.D(upperCase, '-', '_', false, 4, null));
    }

    @Nullable
    public final Double getTileNetworkRequestsDelay() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get tile-network-requests-delay: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate.getStyleSourceProperty(getSourceId(), "tile-network-requests-delay");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property tile-network-requests-delay failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate.getStyleSourceProperty(getSourceId(), "tile-network-requests-delay")));
            objUnwrapToAny = null;
        }
        return (Double) objUnwrapToAny;
    }

    @Nullable
    public final Double getTileRequestsDelay() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get tile-requests-delay: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate.getStyleSourceProperty(getSourceId(), "tile-requests-delay");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property tile-requests-delay failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate.getStyleSourceProperty(getSourceId(), "tile-requests-delay")));
            objUnwrapToAny = null;
        }
        return (Double) objUnwrapToAny;
    }

    @Nullable
    public final Long getTileSize() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get tileSize: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate.getStyleSourceProperty(getSourceId(), "tileSize");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property tileSize failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate.getStyleSourceProperty(getSourceId(), "tileSize")));
            objUnwrapToAny = null;
        }
        return (Long) objUnwrapToAny;
    }

    @Nullable
    public final List<String> getTiles() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get tiles: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate.getStyleSourceProperty(getSourceId(), "tiles");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property tiles failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate.getStyleSourceProperty(getSourceId(), "tiles")));
            objUnwrapToAny = null;
        }
        return (List) objUnwrapToAny;
    }

    @Override // com.mapbox.maps.extension.style.sources.Source
    @NotNull
    public String getType$extension_style_publicRelease() {
        return "raster";
    }

    @Nullable
    public final String getUrl() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get url: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate.getStyleSourceProperty(getSourceId(), "url");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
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
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property url failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate.getStyleSourceProperty(getSourceId(), "url")));
            objUnwrapToAny = null;
        }
        return (String) objUnwrapToAny;
    }

    @Nullable
    public final Boolean getVolatile() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get volatile: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate.getStyleSourceProperty(getSourceId(), "volatile");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property volatile failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate.getStyleSourceProperty(getSourceId(), "volatile")));
            objUnwrapToAny = null;
        }
        return (Boolean) objUnwrapToAny;
    }

    @NotNull
    public final RasterSource maxOverscaleFactorForParentTiles(long value) {
        setVolatileProperty$extension_style_publicRelease(new PropertyValue<>("max-overscale-factor-for-parent-tiles", TypeUtils.INSTANCE.wrapToValue(Long.valueOf(value))));
        return this;
    }

    @NotNull
    public final RasterSource maxzoom(long value) {
        Source.setProperty$extension_style_publicRelease$default(this, new PropertyValue("maxzoom", TypeUtils.INSTANCE.wrapToValue(Long.valueOf(value))), false, 2, null);
        return this;
    }

    @NotNull
    public final RasterSource minimumTileUpdateInterval(double value) {
        setVolatileProperty$extension_style_publicRelease(new PropertyValue<>("minimum-tile-update-interval", TypeUtils.INSTANCE.wrapToValue(Double.valueOf(value))));
        return this;
    }

    @NotNull
    public final RasterSource minzoom(long value) {
        Source.setProperty$extension_style_publicRelease$default(this, new PropertyValue("minzoom", TypeUtils.INSTANCE.wrapToValue(Long.valueOf(value))), false, 2, null);
        return this;
    }

    @NotNull
    public final RasterSource prefetchZoomDelta(long value) {
        setVolatileProperty$extension_style_publicRelease(new PropertyValue<>("prefetch-zoom-delta", TypeUtils.INSTANCE.wrapToValue(Long.valueOf(value))));
        return this;
    }

    @NotNull
    public final RasterSource tileNetworkRequestsDelay(double value) {
        setVolatileProperty$extension_style_publicRelease(new PropertyValue<>("tile-network-requests-delay", TypeUtils.INSTANCE.wrapToValue(Double.valueOf(value))));
        return this;
    }

    @NotNull
    public final RasterSource tileRequestsDelay(double value) {
        setVolatileProperty$extension_style_publicRelease(new PropertyValue<>("tile-requests-delay", TypeUtils.INSTANCE.wrapToValue(Double.valueOf(value))));
        return this;
    }

    @NotNull
    public final RasterSource tiles(@NotNull List<String> value) {
        Intrinsics.j(value, "value");
        Source.setProperty$extension_style_publicRelease$default(this, new PropertyValue("tiles", TypeUtils.INSTANCE.wrapToValue(value)), false, 2, null);
        return this;
    }

    @NotNull
    public final RasterSource url(@NotNull String value) {
        Intrinsics.j(value, "value");
        Source.setProperty$extension_style_publicRelease$default(this, new PropertyValue("url", TypeUtils.INSTANCE.wrapToValue(value)), false, 2, null);
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: volatile, reason: not valid java name */
    public final RasterSource m1852volatile(boolean value) {
        Source.setProperty$extension_style_publicRelease$default(this, new PropertyValue("volatile", TypeUtils.INSTANCE.wrapToValue(Boolean.valueOf(value))), false, 2, null);
        return this;
    }

    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003J\u0016\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u0016J\u0010\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u0012J\u0010\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u0016J\u0010\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u0016J\u0010\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u001cJ\u0010\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u0012J\u0010\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u0012J\u000e\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 J5\u0010\u001f\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u00032\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u00112\u0017\u0010#\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$¢\u0006\u0002\b'J\u0010\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u0016J\u0014\u0010\"\u001a\u00020\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011J\u000e\u0010)\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003J\u0010\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020+R$\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006,"}, d2 = {"Lcom/mapbox/maps/extension/style/sources/generated/RasterSource$Builder;", "", "sourceId", "", "(Ljava/lang/String;)V", "properties", "Ljava/util/HashMap;", "Lcom/mapbox/maps/extension/style/layers/properties/PropertyValue;", "getProperties$extension_style_publicRelease", "()Ljava/util/HashMap;", "getSourceId", "()Ljava/lang/String;", "volatileProperties", "getVolatileProperties$extension_style_publicRelease", "attribution", EasyDriveProp.VALUE, "bounds", "", "", "build", "Lcom/mapbox/maps/extension/style/sources/generated/RasterSource;", "maxOverscaleFactorForParentTiles", "", "maxzoom", "minimumTileUpdateInterval", "minzoom", "prefetchZoomDelta", "scheme", "Lcom/mapbox/maps/extension/style/sources/generated/Scheme;", "tileNetworkRequestsDelay", "tileRequestsDelay", "tileSet", "Lcom/mapbox/maps/extension/style/sources/TileSet;", "tilejson", "tiles", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/sources/TileSet$Builder;", "", "Lkotlin/ExtensionFunctionType;", "tileSize", "url", "volatile", "", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @SourceDsl
    public static final class Builder {

        @NotNull
        private final HashMap<String, PropertyValue<?>> properties;

        @NotNull
        private final String sourceId;

        @NotNull
        private final HashMap<String, PropertyValue<?>> volatileProperties;

        public Builder(@NotNull String sourceId) {
            Intrinsics.j(sourceId, "sourceId");
            this.sourceId = sourceId;
            this.properties = new HashMap<>();
            this.volatileProperties = new HashMap<>();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Builder bounds$default(Builder builder, List list, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                list = f.n(Double.valueOf(-180.0d), Double.valueOf(-85.051129d), Double.valueOf(180.0d), Double.valueOf(85.051129d));
            }
            return builder.bounds(list);
        }

        public static /* synthetic */ Builder maxzoom$default(Builder builder, long j7, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                j7 = 22;
            }
            return builder.maxzoom(j7);
        }

        public static /* synthetic */ Builder minimumTileUpdateInterval$default(Builder builder, double d7, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                d7 = 0.0d;
            }
            return builder.minimumTileUpdateInterval(d7);
        }

        public static /* synthetic */ Builder minzoom$default(Builder builder, long j7, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                j7 = 0;
            }
            return builder.minzoom(j7);
        }

        public static /* synthetic */ Builder prefetchZoomDelta$default(Builder builder, long j7, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                j7 = 4;
            }
            return builder.prefetchZoomDelta(j7);
        }

        public static /* synthetic */ Builder scheme$default(Builder builder, Scheme scheme, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                scheme = Scheme.XYZ;
            }
            return builder.scheme(scheme);
        }

        public static /* synthetic */ Builder tileNetworkRequestsDelay$default(Builder builder, double d7, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                d7 = 0.0d;
            }
            return builder.tileNetworkRequestsDelay(d7);
        }

        public static /* synthetic */ Builder tileRequestsDelay$default(Builder builder, double d7, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                d7 = 0.0d;
            }
            return builder.tileRequestsDelay(d7);
        }

        public static /* synthetic */ Builder tileSize$default(Builder builder, long j7, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                j7 = 512;
            }
            return builder.tileSize(j7);
        }

        public static /* synthetic */ Builder volatile$default(Builder builder, boolean z6, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                z6 = false;
            }
            return builder.m1853volatile(z6);
        }

        @NotNull
        public final Builder attribution(@NotNull String value) {
            Intrinsics.j(value, "value");
            PropertyValue<?> propertyValue = new PropertyValue<>("attribution", TypeUtils.INSTANCE.wrapToValue(value));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder bounds(@NotNull List<Double> value) {
            Intrinsics.j(value, "value");
            PropertyValue<?> propertyValue = new PropertyValue<>("bounds", TypeUtils.INSTANCE.wrapToValue(value));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final RasterSource build() {
            return new RasterSource(this);
        }

        @NotNull
        public final HashMap<String, PropertyValue<?>> getProperties$extension_style_publicRelease() {
            return this.properties;
        }

        @NotNull
        public final String getSourceId() {
            return this.sourceId;
        }

        @NotNull
        public final HashMap<String, PropertyValue<?>> getVolatileProperties$extension_style_publicRelease() {
            return this.volatileProperties;
        }

        @NotNull
        public final Builder maxOverscaleFactorForParentTiles(long value) {
            PropertyValue<?> propertyValue = new PropertyValue<>("max-overscale-factor-for-parent-tiles", TypeUtils.INSTANCE.wrapToValue(Long.valueOf(value)));
            getVolatileProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder maxzoom(long value) {
            PropertyValue<?> propertyValue = new PropertyValue<>("maxzoom", TypeUtils.INSTANCE.wrapToValue(Long.valueOf(value)));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder minimumTileUpdateInterval(double value) {
            PropertyValue<?> propertyValue = new PropertyValue<>("minimum-tile-update-interval", TypeUtils.INSTANCE.wrapToValue(Double.valueOf(value)));
            getVolatileProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder minzoom(long value) {
            PropertyValue<?> propertyValue = new PropertyValue<>("minzoom", TypeUtils.INSTANCE.wrapToValue(Long.valueOf(value)));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder prefetchZoomDelta(long value) {
            PropertyValue<?> propertyValue = new PropertyValue<>("prefetch-zoom-delta", TypeUtils.INSTANCE.wrapToValue(Long.valueOf(value)));
            getVolatileProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder scheme(@NotNull Scheme value) {
            Intrinsics.j(value, "value");
            PropertyValue<?> propertyValue = new PropertyValue<>("scheme", TypeUtils.INSTANCE.wrapToValue(value.getValue()));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder tileNetworkRequestsDelay(double value) {
            PropertyValue<?> propertyValue = new PropertyValue<>("tile-network-requests-delay", TypeUtils.INSTANCE.wrapToValue(Double.valueOf(value)));
            getVolatileProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder tileRequestsDelay(double value) {
            PropertyValue<?> propertyValue = new PropertyValue<>("tile-requests-delay", TypeUtils.INSTANCE.wrapToValue(Double.valueOf(value)));
            getVolatileProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder tileSet(@NotNull TileSet tileSet) {
            Intrinsics.j(tileSet, "tileSet");
            for (Map.Entry<String, Value> entry : tileSet.entrySet()) {
                PropertyValue<?> propertyValue = new PropertyValue<>(entry.getKey(), entry.getValue());
                getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            }
            return this;
        }

        @NotNull
        public final Builder tileSize(long value) {
            PropertyValue<?> propertyValue = new PropertyValue<>("tileSize", TypeUtils.INSTANCE.wrapToValue(Long.valueOf(value)));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder tiles(@NotNull List<String> value) {
            Intrinsics.j(value, "value");
            PropertyValue<?> propertyValue = new PropertyValue<>("tiles", TypeUtils.INSTANCE.wrapToValue(value));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder url(@NotNull String value) {
            Intrinsics.j(value, "value");
            PropertyValue<?> propertyValue = new PropertyValue<>("url", TypeUtils.INSTANCE.wrapToValue(value));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: volatile, reason: not valid java name */
        public final Builder m1853volatile(boolean value) {
            PropertyValue<?> propertyValue = new PropertyValue<>("volatile", TypeUtils.INSTANCE.wrapToValue(Boolean.valueOf(value)));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder tileSet(@NotNull String tilejson, @NotNull List<String> tiles, @NotNull Function1<? super TileSet.Builder, Unit> block) {
            Intrinsics.j(tilejson, "tilejson");
            Intrinsics.j(tiles, "tiles");
            Intrinsics.j(block, "block");
            TileSet.Builder builder = new TileSet.Builder(tilejson, tiles);
            block.invoke(builder);
            for (Map.Entry<String, Value> entry : builder.build().entrySet()) {
                PropertyValue<?> propertyValue = new PropertyValue<>(entry.getKey(), entry.getValue());
                getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            }
            return this;
        }
    }
}
