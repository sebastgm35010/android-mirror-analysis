package com.mapbox.maps.plugin.logo;

import android.view.View;
import com.mapbox.maps.plugin.ViewPlugin;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import com.mapbox.maps.plugin.logo.generated.LogoSettingsInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/maps/plugin/logo/LogoPlugin;", "Lcom/mapbox/maps/plugin/ViewPlugin;", "Lcom/mapbox/maps/plugin/logo/generated/LogoSettingsInterface;", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface LogoPlugin extends ViewPlugin, LogoSettingsInterface {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static void cleanup(@NotNull LogoPlugin logoPlugin) {
            Intrinsics.j(logoPlugin, "this");
            ViewPlugin.DefaultImpls.cleanup(logoPlugin);
        }

        public static void initialize(@NotNull LogoPlugin logoPlugin) {
            Intrinsics.j(logoPlugin, "this");
            ViewPlugin.DefaultImpls.initialize(logoPlugin);
        }

        public static void onDelegateProvider(@NotNull LogoPlugin logoPlugin, @NotNull MapDelegateProvider delegateProvider) {
            Intrinsics.j(logoPlugin, "this");
            Intrinsics.j(delegateProvider, "delegateProvider");
            ViewPlugin.DefaultImpls.onDelegateProvider(logoPlugin, delegateProvider);
        }

        public static void onPluginView(@NotNull LogoPlugin logoPlugin, @NotNull View view) {
            Intrinsics.j(logoPlugin, "this");
            Intrinsics.j(view, "view");
            ViewPlugin.DefaultImpls.onPluginView(logoPlugin, view);
        }
    }
}
