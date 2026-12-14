package com.mapbox.common;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\u0004J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\nJ\u0011\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0004H\u0086\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/common/MapboxSDKCommon;", "", "()V", "appContext", "Landroid/content/Context;", "telemetryService", "Lcom/mapbox/common/TelemetryService;", "getContext", "initTelemetryService", "", "initTelemetryService$common_release", "invoke", "context", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxSDKCommon {

    @NotNull
    public static final MapboxSDKCommon INSTANCE = new MapboxSDKCommon();
    private static Context appContext;

    @Nullable
    private static TelemetryService telemetryService;

    private MapboxSDKCommon() {
    }

    @NotNull
    public final Context getContext() {
        Context context = appContext;
        if (context != null) {
            return context;
        }
        Intrinsics.B("appContext");
        return null;
    }

    public final /* synthetic */ void initTelemetryService$common_release(TelemetryService telemetryService2) {
        Intrinsics.j(telemetryService2, "telemetryService");
        telemetryService = telemetryService2;
    }

    @NotNull
    public final MapboxSDKCommon invoke(@NotNull Context context) {
        Intrinsics.j(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.i(applicationContext, "context.applicationContext");
        appContext = applicationContext;
        return this;
    }
}
