package com.mapbox.maps.extension.style.sources;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.StylePropertyValue;
import com.mapbox.maps.extension.style.StyleContract;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.extension.style.layers.properties.PropertyValue;
import com.mapbox.maps.extension.style.utils.TypeUtilsKt;
import com.mapbox.search.result.SearchAddress;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\b&\u0018\u0000 ,2\u00020\u0001:\u0001,B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\"\u0010\u001c\u001a\u0004\u0018\u0001H\u001d\"\u0006\b\u0000\u0010\u001d\u0018\u00012\u0006\u0010\u001e\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0003H ¢\u0006\u0002\b\"J#\u0010#\u001a\u00020\u00192\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\u000f2\b\b\u0002\u0010%\u001a\u00020&H\u0000¢\u0006\u0002\b'J\u0019\u0010(\u001a\u00020\u00192\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0000¢\u0006\u0002\b)J\b\u0010*\u001a\u00020\u0003H\u0016J\u001e\u0010+\u001a\u00020\u00192\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\u000f2\b\b\u0002\u0010%\u001a\u00020&H\u0002R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR?\u0010\r\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000ej\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f`\u00108@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R?\u0010\u0015\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000ej\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f`\u00108@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0016\u0010\u0012¨\u0006-"}, d2 = {"Lcom/mapbox/maps/extension/style/sources/Source;", "Lcom/mapbox/maps/extension/style/StyleContract$StyleSourceExtension;", "sourceId", "", "(Ljava/lang/String;)V", "delegate", "Lcom/mapbox/maps/extension/style/StyleInterface;", "getDelegate$extension_style_publicRelease", "()Lcom/mapbox/maps/extension/style/StyleInterface;", "setDelegate$extension_style_publicRelease", "(Lcom/mapbox/maps/extension/style/StyleInterface;)V", "getSourceId", "()Ljava/lang/String;", "sourceProperties", "Ljava/util/HashMap;", "Lcom/mapbox/maps/extension/style/layers/properties/PropertyValue;", "Lkotlin/collections/HashMap;", "getSourceProperties$extension_style_publicRelease", "()Ljava/util/HashMap;", "sourceProperties$delegate", "Lkotlin/Lazy;", "volatileSourceProperties", "getVolatileSourceProperties$extension_style_publicRelease", "volatileSourceProperties$delegate", "bindTo", "", "getCachedSourceProperties", "Lcom/mapbox/bindgen/Value;", "getPropertyValue", ExifInterface.GPS_DIRECTION_TRUE, "propertyName", "getPropertyValue$extension_style_publicRelease", "(Ljava/lang/String;)Ljava/lang/Object;", "getType", "getType$extension_style_publicRelease", "setProperty", "property", "throwRuntimeException", "", "setProperty$extension_style_publicRelease", "setVolatileProperty", "setVolatileProperty$extension_style_publicRelease", "toString", "updateProperty", "Companion", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class Source implements StyleContract.StyleSourceExtension {

    @NotNull
    private static final String TAG = "Mbgl-Source";

    @Nullable
    private StyleInterface delegate;

    @NotNull
    private final String sourceId;

    /* JADX INFO: renamed from: sourceProperties$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sourceProperties;

    /* JADX INFO: renamed from: volatileSourceProperties$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy volatileSourceProperties;

    public Source(@NotNull String sourceId) {
        Intrinsics.j(sourceId, "sourceId");
        this.sourceId = sourceId;
        this.sourceProperties = LazyKt__LazyJVMKt.b(new Function0<HashMap<String, PropertyValue<?>>>() { // from class: com.mapbox.maps.extension.style.sources.Source$sourceProperties$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final HashMap<String, PropertyValue<?>> invoke() {
                HashMap<String, PropertyValue<?>> map = new HashMap<>();
                map.put("type", new PropertyValue<>("type", this.this$0.getType$extension_style_publicRelease()));
                return map;
            }
        });
        this.volatileSourceProperties = LazyKt__LazyJVMKt.b(new Function0<HashMap<String, PropertyValue<?>>>() { // from class: com.mapbox.maps.extension.style.sources.Source$volatileSourceProperties$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final HashMap<String, PropertyValue<?>> invoke() {
                return new HashMap<>();
            }
        });
    }

    private final Value getCachedSourceProperties() {
        HashMap map = new HashMap();
        Collection<PropertyValue<?>> collectionValues = getSourceProperties$extension_style_publicRelease().values();
        Intrinsics.i(collectionValues, "sourceProperties.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            PropertyValue propertyValue = (PropertyValue) it.next();
            map.put(propertyValue.getPropertyName(), propertyValue.getValue());
        }
        return new Value((HashMap<String, Value>) map);
    }

    public static /* synthetic */ void setProperty$extension_style_publicRelease$default(Source source, PropertyValue propertyValue, boolean z6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setProperty");
        }
        if ((i7 & 2) != 0) {
            z6 = true;
        }
        source.setProperty$extension_style_publicRelease(propertyValue, z6);
    }

    private final void updateProperty(PropertyValue<?> property, boolean throwRuntimeException) {
        StyleInterface styleInterface = this.delegate;
        if (styleInterface == null) {
            return;
        }
        try {
            Expected<String, None> styleSourceProperty = styleInterface.setStyleSourceProperty(getSourceId(), property.getPropertyName(), property.getValue());
            Intrinsics.i(styleSourceProperty, "styleDelegate.setStyleSo… property.value\n        )");
            String error = styleSourceProperty.getError();
            if (error == null) {
                return;
            }
            String str = "Set source property \"" + property.getPropertyName() + "\" failed:\nError: " + error + "\nValue set: " + property.getValue();
            if (throwRuntimeException) {
                throw new MapboxStyleException(str);
            }
            MapboxLogger.logE(TAG, str);
            Unit unit = Unit.f48771a;
        } catch (IllegalStateException e7) {
            if (throwRuntimeException) {
                throw e7;
            }
            String message = e7.getMessage();
            if (message == null) {
                message = "";
            }
            MapboxLogger.logE(TAG, message);
            Unit unit2 = Unit.f48771a;
        }
    }

    static /* synthetic */ void updateProperty$default(Source source, PropertyValue propertyValue, boolean z6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateProperty");
        }
        if ((i7 & 2) != 0) {
            z6 = true;
        }
        source.updateProperty(propertyValue, z6);
    }

    @Override // com.mapbox.maps.extension.style.StyleContract.StyleSourceExtension
    public void bindTo(@NotNull StyleInterface delegate) {
        Intrinsics.j(delegate, "delegate");
        this.delegate = delegate;
        Expected<String, None> expectedAddStyleSource = delegate.addStyleSource(this.sourceId, getCachedSourceProperties());
        Intrinsics.i(expectedAddStyleSource, "delegate.addStyleSource(…CachedSourceProperties())");
        String error = expectedAddStyleSource.getError();
        if (error != null) {
            Log.e(TAG, getCachedSourceProperties().toString());
            throw new MapboxStyleException(Intrinsics.s("Add source failed: ", error));
        }
        Iterator<Map.Entry<String, PropertyValue<?>>> it = getVolatileSourceProperties$extension_style_publicRelease().entrySet().iterator();
        while (it.hasNext()) {
            updateProperty$default(this, it.next().getValue(), false, 2, null);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: getDelegate$extension_style_publicRelease, reason: from getter */
    public final StyleInterface getDelegate() {
        return this.delegate;
    }

    public final /* synthetic */ <T> T getPropertyValue$extension_style_publicRelease(String propertyName) {
        Intrinsics.j(propertyName, "propertyName");
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Couldn't get " + propertyName + ": source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate.getStyleSourceProperty(getSourceId(), propertyName);
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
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
                Value value2 = styleSourceProperty.getValue();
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
                throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
            }
            Value value3 = styleSourceProperty.getValue();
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
            Log.e(TAG, "Get source property " + propertyName + " failed: " + ((Object) e7.getMessage()));
            Log.e(TAG, Intrinsics.s("Value returned: ", delegate.getStyleSourceProperty(getSourceId(), propertyName)));
            return null;
        }
    }

    @NotNull
    public final String getSourceId() {
        return this.sourceId;
    }

    @NotNull
    public final HashMap<String, PropertyValue<?>> getSourceProperties$extension_style_publicRelease() {
        return (HashMap) this.sourceProperties.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @NotNull
    public abstract String getType$extension_style_publicRelease();

    @NotNull
    public final HashMap<String, PropertyValue<?>> getVolatileSourceProperties$extension_style_publicRelease() {
        return (HashMap) this.volatileSourceProperties.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    public final void setDelegate$extension_style_publicRelease(@Nullable StyleInterface styleInterface) {
        this.delegate = styleInterface;
    }

    public final void setProperty$extension_style_publicRelease(@NotNull PropertyValue<?> property, boolean throwRuntimeException) {
        Intrinsics.j(property, "property");
        getSourceProperties$extension_style_publicRelease().put(property.getPropertyName(), property);
        updateProperty(property, throwRuntimeException);
    }

    public final void setVolatileProperty$extension_style_publicRelease(@NotNull PropertyValue<?> property) {
        Intrinsics.j(property, "property");
        getVolatileSourceProperties$extension_style_publicRelease().put(property.getPropertyName(), property);
        updateProperty$default(this, property, false, 2, null);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[sourceId = ");
        sb.append(this.sourceId);
        sb.append(SearchAddress.SEPARATOR);
        Collection<PropertyValue<?>> collectionValues = getSourceProperties$extension_style_publicRelease().values();
        Intrinsics.i(collectionValues, "sourceProperties.values");
        sb.append(CollectionsKt___CollectionsKt.p0(collectionValues, null, null, null, 0, null, new Function1<PropertyValue<?>, CharSequence>() { // from class: com.mapbox.maps.extension.style.sources.Source.toString.1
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
}
