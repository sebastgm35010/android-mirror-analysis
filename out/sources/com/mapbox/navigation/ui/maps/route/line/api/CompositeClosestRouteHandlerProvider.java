package com.mapbox.navigation.ui.maps.route.line.api;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/api/CompositeClosestRouteHandlerProvider;", "", "()V", "createHandler", "Lcom/mapbox/navigation/ui/maps/route/line/api/CompositeClosestRouteHandler;", "handlers", "", "Lcom/mapbox/navigation/ui/maps/route/line/api/ClosestRouteHandler;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CompositeClosestRouteHandlerProvider {

    @NotNull
    public static final CompositeClosestRouteHandlerProvider INSTANCE = new CompositeClosestRouteHandlerProvider();

    private CompositeClosestRouteHandlerProvider() {
    }

    @NotNull
    public final CompositeClosestRouteHandler createHandler(@NotNull List<? extends ClosestRouteHandler> handlers) {
        Intrinsics.j(handlers, "handlers");
        return new CompositeClosestRouteHandler(handlers);
    }
}
