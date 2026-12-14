package com.mapbox.maps.plugin.compass;

import android.view.View;
import com.mapbox.maps.plugin.LifecyclePlugin;
import com.mapbox.maps.plugin.MapCameraPlugin;
import com.mapbox.maps.plugin.ViewPlugin;
import com.mapbox.maps.plugin.compass.generated.CompassSettingsInterface;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0006H&J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\u000b"}, d2 = {"Lcom/mapbox/maps/plugin/compass/CompassPlugin;", "Lcom/mapbox/maps/plugin/ViewPlugin;", "Lcom/mapbox/maps/plugin/MapCameraPlugin;", "Lcom/mapbox/maps/plugin/LifecyclePlugin;", "Lcom/mapbox/maps/plugin/compass/generated/CompassSettingsInterface;", "addCompassClickListener", "", "onClickListener", "Lcom/mapbox/maps/plugin/compass/OnCompassClickListener;", "onCompassClicked", "removeCompassClickListener", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface CompassPlugin extends ViewPlugin, MapCameraPlugin, LifecyclePlugin, CompassSettingsInterface {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static void cleanup(@NotNull CompassPlugin compassPlugin) {
            Intrinsics.j(compassPlugin, "this");
            ViewPlugin.DefaultImpls.cleanup(compassPlugin);
        }

        public static void initialize(@NotNull CompassPlugin compassPlugin) {
            Intrinsics.j(compassPlugin, "this");
            ViewPlugin.DefaultImpls.initialize(compassPlugin);
        }

        public static void onDelegateProvider(@NotNull CompassPlugin compassPlugin, @NotNull MapDelegateProvider delegateProvider) {
            Intrinsics.j(compassPlugin, "this");
            Intrinsics.j(delegateProvider, "delegateProvider");
            ViewPlugin.DefaultImpls.onDelegateProvider(compassPlugin, delegateProvider);
        }

        public static void onPluginView(@NotNull CompassPlugin compassPlugin, @NotNull View view) {
            Intrinsics.j(compassPlugin, "this");
            Intrinsics.j(view, "view");
            ViewPlugin.DefaultImpls.onPluginView(compassPlugin, view);
        }

        public static void onStart(@NotNull CompassPlugin compassPlugin) {
            Intrinsics.j(compassPlugin, "this");
            LifecyclePlugin.DefaultImpls.onStart(compassPlugin);
        }

        public static void onStop(@NotNull CompassPlugin compassPlugin) {
            Intrinsics.j(compassPlugin, "this");
            LifecyclePlugin.DefaultImpls.onStop(compassPlugin);
        }
    }

    void addCompassClickListener(@NotNull OnCompassClickListener onClickListener);

    void onCompassClicked();

    void removeCompassClickListener(@NotNull OnCompassClickListener onClickListener);
}
