package com.mapbox.search.base.utils.extension;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001aT\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0004\"\u0004\b\u0002\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\u00012\u001e\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u0002H\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00010\u0006\u001a\"\u0010\u0007\u001a\u00020\b\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0004*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\u0001\u001ao\u0010\t\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0004\"\u0004\b\u0002\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\u00012.\u0010\u0005\u001a*\b\u0001\u0012\u0004\u0012\u0002H\u0004\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\nH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"flatMap", "Lcom/mapbox/bindgen/Expected;", ExifInterface.LONGITUDE_EAST, "V1", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "transformer", "Lkotlin/Function1;", "realToString", "", "suspendFlatMap", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/mapbox/bindgen/Expected;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ExpectedKt {
    @NotNull
    public static final <E, V, V1> Expected<E, V1> flatMap(@NotNull Expected<E, V> expected, @NotNull Function1<? super V, ? extends Expected<E, V1>> transformer) {
        Intrinsics.j(expected, "<this>");
        Intrinsics.j(transformer, "transformer");
        if (expected.isValue()) {
            V value = expected.getValue();
            if (value != null) {
                return (Expected) transformer.invoke(value);
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        E error = expected.getError();
        if (error == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        Expected<E, V1> expectedCreateError = ExpectedFactory.createError(error);
        Intrinsics.i(expectedCreateError, "{\n        ExpectedFactor…uireNotNull(error))\n    }");
        return expectedCreateError;
    }

    @NotNull
    public static final <E, V> String realToString(@NotNull Expected<E, V> expected) {
        Intrinsics.j(expected, "<this>");
        return expected.isValue() ? Intrinsics.s("Value: ", expected.getValue()) : Intrinsics.s("Error: ", expected.getError());
    }

    @Nullable
    public static final <E, V, V1> Object suspendFlatMap(@NotNull Expected<E, V> expected, @NotNull Function2<? super V, ? super Continuation<? super Expected<E, V1>>, ? extends Object> function2, @NotNull Continuation<? super Expected<E, V1>> continuation) {
        if (expected.isValue()) {
            V value = expected.getValue();
            if (value != null) {
                return function2.invoke(value, continuation);
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        E error = expected.getError();
        if (error == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        Expected expectedCreateError = ExpectedFactory.createError(error);
        Intrinsics.i(expectedCreateError, "{\n        ExpectedFactor…uireNotNull(error))\n    }");
        return expectedCreateError;
    }
}
