package com.mapbox.navigation.base.route;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.mapbox.navigation.base.ExperimentalMapboxNavigationAPI;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@ExperimentalMapboxNavigationAPI
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J=\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/mapbox/navigation/base/route/RouterFactory;", "", "()V", "buildNavigationRouterRefreshError", "Lcom/mapbox/navigation/base/route/NavigationRouterRefreshError;", CrashHianalyticsData.MESSAGE, "", "throwable", "", "routerFailure", "Lcom/mapbox/navigation/base/route/RouterFailure;", "refreshTtl", "", "(Ljava/lang/String;Ljava/lang/Throwable;Lcom/mapbox/navigation/base/route/RouterFailure;Ljava/lang/Integer;)Lcom/mapbox/navigation/base/route/NavigationRouterRefreshError;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouterFactory {

    @NotNull
    public static final RouterFactory INSTANCE = new RouterFactory();

    private RouterFactory() {
    }

    public static /* synthetic */ NavigationRouterRefreshError buildNavigationRouterRefreshError$default(RouterFactory routerFactory, String str, Throwable th, RouterFailure routerFailure, Integer num, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = null;
        }
        if ((i7 & 2) != 0) {
            th = null;
        }
        if ((i7 & 4) != 0) {
            routerFailure = null;
        }
        if ((i7 & 8) != 0) {
            num = null;
        }
        return routerFactory.buildNavigationRouterRefreshError(str, th, routerFailure, num);
    }

    @JvmOverloads
    @NotNull
    public final NavigationRouterRefreshError buildNavigationRouterRefreshError() {
        return buildNavigationRouterRefreshError$default(this, null, null, null, null, 15, null);
    }

    @JvmOverloads
    @NotNull
    public final NavigationRouterRefreshError buildNavigationRouterRefreshError(@Nullable String str) {
        return buildNavigationRouterRefreshError$default(this, str, null, null, null, 14, null);
    }

    @JvmOverloads
    @NotNull
    public final NavigationRouterRefreshError buildNavigationRouterRefreshError(@Nullable String str, @Nullable Throwable th) {
        return buildNavigationRouterRefreshError$default(this, str, th, null, null, 12, null);
    }

    @JvmOverloads
    @NotNull
    public final NavigationRouterRefreshError buildNavigationRouterRefreshError(@Nullable String str, @Nullable Throwable th, @Nullable RouterFailure routerFailure) {
        return buildNavigationRouterRefreshError$default(this, str, th, routerFailure, null, 8, null);
    }

    @JvmOverloads
    @NotNull
    public final NavigationRouterRefreshError buildNavigationRouterRefreshError(@Nullable String message, @Nullable Throwable throwable, @Nullable RouterFailure routerFailure, @Nullable Integer refreshTtl) {
        return new NavigationRouterRefreshError(message, throwable, routerFailure, refreshTtl);
    }
}
