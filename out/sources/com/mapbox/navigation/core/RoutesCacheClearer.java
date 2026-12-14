package com.mapbox.navigation.core;

import com.mapbox.navigation.base.internal.DecodeUtilsExKt;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.utils.DecodeUtils;
import com.mapbox.navigation.core.directions.session.RoutesObserver;
import com.mapbox.navigation.core.directions.session.RoutesUpdatedResult;
import com.mapbox.navigation.core.preview.RoutesPreview;
import com.mapbox.navigation.core.preview.RoutesPreviewObserver;
import com.mapbox.navigation.core.preview.RoutesPreviewUpdate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/core/RoutesCacheClearer;", "Lcom/mapbox/navigation/core/directions/session/RoutesObserver;", "Lcom/mapbox/navigation/core/preview/RoutesPreviewObserver;", "()V", "currentActiveRoutes", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "currentPreviewsRoutes", "onRoutesChanged", "", "result", "Lcom/mapbox/navigation/core/directions/session/RoutesUpdatedResult;", "routesPreviewUpdated", "update", "Lcom/mapbox/navigation/core/preview/RoutesPreviewUpdate;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoutesCacheClearer implements RoutesObserver, RoutesPreviewObserver {

    @NotNull
    private List<NavigationRoute> currentActiveRoutes = kotlin.collections.f.k();

    @Nullable
    private List<NavigationRoute> currentPreviewsRoutes;

    @Override // com.mapbox.navigation.core.directions.session.RoutesObserver
    public void onRoutesChanged(@NotNull RoutesUpdatedResult result) {
        List listK;
        List<NavigationRoute> list;
        Intrinsics.j(result, "result");
        this.currentActiveRoutes = result.getNavigationRoutes();
        if (result.getNavigationRoutes().isEmpty() && ((list = this.currentPreviewsRoutes) == null || list.isEmpty())) {
            DecodeUtilsExKt.clearCache(DecodeUtils.INSTANCE);
            return;
        }
        DecodeUtils decodeUtils = DecodeUtils.INSTANCE;
        List<NavigationRoute> navigationRoutes = result.getNavigationRoutes();
        ArrayList arrayList = new ArrayList(g.v(navigationRoutes, 10));
        Iterator<T> it = navigationRoutes.iterator();
        while (it.hasNext()) {
            arrayList.add(((NavigationRoute) it.next()).getDirectionsRoute());
        }
        List<NavigationRoute> list2 = this.currentPreviewsRoutes;
        if (list2 == null) {
            listK = null;
        } else {
            List<NavigationRoute> list3 = list2;
            ArrayList arrayList2 = new ArrayList(g.v(list3, 10));
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((NavigationRoute) it2.next()).getDirectionsRoute());
            }
            listK = arrayList2;
        }
        if (listK == null) {
            listK = kotlin.collections.f.k();
        }
        DecodeUtilsExKt.clearCacheExceptFor(decodeUtils, CollectionsKt___CollectionsKt.A0(arrayList, listK));
    }

    @Override // com.mapbox.navigation.core.preview.RoutesPreviewObserver
    public void routesPreviewUpdated(@NotNull RoutesPreviewUpdate update) {
        Intrinsics.j(update, "update");
        RoutesPreview routesPreview = update.getRoutesPreview();
        this.currentPreviewsRoutes = routesPreview == null ? null : routesPreview.getRoutesList();
        RoutesPreview routesPreview2 = update.getRoutesPreview();
        List<NavigationRoute> routesList = routesPreview2 != null ? routesPreview2.getRoutesList() : null;
        if ((routesList == null || routesList.isEmpty()) && this.currentActiveRoutes.isEmpty()) {
            DecodeUtilsExKt.clearCache(DecodeUtils.INSTANCE);
        }
    }
}
