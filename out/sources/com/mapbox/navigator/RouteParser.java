package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.BaseMapboxInitializer;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class RouteParser implements RouteParserInterface {
    protected long peer;

    private static class RouteParserPeerCleaner implements Runnable {
        private long peer;

        public RouteParserPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RouteParser.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected RouteParser(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    @NonNull
    public static native RoutesData createRoutesData(@NonNull RouteInterface routeInterface, @NonNull List<RouteInterface> list);

    @NonNull
    public static native Expected<String, List<RouteInterface>> parseDirectionsResponse(@NonNull DataRef dataRef, @NonNull String str, @NonNull RouterOrigin routerOrigin);

    @NonNull
    @Deprecated
    public static native Expected<String, List<RouteInterface>> parseDirectionsResponse(@NonNull String str, @NonNull String str2, @NonNull RouterOrigin routerOrigin);

    public static native void parseDirectionsResponse(@NonNull DataRef dataRef, @NonNull String str, @NonNull RouterOrigin routerOrigin, @NonNull RouteParserCallback routeParserCallback);

    @Deprecated
    public static native void parseDirectionsResponse(@NonNull String str, @NonNull String str2, @NonNull RouterOrigin routerOrigin, @NonNull RouteParserCallback routeParserCallback);

    @NonNull
    public static native Expected<String, List<RouteInterface>> parseDirectionsRoutes(@NonNull String str, @NonNull String str2, @NonNull RouterOrigin routerOrigin);

    public static native void parseDirectionsRoutes(@NonNull String str, @NonNull String str2, @NonNull RouterOrigin routerOrigin, @NonNull RouteParserCallback routeParserCallback);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new RouteParserPeerCleaner(j7));
    }
}
