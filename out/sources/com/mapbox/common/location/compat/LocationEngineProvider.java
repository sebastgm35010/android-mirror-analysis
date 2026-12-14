package com.mapbox.common.location.compat;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/mapbox/common/location/compat/LocationEngineProvider;", "", "()V", "getBestLocationEngine", "Lcom/mapbox/common/location/compat/LocationEngine;", "context", "Landroid/content/Context;", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LocationEngineProvider {

    @NotNull
    public static final LocationEngineProvider INSTANCE = new LocationEngineProvider();

    private LocationEngineProvider() {
    }

    @JvmStatic
    @NotNull
    public static final LocationEngine getBestLocationEngine(@NotNull Context context) {
        Intrinsics.j(context, "context");
        return new LocationEngineImpl(context);
    }
}
