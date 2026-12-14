package com.mapbox.navigation.core;

import androidx.annotation.MainThread;
import com.mapbox.navigation.base.internal.extensions.RouteProgressExKt;
import com.mapbox.navigation.base.internal.trip.model.RouteIndices;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.core.internal.RouteProgressData;
import com.mapbox.navigation.core.internal.RoutesProgressData;
import com.mapbox.navigation.core.trip.session.RouteProgressObserver;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.g;
import kotlin.collections.s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p;
import kotlinx.coroutines.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0014\u0010\u0007J\u0013\u0010\u0003\u001a\u00020\u0002H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/core/RoutesProgressDataProvider;", "Lcom/mapbox/navigation/core/trip/session/RouteProgressObserver;", "Lcom/mapbox/navigation/core/internal/RoutesProgressData;", "getRouteRefreshRequestDataOrWait", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "onNewRoutes", "()V", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "routeProgress", "onRouteProgressChanged", "(Lcom/mapbox/navigation/base/trip/model/RouteProgress;)V", "Lcom/mapbox/navigation/core/internal/RouteProgressData;", "defaultRouteProgressData", "Lcom/mapbox/navigation/core/internal/RouteProgressData;", "routesProgressData", "Lcom/mapbox/navigation/core/internal/RoutesProgressData;", "Lkotlinx/coroutines/p;", "continuation", "Lkotlinx/coroutines/p;", "<init>", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1})
@MainThread
public final class RoutesProgressDataProvider implements RouteProgressObserver {

    @Nullable
    private p continuation;

    @NotNull
    private final RouteProgressData defaultRouteProgressData = new RouteProgressData(0, 0, null);

    @Nullable
    private RoutesProgressData routesProgressData;

    @Nullable
    public final Object getRouteRefreshRequestDataOrWait(@NotNull Continuation<? super RoutesProgressData> continuation) {
        Object objU = this.routesProgressData;
        if (objU == null) {
            q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
            qVar.z();
            this.continuation = qVar;
            objU = qVar.u();
            if (objU == kotlin.coroutines.intrinsics.a.c()) {
                DebugProbesKt.c(continuation);
            }
        }
        return objU;
    }

    public final void onNewRoutes() {
        this.routesProgressData = null;
    }

    @Override // com.mapbox.navigation.core.trip.session.RouteProgressObserver
    public void onRouteProgressChanged(@NotNull RouteProgress routeProgress) {
        Intrinsics.j(routeProgress, "routeProgress");
        RouteLegProgress currentLegProgress = routeProgress.getCurrentLegProgress();
        Integer numValueOf = currentLegProgress == null ? null : Integer.valueOf(currentLegProgress.getLegIndex());
        int legIndex = numValueOf == null ? this.defaultRouteProgressData.getLegIndex() : numValueOf.intValue();
        int currentRouteGeometryIndex = routeProgress.getCurrentRouteGeometryIndex();
        RouteLegProgress currentLegProgress2 = routeProgress.getCurrentLegProgress();
        RouteProgressData routeProgressData = new RouteProgressData(legIndex, currentRouteGeometryIndex, currentLegProgress2 == null ? null : Integer.valueOf(currentLegProgress2.getGeometryIndex()));
        Set<Map.Entry<String, RouteIndices>> setEntrySet = RouteProgressExKt.internalAlternativeRouteIndices(routeProgress).entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.d.f(s.e(g.v(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pairA = TuplesKt.a(entry.getKey(), new RouteProgressData(((RouteIndices) entry.getValue()).getLegIndex(), ((RouteIndices) entry.getValue()).getRouteGeometryIndex(), Integer.valueOf(((RouteIndices) entry.getValue()).getLegGeometryIndex())));
            linkedHashMap.put(pairA.h(), pairA.i());
        }
        RoutesProgressData routesProgressData = new RoutesProgressData(routeProgressData, linkedHashMap);
        p pVar = this.continuation;
        if (pVar != null) {
            pVar.resumeWith(Result.b(routesProgressData));
        }
        this.continuation = null;
        Unit unit = Unit.f48771a;
        this.routesProgressData = routesProgressData;
    }
}
