package com.mapbox.maps.plugin.scalebar;

import com.mapbox.maps.plugin.MapPlugin;
import com.mapbox.maps.plugin.Plugin;
import com.mapbox.maps.plugin.delegates.MapPluginProviderDelegate;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"scalebar", "Lcom/mapbox/maps/plugin/scalebar/ScaleBarPlugin;", "Lcom/mapbox/maps/plugin/delegates/MapPluginProviderDelegate;", "getScaleBar", "(Lcom/mapbox/maps/plugin/delegates/MapPluginProviderDelegate;)Lcom/mapbox/maps/plugin/scalebar/ScaleBarPlugin;", "plugin-scalebar_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "ScaleBarUtils")
public final class ScaleBarUtils {
    @JvmName(name = "getScaleBar")
    @NotNull
    public static final ScaleBarPlugin getScaleBar(@NotNull MapPluginProviderDelegate mapPluginProviderDelegate) {
        Intrinsics.j(mapPluginProviderDelegate, "<this>");
        MapPlugin plugin = mapPluginProviderDelegate.getPlugin(Plugin.MAPBOX_SCALEBAR_PLUGIN_ID);
        Intrinsics.g(plugin);
        return (ScaleBarPlugin) plugin;
    }
}
