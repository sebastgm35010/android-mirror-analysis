package com.mapbox.navigation.base.utils.route;

import com.mapbox.api.directions.v5.models.Closure;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.LegStep;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.api.directions.v5.models.SilentWaypoint;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.base.utils.DecodeUtils;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.j;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0012\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u0005H\u0002\u001a\u0015\u0010\u0006\u001a\u00020\u0004*\u00020\u0007H\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\b\u001a(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003*\b\u0012\u0004\u0012\u00020\u000b0\u00032\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002\u001a\u0012\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003*\u00020\u000fH\u0002\u001a\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003*\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u000fH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\nX\u008a\u0084\u0002"}, d2 = {"LOG_CATEGORY", "", "getSnappingResultList", "", "", "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "hasUnexpectedUpcomingClosures", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "(Lcom/mapbox/navigation/base/trip/model/RouteProgress;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "inGeometryRange", "", "Lcom/mapbox/navigation/base/utils/route/LegSilentWaypoints;", "geometryIndexStart", "geometryIndexEnd", "silentWaypoints", "Lcom/mapbox/api/directions/v5/models/RouteLeg;", "stepsGeometryToPoints", "Lcom/mapbox/geojson/Point;", "leg", "libnavigation-base_release", "legLastGeometryIndex"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = NavigationRouteUtils.LOG_CATEGORY)
public final class NavigationRouteUtils {

    @NotNull
    private static final String LOG_CATEGORY = "NavigationRouteUtils";

    /* JADX INFO: renamed from: com.mapbox.navigation.base.utils.route.NavigationRouteUtils$hasUnexpectedUpcomingClosures$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Z"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.base.utils.route.NavigationRouteUtils$hasUnexpectedUpcomingClosures$2", f = "RouteProgressEx.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super Boolean>, Object> {
        final /* synthetic */ RouteProgress $this_hasUnexpectedUpcomingClosures;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(RouteProgress routeProgress, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_hasUnexpectedUpcomingClosures = routeProgress;
        }

        /* JADX INFO: renamed from: invokeSuspend$lambda-4$lambda-1, reason: not valid java name */
        private static final int m1976invokeSuspend$lambda4$lambda1(Lazy<Integer> lazy) {
            return ((Number) lazy.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String()).intValue();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_hasUnexpectedUpcomingClosures, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            List snappingResultList = NavigationRouteUtils.getSnappingResultList(this.$this_hasUnexpectedUpcomingClosures.getNavigationRoute().getDirectionsRoute());
            RouteLegProgress currentLegProgress = this.$this_hasUnexpectedUpcomingClosures.getCurrentLegProgress();
            RouteProgressData routeProgressData = currentLegProgress != null ? new RouteProgressData(currentLegProgress.getLegIndex(), currentLegProgress.getGeometryIndex()) : null;
            Ref.IntRef intRef = new Ref.IntRef();
            List<RouteLeg> listLegs = this.$this_hasUnexpectedUpcomingClosures.getNavigationRoute().getDirectionsRoute().legs();
            if (listLegs != null) {
                final RouteProgress routeProgress = this.$this_hasUnexpectedUpcomingClosures;
                Iterator it = listLegs.iterator();
                int i7 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        f.u();
                    }
                    final RouteLeg routeLeg = (RouteLeg) next;
                    Lazy lazyB = LazyKt__LazyJVMKt.b(new Function0<Integer>() { // from class: com.mapbox.navigation.base.utils.route.NavigationRouteUtils$hasUnexpectedUpcomingClosures$2$1$legLastGeometryIndex$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final Integer invoke() {
                            DirectionsRoute directionsRoute = routeProgress.getNavigationRoute().getDirectionsRoute();
                            RouteLeg routeLeg2 = routeLeg;
                            Intrinsics.i(routeLeg2, "routeLeg");
                            return Integer.valueOf(f.m(NavigationRouteUtils.stepsGeometryToPoints(directionsRoute, routeLeg2)));
                        }
                    });
                    Intrinsics.i(routeLeg, "routeLeg");
                    List listSilentWaypoints = NavigationRouteUtils.silentWaypoints(routeLeg);
                    List listK = (List) CollectionsKt___CollectionsKt.j0(routeProgress.getNavigationRoute().getUnavoidableClosures$libnavigation_base_release(), i7);
                    if (listK == null) {
                        listK = f.k();
                    }
                    List<Closure> listClosures = routeLeg.closures();
                    if (listClosures != null) {
                        for (Closure closure : listClosures) {
                            if (!listK.contains(closure)) {
                                if (routeProgressData != null) {
                                    if (routeProgressData.getCurrentLegIndex() > i7) {
                                        continue;
                                    } else if (routeProgressData.getCurrentLegIndex() == i7) {
                                        int currentGeometryLegIndex = routeProgressData.getCurrentGeometryLegIndex();
                                        Integer numGeometryIndexStart = closure.geometryIndexStart();
                                        Intrinsics.i(numGeometryIndexStart, "closure.geometryIndexStart()");
                                        if (currentGeometryLegIndex >= numGeometryIndexStart.intValue()) {
                                            continue;
                                        }
                                    }
                                }
                                Integer numGeometryIndexStart2 = closure.geometryIndexStart();
                                Intrinsics.i(numGeometryIndexStart2, "closure.geometryIndexStart()");
                                int iIntValue = numGeometryIndexStart2.intValue();
                                Integer numGeometryIndexEnd = closure.geometryIndexEnd();
                                Intrinsics.i(numGeometryIndexEnd, "closure.geometryIndexEnd()");
                                List listInGeometryRange = NavigationRouteUtils.inGeometryRange(listSilentWaypoints, iIntValue, numGeometryIndexEnd.intValue());
                                RouteProgressData routeProgressData2 = routeProgressData;
                                if (!listInGeometryRange.isEmpty()) {
                                    Iterator it2 = listInGeometryRange.iterator();
                                    while (it2.hasNext()) {
                                        Iterator it3 = it;
                                        Boolean bool = (Boolean) CollectionsKt___CollectionsKt.j0(snappingResultList, intRef.f49117b + 1 + ((Number) it2.next()).intValue());
                                        if (bool == null || !bool.booleanValue()) {
                                            LoggerProviderKt.logD("Route with id [" + routeProgress.getNavigationRoute().getId() + "] has closure at leg index " + i7 + ", that overlaps silent (via) waypoint", NavigationRouteUtils.LOG_CATEGORY);
                                            return Boxing.a(true);
                                        }
                                        it = it3;
                                    }
                                }
                                Iterator it4 = it;
                                Integer numGeometryIndexStart3 = closure.geometryIndexStart();
                                if (numGeometryIndexStart3 == null || numGeometryIndexStart3.intValue() != 0) {
                                    Integer numGeometryIndexEnd2 = closure.geometryIndexEnd();
                                    int iM1976invokeSuspend$lambda4$lambda1 = m1976invokeSuspend$lambda4$lambda1(lazyB);
                                    if ((numGeometryIndexEnd2 == null || numGeometryIndexEnd2.intValue() != iM1976invokeSuspend$lambda4$lambda1) && listInGeometryRange.isEmpty()) {
                                        LoggerProviderKt.logD$default("Route with id [" + routeProgress.getNavigationRoute().getId() + "] has closure at leg index " + i7, (String) null, 2, (Object) null);
                                        return Boxing.a(true);
                                    }
                                }
                                Integer numGeometryIndexStart4 = closure.geometryIndexStart();
                                if (numGeometryIndexStart4 != null && numGeometryIndexStart4.intValue() == 0 && !Intrinsics.e(CollectionsKt___CollectionsKt.j0(snappingResultList, intRef.f49117b), Boxing.a(true))) {
                                    LoggerProviderKt.logD("Route with id [" + routeProgress.getNavigationRoute().getId() + "] has closure at the start of the leg, leg index " + i7, NavigationRouteUtils.LOG_CATEGORY);
                                    return Boxing.a(true);
                                }
                                Integer numGeometryIndexEnd3 = closure.geometryIndexEnd();
                                int iM1976invokeSuspend$lambda4$lambda2 = m1976invokeSuspend$lambda4$lambda1(lazyB);
                                if (numGeometryIndexEnd3 != null && numGeometryIndexEnd3.intValue() == iM1976invokeSuspend$lambda4$lambda2 && !Intrinsics.e(CollectionsKt___CollectionsKt.j0(snappingResultList, intRef.f49117b + listSilentWaypoints.size() + 1), Boxing.a(true))) {
                                    LoggerProviderKt.logD("Route with id [" + routeProgress.getNavigationRoute().getId() + "] has closure at the end of the leg, leg index " + i7, NavigationRouteUtils.LOG_CATEGORY);
                                    return Boxing.a(true);
                                }
                                routeProgressData = routeProgressData2;
                                it = it4;
                            }
                        }
                    }
                    RouteProgressData routeProgressData3 = routeProgressData;
                    Iterator it5 = it;
                    intRef.f49117b = intRef.f49117b + listSilentWaypoints.size() + 1;
                    i7 = i8;
                    routeProgressData = routeProgressData3;
                    it = it5;
                }
            }
            return Boxing.a(false);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Boolean> getSnappingResultList(DirectionsRoute directionsRoute) {
        Boolean bool;
        Boolean bool2;
        RouteOptions routeOptions = directionsRoute.routeOptions();
        List<Boolean> listSnappingIncludeClosuresList = routeOptions == null ? null : routeOptions.snappingIncludeClosuresList();
        RouteOptions routeOptions2 = directionsRoute.routeOptions();
        List<Boolean> listSnappingIncludeStaticClosuresList = routeOptions2 != null ? routeOptions2.snappingIncludeStaticClosuresList() : null;
        ArrayList arrayList = new ArrayList();
        int iMax = Math.max(listSnappingIncludeClosuresList == null ? 0 : listSnappingIncludeClosuresList.size(), listSnappingIncludeStaticClosuresList == null ? 0 : listSnappingIncludeStaticClosuresList.size());
        if (iMax > 0) {
            int i7 = 0;
            while (true) {
                int i8 = i7 + 1;
                arrayList.add(Boolean.valueOf(((listSnappingIncludeClosuresList == null || (bool2 = (Boolean) CollectionsKt___CollectionsKt.j0(listSnappingIncludeClosuresList, i7)) == null || !bool2.booleanValue()) && (listSnappingIncludeStaticClosuresList == null || (bool = (Boolean) CollectionsKt___CollectionsKt.j0(listSnappingIncludeStaticClosuresList, i7)) == null || !bool.booleanValue())) ? false : true));
                if (i8 >= iMax) {
                    break;
                }
                i7 = i8;
            }
        }
        return arrayList;
    }

    @ExperimentalPreviewMapboxNavigationAPI
    @Nullable
    public static final Object hasUnexpectedUpcomingClosures(@NotNull RouteProgress routeProgress, @NotNull Continuation<? super Boolean> continuation) {
        return j.g(d1.a(), new AnonymousClass2(routeProgress, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Integer> inGeometryRange(List<LegSilentWaypoints> list, int i7, int i8) {
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        for (Object obj : list) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                f.u();
            }
            int geometryIndex = ((LegSilentWaypoints) obj).getGeometryIndex();
            Integer numValueOf = (i7 > geometryIndex || geometryIndex > i8) ? null : Integer.valueOf(i9);
            if (numValueOf != null) {
                arrayList.add(numValueOf);
            }
            i9 = i10;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<LegSilentWaypoints> silentWaypoints(RouteLeg routeLeg) {
        ArrayList arrayList;
        List<SilentWaypoint> listViaWaypoints = routeLeg.viaWaypoints();
        if (listViaWaypoints == null) {
            arrayList = null;
        } else {
            List<SilentWaypoint> list = listViaWaypoints;
            ArrayList arrayList2 = new ArrayList(g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(new LegSilentWaypoints(((SilentWaypoint) it.next()).geometryIndex()));
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? f.k() : arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Point> stepsGeometryToPoints(DirectionsRoute directionsRoute, RouteLeg routeLeg) {
        ArrayList arrayList = new ArrayList();
        List<LegStep> listSteps = routeLeg.steps();
        if (listSteps != null) {
            int i7 = 0;
            for (Object obj : listSteps) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    f.u();
                }
                LegStep legStep = (LegStep) obj;
                Intrinsics.i(legStep, "legStep");
                List<Point> listStepGeometryToPoints = DecodeUtils.stepGeometryToPoints(directionsRoute, legStep);
                List<Point> listW0 = listStepGeometryToPoints.size() == 2 ? CollectionsKt___CollectionsKt.W0(listStepGeometryToPoints) : listStepGeometryToPoints;
                if (i7 != 0) {
                    listW0 = CollectionsKt___CollectionsKt.a0(listW0, 1);
                }
                arrayList.addAll(listW0);
                i7 = i8;
            }
        }
        return arrayList;
    }
}
