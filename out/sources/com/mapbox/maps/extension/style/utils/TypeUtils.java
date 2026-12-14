package com.mapbox.maps.extension.style.utils;

import com.google.gson.JsonPrimitive;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.properties.generated.LayerProperty;
import com.mapbox.maps.extension.style.light.LightPosition;
import com.mapbox.maps.extension.style.types.Formatted;
import com.mapbox.maps.extension.style.types.StyleTransition;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001¨\u0006\u0006"}, d2 = {"Lcom/mapbox/maps/extension/style/utils/TypeUtils;", "", "()V", "wrapToValue", "Lcom/mapbox/bindgen/Value;", EasyDriveProp.VALUE, "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TypeUtils {

    @NotNull
    public static final TypeUtils INSTANCE = new TypeUtils();

    private TypeUtils() {
    }

    @NotNull
    public final Value wrapToValue(@NotNull Object value) {
        Value value2;
        Intrinsics.j(value, "value");
        if (value instanceof Value) {
            return (Value) value;
        }
        if (value instanceof Expression) {
            return (Value) value;
        }
        if (value instanceof Formatted) {
            return ((Formatted) value).toValue();
        }
        if (value instanceof StyleTransition) {
            return ((StyleTransition) value).toValue();
        }
        if (value instanceof LayerProperty) {
            value2 = new Value(((LayerProperty) value).getValue());
        } else {
            if (value instanceof LightPosition) {
                return ((LightPosition) value).toValue();
            }
            if (value instanceof Integer) {
                value2 = new Value(((Number) value).intValue());
            } else if (value instanceof String) {
                value2 = new Value((String) value);
            } else if (value instanceof Boolean) {
                value2 = new Value(((Boolean) value).booleanValue());
            } else {
                int i7 = 0;
                if (value instanceof Double) {
                    Number number = (Number) value;
                    double dDoubleValue = number.doubleValue();
                    if (!Double.isInfinite(dDoubleValue) && !Double.isNaN(dDoubleValue)) {
                        i7 = 1;
                    }
                    if (i7 == 0) {
                        throw new IllegalArgumentException("Value can not be Double.NaN, Double.POSITIVE_INFINITY or Double.NEGATIVE_INFINITY".toString());
                    }
                    value2 = new Value(number.doubleValue());
                } else if (value instanceof Float) {
                    Number number2 = (Number) value;
                    float fFloatValue = number2.floatValue();
                    if (!Float.isInfinite(fFloatValue) && !Float.isNaN(fFloatValue)) {
                        i7 = 1;
                    }
                    if (i7 == 0) {
                        throw new IllegalArgumentException("Value can not be Float.NaN, Float.POSITIVE_INFINITY or Float.NEGATIVE_INFINITY".toString());
                    }
                    value2 = new Value(number2.floatValue());
                } else {
                    if (!(value instanceof Long)) {
                        if (value instanceof int[]) {
                            int[] iArr = (int[]) value;
                            ArrayList arrayList = new ArrayList(iArr.length);
                            int length = iArr.length;
                            while (i7 < length) {
                                arrayList.add(INSTANCE.wrapToValue(Long.valueOf(iArr[i7])));
                                i7++;
                            }
                            return new Value((List<Value>) arrayList);
                        }
                        if (value instanceof boolean[]) {
                            boolean[] zArr = (boolean[]) value;
                            ArrayList arrayList2 = new ArrayList(zArr.length);
                            int length2 = zArr.length;
                            while (i7 < length2) {
                                arrayList2.add(wrapToValue(Boolean.valueOf(zArr[i7])));
                                i7++;
                            }
                            return new Value((List<Value>) arrayList2);
                        }
                        if (value instanceof double[]) {
                            double[] dArr = (double[]) value;
                            ArrayList arrayList3 = new ArrayList(dArr.length);
                            int length3 = dArr.length;
                            while (i7 < length3) {
                                arrayList3.add(wrapToValue(Double.valueOf(dArr[i7])));
                                i7++;
                            }
                            return new Value((List<Value>) arrayList3);
                        }
                        if (value instanceof float[]) {
                            float[] fArr = (float[]) value;
                            ArrayList arrayList4 = new ArrayList(fArr.length);
                            int length4 = fArr.length;
                            while (i7 < length4) {
                                arrayList4.add(INSTANCE.wrapToValue(Double.valueOf(fArr[i7])));
                                i7++;
                            }
                            return new Value((List<Value>) arrayList4);
                        }
                        if (value instanceof long[]) {
                            long[] jArr = (long[]) value;
                            ArrayList arrayList5 = new ArrayList(jArr.length);
                            int length5 = jArr.length;
                            while (i7 < length5) {
                                arrayList5.add(wrapToValue(Long.valueOf(jArr[i7])));
                                i7++;
                            }
                            return new Value((List<Value>) arrayList5);
                        }
                        if (value instanceof Object[]) {
                            Object[] objArr = (Object[]) value;
                            ArrayList arrayList6 = new ArrayList(objArr.length);
                            int length6 = objArr.length;
                            while (i7 < length6) {
                                Object obj = objArr[i7];
                                arrayList6.add(obj == null ? null : INSTANCE.wrapToValue(obj));
                                i7++;
                            }
                            return new Value((List<Value>) arrayList6);
                        }
                        if (value instanceof List) {
                            Iterable iterable = (Iterable) value;
                            ArrayList arrayList7 = new ArrayList(g.v(iterable, 10));
                            Iterator it = iterable.iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                arrayList7.add(next == null ? null : INSTANCE.wrapToValue(next));
                            }
                            return new Value((List<Value>) arrayList7);
                        }
                        if (value instanceof HashMap) {
                            HashMap map = new HashMap();
                            HashMap map2 = (HashMap) value;
                            Set<String> setKeySet = map2.keySet();
                            Intrinsics.i(setKeySet, "castedValue.keys");
                            for (String key : setKeySet) {
                                Intrinsics.i(key, "key");
                                TypeUtils typeUtils = INSTANCE;
                                Object obj2 = map2.get(key);
                                Intrinsics.g(obj2);
                                Intrinsics.i(obj2, "castedValue[key]!!");
                                map.put(key, typeUtils.wrapToValue(obj2));
                            }
                            return new Value((HashMap<String, Value>) map);
                        }
                        if (!(value instanceof JsonPrimitive)) {
                            throw new UnsupportedOperationException("Wrapping \"" + ((Object) value.getClass().getSimpleName()) + "\" is not supported.");
                        }
                        JsonPrimitive jsonPrimitive = (JsonPrimitive) value;
                        if (jsonPrimitive.isBoolean()) {
                            return new Value(jsonPrimitive.getAsBoolean());
                        }
                        if (jsonPrimitive.isNumber()) {
                            return new Value(jsonPrimitive.getAsDouble());
                        }
                        if (jsonPrimitive.isString()) {
                            return new Value(jsonPrimitive.getAsString());
                        }
                        throw new IllegalArgumentException(Intrinsics.s("Failed to parse JsonPrimitive: ", value));
                    }
                    value2 = new Value(((Number) value).longValue());
                }
            }
        }
        return value2;
    }
}
