package net.easyconn.carman.bridge;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface BMapBridgeInterface {
    boolean getAuthKeyResult();

    boolean getAuthMiniResult();

    @Nullable
    BMapBridge.BikeNaviInfo getBikeNaviInfo();

    @Nullable
    BMapBridge.NavigationInfo getNavigationInfo();

    @Nullable
    BMapBridge.RoutePlanInfo getRoutePlanInfo();

    @NonNull
    BMapBridge.Vehicle getVehicleType();

    void initialize(@NonNull Application application, boolean z6, boolean z7, @Nullable BMapBridge.LicenseListener licenseListener);

    boolean isNavigation();

    void loadMiniAuth(@NonNull String str, @NonNull String str2, @Nullable BMapBridge.LicenseListener licenseListener);

    void onExitRoutePlan();

    void planRoute(Context context, BMapBridge.RoutePlanInfo routePlanInfo);

    void planRoute(BMapBridge.RoutePlanInfo routePlanInfo);

    void registerBikeDataCallBack(BMapBridge.BikeDataInterface bikeDataInterface);

    void registerMapStatusCallback(BMapBridge.OnMapStatusCallback onMapStatusCallback);

    void registerNaviDataCallBack(BMapBridge.NaviDataInterface naviDataInterface);

    void registerNaviStatusCallback(BMapBridge.OnNaviStatusCallback onNaviStatusCallback);

    void registerNaviViewCallBack(BMapBridge.NaviViewInterface naviViewInterface);

    void registerPreferenceCallback(BMapBridge.RoutePreferenceChangeListener routePreferenceChangeListener);

    void registerRoutePlanListener(BMapBridge.RoutePlanListener routePlanListener);

    void registerSearchResultListener(BMapBridge.OnSearchResultCallback onSearchResultCallback);

    void release();

    void searchSuggestion(@NonNull String str, @NonNull String str2);

    void setPreference(String str);

    void setPreference(BMapBridge.Preference preference);

    void setVehicleType(BMapBridge.Vehicle vehicle);

    void startNavigation(@Nullable BMapBridge.StartType startType);

    void stopNavigation(@Nullable BMapBridge.StopType stopType);

    void unregisterBikeDataCallBack(BMapBridge.BikeDataInterface bikeDataInterface);

    void unregisterMapStatusCallback(BMapBridge.OnMapStatusCallback onMapStatusCallback);

    void unregisterNaviDataCallBack(BMapBridge.NaviDataInterface naviDataInterface);

    void unregisterNaviStatusCallback(BMapBridge.OnNaviStatusCallback onNaviStatusCallback);

    void unregisterNaviViewCallBack(BMapBridge.NaviViewInterface naviViewInterface);

    void unregisterPreferenceCallback(BMapBridge.RoutePreferenceChangeListener routePreferenceChangeListener);

    void unregisterRoutePlanListener(BMapBridge.RoutePlanListener routePlanListener);

    void unregisterSearchResultListener(BMapBridge.OnSearchResultCallback onSearchResultCallback);
}
