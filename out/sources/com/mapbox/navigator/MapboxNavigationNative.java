package com.mapbox.navigator;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004R\u001e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0080.¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigator/MapboxNavigationNative;", "", "()V", "<set-?>", "Landroid/content/Context;", "appContext", "getAppContext$mapbox_navigation_native_release", "()Landroid/content/Context;", "isInitialized", "", "()Z", "setInitialized", "(Z)V", "initialize", "", "context", "mapbox-navigation-native_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxNavigationNative {

    @NotNull
    public static final MapboxNavigationNative INSTANCE = new MapboxNavigationNative();
    private static Context appContext;
    private static boolean isInitialized;

    private MapboxNavigationNative() {
    }

    @NotNull
    public final Context getAppContext$mapbox_navigation_native_release() {
        Context context = appContext;
        if (context != null) {
            return context;
        }
        Intrinsics.B("appContext");
        return null;
    }

    public final void initialize(@NotNull Context context) {
        Intrinsics.j(context, "context");
        isInitialized = true;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.i(applicationContext, "context.applicationContext");
        appContext = applicationContext;
    }

    public final boolean isInitialized() {
        return isInitialized;
    }

    public final void setInitialized(boolean z6) {
        isInitialized = z6;
    }
}
