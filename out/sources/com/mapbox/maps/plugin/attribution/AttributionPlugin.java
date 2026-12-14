package com.mapbox.maps.plugin.attribution;

import android.view.View;
import com.mapbox.maps.plugin.LifecyclePlugin;
import com.mapbox.maps.plugin.ViewPlugin;
import com.mapbox.maps.plugin.attribution.generated.AttributionSettingsInterface;
import com.mapbox.maps.plugin.delegates.MapAttributionDelegate;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/mapbox/maps/plugin/attribution/AttributionPlugin;", "Lcom/mapbox/maps/plugin/ViewPlugin;", "Lcom/mapbox/maps/plugin/LifecyclePlugin;", "Lcom/mapbox/maps/plugin/attribution/generated/AttributionSettingsInterface;", "getMapAttributionDelegate", "Lcom/mapbox/maps/plugin/delegates/MapAttributionDelegate;", "setCustomAttributionDialogManager", "", "dialogManager", "Lcom/mapbox/maps/plugin/attribution/AttributionDialogManager;", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface AttributionPlugin extends ViewPlugin, LifecyclePlugin, AttributionSettingsInterface {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static void cleanup(@NotNull AttributionPlugin attributionPlugin) {
            Intrinsics.j(attributionPlugin, "this");
            ViewPlugin.DefaultImpls.cleanup(attributionPlugin);
        }

        public static void initialize(@NotNull AttributionPlugin attributionPlugin) {
            Intrinsics.j(attributionPlugin, "this");
            ViewPlugin.DefaultImpls.initialize(attributionPlugin);
        }

        public static void onDelegateProvider(@NotNull AttributionPlugin attributionPlugin, @NotNull MapDelegateProvider delegateProvider) {
            Intrinsics.j(attributionPlugin, "this");
            Intrinsics.j(delegateProvider, "delegateProvider");
            ViewPlugin.DefaultImpls.onDelegateProvider(attributionPlugin, delegateProvider);
        }

        public static void onPluginView(@NotNull AttributionPlugin attributionPlugin, @NotNull View view) {
            Intrinsics.j(attributionPlugin, "this");
            Intrinsics.j(view, "view");
            ViewPlugin.DefaultImpls.onPluginView(attributionPlugin, view);
        }

        public static void onStart(@NotNull AttributionPlugin attributionPlugin) {
            Intrinsics.j(attributionPlugin, "this");
            LifecyclePlugin.DefaultImpls.onStart(attributionPlugin);
        }

        public static void onStop(@NotNull AttributionPlugin attributionPlugin) {
            Intrinsics.j(attributionPlugin, "this");
            LifecyclePlugin.DefaultImpls.onStop(attributionPlugin);
        }
    }

    @NotNull
    MapAttributionDelegate getMapAttributionDelegate();

    void setCustomAttributionDialogManager(@NotNull AttributionDialogManager dialogManager);
}
