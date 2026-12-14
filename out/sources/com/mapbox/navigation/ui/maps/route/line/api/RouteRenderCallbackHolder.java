package com.mapbox.navigation.ui.maps.route.line.api;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.maps.plugin.delegates.listeners.OnSourceDataLoadedListener;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0006J\u000e\u0010!\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0006R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/api/RouteRenderCallbackHolder;", "", "callbackWrapper", "Lcom/mapbox/navigation/ui/maps/route/line/api/RoutesRenderedCallbackWrapper;", "renderedRouteIdsToNotify", "", "", "clearedRouteIdsToNotify", "expectedRoutes", "Lcom/mapbox/navigation/ui/maps/route/line/api/ExpectedRoutesToRenderData;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/maps/plugin/delegates/listeners/OnSourceDataLoadedListener;", "(Lcom/mapbox/navigation/ui/maps/route/line/api/RoutesRenderedCallbackWrapper;Ljava/util/Set;Ljava/util/Set;Lcom/mapbox/navigation/ui/maps/route/line/api/ExpectedRoutesToRenderData;Lcom/mapbox/maps/plugin/delegates/listeners/OnSourceDataLoadedListener;)V", "allRouteIds", "getCallbackWrapper", "()Lcom/mapbox/navigation/ui/maps/route/line/api/RoutesRenderedCallbackWrapper;", "getClearedRouteIdsToNotify", "()Ljava/util/Set;", "clearingCancelledRouteIds", "", "getExpectedRoutes", "()Lcom/mapbox/navigation/ui/maps/route/line/api/ExpectedRoutesToRenderData;", "getListener", "()Lcom/mapbox/maps/plugin/delegates/listeners/OnSourceDataLoadedListener;", "getRenderedRouteIdsToNotify", "renderingCancelledRouteIds", "successfulRouteIds", "hasAllRoutes", "", "notifyAndCleanUp", "", "onRouteRendered", "sourceId", "onRouteRenderingCancelled", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
final class RouteRenderCallbackHolder {

    @NotNull
    private final Set<String> allRouteIds;

    @NotNull
    private final RoutesRenderedCallbackWrapper callbackWrapper;

    @NotNull
    private final Set<String> clearedRouteIdsToNotify;

    @NotNull
    private final Set<String> clearingCancelledRouteIds;

    @NotNull
    private final ExpectedRoutesToRenderData expectedRoutes;

    @NotNull
    private final OnSourceDataLoadedListener listener;

    @NotNull
    private final Set<String> renderedRouteIdsToNotify;

    @NotNull
    private final Set<String> renderingCancelledRouteIds;

    @NotNull
    private final Set<String> successfulRouteIds;

    public RouteRenderCallbackHolder(@NotNull RoutesRenderedCallbackWrapper callbackWrapper, @NotNull Set<String> renderedRouteIdsToNotify, @NotNull Set<String> clearedRouteIdsToNotify, @NotNull ExpectedRoutesToRenderData expectedRoutes, @NotNull OnSourceDataLoadedListener listener) {
        Intrinsics.j(callbackWrapper, "callbackWrapper");
        Intrinsics.j(renderedRouteIdsToNotify, "renderedRouteIdsToNotify");
        Intrinsics.j(clearedRouteIdsToNotify, "clearedRouteIdsToNotify");
        Intrinsics.j(expectedRoutes, "expectedRoutes");
        Intrinsics.j(listener, "listener");
        this.callbackWrapper = callbackWrapper;
        this.renderedRouteIdsToNotify = renderedRouteIdsToNotify;
        this.clearedRouteIdsToNotify = clearedRouteIdsToNotify;
        this.expectedRoutes = expectedRoutes;
        this.listener = listener;
        this.allRouteIds = kotlin.collections.y.k(expectedRoutes.getAllRenderedRouteIds(), expectedRoutes.getAllClearedRouteIds());
        this.successfulRouteIds = new LinkedHashSet();
        this.renderingCancelledRouteIds = new LinkedHashSet();
        this.clearingCancelledRouteIds = new LinkedHashSet();
    }

    @NotNull
    public final RoutesRenderedCallbackWrapper getCallbackWrapper() {
        return this.callbackWrapper;
    }

    @NotNull
    public final Set<String> getClearedRouteIdsToNotify() {
        return this.clearedRouteIdsToNotify;
    }

    @NotNull
    public final ExpectedRoutesToRenderData getExpectedRoutes() {
        return this.expectedRoutes;
    }

    @NotNull
    public final OnSourceDataLoadedListener getListener() {
        return this.listener;
    }

    @NotNull
    public final Set<String> getRenderedRouteIdsToNotify() {
        return this.renderedRouteIdsToNotify;
    }

    public final boolean hasAllRoutes() {
        return Intrinsics.e(this.allRouteIds, kotlin.collections.y.k(kotlin.collections.y.k(this.successfulRouteIds, this.renderingCancelledRouteIds), this.clearingCancelledRouteIds));
    }

    public final void notifyAndCleanUp() {
        this.callbackWrapper.getMap().removeOnSourceDataLoadedListener(this.listener);
        this.callbackWrapper.getCallback().onRoutesRendered(new RoutesRenderedResult(kotlin.collections.y.i(this.renderedRouteIdsToNotify, this.renderingCancelledRouteIds), this.renderingCancelledRouteIds, kotlin.collections.y.i(this.clearedRouteIdsToNotify, this.clearingCancelledRouteIds), this.clearingCancelledRouteIds));
    }

    public final void onRouteRendered(@NotNull String sourceId) {
        Intrinsics.j(sourceId, "sourceId");
        String renderedRouteId = this.expectedRoutes.getRenderedRouteId(sourceId);
        String clearedRouteId = this.expectedRoutes.getClearedRouteId(sourceId);
        if (renderedRouteId != null && this.allRouteIds.contains(renderedRouteId) && this.renderedRouteIdsToNotify.contains(renderedRouteId)) {
            this.successfulRouteIds.add(renderedRouteId);
            this.renderingCancelledRouteIds.remove(renderedRouteId);
        }
        if (clearedRouteId != null && this.allRouteIds.contains(clearedRouteId) && this.clearedRouteIdsToNotify.contains(clearedRouteId)) {
            this.successfulRouteIds.add(clearedRouteId);
            this.clearingCancelledRouteIds.remove(clearedRouteId);
        }
    }

    public final void onRouteRenderingCancelled(@NotNull String sourceId) {
        Intrinsics.j(sourceId, "sourceId");
        String renderedRouteId = this.expectedRoutes.getRenderedRouteId(sourceId);
        String clearedRouteId = this.expectedRoutes.getClearedRouteId(sourceId);
        if (renderedRouteId != null && this.allRouteIds.contains(renderedRouteId) && this.renderedRouteIdsToNotify.contains(renderedRouteId)) {
            this.renderingCancelledRouteIds.add(renderedRouteId);
            this.successfulRouteIds.remove(renderedRouteId);
        }
        if (clearedRouteId != null && this.allRouteIds.contains(clearedRouteId) && this.clearedRouteIdsToNotify.contains(clearedRouteId)) {
            this.clearingCancelledRouteIds.add(clearedRouteId);
            this.successfulRouteIds.remove(clearedRouteId);
        }
    }
}
