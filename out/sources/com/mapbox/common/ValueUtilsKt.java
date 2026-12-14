package com.mapbox.common;

import android.os.BaseBundle;
import android.os.Bundle;
import com.mapbox.bindgen.Value;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\u001a\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a\n\u0010\u0006\u001a\u00020\u0003*\u00020\u0007\u001a\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u0003*\u00020\u0005H\u0002\u001a\u0011\u0010\u0006\u001a\u00020\u0003*\u0004\u0018\u00010\b¢\u0006\u0002\u0010\t\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\f\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\u000e\u001a\u0011\u0010\u0006\u001a\u00020\u0003*\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010\u001a\u0011\u0010\u0006\u001a\u00020\u0003*\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012\u001a\f\u0010\u0006\u001a\u00020\u0003*\u0004\u0018\u00010\u0001\u001a*\u0010\u0006\u001a\u00020\u0003*\"\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013j\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0014\u001a\u0012\u0010\u0006\u001a\u00020\u0003*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"TAG", "", "arrayToValue", "Lcom/mapbox/bindgen/Value;", "array", "", "toValue", "Landroid/os/BaseBundle;", "", "(Ljava/lang/Boolean;)Lcom/mapbox/bindgen/Value;", "", "requireIsFinite", "(Ljava/lang/Double;Z)Lcom/mapbox/bindgen/Value;", "", "(Ljava/lang/Float;Z)Lcom/mapbox/bindgen/Value;", "", "(Ljava/lang/Integer;)Lcom/mapbox/bindgen/Value;", "", "(Ljava/lang/Long;)Lcom/mapbox/bindgen/Value;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "", "common_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ValueUtilsKt {

    @NotNull
    private static final String TAG = "ValueUtils";

    private static final Value arrayToValue(Object obj) {
        ArrayList arrayList;
        int i7 = 0;
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            arrayList = new ArrayList(zArr.length);
            int length = zArr.length;
            while (i7 < length) {
                boolean z6 = zArr[i7];
                i7++;
                arrayList.add(Value.valueOf(z6));
            }
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            arrayList = new ArrayList(bArr.length);
            int length2 = bArr.length;
            while (i7 < length2) {
                byte b7 = bArr[i7];
                i7++;
                arrayList.add(Value.valueOf(b7));
            }
        } else if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            arrayList = new ArrayList(iArr.length);
            int length3 = iArr.length;
            while (i7 < length3) {
                int i8 = iArr[i7];
                i7++;
                arrayList.add(Value.valueOf(i8));
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            arrayList = new ArrayList(jArr.length);
            int length4 = jArr.length;
            while (i7 < length4) {
                long j7 = jArr[i7];
                i7++;
                arrayList.add(Value.valueOf(j7));
            }
        } else if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            arrayList = new ArrayList(fArr.length);
            int length5 = fArr.length;
            while (i7 < length5) {
                float f7 = fArr[i7];
                i7++;
                arrayList.add(Value.valueOf(f7));
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            arrayList = new ArrayList(dArr.length);
            int length6 = dArr.length;
            while (i7 < length6) {
                double d7 = dArr[i7];
                i7++;
                arrayList.add(Value.valueOf(d7));
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            return null;
        }
        return Value.valueOf(arrayList);
    }

    @NotNull
    public static final Value toValue(@NotNull BaseBundle baseBundle) {
        Intrinsics.j(baseBundle, "<this>");
        HashMap map = new HashMap();
        if (baseBundle.isEmpty()) {
            Value valueValueOf = Value.valueOf((HashMap<String, Value>) map);
            Intrinsics.i(valueValueOf, "valueOf(map)");
            return valueValueOf;
        }
        for (String str : baseBundle.keySet()) {
            Object obj = baseBundle.get(str);
            if (obj != null) {
                if ((obj instanceof Bundle) && Intrinsics.e(obj, baseBundle)) {
                    Log.warning(TAG, "This bundle contains reference to itself");
                } else {
                    Value value = toValue(obj);
                    if (value != null) {
                    }
                }
            }
        }
        Value valueValueOf2 = Value.valueOf((HashMap<String, Value>) map);
        Intrinsics.i(valueValueOf2, "valueOf(map)");
        return valueValueOf2;
    }

    public static /* synthetic */ Value toValue$default(Float f7, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = true;
        }
        return toValue(f7, z6);
    }

    public static /* synthetic */ Value toValue$default(Double d7, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = true;
        }
        return toValue(d7, z6);
    }

    @NotNull
    public static final Value toValue(@Nullable String str) {
        if (str == null) {
            Value valueNullValue = Value.nullValue();
            Intrinsics.i(valueNullValue, "nullValue()");
            return valueNullValue;
        }
        Value valueValueOf = Value.valueOf(str);
        Intrinsics.i(valueValueOf, "valueOf(this)");
        return valueValueOf;
    }

    @NotNull
    public static final Value toValue(@Nullable Boolean bool) {
        if (bool == null) {
            Value valueNullValue = Value.nullValue();
            Intrinsics.i(valueNullValue, "nullValue()");
            return valueNullValue;
        }
        Value valueValueOf = Value.valueOf(bool.booleanValue());
        Intrinsics.i(valueValueOf, "valueOf(it)");
        return valueValueOf;
    }

    @NotNull
    public static final Value toValue(@Nullable Integer num) {
        if (num == null) {
            Value valueNullValue = Value.nullValue();
            Intrinsics.i(valueNullValue, "nullValue()");
            return valueNullValue;
        }
        Value valueValueOf = Value.valueOf(num.intValue());
        Intrinsics.i(valueValueOf, "valueOf(it.toLong())");
        return valueValueOf;
    }

    @NotNull
    public static final Value toValue(@Nullable Long l6) {
        if (l6 == null) {
            Value valueNullValue = Value.nullValue();
            Intrinsics.i(valueNullValue, "nullValue()");
            return valueNullValue;
        }
        Value valueValueOf = Value.valueOf(l6.longValue());
        Intrinsics.i(valueValueOf, "valueOf(it)");
        return valueValueOf;
    }

    @NotNull
    public static final Value toValue(@Nullable Float f7, boolean z6) {
        if (f7 == null) {
            Value valueNullValue = Value.nullValue();
            Intrinsics.i(valueNullValue, "nullValue()");
            return valueNullValue;
        }
        float fFloatValue = f7.floatValue();
        if (z6) {
            float fFloatValue2 = f7.floatValue();
            if (!((Float.isInfinite(fFloatValue2) || Float.isNaN(fFloatValue2)) ? false : true)) {
                throw new IllegalArgumentException("Value can not be Double.NaN, Double.POSITIVE_INFINITY or Double.NEGATIVE_INFINITY".toString());
            }
        }
        Value valueValueOf = Value.valueOf(fFloatValue);
        Intrinsics.i(valueValueOf, "valueOf(it.toDouble())");
        return valueValueOf;
    }

    @NotNull
    public static final Value toValue(@Nullable Double d7, boolean z6) {
        if (d7 == null) {
            Value valueNullValue = Value.nullValue();
            Intrinsics.i(valueNullValue, "nullValue()");
            return valueNullValue;
        }
        double dDoubleValue = d7.doubleValue();
        if (z6) {
            double dDoubleValue2 = d7.doubleValue();
            if (!((Double.isInfinite(dDoubleValue2) || Double.isNaN(dDoubleValue2)) ? false : true)) {
                throw new IllegalArgumentException("Value can not be Float.NaN, Float.POSITIVE_INFINITY or Float.NEGATIVE_INFINITY".toString());
            }
        }
        Value valueValueOf = Value.valueOf(dDoubleValue);
        Intrinsics.i(valueValueOf, "valueOf(it)");
        return valueValueOf;
    }

    @NotNull
    public static final Value toValue(@Nullable List<? extends Value> list) {
        if (list == null) {
            Value valueNullValue = Value.nullValue();
            Intrinsics.i(valueNullValue, "nullValue()");
            return valueNullValue;
        }
        Value valueValueOf = Value.valueOf((List<Value>) list);
        Intrinsics.i(valueValueOf, "valueOf(this)");
        return valueValueOf;
    }

    @NotNull
    public static final Value toValue(@Nullable HashMap<String, Value> map) {
        if (map == null) {
            Value valueNullValue = Value.nullValue();
            Intrinsics.i(valueNullValue, "nullValue()");
            return valueNullValue;
        }
        Value valueValueOf = Value.valueOf(map);
        Intrinsics.i(valueValueOf, "valueOf(this)");
        return valueValueOf;
    }

    private static final Value toValue(Object obj) {
        if (obj instanceof Byte) {
            return Value.valueOf(((Number) obj).byteValue());
        }
        if (obj instanceof Integer) {
            return Value.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return Value.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof Float) {
            return Value.valueOf(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return Value.valueOf(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return Value.valueOf(((Boolean) obj).booleanValue());
        }
        if (obj instanceof String) {
            return Value.valueOf((String) obj);
        }
        if ((obj instanceof boolean[]) || (obj instanceof byte[]) || (obj instanceof int[]) || (obj instanceof long[]) || (obj instanceof float[]) || (obj instanceof double[])) {
            return arrayToValue(obj);
        }
        if (obj instanceof Bundle) {
            return toValue((BaseBundle) obj);
        }
        Log.warning(TAG, Intrinsics.s("Type is not supported: ", obj.getClass().getCanonicalName()));
        return null;
    }
}
