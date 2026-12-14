package com.mapbox.navigation.core.reroute;

import androidx.annotation.VisibleForTesting;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.navigation.core.ev.EVDynamicDataHolder;
import com.mapbox.navigation.core.ev.EVRerouteOptionsAdapter;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0015\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/core/reroute/MapboxRerouteOptionsAdapter;", "Lcom/mapbox/navigation/core/reroute/RerouteOptionsAdapter;", "evDynamicDataHolder", "Lcom/mapbox/navigation/core/ev/EVDynamicDataHolder;", "(Lcom/mapbox/navigation/core/ev/EVDynamicDataHolder;)V", "internalOptionsAdapters", "", "(Ljava/util/List;)V", "externalOptionsAdapter", "getExternalOptionsAdapter", "()Lcom/mapbox/navigation/core/reroute/RerouteOptionsAdapter;", "setExternalOptionsAdapter", "(Lcom/mapbox/navigation/core/reroute/RerouteOptionsAdapter;)V", "onRouteOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "routeOptions", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxRerouteOptionsAdapter implements RerouteOptionsAdapter {

    @Nullable
    private RerouteOptionsAdapter externalOptionsAdapter;

    @NotNull
    private final List<RerouteOptionsAdapter> internalOptionsAdapters;

    /* JADX WARN: Multi-variable type inference failed */
    @VisibleForTesting
    public MapboxRerouteOptionsAdapter(@NotNull List<? extends RerouteOptionsAdapter> internalOptionsAdapters) {
        Intrinsics.j(internalOptionsAdapters, "internalOptionsAdapters");
        this.internalOptionsAdapters = internalOptionsAdapters;
    }

    @Nullable
    public final RerouteOptionsAdapter getExternalOptionsAdapter() {
        return this.externalOptionsAdapter;
    }

    @Override // com.mapbox.navigation.core.reroute.RerouteOptionsAdapter
    @NotNull
    public RouteOptions onRouteOptions(@NotNull RouteOptions routeOptions) {
        RouteOptions routeOptionsOnRouteOptions;
        Intrinsics.j(routeOptions, "routeOptions");
        Iterator<T> it = this.internalOptionsAdapters.iterator();
        while (it.hasNext()) {
            routeOptions = ((RerouteOptionsAdapter) it.next()).onRouteOptions(routeOptions);
        }
        RerouteOptionsAdapter rerouteOptionsAdapter = this.externalOptionsAdapter;
        return (rerouteOptionsAdapter == null || (routeOptionsOnRouteOptions = rerouteOptionsAdapter.onRouteOptions(routeOptions)) == null) ? routeOptions : routeOptionsOnRouteOptions;
    }

    public final void setExternalOptionsAdapter(@Nullable RerouteOptionsAdapter rerouteOptionsAdapter) {
        this.externalOptionsAdapter = rerouteOptionsAdapter;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxRerouteOptionsAdapter(@NotNull EVDynamicDataHolder evDynamicDataHolder) {
        this((List<? extends RerouteOptionsAdapter>) e.e(new EVRerouteOptionsAdapter(evDynamicDataHolder)));
        Intrinsics.j(evDynamicDataHolder, "evDynamicDataHolder");
    }
}
