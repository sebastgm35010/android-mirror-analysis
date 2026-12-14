package com.mapbox.navigation.utils.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\u0010\u0006\n\u0002\b\u0002\u001a\u0013\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"toFloatOrNull", "", "", "(Ljava/lang/Double;)Ljava/lang/Float;", "libnavigation-util_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "PrimitivesEx")
public final class PrimitivesEx {
    @Nullable
    public static final Float toFloatOrNull(@Nullable Double d7) {
        if (d7 == null) {
            return null;
        }
        return Float.valueOf((float) d7.doubleValue());
    }
}
