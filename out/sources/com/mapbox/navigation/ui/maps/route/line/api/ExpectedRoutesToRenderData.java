package com.mapbox.navigation.ui.maps.route.line.api;

import androidx.mediarouter.media.MediaRouteProviderProtocol;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J \u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0005J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0005J\u0018\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\f0\u0018J\u0006\u0010\u0019\u001a\u00020\u001aR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R&\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/api/ExpectedRoutesToRenderData;", "", "()V", "allClearedRouteIds", "", "", "getAllClearedRouteIds", "()Ljava/util/Set;", "allRenderedRouteIds", "getAllRenderedRouteIds", "clearedSourceIdToDataIdAndRouteId", "", "Lkotlin/Pair;", "", "renderedSourceIdToDataIdAndRouteId", "addClearedRoute", "", "sourceId", "dataId", MediaRouteProviderProtocol.CLIENT_DATA_ROUTE_ID, "addRenderedRoute", "getClearedRouteId", "getRenderedRouteId", "getSourceAndDataIds", "", "isEmpty", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ExpectedRoutesToRenderData {

    @NotNull
    private final Map<String, Pair<Integer, String>> renderedSourceIdToDataIdAndRouteId = new LinkedHashMap();

    @NotNull
    private final Map<String, Pair<Integer, String>> clearedSourceIdToDataIdAndRouteId = new LinkedHashMap();

    public final void addClearedRoute(@NotNull String sourceId, int dataId, @Nullable String routeId) {
        Intrinsics.j(sourceId, "sourceId");
        if (routeId != null) {
            this.clearedSourceIdToDataIdAndRouteId.put(sourceId, TuplesKt.a(Integer.valueOf(dataId), routeId));
        }
    }

    public final void addRenderedRoute(@NotNull String sourceId, int dataId, @Nullable String routeId) {
        Intrinsics.j(sourceId, "sourceId");
        if (routeId != null) {
            this.renderedSourceIdToDataIdAndRouteId.put(sourceId, TuplesKt.a(Integer.valueOf(dataId), routeId));
        }
    }

    @NotNull
    public final Set<String> getAllClearedRouteIds() {
        Map<String, Pair<Integer, String>> map = this.clearedSourceIdToDataIdAndRouteId;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<String, Pair<Integer, String>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next().getValue().i());
        }
        return CollectionsKt___CollectionsKt.W0(arrayList);
    }

    @NotNull
    public final Set<String> getAllRenderedRouteIds() {
        Map<String, Pair<Integer, String>> map = this.renderedSourceIdToDataIdAndRouteId;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<String, Pair<Integer, String>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next().getValue().i());
        }
        return CollectionsKt___CollectionsKt.W0(arrayList);
    }

    @Nullable
    public final String getClearedRouteId(@NotNull String sourceId) {
        Intrinsics.j(sourceId, "sourceId");
        Pair<Integer, String> pair = this.clearedSourceIdToDataIdAndRouteId.get(sourceId);
        if (pair == null) {
            return null;
        }
        return (String) pair.i();
    }

    @Nullable
    public final String getRenderedRouteId(@NotNull String sourceId) {
        Intrinsics.j(sourceId, "sourceId");
        Pair<Integer, String> pair = this.renderedSourceIdToDataIdAndRouteId.get(sourceId);
        if (pair == null) {
            return null;
        }
        return (String) pair.i();
    }

    @NotNull
    public final List<Pair<String, Integer>> getSourceAndDataIds() {
        Map mapO = kotlin.collections.t.o(this.renderedSourceIdToDataIdAndRouteId, this.clearedSourceIdToDataIdAndRouteId);
        ArrayList arrayList = new ArrayList(mapO.size());
        for (Map.Entry entry : mapO.entrySet()) {
            arrayList.add(TuplesKt.a(entry.getKey(), ((Pair) entry.getValue()).h()));
        }
        return arrayList;
    }

    public final boolean isEmpty() {
        return this.renderedSourceIdToDataIdAndRouteId.isEmpty() && this.clearedSourceIdToDataIdAndRouteId.isEmpty();
    }
}
