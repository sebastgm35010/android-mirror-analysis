package com.mapbox.navigation.ui.maps.route.line.api;

import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.extension.observable.eventdata.SourceDataLoadedEventData;
import com.mapbox.maps.extension.observable.model.SourceDataType;
import com.mapbox.maps.plugin.delegates.listeners.OnSourceDataLoadedListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0002J2\u0010\n\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0006H\u0002J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/api/RoutesExpector;", "", "()V", "routeRenderCallbackDatas", "", "Lcom/mapbox/navigation/ui/maps/route/line/api/SourceIdAndDataId;", "Lcom/mapbox/navigation/ui/maps/route/line/api/RouteRenderCallbackHolder;", "cancelOutdatedCallbacks", "", "key", "expectRoutes", "renderedRouteIdsToNotify", "", "", "clearedRouteIdsToNotify", "expectedRoutesToRender", "Lcom/mapbox/navigation/ui/maps/route/line/api/ExpectedRoutesToRenderData;", "callbackWrapper", "Lcom/mapbox/navigation/ui/maps/route/line/api/RoutesRenderedCallbackWrapper;", "maybeFinish", "callbackHolder", "routeRendered", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoutesExpector {

    @NotNull
    private final Map<SourceIdAndDataId, RouteRenderCallbackHolder> routeRenderCallbackDatas = new LinkedHashMap();

    private final void cancelOutdatedCallbacks(SourceIdAndDataId key) {
        ArrayList arrayList = new ArrayList();
        for (final Map.Entry<SourceIdAndDataId, RouteRenderCallbackHolder> entry : this.routeRenderCallbackDatas.entrySet()) {
            if (entry.getKey().isOutdatedBy(key)) {
                entry.getValue().onRouteRenderingCancelled(entry.getKey().getSourceId());
                arrayList.add(new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.RoutesExpector$cancelOutdatedCallbacks$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2226invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2226invoke() {
                        this.this$0.maybeFinish(entry.getValue());
                    }
                });
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: expectRoutes$lambda-0, reason: not valid java name */
    public static final void m2225expectRoutes$lambda0(RoutesExpector this$0, SourceDataLoadedEventData eventData) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(eventData, "eventData");
        String dataId = eventData.getDataId();
        Integer numK = dataId == null ? null : kotlin.text.l.k(dataId);
        if (eventData.getType() != SourceDataType.METADATA || numK == null) {
            return;
        }
        this$0.routeRendered(new SourceIdAndDataId(eventData.getId(), numK.intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void maybeFinish(RouteRenderCallbackHolder callbackHolder) {
        if (callbackHolder.hasAllRoutes()) {
            Map<SourceIdAndDataId, RouteRenderCallbackHolder> map = this.routeRenderCallbackDatas;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<SourceIdAndDataId, RouteRenderCallbackHolder> entry : map.entrySet()) {
                if (Intrinsics.e(entry.getValue(), callbackHolder)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                this.routeRenderCallbackDatas.remove((SourceIdAndDataId) it.next());
            }
            callbackHolder.notifyAndCleanUp();
        }
    }

    private final void routeRendered(SourceIdAndDataId key) {
        cancelOutdatedCallbacks(key);
        RouteRenderCallbackHolder routeRenderCallbackHolder = this.routeRenderCallbackDatas.get(key);
        if (routeRenderCallbackHolder == null) {
            return;
        }
        routeRenderCallbackHolder.onRouteRendered(key.getSourceId());
        maybeFinish(routeRenderCallbackHolder);
    }

    public final void expectRoutes(@NotNull Set<String> renderedRouteIdsToNotify, @NotNull Set<String> clearedRouteIdsToNotify, @NotNull ExpectedRoutesToRenderData expectedRoutesToRender, @NotNull RoutesRenderedCallbackWrapper callbackWrapper) {
        Intrinsics.j(renderedRouteIdsToNotify, "renderedRouteIdsToNotify");
        Intrinsics.j(clearedRouteIdsToNotify, "clearedRouteIdsToNotify");
        Intrinsics.j(expectedRoutesToRender, "expectedRoutesToRender");
        Intrinsics.j(callbackWrapper, "callbackWrapper");
        if (expectedRoutesToRender.isEmpty()) {
            callbackWrapper.getCallback().onRoutesRendered(new RoutesRenderedResult(renderedRouteIdsToNotify, kotlin.collections.x.e(), clearedRouteIdsToNotify, kotlin.collections.x.e()));
            return;
        }
        MapboxMap map = callbackWrapper.getMap();
        OnSourceDataLoadedListener onSourceDataLoadedListener = new OnSourceDataLoadedListener() { // from class: com.mapbox.navigation.ui.maps.route.line.api.l0
            @Override // com.mapbox.maps.plugin.delegates.listeners.OnSourceDataLoadedListener
            public final void onSourceDataLoaded(SourceDataLoadedEventData sourceDataLoadedEventData) {
                RoutesExpector.m2225expectRoutes$lambda0(this.f45423a, sourceDataLoadedEventData);
            }
        };
        map.addOnSourceDataLoadedListener(onSourceDataLoadedListener);
        RouteRenderCallbackHolder routeRenderCallbackHolder = new RouteRenderCallbackHolder(callbackWrapper, renderedRouteIdsToNotify, clearedRouteIdsToNotify, expectedRoutesToRender, onSourceDataLoadedListener);
        Iterator<T> it = expectedRoutesToRender.getSourceAndDataIds().iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            this.routeRenderCallbackDatas.put(new SourceIdAndDataId((String) pair.h(), ((Number) pair.i()).intValue()), routeRenderCallbackHolder);
        }
    }
}
