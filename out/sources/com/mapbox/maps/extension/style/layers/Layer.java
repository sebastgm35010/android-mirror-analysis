package com.mapbox.maps.extension.style.layers;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.StyleManagerInterface;
import com.mapbox.maps.StylePropertyValue;
import com.mapbox.maps.extension.style.StyleContract;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.extension.style.layers.properties.PropertyValue;
import com.mapbox.maps.extension.style.layers.properties.generated.Visibility;
import com.mapbox.maps.extension.style.utils.TypeUtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b&\u0018\u0000 <2\u00020\u0001:\u0001<B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010)\u001a\u00020*2\u0006\u0010\t\u001a\u00020+J\u001a\u0010)\u001a\u00020*2\u0006\u0010\t\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\r\u0010.\u001a\u00020\u0004H\u0000¢\u0006\u0002\b/J\"\u00100\u001a\u0004\u0018\u0001H1\"\u0006\b\u0000\u00101\u0018\u00012\u0006\u00102\u001a\u00020\u0010H\u0080\b¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0010H ¢\u0006\u0002\b6J\u0010\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 H&J\u0010\u0010#\u001a\u00020\u00002\u0006\u0010#\u001a\u00020 H&J\u0019\u00107\u001a\u00020*2\n\u00108\u001a\u0006\u0012\u0002\b\u00030\u0019H\u0000¢\u0006\u0002\b9J\b\u0010:\u001a\u00020\u0010H\u0016J\u0014\u0010;\u001a\u00020*2\n\u00108\u001a\u0006\u0012\u0002\b\u00030\u0019H\u0002J\u0010\u0010%\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&H&R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0012\u0010\u0015\u001a\u00020\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R?\u0010\u0017\u001a&\u0012\u0004\u0012\u00020\u0010\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00190\u0018j\u0012\u0012\u0004\u0012\u00020\u0010\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019`\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u0004\u0018\u00010 X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\u0004\u0018\u00010 X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\"R\u0014\u0010%\u001a\u0004\u0018\u00010&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006="}, d2 = {"Lcom/mapbox/maps/extension/style/layers/Layer;", "Lcom/mapbox/maps/extension/style/StyleContract$StyleLayerExtension;", "()V", "appliedLayerPropertiesValue", "Lcom/mapbox/bindgen/Value;", "getAppliedLayerPropertiesValue$extension_style_publicRelease", "()Lcom/mapbox/bindgen/Value;", "setAppliedLayerPropertiesValue$extension_style_publicRelease", "(Lcom/mapbox/bindgen/Value;)V", "delegate", "Lcom/mapbox/maps/StyleManagerInterface;", "getDelegate$extension_style_publicRelease", "()Lcom/mapbox/maps/StyleManagerInterface;", "setDelegate$extension_style_publicRelease", "(Lcom/mapbox/maps/StyleManagerInterface;)V", "internalSourceId", "", "getInternalSourceId$extension_style_publicRelease", "()Ljava/lang/String;", "setInternalSourceId$extension_style_publicRelease", "(Ljava/lang/String;)V", "layerId", "getLayerId", "layerProperties", "Ljava/util/HashMap;", "Lcom/mapbox/maps/extension/style/layers/properties/PropertyValue;", "Lkotlin/collections/HashMap;", "getLayerProperties", "()Ljava/util/HashMap;", "layerProperties$delegate", "Lkotlin/Lazy;", "maxZoom", "", "getMaxZoom", "()Ljava/lang/Double;", "minZoom", "getMinZoom", "visibility", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "getVisibility", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "bindTo", "", "Lcom/mapbox/maps/extension/style/StyleInterface;", "position", "Lcom/mapbox/maps/LayerPosition;", "getCachedLayerProperties", "getCachedLayerProperties$extension_style_publicRelease", "getPropertyValue", ExifInterface.GPS_DIRECTION_TRUE, "propertyName", "getPropertyValue$extension_style_publicRelease", "(Ljava/lang/String;)Ljava/lang/Object;", "getType", "getType$extension_style_publicRelease", "setProperty", "property", "setProperty$extension_style_publicRelease", "toString", "updateProperty", "Companion", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class Layer implements StyleContract.StyleLayerExtension {

    @NotNull
    private static final String TAG = "Mbgl-Layer";

    @Nullable
    private Value appliedLayerPropertiesValue;

    @Nullable
    private StyleManagerInterface delegate;

    @Nullable
    private String internalSourceId;

    /* JADX INFO: renamed from: layerProperties$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy layerProperties = LazyKt__LazyJVMKt.b(new Function0<HashMap<String, PropertyValue<?>>>() { // from class: com.mapbox.maps.extension.style.layers.Layer$layerProperties$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final HashMap<String, PropertyValue<?>> invoke() {
            HashMap<String, PropertyValue<?>> map = new HashMap<>();
            Layer layer = this.this$0;
            map.put("id", new PropertyValue<>("id", layer.getLayerId()));
            map.put("type", new PropertyValue<>("type", layer.getType$extension_style_publicRelease()));
            String internalSourceId = layer.getInternalSourceId();
            if (internalSourceId != null) {
                map.put("source", new PropertyValue<>("source", internalSourceId));
            }
            return map;
        }
    });

    private final HashMap<String, PropertyValue<?>> getLayerProperties() {
        return (HashMap) this.layerProperties.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    private final void updateProperty(PropertyValue<?> property) {
        StyleManagerInterface styleManagerInterface = this.delegate;
        if (styleManagerInterface == null) {
            return;
        }
        Expected<String, None> styleLayerProperty = styleManagerInterface.setStyleLayerProperty(getLayerId(), property.getPropertyName(), property.getValue());
        Intrinsics.i(styleLayerProperty, "styleDelegate.setStyleLa…   property.value\n      )");
        String error = styleLayerProperty.getError();
        if (error == null) {
            return;
        }
        throw new MapboxStyleException("Set layer property \"" + property.getPropertyName() + "\" failed:\n" + error + '\n' + property.getValue());
    }

    public final void bindTo(@NotNull StyleInterface delegate) {
        Intrinsics.j(delegate, "delegate");
        bindTo(delegate, null);
    }

    @Nullable
    /* JADX INFO: renamed from: getAppliedLayerPropertiesValue$extension_style_publicRelease, reason: from getter */
    public final Value getAppliedLayerPropertiesValue() {
        return this.appliedLayerPropertiesValue;
    }

    @NotNull
    public final Value getCachedLayerProperties$extension_style_publicRelease() {
        HashMap map = new HashMap();
        Collection<PropertyValue<?>> collectionValues = getLayerProperties().values();
        Intrinsics.i(collectionValues, "layerProperties.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            PropertyValue propertyValue = (PropertyValue) it.next();
            map.put(propertyValue.getPropertyName(), propertyValue.getValue());
        }
        return new Value((HashMap<String, Value>) map);
    }

    @Nullable
    /* JADX INFO: renamed from: getDelegate$extension_style_publicRelease, reason: from getter */
    public final StyleManagerInterface getDelegate() {
        return this.delegate;
    }

    @Nullable
    /* JADX INFO: renamed from: getInternalSourceId$extension_style_publicRelease, reason: from getter */
    public final String getInternalSourceId() {
        return this.internalSourceId;
    }

    @NotNull
    public abstract String getLayerId();

    @Nullable
    public abstract Double getMaxZoom();

    @Nullable
    public abstract Double getMinZoom();

    public final /* synthetic */ <T> T getPropertyValue$extension_style_publicRelease(String propertyName) {
        Intrinsics.j(propertyName, "propertyName");
        StyleManagerInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get " + propertyName + ": layer is not added to style yet.");
        }
        try {
            StylePropertyValue styleLayerProperty = delegate.getStyleLayerProperty(getLayerId(), propertyName);
            Intrinsics.i(styleLayerProperty, "it.getStyleLayerProperty(layerId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLayerProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleLayerProperty.getValue();
                Intrinsics.i(value, "this.value");
                T t6 = (T) TypeUtilsKt.unwrapToAny(value);
                Intrinsics.p(3, "T?");
                if (t6 instanceof Object) {
                    return t6;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Requested type ");
                Intrinsics.p(4, "T?");
                sb.append((Object) Object.class.getSimpleName());
                sb.append(" doesn't match ");
                sb.append((Object) t6.getClass().getSimpleName());
                throw new UnsupportedOperationException(sb.toString());
            }
            if (i7 == 2) {
                Value value2 = styleLayerProperty.getValue();
                Intrinsics.i(value2, "this.value");
                T t7 = (T) TypeUtilsKt.unwrapToStyleTransition(value2);
                Intrinsics.p(3, "T?");
                if (t7 instanceof Object) {
                    return t7;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Requested type ");
                Intrinsics.p(4, "T?");
                sb2.append((Object) Object.class.getSimpleName());
                sb2.append(" doesn't match ");
                sb2.append((Object) t7.getClass().getSimpleName());
                throw new IllegalArgumentException(sb2.toString());
            }
            if (i7 != 3) {
                if (i7 == 4) {
                    throw new IllegalArgumentException("Property is undefined");
                }
                throw new UnsupportedOperationException("parsing " + styleLayerProperty.getKind() + " is not supported yet");
            }
            Value value3 = styleLayerProperty.getValue();
            Intrinsics.i(value3, "this.value");
            T t8 = (T) TypeUtilsKt.unwrapToExpression(value3);
            Intrinsics.p(3, "T?");
            if (t8 instanceof Object) {
                return t8;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Requested type ");
            Intrinsics.p(4, "T?");
            sb3.append((Object) Object.class.getSimpleName());
            sb3.append(" doesn't match ");
            sb3.append((Object) t8.getClass().getSimpleName());
            throw new IllegalArgumentException(sb3.toString());
        } catch (RuntimeException e7) {
            Log.e(TAG, "Get layer property=" + propertyName + " for layerId=" + getLayerId() + " failed: " + ((Object) e7.getMessage()) + ". Value obtained: " + delegate.getStyleLayerProperty(getLayerId(), propertyName));
            return null;
        }
    }

    @NotNull
    public abstract String getType$extension_style_publicRelease();

    @Nullable
    public abstract Visibility getVisibility();

    @NotNull
    public abstract Layer maxZoom(double maxZoom);

    @NotNull
    public abstract Layer minZoom(double minZoom);

    public final void setAppliedLayerPropertiesValue$extension_style_publicRelease(@Nullable Value value) {
        this.appliedLayerPropertiesValue = value;
    }

    public final void setDelegate$extension_style_publicRelease(@Nullable StyleManagerInterface styleManagerInterface) {
        this.delegate = styleManagerInterface;
    }

    public final void setInternalSourceId$extension_style_publicRelease(@Nullable String str) {
        this.internalSourceId = str;
    }

    public final void setProperty$extension_style_publicRelease(@NotNull PropertyValue<?> property) {
        Intrinsics.j(property, "property");
        getLayerProperties().put(property.getPropertyName(), property);
        updateProperty(property);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        Collection<PropertyValue<?>> collectionValues = getLayerProperties().values();
        Intrinsics.i(collectionValues, "layerProperties.values");
        sb.append(CollectionsKt___CollectionsKt.p0(collectionValues, null, null, null, 0, null, new Function1<PropertyValue<?>, CharSequence>() { // from class: com.mapbox.maps.extension.style.layers.Layer.toString.1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final CharSequence invoke(@NotNull PropertyValue<?> propertyValue) {
                Intrinsics.j(propertyValue, "propertyValue");
                return propertyValue.getPropertyName() + " = " + propertyValue.getValue();
            }
        }, 31, null));
        sb.append("}]");
        return sb.toString();
    }

    @NotNull
    public abstract Layer visibility(@NotNull Visibility visibility);

    @Override // com.mapbox.maps.extension.style.StyleContract.StyleLayerExtension
    public void bindTo(@NotNull StyleInterface delegate, @Nullable LayerPosition position) {
        Intrinsics.j(delegate, "delegate");
        this.delegate = delegate;
        Value cachedLayerProperties$extension_style_publicRelease = this.appliedLayerPropertiesValue;
        if (cachedLayerProperties$extension_style_publicRelease == null) {
            cachedLayerProperties$extension_style_publicRelease = getCachedLayerProperties$extension_style_publicRelease();
        }
        Expected<String, None> expectedAddStyleLayer = delegate.addStyleLayer(cachedLayerProperties$extension_style_publicRelease, position);
        Intrinsics.i(expectedAddStyleLayer, "delegate.addStyleLayer(propertiesValue, position)");
        String error = expectedAddStyleLayer.getError();
        if (error != null) {
            throw new MapboxStyleException(Intrinsics.s("Add layer failed: ", error));
        }
        if (this.appliedLayerPropertiesValue != null) {
            Collection<PropertyValue<?>> collectionValues = getLayerProperties().values();
            Intrinsics.i(collectionValues, "layerProperties.values");
            ArrayList<PropertyValue> arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                PropertyValue propertyValue = (PropertyValue) obj;
                if (!Intrinsics.e(propertyValue.getPropertyName(), "id") && !Intrinsics.e(propertyValue.getPropertyName(), "type") && !Intrinsics.e(propertyValue.getPropertyName(), "source")) {
                    arrayList.add(obj);
                }
            }
            for (PropertyValue propertyValue2 : arrayList) {
                delegate.setStyleLayerProperty(getLayerId(), propertyValue2.getPropertyName(), propertyValue2.getValue());
            }
        }
    }
}
