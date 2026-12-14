package com.mapbox.navigation.ui.shield.model;

import com.mapbox.api.directions.v5.models.MapboxShield;
import com.mapbox.api.directions.v5.models.ShieldSprite;
import com.mapbox.navigation.base.ExperimentalMapboxNavigationAPI;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@ExperimentalMapboxNavigationAPI
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J \u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0006H\u0007¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/ui/shield/model/RouteShieldFactory;", "", "()V", "buildRouteShield", "Lcom/mapbox/navigation/ui/shield/model/RouteShield$MapboxDesignedShield;", "downloadUrl", "", "byteArray", "", "mapboxShield", "Lcom/mapbox/api/directions/v5/models/MapboxShield;", "shieldSprite", "Lcom/mapbox/api/directions/v5/models/ShieldSprite;", "Lcom/mapbox/navigation/ui/shield/model/RouteShield$MapboxLegacyShield;", "initialUrl", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteShieldFactory {

    @NotNull
    public static final RouteShieldFactory INSTANCE = new RouteShieldFactory();

    private RouteShieldFactory() {
    }

    @JvmStatic
    @NotNull
    public static final RouteShield.MapboxLegacyShield buildRouteShield(@NotNull String downloadUrl, @NotNull byte[] byteArray, @NotNull String initialUrl) {
        Intrinsics.j(downloadUrl, "downloadUrl");
        Intrinsics.j(byteArray, "byteArray");
        Intrinsics.j(initialUrl, "initialUrl");
        return new RouteShield.MapboxLegacyShield(downloadUrl, byteArray, initialUrl);
    }

    @JvmStatic
    @NotNull
    public static final RouteShield.MapboxDesignedShield buildRouteShield(@NotNull String downloadUrl, @NotNull byte[] byteArray, @NotNull MapboxShield mapboxShield, @NotNull ShieldSprite shieldSprite) {
        Intrinsics.j(downloadUrl, "downloadUrl");
        Intrinsics.j(byteArray, "byteArray");
        Intrinsics.j(mapboxShield, "mapboxShield");
        Intrinsics.j(shieldSprite, "shieldSprite");
        return new RouteShield.MapboxDesignedShield(downloadUrl, byteArray, mapboxShield, shieldSprite);
    }
}
