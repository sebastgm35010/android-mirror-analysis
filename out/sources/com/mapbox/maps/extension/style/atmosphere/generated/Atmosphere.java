package com.mapbox.maps.extension.style.atmosphere.generated;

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
import com.mapbox.maps.extension.style.types.StyleTransition;
import com.mapbox.maps.extension.style.utils.ColorUtils;
import com.mapbox.maps.extension.style.utils.TypeUtilsKt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0001UB\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010D\u001a\u00020E2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\rH\u0016J\u0012\u0010\u0004\u001a\u00020\u00002\b\b\u0001\u0010\u0004\u001a\u00020\tH\u0016J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0010\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\u0011H\u0016J!\u0010\u0010\u001a\u00020\u00002\u0017\u0010G\u001a\u0013\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020E0H¢\u0006\u0002\bJH\u0016J \u0010K\u001a\u0004\u0018\u0001HL\"\u0006\b\u0000\u0010L\u0018\u00012\u0006\u0010M\u001a\u00020\u0005H\u0082\b¢\u0006\u0002\u0010NJ\u0012\u0010O\u001a\u0004\u0018\u00010\u00112\u0006\u0010P\u001a\u00020\u0005H\u0002J\u0010\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\rH\u0016J\u0012\u0010\u001a\u001a\u00020\u00002\b\b\u0001\u0010\u001a\u001a\u00020\tH\u0016J\u0010\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0005H\u0016J\u0010\u0010 \u001a\u00020\u00002\u0006\u0010F\u001a\u00020\u0011H\u0016J!\u0010 \u001a\u00020\u00002\u0017\u0010G\u001a\u0013\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020E0H¢\u0006\u0002\bJH\u0016J\u0010\u0010\"\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\rH\u0016J\u0010\u0010\"\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#H\u0016J\u0010\u0010(\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\u0011H\u0016J!\u0010(\u001a\u00020\u00002\u0017\u0010G\u001a\u0013\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020E0H¢\u0006\u0002\bJH\u0016J\u0010\u0010.\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\rH\u0016J\u0016\u0010.\u001a\u00020\u00002\f\u0010.\u001a\b\u0012\u0004\u0012\u00020#0/H\u0016J\u0010\u00104\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\u0011H\u0016J!\u00104\u001a\u00020\u00002\u0017\u0010G\u001a\u0013\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020E0H¢\u0006\u0002\bJH\u0016J\u0014\u0010Q\u001a\u00020E2\n\u0010R\u001a\u0006\u0012\u0002\b\u00030,H\u0002J\u0010\u00106\u001a\u00020\u00002\u0006\u00106\u001a\u00020\rH\u0016J\u0012\u00106\u001a\u00020\u00002\b\b\u0001\u00106\u001a\u00020\tH\u0016J\u0010\u00106\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u0005H\u0016J\u0010\u0010<\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\u0011H\u0016J!\u0010<\u001a\u00020\u00002\u0017\u0010G\u001a\u0013\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020E0H¢\u0006\u0002\bJH\u0016J\u0010\u0010>\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\rH\u0016J\u0010\u0010>\u001a\u00020\u00002\u0006\u0010>\u001a\u00020#H\u0016J\u0010\u0010B\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\u0011H\u0016J!\u0010B\u001a\u00020\u00002\u0017\u0010G\u001a\u0013\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020E0H¢\u0006\u0002\bJH\u0016J\u0014\u0010S\u001a\u00020E2\n\u0010T\u001a\u0006\u0012\u0002\b\u00030,H\u0002R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t8G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0007R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\t8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000bR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000fR\u0013\u0010 \u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b!\u0010\u0013R\u0013\u0010\"\u001a\u0004\u0018\u00010#8F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0013\u0010&\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b'\u0010\u000fR\u0013\u0010(\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b)\u0010\u0013R2\u0010*\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030,0+j\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030,`-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010.\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010/8F¢\u0006\u0006\u001a\u0004\b0\u00101R\u0013\u00102\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b3\u0010\u000fR\u0013\u00104\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b5\u0010\u0013R\u0013\u00106\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b7\u0010\u0007R\u0013\u00108\u001a\u0004\u0018\u00010\t8G¢\u0006\u0006\u001a\u0004\b9\u0010\u000bR\u0013\u0010:\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b;\u0010\u000fR\u0013\u0010<\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b=\u0010\u0013R\u0013\u0010>\u001a\u0004\u0018\u00010#8F¢\u0006\u0006\u001a\u0004\b?\u0010%R\u0013\u0010@\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\bA\u0010\u000fR\u0013\u0010B\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\bC\u0010\u0013¨\u0006V"}, d2 = {"Lcom/mapbox/maps/extension/style/atmosphere/generated/Atmosphere;", "Lcom/mapbox/maps/extension/style/atmosphere/generated/AtmosphereDslReceiver;", "Lcom/mapbox/maps/extension/style/StyleContract$StyleAtmosphereExtension;", "()V", "color", "", "getColor", "()Ljava/lang/String;", "colorAsColorInt", "", "getColorAsColorInt", "()Ljava/lang/Integer;", "colorAsExpression", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "getColorAsExpression", "()Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "colorTransition", "Lcom/mapbox/maps/extension/style/types/StyleTransition;", "getColorTransition", "()Lcom/mapbox/maps/extension/style/types/StyleTransition;", "delegate", "Lcom/mapbox/maps/extension/style/StyleInterface;", "getDelegate$extension_style_publicRelease", "()Lcom/mapbox/maps/extension/style/StyleInterface;", "setDelegate$extension_style_publicRelease", "(Lcom/mapbox/maps/extension/style/StyleInterface;)V", "highColor", "getHighColor", "highColorAsColorInt", "getHighColorAsColorInt", "highColorAsExpression", "getHighColorAsExpression", "highColorTransition", "getHighColorTransition", "horizonBlend", "", "getHorizonBlend", "()Ljava/lang/Double;", "horizonBlendAsExpression", "getHorizonBlendAsExpression", "horizonBlendTransition", "getHorizonBlendTransition", "properties", "Ljava/util/HashMap;", "Lcom/mapbox/maps/extension/style/layers/properties/PropertyValue;", "Lkotlin/collections/HashMap;", "range", "", "getRange", "()Ljava/util/List;", "rangeAsExpression", "getRangeAsExpression", "rangeTransition", "getRangeTransition", "spaceColor", "getSpaceColor", "spaceColorAsColorInt", "getSpaceColorAsColorInt", "spaceColorAsExpression", "getSpaceColorAsExpression", "spaceColorTransition", "getSpaceColorTransition", "starIntensity", "getStarIntensity", "starIntensityAsExpression", "getStarIntensityAsExpression", "starIntensityTransition", "getStarIntensityTransition", "bindTo", "", "options", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/types/StyleTransition$Builder;", "Lkotlin/ExtensionFunctionType;", "getPropertyValue", ExifInterface.GPS_DIRECTION_TRUE, "propertyName", "(Ljava/lang/String;)Ljava/lang/Object;", "getTransitionProperty", "transitionName", "setProperty", "property", "updateProperty", "propertyValue", "Companion", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class Atmosphere implements AtmosphereDslReceiver, StyleContract.StyleAtmosphereExtension {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String TAG = "Mbgl-Atmosphere";

    @Nullable
    private StyleInterface delegate;

    @NotNull
    private final HashMap<String, PropertyValue<?>> properties = new HashMap<>();

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/maps/extension/style/atmosphere/generated/Atmosphere$Companion;", "", "()V", "TAG", "", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final /* synthetic */ <T> T getPropertyValue(String propertyName) {
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property " + propertyName + " failed: atmosphere is not added to style yet.");
        }
        try {
            StylePropertyValue styleAtmosphereProperty = delegate.getStyleAtmosphereProperty(propertyName);
            Intrinsics.i(styleAtmosphereProperty, "it.getStyleAtmosphereProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleAtmosphereProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleAtmosphereProperty.getValue();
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
                Value value2 = styleAtmosphereProperty.getValue();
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
                throw new UnsupportedOperationException("parsing " + styleAtmosphereProperty.getKind() + " is not supported yet");
            }
            Value value3 = styleAtmosphereProperty.getValue();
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
            Log.e(TAG, Intrinsics.s("Get atmosphere property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleAtmosphereProperty(propertyName).toString());
            return null;
        }
    }

    private final StyleTransition getTransitionProperty(String transitionName) {
        StyleInterface styleInterface = this.delegate;
        if (styleInterface == null) {
            throw new MapboxStyleException("Get property " + transitionName + " failed: atmosphere is not added to style yet.");
        }
        try {
            Object contents = styleInterface.getStyleAtmosphereProperty(transitionName).getValue().getContents();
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
            Log.e(TAG, Intrinsics.s("Get atmosphere property failed: ", e7.getMessage()));
            Log.e(TAG, styleInterface.getStyleAtmosphereProperty(transitionName).toString());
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
        Expected<String, None> styleAtmosphereProperty = styleInterface == null ? null : styleInterface.setStyleAtmosphereProperty(propertyValue.getPropertyName(), propertyValue.getValue());
        if (styleAtmosphereProperty != null && (error = styleAtmosphereProperty.getError()) != null) {
            throw new MapboxStyleException(Intrinsics.s("Set atmosphere property failed: ", error));
        }
    }

    @Override // com.mapbox.maps.extension.style.StyleContract.StyleAtmosphereExtension
    public void bindTo(@NotNull StyleInterface delegate) {
        Intrinsics.j(delegate, "delegate");
        this.delegate = delegate;
        HashMap map = new HashMap();
        for (Map.Entry<String, PropertyValue<?>> entry : this.properties.entrySet()) {
            map.put(entry.getKey(), entry.getValue().getValue());
        }
        Expected<String, None> styleAtmosphere = delegate.setStyleAtmosphere(new Value((HashMap<String, Value>) map));
        Intrinsics.i(styleAtmosphere, "delegate.setStyleAtmosph…(Value(atmosphereParams))");
        String error = styleAtmosphere.getError();
        if (error != null) {
            throw new MapboxStyleException(Intrinsics.s("Set atmosphere failed: ", error));
        }
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere color(@ColorInt int color) {
        setProperty(new PropertyValue<>("color", ColorUtils.INSTANCE.colorIntToRgbaExpression(color)));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere colorTransition(@NotNull StyleTransition options) {
        Intrinsics.j(options, "options");
        setProperty(new PropertyValue<>("color-transition", options));
        return this;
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
            throw new MapboxStyleException("Get property color failed: atmosphere is not added to style yet.");
        }
        try {
            StylePropertyValue styleAtmosphereProperty = delegate.getStyleAtmosphereProperty("color");
            Intrinsics.i(styleAtmosphereProperty, "it.getStyleAtmosphereProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleAtmosphereProperty.getKind().ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    Value value = styleAtmosphereProperty.getValue();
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
                        throw new UnsupportedOperationException("parsing " + styleAtmosphereProperty.getKind() + " is not supported yet");
                    }
                    Value value2 = styleAtmosphereProperty.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToExpression = TypeUtilsKt.unwrapToExpression(value2);
                }
                expression = (Expression) objUnwrapToExpression;
                if (expression == null) {
                    return null;
                }
                return expression;
            }
            Value value3 = styleAtmosphereProperty.getValue();
            Intrinsics.i(value3, "this.value");
            objUnwrapToAny = TypeUtilsKt.unwrapToAny(value3);
            if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
            }
            objUnwrapToExpression = objUnwrapToAny;
        } catch (RuntimeException e7) {
            Log.e(TAG, Intrinsics.s("Get atmosphere property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleAtmosphereProperty("color").toString());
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
    public final String getHighColor() {
        Expression highColorAsExpression = getHighColorAsExpression();
        if (highColorAsExpression == null) {
            return null;
        }
        return ColorUtils.INSTANCE.rgbaExpressionToColorString(highColorAsExpression);
    }

    @ColorInt
    @Nullable
    public final Integer getHighColorAsColorInt() {
        Expression highColorAsExpression = getHighColorAsExpression();
        if (highColorAsExpression == null) {
            return null;
        }
        return ColorUtils.INSTANCE.rgbaExpressionToColorInt(highColorAsExpression);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fe A[RETURN] */
    @Nullable
    public final Expression getHighColorAsExpression() {
        Object objUnwrapToExpression;
        Expression expression;
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property high-color failed: atmosphere is not added to style yet.");
        }
        try {
            StylePropertyValue styleAtmosphereProperty = delegate.getStyleAtmosphereProperty("high-color");
            Intrinsics.i(styleAtmosphereProperty, "it.getStyleAtmosphereProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleAtmosphereProperty.getKind().ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    Value value = styleAtmosphereProperty.getValue();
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
                        throw new UnsupportedOperationException("parsing " + styleAtmosphereProperty.getKind() + " is not supported yet");
                    }
                    Value value2 = styleAtmosphereProperty.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToExpression = TypeUtilsKt.unwrapToExpression(value2);
                }
                expression = (Expression) objUnwrapToExpression;
                if (expression == null) {
                    return null;
                }
                return expression;
            }
            Value value3 = styleAtmosphereProperty.getValue();
            Intrinsics.i(value3, "this.value");
            objUnwrapToAny = TypeUtilsKt.unwrapToAny(value3);
            if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
            }
            objUnwrapToExpression = objUnwrapToAny;
        } catch (RuntimeException e7) {
            Log.e(TAG, Intrinsics.s("Get atmosphere property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleAtmosphereProperty("high-color").toString());
            objUnwrapToExpression = null;
        }
        expression = (Expression) objUnwrapToExpression;
        if (expression == null) {
            return null;
        }
        return expression;
    }

    @Nullable
    public final StyleTransition getHighColorTransition() {
        return getTransitionProperty("high-color-transition");
    }

    @Nullable
    public final Double getHorizonBlend() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property horizon-blend failed: atmosphere is not added to style yet.");
        }
        try {
            StylePropertyValue styleAtmosphereProperty = delegate.getStyleAtmosphereProperty("horizon-blend");
            Intrinsics.i(styleAtmosphereProperty, "it.getStyleAtmosphereProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleAtmosphereProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleAtmosphereProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleAtmosphereProperty.getValue();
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
                    throw new UnsupportedOperationException("parsing " + styleAtmosphereProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleAtmosphereProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e(TAG, Intrinsics.s("Get atmosphere property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleAtmosphereProperty("horizon-blend").toString());
            objUnwrapToAny = null;
        }
        return (Double) objUnwrapToAny;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:41:0x0103 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    @Nullable
    public final Expression getHorizonBlendAsExpression() {
        Object objUnwrapToExpression;
        Expression expression;
        Double horizonBlend;
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property horizon-blend failed: atmosphere is not added to style yet.");
        }
        try {
            StylePropertyValue styleAtmosphereProperty = delegate.getStyleAtmosphereProperty("horizon-blend");
            Intrinsics.i(styleAtmosphereProperty, "it.getStyleAtmosphereProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleAtmosphereProperty.getKind().ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    Value value = styleAtmosphereProperty.getValue();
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
                        throw new UnsupportedOperationException("parsing " + styleAtmosphereProperty.getKind() + " is not supported yet");
                    }
                    Value value2 = styleAtmosphereProperty.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToExpression = TypeUtilsKt.unwrapToExpression(value2);
                }
                expression = (Expression) objUnwrapToExpression;
                if (expression == null) {
                    return expression;
                }
                horizonBlend = getHorizonBlend();
                if (horizonBlend == null) {
                    return null;
                }
                return Expression.INSTANCE.literal(horizonBlend.doubleValue());
            }
            Value value3 = styleAtmosphereProperty.getValue();
            Intrinsics.i(value3, "this.value");
            objUnwrapToAny = TypeUtilsKt.unwrapToAny(value3);
            if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
            }
            objUnwrapToExpression = objUnwrapToAny;
        } catch (RuntimeException e7) {
            Log.e(TAG, Intrinsics.s("Get atmosphere property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleAtmosphereProperty("horizon-blend").toString());
            objUnwrapToExpression = null;
        }
        expression = (Expression) objUnwrapToExpression;
        if (expression == null) {
            return expression;
        }
        horizonBlend = getHorizonBlend();
        if (horizonBlend == null) {
            return null;
        }
        return Expression.INSTANCE.literal(horizonBlend.doubleValue());
    }

    @Nullable
    public final StyleTransition getHorizonBlendTransition() {
        return getTransitionProperty("horizon-blend-transition");
    }

    @Nullable
    public final List<Double> getRange() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property range failed: atmosphere is not added to style yet.");
        }
        try {
            StylePropertyValue styleAtmosphereProperty = delegate.getStyleAtmosphereProperty("range");
            Intrinsics.i(styleAtmosphereProperty, "it.getStyleAtmosphereProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleAtmosphereProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleAtmosphereProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleAtmosphereProperty.getValue();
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
                    throw new UnsupportedOperationException("parsing " + styleAtmosphereProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleAtmosphereProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof List)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) List.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e(TAG, Intrinsics.s("Get atmosphere property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleAtmosphereProperty("range").toString());
            objUnwrapToAny = null;
        }
        return (List) objUnwrapToAny;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:41:0x0103 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    @Nullable
    public final Expression getRangeAsExpression() {
        Object objUnwrapToExpression;
        Expression expression;
        List<Double> range;
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property range failed: atmosphere is not added to style yet.");
        }
        try {
            StylePropertyValue styleAtmosphereProperty = delegate.getStyleAtmosphereProperty("range");
            Intrinsics.i(styleAtmosphereProperty, "it.getStyleAtmosphereProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleAtmosphereProperty.getKind().ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    Value value = styleAtmosphereProperty.getValue();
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
                        throw new UnsupportedOperationException("parsing " + styleAtmosphereProperty.getKind() + " is not supported yet");
                    }
                    Value value2 = styleAtmosphereProperty.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToExpression = TypeUtilsKt.unwrapToExpression(value2);
                }
                expression = (Expression) objUnwrapToExpression;
                if (expression == null) {
                    return expression;
                }
                range = getRange();
                if (range == null) {
                    return null;
                }
                return Expression.INSTANCE.literal$extension_style_publicRelease(range);
            }
            Value value3 = styleAtmosphereProperty.getValue();
            Intrinsics.i(value3, "this.value");
            objUnwrapToAny = TypeUtilsKt.unwrapToAny(value3);
            if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
            }
            objUnwrapToExpression = objUnwrapToAny;
        } catch (RuntimeException e7) {
            Log.e(TAG, Intrinsics.s("Get atmosphere property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleAtmosphereProperty("range").toString());
            objUnwrapToExpression = null;
        }
        expression = (Expression) objUnwrapToExpression;
        if (expression == null) {
            return expression;
        }
        range = getRange();
        if (range == null) {
            return null;
        }
        return Expression.INSTANCE.literal$extension_style_publicRelease(range);
    }

    @Nullable
    public final StyleTransition getRangeTransition() {
        return getTransitionProperty("range-transition");
    }

    @Nullable
    public final String getSpaceColor() {
        Expression spaceColorAsExpression = getSpaceColorAsExpression();
        if (spaceColorAsExpression == null) {
            return null;
        }
        return ColorUtils.INSTANCE.rgbaExpressionToColorString(spaceColorAsExpression);
    }

    @ColorInt
    @Nullable
    public final Integer getSpaceColorAsColorInt() {
        Expression spaceColorAsExpression = getSpaceColorAsExpression();
        if (spaceColorAsExpression == null) {
            return null;
        }
        return ColorUtils.INSTANCE.rgbaExpressionToColorInt(spaceColorAsExpression);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fe A[RETURN] */
    @Nullable
    public final Expression getSpaceColorAsExpression() {
        Object objUnwrapToExpression;
        Expression expression;
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property space-color failed: atmosphere is not added to style yet.");
        }
        try {
            StylePropertyValue styleAtmosphereProperty = delegate.getStyleAtmosphereProperty("space-color");
            Intrinsics.i(styleAtmosphereProperty, "it.getStyleAtmosphereProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleAtmosphereProperty.getKind().ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    Value value = styleAtmosphereProperty.getValue();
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
                        throw new UnsupportedOperationException("parsing " + styleAtmosphereProperty.getKind() + " is not supported yet");
                    }
                    Value value2 = styleAtmosphereProperty.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToExpression = TypeUtilsKt.unwrapToExpression(value2);
                }
                expression = (Expression) objUnwrapToExpression;
                if (expression == null) {
                    return null;
                }
                return expression;
            }
            Value value3 = styleAtmosphereProperty.getValue();
            Intrinsics.i(value3, "this.value");
            objUnwrapToAny = TypeUtilsKt.unwrapToAny(value3);
            if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
            }
            objUnwrapToExpression = objUnwrapToAny;
        } catch (RuntimeException e7) {
            Log.e(TAG, Intrinsics.s("Get atmosphere property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleAtmosphereProperty("space-color").toString());
            objUnwrapToExpression = null;
        }
        expression = (Expression) objUnwrapToExpression;
        if (expression == null) {
            return null;
        }
        return expression;
    }

    @Nullable
    public final StyleTransition getSpaceColorTransition() {
        return getTransitionProperty("space-color-transition");
    }

    @Nullable
    public final Double getStarIntensity() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property star-intensity failed: atmosphere is not added to style yet.");
        }
        try {
            StylePropertyValue styleAtmosphereProperty = delegate.getStyleAtmosphereProperty("star-intensity");
            Intrinsics.i(styleAtmosphereProperty, "it.getStyleAtmosphereProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleAtmosphereProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleAtmosphereProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleAtmosphereProperty.getValue();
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
                    throw new UnsupportedOperationException("parsing " + styleAtmosphereProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleAtmosphereProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e(TAG, Intrinsics.s("Get atmosphere property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleAtmosphereProperty("star-intensity").toString());
            objUnwrapToAny = null;
        }
        return (Double) objUnwrapToAny;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:41:0x0103 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    @Nullable
    public final Expression getStarIntensityAsExpression() {
        Object objUnwrapToExpression;
        Expression expression;
        Double starIntensity;
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property star-intensity failed: atmosphere is not added to style yet.");
        }
        try {
            StylePropertyValue styleAtmosphereProperty = delegate.getStyleAtmosphereProperty("star-intensity");
            Intrinsics.i(styleAtmosphereProperty, "it.getStyleAtmosphereProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleAtmosphereProperty.getKind().ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    Value value = styleAtmosphereProperty.getValue();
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
                        throw new UnsupportedOperationException("parsing " + styleAtmosphereProperty.getKind() + " is not supported yet");
                    }
                    Value value2 = styleAtmosphereProperty.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToExpression = TypeUtilsKt.unwrapToExpression(value2);
                }
                expression = (Expression) objUnwrapToExpression;
                if (expression == null) {
                    return expression;
                }
                starIntensity = getStarIntensity();
                if (starIntensity == null) {
                    return null;
                }
                return Expression.INSTANCE.literal(starIntensity.doubleValue());
            }
            Value value3 = styleAtmosphereProperty.getValue();
            Intrinsics.i(value3, "this.value");
            objUnwrapToAny = TypeUtilsKt.unwrapToAny(value3);
            if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
            }
            objUnwrapToExpression = objUnwrapToAny;
        } catch (RuntimeException e7) {
            Log.e(TAG, Intrinsics.s("Get atmosphere property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleAtmosphereProperty("star-intensity").toString());
            objUnwrapToExpression = null;
        }
        expression = (Expression) objUnwrapToExpression;
        if (expression == null) {
            return expression;
        }
        starIntensity = getStarIntensity();
        if (starIntensity == null) {
            return null;
        }
        return Expression.INSTANCE.literal(starIntensity.doubleValue());
    }

    @Nullable
    public final StyleTransition getStarIntensityTransition() {
        return getTransitionProperty("star-intensity-transition");
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere highColor(@ColorInt int highColor) {
        setProperty(new PropertyValue<>("high-color", ColorUtils.INSTANCE.colorIntToRgbaExpression(highColor)));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere highColorTransition(@NotNull StyleTransition options) {
        Intrinsics.j(options, "options");
        setProperty(new PropertyValue<>("high-color-transition", options));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere horizonBlend(double horizonBlend) {
        setProperty(new PropertyValue<>("horizon-blend", Double.valueOf(horizonBlend)));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere horizonBlendTransition(@NotNull StyleTransition options) {
        Intrinsics.j(options, "options");
        setProperty(new PropertyValue<>("horizon-blend-transition", options));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere range(@NotNull List<Double> range) {
        Intrinsics.j(range, "range");
        setProperty(new PropertyValue<>("range", range));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere rangeTransition(@NotNull StyleTransition options) {
        Intrinsics.j(options, "options");
        setProperty(new PropertyValue<>("range-transition", options));
        return this;
    }

    public final void setDelegate$extension_style_publicRelease(@Nullable StyleInterface styleInterface) {
        this.delegate = styleInterface;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere spaceColor(@ColorInt int spaceColor) {
        setProperty(new PropertyValue<>("space-color", ColorUtils.INSTANCE.colorIntToRgbaExpression(spaceColor)));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere spaceColorTransition(@NotNull StyleTransition options) {
        Intrinsics.j(options, "options");
        setProperty(new PropertyValue<>("space-color-transition", options));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere starIntensity(double starIntensity) {
        setProperty(new PropertyValue<>("star-intensity", Double.valueOf(starIntensity)));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere starIntensityTransition(@NotNull StyleTransition options) {
        Intrinsics.j(options, "options");
        setProperty(new PropertyValue<>("star-intensity-transition", options));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere horizonBlend(@NotNull Expression horizonBlend) {
        Intrinsics.j(horizonBlend, "horizonBlend");
        setProperty(new PropertyValue<>("horizon-blend", horizonBlend));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere range(@NotNull Expression range) {
        Intrinsics.j(range, "range");
        setProperty(new PropertyValue<>("range", range));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere starIntensity(@NotNull Expression starIntensity) {
        Intrinsics.j(starIntensity, "starIntensity");
        setProperty(new PropertyValue<>("star-intensity", starIntensity));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere color(@NotNull String color) {
        Intrinsics.j(color, "color");
        setProperty(new PropertyValue<>("color", color));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere colorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block) {
        Intrinsics.j(block, "block");
        StyleTransition.Builder builder = new StyleTransition.Builder();
        block.invoke(builder);
        colorTransition(builder.build());
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere highColor(@NotNull String highColor) {
        Intrinsics.j(highColor, "highColor");
        setProperty(new PropertyValue<>("high-color", highColor));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere highColorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block) {
        Intrinsics.j(block, "block");
        StyleTransition.Builder builder = new StyleTransition.Builder();
        block.invoke(builder);
        highColorTransition(builder.build());
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere horizonBlendTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block) {
        Intrinsics.j(block, "block");
        StyleTransition.Builder builder = new StyleTransition.Builder();
        block.invoke(builder);
        horizonBlendTransition(builder.build());
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere rangeTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block) {
        Intrinsics.j(block, "block");
        StyleTransition.Builder builder = new StyleTransition.Builder();
        block.invoke(builder);
        rangeTransition(builder.build());
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere spaceColor(@NotNull String spaceColor) {
        Intrinsics.j(spaceColor, "spaceColor");
        setProperty(new PropertyValue<>("space-color", spaceColor));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere spaceColorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block) {
        Intrinsics.j(block, "block");
        StyleTransition.Builder builder = new StyleTransition.Builder();
        block.invoke(builder);
        spaceColorTransition(builder.build());
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere starIntensityTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block) {
        Intrinsics.j(block, "block");
        StyleTransition.Builder builder = new StyleTransition.Builder();
        block.invoke(builder);
        starIntensityTransition(builder.build());
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere color(@NotNull Expression color) {
        Intrinsics.j(color, "color");
        setProperty(new PropertyValue<>("color", color));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere highColor(@NotNull Expression highColor) {
        Intrinsics.j(highColor, "highColor");
        setProperty(new PropertyValue<>("high-color", highColor));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.atmosphere.generated.AtmosphereDslReceiver
    @NotNull
    public Atmosphere spaceColor(@NotNull Expression spaceColor) {
        Intrinsics.j(spaceColor, "spaceColor");
        setProperty(new PropertyValue<>("space-color", spaceColor));
        return this;
    }
}
