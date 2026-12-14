package com.mapbox.navigation.ui.maps.route.line.api;

import com.mapbox.maps.MapboxMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/api/RoutesRenderedCallbackWrapper;", "", "map", "Lcom/mapbox/maps/MapboxMap;", "callback", "Lcom/mapbox/navigation/ui/maps/route/line/api/RoutesRenderedCallback;", "(Lcom/mapbox/maps/MapboxMap;Lcom/mapbox/navigation/ui/maps/route/line/api/RoutesRenderedCallback;)V", "getCallback", "()Lcom/mapbox/navigation/ui/maps/route/line/api/RoutesRenderedCallback;", "getMap", "()Lcom/mapbox/maps/MapboxMap;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RoutesRenderedCallbackWrapper {

    @NotNull
    private final RoutesRenderedCallback callback;

    @NotNull
    private final MapboxMap map;

    public RoutesRenderedCallbackWrapper(@NotNull MapboxMap map, @NotNull RoutesRenderedCallback callback) {
        Intrinsics.j(map, "map");
        Intrinsics.j(callback, "callback");
        this.map = map;
        this.callback = callback;
    }

    public static /* synthetic */ RoutesRenderedCallbackWrapper copy$default(RoutesRenderedCallbackWrapper routesRenderedCallbackWrapper, MapboxMap mapboxMap, RoutesRenderedCallback routesRenderedCallback, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            mapboxMap = routesRenderedCallbackWrapper.map;
        }
        if ((i7 & 2) != 0) {
            routesRenderedCallback = routesRenderedCallbackWrapper.callback;
        }
        return routesRenderedCallbackWrapper.copy(mapboxMap, routesRenderedCallback);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MapboxMap getMap() {
        return this.map;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RoutesRenderedCallback getCallback() {
        return this.callback;
    }

    @NotNull
    public final RoutesRenderedCallbackWrapper copy(@NotNull MapboxMap map, @NotNull RoutesRenderedCallback callback) {
        Intrinsics.j(map, "map");
        Intrinsics.j(callback, "callback");
        return new RoutesRenderedCallbackWrapper(map, callback);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoutesRenderedCallbackWrapper)) {
            return false;
        }
        RoutesRenderedCallbackWrapper routesRenderedCallbackWrapper = (RoutesRenderedCallbackWrapper) other;
        return Intrinsics.e(this.map, routesRenderedCallbackWrapper.map) && Intrinsics.e(this.callback, routesRenderedCallbackWrapper.callback);
    }

    @NotNull
    public final RoutesRenderedCallback getCallback() {
        return this.callback;
    }

    @NotNull
    public final MapboxMap getMap() {
        return this.map;
    }

    public int hashCode() {
        return (this.map.hashCode() * 31) + this.callback.hashCode();
    }

    @NotNull
    public String toString() {
        return "RoutesRenderedCallbackWrapper(map=" + this.map + ", callback=" + this.callback + ')';
    }
}
