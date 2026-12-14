package com.mapbox.navigation.base.internal;

import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.base.route.RouterOrigin;
import com.mapbox.navigator.RouteInterface;
import com.spotify.android.appremote.api.ContentApi;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \f2\u00020\u0001:\u0001\fJ2\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH&J2\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00032\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/base/internal/SDKRouteParser;", "", "parseDirectionsResponse", "Lcom/mapbox/bindgen/Expected;", "", "", "Lcom/mapbox/navigator/RouteInterface;", "response", "Lcom/mapbox/bindgen/DataRef;", "request", "routerOrigin", "Lcom/mapbox/navigation/base/route/RouterOrigin;", "Companion", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface SDKRouteParser {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/base/internal/SDKRouteParser$Companion;", "", "()V", ContentApi.ContentType.DEFAULT, "Lcom/mapbox/navigation/base/internal/SDKRouteParser;", "getDefault", "()Lcom/mapbox/navigation/base/internal/SDKRouteParser;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final SDKRouteParser default = new NativeRouteParserWrapper();

        private Companion() {
        }

        @NotNull
        public final SDKRouteParser getDefault() {
            return default;
        }
    }

    @NotNull
    Expected<String, List<RouteInterface>> parseDirectionsResponse(@NotNull DataRef response, @NotNull String request, @NotNull RouterOrigin routerOrigin);

    @NotNull
    Expected<String, List<RouteInterface>> parseDirectionsResponse(@NotNull String response, @NotNull String request, @NotNull RouterOrigin routerOrigin);
}
