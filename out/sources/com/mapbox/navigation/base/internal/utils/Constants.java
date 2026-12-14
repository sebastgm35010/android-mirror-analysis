package com.mapbox.navigation.base.internal.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/mapbox/navigation/base/internal/utils/Constants;", "", "()V", "RouteResponse", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Constants {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/mapbox/navigation/base/internal/utils/Constants$RouteResponse;", "", "()V", "KEY_REFRESH_TTL", "", "KEY_WAYPOINTS", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class RouteResponse {

        @NotNull
        public static final RouteResponse INSTANCE = new RouteResponse();

        @NotNull
        public static final String KEY_REFRESH_TTL = "refresh_ttl";

        @NotNull
        public static final String KEY_WAYPOINTS = "waypoints";

        private RouteResponse() {
        }
    }
}
