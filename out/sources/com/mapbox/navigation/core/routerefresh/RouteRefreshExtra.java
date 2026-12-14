package com.mapbox.navigation.core.routerefresh;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\tB\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RouteRefreshExtra;", "", "()V", "REFRESH_STATE_CANCELED", "", "REFRESH_STATE_CLEARED_EXPIRED", "REFRESH_STATE_FINISHED_FAILED", "REFRESH_STATE_FINISHED_SUCCESS", "REFRESH_STATE_STARTED", "RouteRefreshState", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class RouteRefreshExtra {

    @NotNull
    public static final RouteRefreshExtra INSTANCE = new RouteRefreshExtra();

    @NotNull
    public static final String REFRESH_STATE_CANCELED = "CANCELED";

    @NotNull
    public static final String REFRESH_STATE_CLEARED_EXPIRED = "CLEARED_EXPIRED";

    @NotNull
    public static final String REFRESH_STATE_FINISHED_FAILED = "FINISHED_FAILED";

    @NotNull
    public static final String REFRESH_STATE_FINISHED_SUCCESS = "FINISHED_SUCCESS";

    @NotNull
    public static final String REFRESH_STATE_STARTED = "STARTED";

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RouteRefreshExtra$RouteRefreshState;", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention(AnnotationRetention.BINARY)
    public @interface RouteRefreshState {
    }

    private RouteRefreshExtra() {
    }
}
