package com.mapbox.navigation.ui.shield.api;

import com.mapbox.api.directions.v5.models.BannerComponents;
import com.mapbox.api.directions.v5.models.MapboxShield;
import com.mapbox.navigation.base.road.model.Road;
import com.mapbox.navigation.base.road.model.RoadComponent;
import com.mapbox.navigation.ui.shield.RoadShieldContentManagerContainer;
import com.mapbox.navigation.ui.shield.internal.model.RouteShieldToDownload;
import com.mapbox.navigation.ui.shield.internal.model.ShieldSpriteToDownload;
import com.mapbox.navigation.ui.shield.model.RouteShieldCallback;
import com.mapbox.navigation.utils.internal.InternalJobControlFactory;
import com.mapbox.navigation.utils.internal.JobControl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l;
import kotlinx.coroutines.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ4\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\t\u001a\u00020\b2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0006\u0010\f\u001a\u00020\rJ<\u0010\t\u001a\u00020\b2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\rJ#\u0010\u0015\u001a\u00020\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00132\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u0018J0\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u0013*\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J6\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u0013*\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/mapbox/navigation/ui/shield/api/MapboxRouteShieldApi;", "", "()V", "contentManager", "Lcom/mapbox/navigation/ui/shield/RoadShieldContentManagerContainer;", "mainJob", "Lcom/mapbox/navigation/utils/internal/JobControl;", "cancel", "", "getRouteShields", "road", "Lcom/mapbox/navigation/base/road/model/Road;", "callback", "Lcom/mapbox/navigation/ui/shield/model/RouteShieldCallback;", "userId", "", "styleId", "accessToken", "bannerComponents", "", "Lcom/mapbox/api/directions/v5/models/BannerComponents;", "getRouteShieldsInternal", "shieldsToDownload", "Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload;", "getRouteShieldsInternal$libnavui_shield_release", "findShieldsToDownload", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxRouteShieldApi {

    @NotNull
    private final RoadShieldContentManagerContainer contentManager = RoadShieldContentManagerContainer.INSTANCE;

    @NotNull
    private final JobControl mainJob = InternalJobControlFactory.INSTANCE.createMainScopeJobControl();

    private final List<RouteShieldToDownload> findShieldsToDownload(List<? extends BannerComponents> list, String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        for (BannerComponents bannerComponents : list) {
            RouteShieldToDownload mapboxDesign = null;
            if (Intrinsics.e(bannerComponents.type(), BannerComponents.ICON)) {
                String strImageBaseUrl = bannerComponents.imageBaseUrl();
                RouteShieldToDownload.MapboxLegacy mapboxLegacy = strImageBaseUrl != null ? new RouteShieldToDownload.MapboxLegacy(strImageBaseUrl) : null;
                MapboxShield mapboxShield = bannerComponents.mapboxShield();
                if (str != null && str2 != null && mapboxShield != null && str3 != null) {
                    mapboxDesign = new RouteShieldToDownload.MapboxDesign(new ShieldSpriteToDownload(str, str2), str3, mapboxShield, mapboxLegacy);
                }
                if (mapboxDesign == null) {
                    mapboxDesign = mapboxLegacy;
                }
            }
            if (mapboxDesign != null) {
                arrayList.add(mapboxDesign);
            }
        }
        return arrayList;
    }

    public final void cancel() {
        this.contentManager.cancelAll();
        Iterator f52632a = this.mainJob.getJob().getChildren().getF52632a();
        while (f52632a.hasNext()) {
            z1.a.a((z1) f52632a.next(), null, 1, null);
        }
    }

    public final void getRouteShields(@Nullable List<? extends BannerComponents> bannerComponents, @NotNull RouteShieldCallback callback) {
        Intrinsics.j(callback, "callback");
        getRouteShields(bannerComponents, (String) null, (String) null, (String) null, callback);
    }

    public final void getRouteShieldsInternal$libnavui_shield_release(@NotNull List<? extends RouteShieldToDownload> shieldsToDownload, @NotNull RouteShieldCallback callback) {
        Intrinsics.j(shieldsToDownload, "shieldsToDownload");
        Intrinsics.j(callback, "callback");
        l.d(this.mainJob.getScope(), null, null, new MapboxRouteShieldApi$getRouteShieldsInternal$1(this, shieldsToDownload, callback, null), 3, null);
    }

    public final void getRouteShields(@Nullable List<? extends BannerComponents> bannerComponents, @Nullable String userId, @Nullable String styleId, @Nullable String accessToken, @NotNull RouteShieldCallback callback) {
        Intrinsics.j(callback, "callback");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(bannerComponents == null ? f.k() : findShieldsToDownload(bannerComponents, userId, styleId, accessToken));
        getRouteShieldsInternal$libnavui_shield_release(arrayList, callback);
    }

    public final void getRouteShields(@NotNull Road road, @NotNull RouteShieldCallback callback) {
        Intrinsics.j(road, "road");
        Intrinsics.j(callback, "callback");
        getRouteShields(road, (String) null, (String) null, (String) null, callback);
    }

    public final void getRouteShields(@NotNull Road road, @Nullable String userId, @Nullable String styleId, @Nullable String accessToken, @NotNull RouteShieldCallback callback) {
        Intrinsics.j(road, "road");
        Intrinsics.j(callback, "callback");
        getRouteShieldsInternal$libnavui_shield_release(findShieldsToDownload(road, accessToken, userId, styleId), callback);
    }

    private final List<RouteShieldToDownload> findShieldsToDownload(Road road, String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        for (RoadComponent roadComponent : road.getComponents()) {
            String imageBaseUrl = roadComponent.getImageBaseUrl();
            RouteShieldToDownload.MapboxDesign mapboxDesign = null;
            RouteShieldToDownload.MapboxLegacy mapboxLegacy = imageBaseUrl != null ? new RouteShieldToDownload.MapboxLegacy(imageBaseUrl) : null;
            if (str2 != null && str3 != null && str != null && roadComponent.getShield() != null) {
                ShieldSpriteToDownload shieldSpriteToDownload = new ShieldSpriteToDownload(str2, str3);
                MapboxShield shield = roadComponent.getShield();
                Intrinsics.g(shield);
                mapboxDesign = new RouteShieldToDownload.MapboxDesign(shieldSpriteToDownload, str, shield, mapboxLegacy);
            }
            if (mapboxDesign != null) {
                arrayList.add(mapboxDesign);
            } else if (mapboxLegacy != null) {
                arrayList.add(mapboxLegacy);
            }
        }
        return arrayList;
    }
}
