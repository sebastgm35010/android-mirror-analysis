package com.mapbox.maps.extension.style.terrain.generated;

import android.util.Log;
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
import com.mapbox.maps.extension.style.utils.TypeUtilsKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001-B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0011H\u0016J\u0010\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0015H\u0016J!\u0010\u0014\u001a\u00020\u00002\u0017\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001d0 ¢\u0006\u0002\b\"H\u0016J \u0010#\u001a\u0004\u0018\u0001H$\"\u0006\b\u0000\u0010$\u0018\u00012\u0006\u0010%\u001a\u00020\u0004H\u0082\b¢\u0006\u0002\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u00152\u0006\u0010(\u001a\u00020\u0004H\u0002J\u0014\u0010)\u001a\u00020\u001d2\n\u0010*\u001a\u0006\u0012\u0002\b\u00030\u001aH\u0002J\u0014\u0010+\u001a\u00020\u001d2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030\u001aH\u0002R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R2\u0010\u0018\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a0\u0019j\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a`\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/mapbox/maps/extension/style/terrain/generated/Terrain;", "Lcom/mapbox/maps/extension/style/terrain/generated/TerrainDslReceiver;", "Lcom/mapbox/maps/extension/style/StyleContract$StyleTerrainExtension;", "sourceId", "", "(Ljava/lang/String;)V", "delegate", "Lcom/mapbox/maps/extension/style/StyleInterface;", "getDelegate$extension_style_publicRelease", "()Lcom/mapbox/maps/extension/style/StyleInterface;", "setDelegate$extension_style_publicRelease", "(Lcom/mapbox/maps/extension/style/StyleInterface;)V", "exaggeration", "", "getExaggeration", "()Ljava/lang/Double;", "exaggerationAsExpression", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "getExaggerationAsExpression", "()Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "exaggerationTransition", "Lcom/mapbox/maps/extension/style/types/StyleTransition;", "getExaggerationTransition", "()Lcom/mapbox/maps/extension/style/types/StyleTransition;", "properties", "Ljava/util/HashMap;", "Lcom/mapbox/maps/extension/style/layers/properties/PropertyValue;", "Lkotlin/collections/HashMap;", "bindTo", "", "options", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/types/StyleTransition$Builder;", "Lkotlin/ExtensionFunctionType;", "getPropertyValue", ExifInterface.GPS_DIRECTION_TRUE, "propertyName", "(Ljava/lang/String;)Ljava/lang/Object;", "getTransitionProperty", "transitionName", "setProperty", "property", "updateProperty", "propertyValue", "Companion", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class Terrain implements TerrainDslReceiver, StyleContract.StyleTerrainExtension {

    @NotNull
    private static final String TAG = "Mbgl-Terrain";

    @Nullable
    private StyleInterface delegate;

    @NotNull
    private final HashMap<String, PropertyValue<?>> properties;

    @NotNull
    private final String sourceId;

    public Terrain(@NotNull String sourceId) {
        Intrinsics.j(sourceId, "sourceId");
        this.sourceId = sourceId;
        this.properties = new HashMap<>();
    }

    private final /* synthetic */ <T> T getPropertyValue(String propertyName) {
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property " + propertyName + " failed: terrain is not added to style yet.");
        }
        try {
            StylePropertyValue styleTerrainProperty = delegate.getStyleTerrainProperty(propertyName);
            Intrinsics.i(styleTerrainProperty, "it.getStyleTerrainProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleTerrainProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleTerrainProperty.getValue();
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
                Value value2 = styleTerrainProperty.getValue();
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
                throw new UnsupportedOperationException("parsing " + styleTerrainProperty.getKind() + " is not supported yet");
            }
            Value value3 = styleTerrainProperty.getValue();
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
            Log.e(TAG, Intrinsics.s("Get terrain property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleTerrainProperty(propertyName).toString());
            return null;
        }
    }

    private final StyleTransition getTransitionProperty(String transitionName) {
        StyleInterface styleInterface = this.delegate;
        if (styleInterface == null) {
            throw new MapboxStyleException("Get property " + transitionName + " failed: terrain is not added to style yet.");
        }
        try {
            Object contents = styleInterface.getStyleTerrainProperty(transitionName).getValue().getContents();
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
            Log.e(TAG, Intrinsics.s("Get terrain property failed: ", e7.getMessage()));
            Log.e(TAG, styleInterface.getStyleTerrainProperty(transitionName).toString());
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
        Expected<String, None> styleTerrainProperty = styleInterface == null ? null : styleInterface.setStyleTerrainProperty(propertyValue.getPropertyName(), propertyValue.getValue());
        if (styleTerrainProperty != null && (error = styleTerrainProperty.getError()) != null) {
            throw new MapboxStyleException(Intrinsics.s("Set terrain property failed: ", error));
        }
    }

    @Override // com.mapbox.maps.extension.style.StyleContract.StyleTerrainExtension
    public void bindTo(@NotNull StyleInterface delegate) {
        Intrinsics.j(delegate, "delegate");
        this.delegate = delegate;
        HashMap map = new HashMap();
        map.put("source", new Value(this.sourceId));
        for (Map.Entry<String, PropertyValue<?>> entry : this.properties.entrySet()) {
            map.put(entry.getKey(), entry.getValue().getValue());
        }
        Expected<String, None> styleTerrain = delegate.setStyleTerrain(new Value((HashMap<String, Value>) map));
        Intrinsics.i(styleTerrain, "delegate.setStyleTerrain(Value(terrainParams))");
        String error = styleTerrain.getError();
        if (error != null) {
            throw new MapboxStyleException(Intrinsics.s("Set terrain failed: ", error));
        }
    }

    @Override // com.mapbox.maps.extension.style.terrain.generated.TerrainDslReceiver
    @NotNull
    public Terrain exaggeration(double exaggeration) {
        setProperty(new PropertyValue<>("exaggeration", Double.valueOf(exaggeration)));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.terrain.generated.TerrainDslReceiver
    @NotNull
    public Terrain exaggerationTransition(@NotNull StyleTransition options) {
        Intrinsics.j(options, "options");
        setProperty(new PropertyValue<>("exaggeration-transition", options));
        return this;
    }

    @Nullable
    /* JADX INFO: renamed from: getDelegate$extension_style_publicRelease, reason: from getter */
    public final StyleInterface getDelegate() {
        return this.delegate;
    }

    @Nullable
    public final Double getExaggeration() {
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property exaggeration failed: terrain is not added to style yet.");
        }
        try {
            StylePropertyValue styleTerrainProperty = delegate.getStyleTerrainProperty("exaggeration");
            Intrinsics.i(styleTerrainProperty, "it.getStyleTerrainProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleTerrainProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleTerrainProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleTerrainProperty.getValue();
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
                    throw new UnsupportedOperationException("parsing " + styleTerrainProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleTerrainProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e(TAG, Intrinsics.s("Get terrain property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleTerrainProperty("exaggeration").toString());
            objUnwrapToAny = null;
        }
        return (Double) objUnwrapToAny;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:41:0x0103 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    @Nullable
    public final Expression getExaggerationAsExpression() {
        Object objUnwrapToExpression;
        Expression expression;
        Double exaggeration;
        Object objUnwrapToAny;
        StyleInterface delegate = getDelegate();
        if (delegate == null) {
            throw new MapboxStyleException("Get property exaggeration failed: terrain is not added to style yet.");
        }
        try {
            StylePropertyValue styleTerrainProperty = delegate.getStyleTerrainProperty("exaggeration");
            Intrinsics.i(styleTerrainProperty, "it.getStyleTerrainProperty(propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleTerrainProperty.getKind().ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    Value value = styleTerrainProperty.getValue();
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
                        throw new UnsupportedOperationException("parsing " + styleTerrainProperty.getKind() + " is not supported yet");
                    }
                    Value value2 = styleTerrainProperty.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToExpression = TypeUtilsKt.unwrapToExpression(value2);
                }
                expression = (Expression) objUnwrapToExpression;
                if (expression == null) {
                    return expression;
                }
                exaggeration = getExaggeration();
                if (exaggeration == null) {
                    return null;
                }
                return Expression.INSTANCE.literal(exaggeration.doubleValue());
            }
            Value value3 = styleTerrainProperty.getValue();
            Intrinsics.i(value3, "this.value");
            objUnwrapToAny = TypeUtilsKt.unwrapToAny(value3);
            if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Expression)) {
                throw new UnsupportedOperationException("Requested type " + ((Object) Expression.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
            }
            objUnwrapToExpression = objUnwrapToAny;
        } catch (RuntimeException e7) {
            Log.e(TAG, Intrinsics.s("Get terrain property failed: ", e7.getMessage()));
            Log.e(TAG, delegate.getStyleTerrainProperty("exaggeration").toString());
            objUnwrapToExpression = null;
        }
        expression = (Expression) objUnwrapToExpression;
        if (expression == null) {
            return expression;
        }
        exaggeration = getExaggeration();
        if (exaggeration == null) {
            return null;
        }
        return Expression.INSTANCE.literal(exaggeration.doubleValue());
    }

    @Nullable
    public final StyleTransition getExaggerationTransition() {
        return getTransitionProperty("exaggeration-transition");
    }

    public final void setDelegate$extension_style_publicRelease(@Nullable StyleInterface styleInterface) {
        this.delegate = styleInterface;
    }

    @Override // com.mapbox.maps.extension.style.terrain.generated.TerrainDslReceiver
    @NotNull
    public Terrain exaggeration(@NotNull Expression exaggeration) {
        Intrinsics.j(exaggeration, "exaggeration");
        setProperty(new PropertyValue<>("exaggeration", exaggeration));
        return this;
    }

    @Override // com.mapbox.maps.extension.style.terrain.generated.TerrainDslReceiver
    @NotNull
    public Terrain exaggerationTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block) {
        Intrinsics.j(block, "block");
        StyleTransition.Builder builder = new StyleTransition.Builder();
        block.invoke(builder);
        exaggerationTransition(builder.build());
        return this;
    }
}
