package com.mapbox.maps.plugin.overlay;

import com.mapbox.maps.MapboxExperimental;
import com.mapbox.maps.plugin.MapPlugin;
import com.mapbox.maps.plugin.Plugin;
import com.mapbox.maps.plugin.delegates.MapPluginProviderDelegate;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"mapboxOverlay", "Lcom/mapbox/maps/plugin/overlay/MapOverlayPlugin;", "Lcom/mapbox/maps/plugin/delegates/MapPluginProviderDelegate;", "getOverlay$annotations", "(Lcom/mapbox/maps/plugin/delegates/MapPluginProviderDelegate;)V", "getOverlay", "(Lcom/mapbox/maps/plugin/delegates/MapPluginProviderDelegate;)Lcom/mapbox/maps/plugin/overlay/MapOverlayPlugin;", "plugin-overlay_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "MapOverlayUtils")
public final class MapOverlayUtils {
    @JvmName(name = "getOverlay")
    @NotNull
    public static final MapOverlayPlugin getOverlay(@NotNull MapPluginProviderDelegate mapPluginProviderDelegate) {
        Intrinsics.j(mapPluginProviderDelegate, "<this>");
        MapPlugin plugin = mapPluginProviderDelegate.getPlugin(Plugin.MAPBOX_MAP_OVERLAY_PLUGIN_ID);
        Intrinsics.g(plugin);
        return (MapOverlayPlugin) plugin;
    }

    @MapboxExperimental
    public static /* synthetic */ void getOverlay$annotations(MapPluginProviderDelegate mapPluginProviderDelegate) {
    }
}
