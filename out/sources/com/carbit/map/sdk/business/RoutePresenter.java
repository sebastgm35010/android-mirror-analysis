package com.carbit.map.sdk.business;

import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.utils.MapSettingUtil;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.MapboxDirections;
import com.mapbox.api.directions.v5.models.DirectionsResponse;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.extensions.RouteOptionsExtensions;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002JL\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00112\u0018\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0004\u0012\u00020\r0\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/carbit/map/sdk/business/RoutePresenter;", "", "()V", "TAG", "", "buildRouteOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "origin", "Lcom/mapbox/geojson/Point;", RouteLayerConstants.WAYPOINT_DESTINATION_VALUE, "requestRouteType", "", "requestRoutes", "", "originPoint", "destinationPoint", "onError", "Lkotlin/Function0;", "onResponse", "Lkotlin/Function1;", "", "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoutePresenter {

    @NotNull
    public static final RoutePresenter INSTANCE = new RoutePresenter();

    @NotNull
    private static final String TAG = "RoutePresenter";

    private RoutePresenter() {
    }

    private final RouteOptions buildRouteOptions(Point origin, Point destination, int requestRouteType) {
        String str;
        String str2 = MapSettingUtil.INSTANCE.isMetricUnits() ? DirectionsCriteria.METRIC : DirectionsCriteria.IMPERIAL;
        RouteOptions.Builder builder = RouteOptions.builder();
        Intrinsics.i(builder, "builder()");
        if (requestRouteType == 1) {
            str = "driving";
        } else if (requestRouteType != 2) {
            str = requestRouteType != 3 ? DirectionsCriteria.PROFILE_DRIVING_TRAFFIC : "walking";
        } else {
            str = "cycling";
        }
        RouteOptions.Builder builderLanguage = RouteOptionsExtensions.coordinates(RouteOptionsExtensions.applyDefaultNavigationOptions(builder, str), origin, null, destination).language(Locale.getDefault().getLanguage());
        Boolean bool = Boolean.TRUE;
        RouteOptions routeOptionsBuild = builderLanguage.alternatives(bool).voiceInstructions(bool).steps(bool).voiceUnits(str2).build();
        Intrinsics.i(routeOptionsBuild, "builder()\n            .a…nit)\n            .build()");
        return routeOptionsBuild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void requestRoutes$default(RoutePresenter routePresenter, Point point, Point point2, int i7, Function0 function0, Function1 function1, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            i7 = 0;
        }
        int i9 = i7;
        if ((i8 & 8) != 0) {
            function0 = null;
        }
        routePresenter.requestRoutes(point, point2, i9, function0, function1);
    }

    public final void requestRoutes(@NotNull Point originPoint, @NotNull Point destinationPoint, int requestRouteType, @Nullable final Function0<Unit> onError, @NotNull final Function1<? super List<? extends DirectionsRoute>, Unit> onResponse) {
        Intrinsics.j(originPoint, "originPoint");
        Intrinsics.j(destinationPoint, "destinationPoint");
        Intrinsics.j(onResponse, "onResponse");
        L.d(TAG, "requestRoutes");
        MapboxDirections.builder().routeOptions(buildRouteOptions(originPoint, destinationPoint, requestRouteType)).accessToken(CarbitMapSDK.INSTANCE.getMapboxAccessToken()).build().enqueueCall(new Callback<DirectionsResponse>() { // from class: com.carbit.map.sdk.business.RoutePresenter.requestRoutes.1
            @Override // retrofit2.Callback
            public void onFailure(@NotNull Call<DirectionsResponse> call, @NotNull Throwable t6) {
                Intrinsics.j(call, "call");
                Intrinsics.j(t6, "t");
                L.e(RoutePresenter.TAG, Intrinsics.s("requestDirectionRoute failed: ", t6.getMessage()));
                Function0<Unit> function0 = onError;
                if (function0 == null) {
                    return;
                }
                function0.invoke();
            }

            @Override // retrofit2.Callback
            public void onResponse(@NotNull Call<DirectionsResponse> call, @NotNull Response<DirectionsResponse> response) {
                Intrinsics.j(call, "call");
                Intrinsics.j(response, "response");
                DirectionsResponse directionsResponseBody = response.body();
                if (directionsResponseBody == null) {
                    L.e(RoutePresenter.TAG, "No routes found, make sure you set the right user and access token.");
                    Function0<Unit> function0 = onError;
                    if (function0 == null) {
                        return;
                    }
                    function0.invoke();
                    return;
                }
                if (!directionsResponseBody.routes().isEmpty()) {
                    Function1<List<? extends DirectionsRoute>, Unit> function1 = onResponse;
                    List<DirectionsRoute> listRoutes = directionsResponseBody.routes();
                    Intrinsics.i(listRoutes, "body.routes()");
                    function1.invoke(listRoutes);
                    return;
                }
                L.e(RoutePresenter.TAG, "No routes found");
                Function0<Unit> function2 = onError;
                if (function2 == null) {
                    return;
                }
                function2.invoke();
            }
        });
    }
}
