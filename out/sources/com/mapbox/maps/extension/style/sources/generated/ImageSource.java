package com.mapbox.maps.extension.style.sources.generated;

import android.util.Log;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.StyleManager;
import com.mapbox.maps.StylePropertyValue;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.extension.style.layers.properties.PropertyValue;
import com.mapbox.maps.extension.style.sources.Source;
import com.mapbox.maps.extension.style.types.SourceDsl;
import com.mapbox.maps.extension.style.utils.TypeUtils;
import com.mapbox.maps.extension.style.utils.TypeUtilsKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00002\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0006J\r\u0010\u0013\u001a\u00020\u000fH\u0010¢\u0006\u0002\b\u0014J\u0010\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000fR\u001f\u0010\u0005\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/mapbox/maps/extension/style/sources/generated/ImageSource;", "Lcom/mapbox/maps/extension/style/sources/Source;", "builder", "Lcom/mapbox/maps/extension/style/sources/generated/ImageSource$Builder;", "(Lcom/mapbox/maps/extension/style/sources/generated/ImageSource$Builder;)V", "coordinates", "", "", "getCoordinates", "()Ljava/util/List;", "prefetchZoomDelta", "", "getPrefetchZoomDelta", "()Ljava/lang/Long;", "url", "", "getUrl", "()Ljava/lang/String;", EasyDriveProp.VALUE, "getType", "getType$extension_style_publicRelease", "Builder", "Companion", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ImageSource extends Source {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000e\u001a\u00020\u000fJ\u001a\u0010\u0010\u001a\u00020\u00002\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0012J\u0010\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0003R$\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/mapbox/maps/extension/style/sources/generated/ImageSource$Builder;", "", "sourceId", "", "(Ljava/lang/String;)V", "properties", "Ljava/util/HashMap;", "Lcom/mapbox/maps/extension/style/layers/properties/PropertyValue;", "getProperties$extension_style_publicRelease", "()Ljava/util/HashMap;", "getSourceId", "()Ljava/lang/String;", "volatileProperties", "getVolatileProperties$extension_style_publicRelease", "build", "Lcom/mapbox/maps/extension/style/sources/generated/ImageSource;", "coordinates", EasyDriveProp.VALUE, "", "", "prefetchZoomDelta", "", "url", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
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

        public static /* synthetic */ Builder prefetchZoomDelta$default(Builder builder, long j7, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                j7 = 4;
            }
            return builder.prefetchZoomDelta(j7);
        }

        @NotNull
        public final ImageSource build() {
            return new ImageSource(this);
        }

        @NotNull
        public final Builder coordinates(@NotNull List<? extends List<Double>> value) {
            Intrinsics.j(value, "value");
            PropertyValue<?> propertyValue = new PropertyValue<>("coordinates", TypeUtils.INSTANCE.wrapToValue(value));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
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
        public final Builder prefetchZoomDelta(long value) {
            PropertyValue<?> propertyValue = new PropertyValue<>("prefetch-zoom-delta", TypeUtils.INSTANCE.wrapToValue(Long.valueOf(value)));
            getVolatileProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder url(@NotNull String value) {
            Intrinsics.j(value, "value");
            PropertyValue<?> propertyValue = new PropertyValue<>("url", TypeUtils.INSTANCE.wrapToValue(value));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/maps/extension/style/sources/generated/ImageSource$Companion;", "", "()V", "defaultPrefetchZoomDelta", "", "getDefaultPrefetchZoomDelta", "()Ljava/lang/Long;", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final Long getDefaultPrefetchZoomDelta() {
            Object objUnwrapToAny;
            StylePropertyValue styleSourcePropertyDefaultValue = StyleManager.getStyleSourcePropertyDefaultValue("image", "prefetch-zoom-delta");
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

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageSource(@NotNull Builder builder) {
        super(builder.getSourceId());
        Intrinsics.j(builder, "builder");
        getSourceProperties$extension_style_publicRelease().putAll(builder.getProperties$extension_style_publicRelease());
        getVolatileSourceProperties$extension_style_publicRelease().putAll(builder.getVolatileProperties$extension_style_publicRelease());
    }

    public static /* synthetic */ ImageSource prefetchZoomDelta$default(ImageSource imageSource, long j7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j7 = 4;
        }
        return imageSource.prefetchZoomDelta(j7);
    }

    @NotNull
    public final ImageSource coordinates(@NotNull List<? extends List<Double>> value) {
        Intrinsics.j(value, "value");
        Source.setProperty$extension_style_publicRelease$default(this, new PropertyValue("coordinates", TypeUtils.INSTANCE.wrapToValue(value)), false, 2, null);
        return this;
    }

    @Nullable
    public final List<List<Double>> getCoordinates() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get coordinates: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate.getStyleSourceProperty(getSourceId(), "coordinates");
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
            Log.e("Mbgl-Source", "Get source property coordinates failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate.getStyleSourceProperty(getSourceId(), "coordinates")));
            objUnwrapToAny = null;
        }
        return (List) objUnwrapToAny;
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

    @Override // com.mapbox.maps.extension.style.sources.Source
    @NotNull
    public String getType$extension_style_publicRelease() {
        return "image";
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

    @NotNull
    public final ImageSource prefetchZoomDelta(long value) {
        setVolatileProperty$extension_style_publicRelease(new PropertyValue<>("prefetch-zoom-delta", TypeUtils.INSTANCE.wrapToValue(Long.valueOf(value))));
        return this;
    }

    @NotNull
    public final ImageSource url(@NotNull String value) {
        Intrinsics.j(value, "value");
        Source.setProperty$extension_style_publicRelease$default(this, new PropertyValue("url", TypeUtils.INSTANCE.wrapToValue(value)), false, 2, null);
        return this;
    }
}
