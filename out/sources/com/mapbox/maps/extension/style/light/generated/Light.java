package com.mapbox.maps.extension.style.light.generated;

import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.UiThread;
import androidx.exifinterface.media.ExifInterface;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.StylePropertyValue;
import com.mapbox.maps.extension.style.StyleContract;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.properties.PropertyValue;
import com.mapbox.maps.extension.style.layers.properties.generated.Anchor;
import com.mapbox.maps.extension.style.light.LightPosition;
import com.mapbox.maps.extension.style.types.StyleTransition;
import com.mapbox.maps.extension.style.utils.ColorUtils;
import com.mapbox.maps.extension.style.utils.TypeUtilsKt;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 H2\u00020\u00012\u00020\u0002:\u0001HB\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\tH\u0016J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u00104\u001a\u0002052\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\tH\u0016J\u0012\u0010\f\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u0011H\u0016J\u0010\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0016\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u0017H\u0016J!\u0010\u0016\u001a\u00020\u00002\u0017\u00107\u001a\u0013\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020508¢\u0006\u0002\b:H\u0016J \u0010;\u001a\u0004\u0018\u0001H<\"\u0006\b\u0000\u0010<\u0018\u00012\u0006\u0010=\u001a\u00020\rH\u0082\b¢\u0006\u0002\u0010>J\u0012\u0010?\u001a\u0004\u0018\u00010\u00172\u0006\u0010@\u001a\u00020\rH\u0002J\u0010\u0010 \u001a\u00020\u00002\u0006\u0010 \u001a\u00020\tH\u0016J\u0010\u0010 \u001a\u00020\u00002\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010&\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u0017H\u0016J!\u0010&\u001a\u00020\u00002\u0017\u00107\u001a\u0013\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020508¢\u0006\u0002\b:H\u0016J\u0010\u0010(\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\tH\u0016J\u0010\u0010(\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)H\u0016J \u0010(\u001a\u00020\u00002\u0006\u0010A\u001a\u00020!2\u0006\u0010B\u001a\u00020!2\u0006\u0010C\u001a\u00020!H\u0016J\u0010\u0010.\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u0017H\u0016J!\u0010.\u001a\u00020\u00002\u0017\u00107\u001a\u0013\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020508¢\u0006\u0002\b:H\u0016J\u0014\u0010D\u001a\u0002052\n\u0010E\u001a\u0006\u0012\u0002\b\u000302H\u0002J\u0014\u0010F\u001a\u0002052\n\u0010G\u001a\u0006\u0012\u0002\b\u000302H\u0002R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00118G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000bR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0013\u0010 \u001a\u0004\u0018\u00010!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0013\u0010$\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b%\u0010\u000bR\u0013\u0010&\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\b'\u0010\u0019R\u0013\u0010(\u001a\u0004\u0018\u00010)8F¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0013\u0010,\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b-\u0010\u000bR\u0013\u0010.\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\b/\u0010\u0019R2\u00100\u001a&\u0012\u0004\u0012\u00020\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030201j\u0012\u0012\u0004\u0012\u00020\r\u0012\b\u0012\u0006\u0012\u0002\b\u000302`3X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/mapbox/maps/extension/style/light/generated/Light;", "Lcom/mapbox/maps/extension/style/light/generated/LightDslReceiver;", "Lcom/mapbox/maps/extension/style/StyleContract$StyleLightExtension;", "()V", "anchor", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Anchor;", "getAnchor", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/Anchor;", "anchorAsExpression", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "getAnchorAsExpression", "()Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "color", "", "getColor", "()Ljava/lang/String;", "colorAsColorInt", "", "getColorAsColorInt", "()Ljava/lang/Integer;", "colorAsExpression", "getColorAsExpression", "colorTransition", "Lcom/mapbox/maps/extension/style/types/StyleTransition;", "getColorTransition", "()Lcom/mapbox/maps/extension/style/types/StyleTransition;", "delegate", "Lcom/mapbox/maps/extension/style/StyleInterface;", "getDelegate$extension_style_publicRelease", "()Lcom/mapbox/maps/extension/style/StyleInterface;", "setDelegate$extension_style_publicRelease", "(Lcom/mapbox/maps/extension/style/StyleInterface;)V", "intensity", "", "getIntensity", "()Ljava/lang/Double;", "intensityAsExpression", "getIntensityAsExpression", "intensityTransition", "getIntensityTransition", "position", "Lcom/mapbox/maps/extension/style/light/LightPosition;", "getPosition", "()Lcom/mapbox/maps/extension/style/light/LightPosition;", "positionAsExpression", "getPositionAsExpression", "positionTransition", "getPositionTransition", "properties", "Ljava/util/HashMap;", "Lcom/mapbox/maps/extension/style/layers/properties/PropertyValue;", "Lkotlin/collections/HashMap;", "bindTo", "", "options", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/types/StyleTransition$Builder;", "Lkotlin/ExtensionFunctionType;", "getPropertyValue", ExifInterface.GPS_DIRECTION_TRUE, "propertyName", "(Ljava/lang/String;)Ljava/lang/Object;", "getTransitionProperty", "transitionName", "radialCoordinate", "azimuthalAngle", "polarAngle", "setProperty", "property", "updateProperty", "propertyValue", "Companion", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class Light implements LightDslReceiver, StyleContract.StyleLightExtension {

    @NotNull
    private static final String TAG = "Mbgl-Light";

    @Nullable
    private StyleInterface delegate;

    @NotNull
    private final HashMap<String, PropertyValue<?>> properties = new HashMap<>();

    private final /* synthetic */ <T> T getPropertyValue(String propertyName) {
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property " + propertyName + " failed: light is not added to style yet.");
        }
        try {
            StylePropertyValue styleLightProperty = delegate.getStyleLightProperty(propertyName);
            Intrinsics.i(styleLightProperty, "it.getStyleLightProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLightProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleLightProperty.getValue();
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
                Value value2 = styleLightProperty.getValue();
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
                throw new UnsupportedOperationException("parsing " + styleLightProperty.getKind() + " is not supported yet");
            }
            Value value3 = styleLightProperty.getValue();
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
            Log.e(TAG, Intrinsics.s("Get light property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleLightProperty(propertyName).toString());
            return null;
        }
    }

    private final StyleTransition getTransitionProperty(String transitionName) {
        StyleInterface styleInterface = this.delegate;
        if (styleInterface == null) {
            throw new MapboxStyleException("Get property " + transitionName + " failed: light is not added to style yet.");
        }
        try {
            Object contents = styleInterface.getStyleLightProperty(transitionName).getValue().getContents();
            if (contents == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.mapbox.bindgen.Value>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, com.mapbox.bindgen.Value> }");
            }
            HashMap map = (HashMap) contents;
            Value value = (Value) map.get("duration");
            Object contents2 = value == null ? null : value.getContents();
            if (contents2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
            }
            long jLongValue = ((Long) contents2).longValue();
            Value value2 = (Value) map.get("delay");
            Object contents3 = value2 == null ? null : value2.getContents();
            if (contents3 != null) {
                return new StyleTransition.Builder().delay(((Long) contents3).longValue()).duration(jLongValue).build();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
        } catch (RuntimeException e7) {
            Log.e(TAG, Intrinsics.s("Get light property failed: ", e7.getMessage()));
            Log.e(TAG, styleInterface.getStyleLightProperty(transitionName).toString());
            return null;
        }
    }

    private final void setProperty(PropertyValue<?> property) {
        this.properties.put(property.getPropertyName(), property);
        updateProperty(property);
    }

    private final void updateProperty(PropertyValue<?> propertyValue) {
        String error;
        StyleInterface styleInterface = this.delegate;
        Expected<String, None> styleLightProperty = styleInterface == null ? null : styleInterface.setStyleLightProperty(propertyValue.getPropertyName(), propertyValue.getValue());
        if (styleLightProperty != null && (error = styleLightProperty.getError()) != null) {
            throw new MapboxStyleException(Intrinsics.s("Set light property failed: ", error));
        }
    }

    @Override // com.mapbox.maps.extension.style.light.generated.LightDslReceiver
    @NotNull
    public Light anchor(@NotNull Anchor anchor) {
        Intrinsics.j(anchor, "anchor");
        setProperty(new PropertyValue<>("anchor", anchor));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.StyleContract.StyleLightExtension
    public void bindTo(@NotNull StyleInterface delegate) {
        Intrinsics.j(delegate, "delegate");
        this.delegate = delegate;
        HashMap map = new HashMap();
        for (Map.Entry<String, PropertyValue<?>> entry : this.properties.entrySet()) {
            map.put(entry.getKey(), entry.getValue().getValue());
        }
        Expected<String, None> styleLight = delegate.setStyleLight(new Value((HashMap<String, Value>) map));
        Intrinsics.i(styleLight, "delegate.setStyleLight(Value(lightParams))");
        String error = styleLight.getError();
        if (error != null) {
            throw new MapboxStyleException(Intrinsics.s("Set light failed: ", error));
        }
    }

    @Override // com.mapbox.maps.extension.style.light.generated.LightDslReceiver
    @NotNull
    public Light color(@ColorInt int color) {
        setProperty(new PropertyValue<>("color", ColorUtils.INSTANCE.colorIntToRgbaExpression(color)));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.light.generated.LightDslReceiver
    @NotNull
    public Light colorTransition(@NotNull StyleTransition options) {
        Intrinsics.j(options, "options");
        setProperty(new PropertyValue<>("color-transition", options));
        return this;
    }

    @Nullable
    public final Anchor getAnchor() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property anchor failed: light is not added to style yet.");
        }
        try {
            StylePropertyValue styleLightProperty = delegate.getStyleLightProperty("anchor");
            Intrinsics.i(styleLightProperty, "it.getStyleLightProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLightProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleLightProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleLightProperty.getValue();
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
                    throw new UnsupportedOperationException("parsing " + styleLightProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleLightProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e(TAG, Intrinsics.s("Get light property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleLightProperty("anchor").toString());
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
        return Anchor.valueOf(m.D(upperCase, '-', '_', false, 4, null));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:41:0x0103 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    @Nullable
    public final Expression getAnchorAsExpression() {
        Object objUnwrapToExpression;
        Expression expression;
        Anchor anchor;
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property anchor failed: light is not added to style yet.");
        }
        try {
            StylePropertyValue styleLightProperty = delegate.getStyleLightProperty("anchor");
            Intrinsics.i(styleLightProperty, "it.getStyleLightProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLightProperty.getKind().ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    Value value = styleLightProperty.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLightProperty.getKind() + " is not supported yet");
                    }
                    Value value2 = styleLightProperty.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToExpression = TypeUtilsKt.unwrapToExpression(value2);
                }
                expression = (Expression) objUnwrapToExpression;
                if (expression == null) {
                    return expression;
                }
                anchor = getAnchor();
                if (anchor == null) {
                    return null;
                }
                return Expression.INSTANCE.literal(anchor.getValue());
            }
            Value value3 = styleLightProperty.getValue();
            Intrinsics.i(value3, "this.value");
            objUnwrapToAny = TypeUtilsKt.unwrapToAny(value3);
            if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
            }
            objUnwrapToExpression = objUnwrapToAny;
        } catch (RuntimeException e7) {
            Log.e(TAG, Intrinsics.s("Get light property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleLightProperty("anchor").toString());
            objUnwrapToExpression = null;
        }
        expression = (Expression) objUnwrapToExpression;
        if (expression == null) {
            return expression;
        }
        anchor = getAnchor();
        if (anchor == null) {
            return null;
        }
        return Expression.INSTANCE.literal(anchor.getValue());
    }

    @Nullable
    public final String getColor() {
        Expression colorAsExpression = getColorAsExpression();
        if (colorAsExpression == null) {
            return null;
        }
        return ColorUtils.INSTANCE.rgbaExpressionToColorString(colorAsExpression);
    }

    @ColorInt
    @Nullable
    public final Integer getColorAsColorInt() {
        Expression colorAsExpression = getColorAsExpression();
        if (colorAsExpression == null) {
            return null;
        }
        return ColorUtils.INSTANCE.rgbaExpressionToColorInt(colorAsExpression);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fe A[RETURN] */
    @Nullable
    public final Expression getColorAsExpression() {
        Object objUnwrapToExpression;
        Expression expression;
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property color failed: light is not added to style yet.");
        }
        try {
            StylePropertyValue styleLightProperty = delegate.getStyleLightProperty("color");
            Intrinsics.i(styleLightProperty, "it.getStyleLightProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLightProperty.getKind().ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    Value value = styleLightProperty.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLightProperty.getKind() + " is not supported yet");
                    }
                    Value value2 = styleLightProperty.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToExpression = TypeUtilsKt.unwrapToExpression(value2);
                }
                expression = (Expression) objUnwrapToExpression;
                if (expression == null) {
                    return null;
                }
                return expression;
            }
            Value value3 = styleLightProperty.getValue();
            Intrinsics.i(value3, "this.value");
            objUnwrapToAny = TypeUtilsKt.unwrapToAny(value3);
            if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
            }
            objUnwrapToExpression = objUnwrapToAny;
        } catch (RuntimeException e7) {
            Log.e(TAG, Intrinsics.s("Get light property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleLightProperty("color").toString());
            objUnwrapToExpression = null;
        }
        expression = (Expression) objUnwrapToExpression;
        if (expression == null) {
            return null;
        }
        return expression;
    }

    @Nullable
    public final StyleTransition getColorTransition() {
        return getTransitionProperty("color-transition");
    }

    @Nullable
    /* JADX INFO: renamed from: getDelegate$extension_style_publicRelease, reason: from getter */
    public final StyleInterface getDelegate() {
        return this.delegate;
    }

    @Nullable
    public final Double getIntensity() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property intensity failed: light is not added to style yet.");
        }
        try {
            StylePropertyValue styleLightProperty = delegate.getStyleLightProperty("intensity");
            Intrinsics.i(styleLightProperty, "it.getStyleLightProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLightProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleLightProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleLightProperty.getValue();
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
                    throw new UnsupportedOperationException("parsing " + styleLightProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleLightProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e(TAG, Intrinsics.s("Get light property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleLightProperty("intensity").toString());
            objUnwrapToAny = null;
        }
        return (Double) objUnwrapToAny;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:41:0x0103 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    @Nullable
    public final Expression getIntensityAsExpression() {
        Object objUnwrapToExpression;
        Expression expression;
        Double intensity;
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property intensity failed: light is not added to style yet.");
        }
        try {
            StylePropertyValue styleLightProperty = delegate.getStyleLightProperty("intensity");
            Intrinsics.i(styleLightProperty, "it.getStyleLightProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLightProperty.getKind().ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    Value value = styleLightProperty.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLightProperty.getKind() + " is not supported yet");
                    }
                    Value value2 = styleLightProperty.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToExpression = TypeUtilsKt.unwrapToExpression(value2);
                }
                expression = (Expression) objUnwrapToExpression;
                if (expression == null) {
                    return expression;
                }
                intensity = getIntensity();
                if (intensity == null) {
                    return null;
                }
                return Expression.INSTANCE.literal(intensity.doubleValue());
            }
            Value value3 = styleLightProperty.getValue();
            Intrinsics.i(value3, "this.value");
            objUnwrapToAny = TypeUtilsKt.unwrapToAny(value3);
            if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
            }
            objUnwrapToExpression = objUnwrapToAny;
        } catch (RuntimeException e7) {
            Log.e(TAG, Intrinsics.s("Get light property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleLightProperty("intensity").toString());
            objUnwrapToExpression = null;
        }
        expression = (Expression) objUnwrapToExpression;
        if (expression == null) {
            return expression;
        }
        intensity = getIntensity();
        if (intensity == null) {
            return null;
        }
        return Expression.INSTANCE.literal(intensity.doubleValue());
    }

    @Nullable
    public final StyleTransition getIntensityTransition() {
        return getTransitionProperty("intensity-transition");
    }

    @Nullable
    public final LightPosition getPosition() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property position failed: light is not added to style yet.");
        }
        try {
            StylePropertyValue styleLightProperty = delegate.getStyleLightProperty("position");
            Intrinsics.i(styleLightProperty, "it.getStyleLightProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLightProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleLightProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleLightProperty.getValue();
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
                    throw new UnsupportedOperationException("parsing " + styleLightProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleLightProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e(TAG, Intrinsics.s("Get light property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleLightProperty("position").toString());
            objUnwrapToAny = null;
        }
        List<Double> list = (List) objUnwrapToAny;
        if (list == null) {
            return null;
        }
        return LightPosition.INSTANCE.fromList(list);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:41:0x0103 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    @Nullable
    public final Expression getPositionAsExpression() {
        Object objUnwrapToExpression;
        Expression expression;
        LightPosition position;
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property position failed: light is not added to style yet.");
        }
        try {
            StylePropertyValue styleLightProperty = delegate.getStyleLightProperty("position");
            Intrinsics.i(styleLightProperty, "it.getStyleLightProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleLightProperty.getKind().ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    Value value = styleLightProperty.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleLightProperty.getKind() + " is not supported yet");
                    }
                    Value value2 = styleLightProperty.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToExpression = TypeUtilsKt.unwrapToExpression(value2);
                }
                expression = (Expression) objUnwrapToExpression;
                if (expression == null) {
                    return expression;
                }
                position = getPosition();
                if (position == null) {
                    return null;
                }
                return Expression.INSTANCE.literal$extension_style_publicRelease(position.toList());
            }
            Value value3 = styleLightProperty.getValue();
            Intrinsics.i(value3, "this.value");
            objUnwrapToAny = TypeUtilsKt.unwrapToAny(value3);
            if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
            }
            objUnwrapToExpression = objUnwrapToAny;
        } catch (RuntimeException e7) {
            Log.e(TAG, Intrinsics.s("Get light property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleLightProperty("position").toString());
            objUnwrapToExpression = null;
        }
        expression = (Expression) objUnwrapToExpression;
        if (expression == null) {
            return expression;
        }
        position = getPosition();
        if (position == null) {
            return null;
        }
        return Expression.INSTANCE.literal$extension_style_publicRelease(position.toList());
    }

    @Nullable
    public final StyleTransition getPositionTransition() {
        return getTransitionProperty("position-transition");
    }

    @Override // com.mapbox.maps.extension.style.light.generated.LightDslReceiver
    @NotNull
    public Light intensity(double intensity) {
        setProperty(new PropertyValue<>("intensity", Double.valueOf(intensity)));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.light.generated.LightDslReceiver
    @NotNull
    public Light intensityTransition(@NotNull StyleTransition options) {
        Intrinsics.j(options, "options");
        setProperty(new PropertyValue<>("intensity-transition", options));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.light.generated.LightDslReceiver
    @NotNull
    public Light position(double radialCoordinate, double azimuthalAngle, double polarAngle) {
        position(new LightPosition(radialCoordinate, azimuthalAngle, polarAngle));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.light.generated.LightDslReceiver
    @NotNull
    public Light positionTransition(@NotNull StyleTransition options) {
        Intrinsics.j(options, "options");
        setProperty(new PropertyValue<>("position-transition", options));
        return this;
    }

    public final void setDelegate$extension_style_publicRelease(@Nullable StyleInterface styleInterface) {
        this.delegate = styleInterface;
    }

    @Override // com.mapbox.maps.extension.style.light.generated.LightDslReceiver
    @NotNull
    public Light anchor(@NotNull Expression anchor) {
        Intrinsics.j(anchor, "anchor");
        setProperty(new PropertyValue<>("anchor", anchor));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.light.generated.LightDslReceiver
    @NotNull
    public Light intensity(@NotNull Expression intensity) {
        Intrinsics.j(intensity, "intensity");
        setProperty(new PropertyValue<>("intensity", intensity));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.light.generated.LightDslReceiver
    @NotNull
    public Light position(@NotNull LightPosition position) {
        Intrinsics.j(position, "position");
        setProperty(new PropertyValue<>("position", position));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.light.generated.LightDslReceiver
    @NotNull
    public Light color(@NotNull String color) {
        Intrinsics.j(color, "color");
        setProperty(new PropertyValue<>("color", color));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.light.generated.LightDslReceiver
    @NotNull
    public Light colorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block) {
        Intrinsics.j(block, "block");
        StyleTransition.Builder builder = new StyleTransition.Builder();
        block.invoke(builder);
        colorTransition(builder.build());
        return this;
    }

    @Override // com.mapbox.maps.extension.style.light.generated.LightDslReceiver
    @NotNull
    public Light intensityTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block) {
        Intrinsics.j(block, "block");
        StyleTransition.Builder builder = new StyleTransition.Builder();
        block.invoke(builder);
        intensityTransition(builder.build());
        return this;
    }

    @Override // com.mapbox.maps.extension.style.light.generated.LightDslReceiver
    @NotNull
    public Light position(@NotNull Expression position) {
        Intrinsics.j(position, "position");
        setProperty(new PropertyValue<>("position", position));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.light.generated.LightDslReceiver
    @NotNull
    public Light positionTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block) {
        Intrinsics.j(block, "block");
        StyleTransition.Builder builder = new StyleTransition.Builder();
        block.invoke(builder);
        positionTransition(builder.build());
        return this;
    }

    @Override // com.mapbox.maps.extension.style.light.generated.LightDslReceiver
    @NotNull
    public Light color(@NotNull Expression color) {
        Intrinsics.j(color, "color");
        setProperty(new PropertyValue<>("color", color));
        return this;
    }
}
