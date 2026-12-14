package com.mapbox.maps.plugin;

import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001JC\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH&¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/mapbox/maps/plugin/MapCameraPlugin;", "Lcom/mapbox/maps/plugin/MapPlugin;", "onCameraMove", "", f.C, "", "lon", "zoom", "pitch", "bearing", "padding", "", "(DDDDD[Ljava/lang/Double;)V", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface MapCameraPlugin extends MapPlugin {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static void cleanup(@NotNull MapCameraPlugin mapCameraPlugin) {
            Intrinsics.j(mapCameraPlugin, "this");
            MapPlugin.DefaultImpls.cleanup(mapCameraPlugin);
        }

        public static void initialize(@NotNull MapCameraPlugin mapCameraPlugin) {
            Intrinsics.j(mapCameraPlugin, "this");
            MapPlugin.DefaultImpls.initialize(mapCameraPlugin);
        }

        public static void onDelegateProvider(@NotNull MapCameraPlugin mapCameraPlugin, @NotNull MapDelegateProvider delegateProvider) {
            Intrinsics.j(mapCameraPlugin, "this");
            Intrinsics.j(delegateProvider, "delegateProvider");
            MapPlugin.DefaultImpls.onDelegateProvider(mapCameraPlugin, delegateProvider);
        }
    }

    void onCameraMove(double lat, double lon, double zoom, double pitch, double bearing, @NotNull Double[] padding);
}
