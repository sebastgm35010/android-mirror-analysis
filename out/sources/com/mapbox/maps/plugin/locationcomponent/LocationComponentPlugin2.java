package com.mapbox.maps.plugin.locationcomponent;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettingsInterface2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\b"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/LocationComponentPlugin2;", "Lcom/mapbox/maps/plugin/locationcomponent/LocationComponentPlugin;", "Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettingsInterface2;", "addOnIndicatorAccuracyRadiusChangedListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorAccuracyRadiusChangedListener;", "removeOnIndicatorAccuracyRadiusChangedListener", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface LocationComponentPlugin2 extends LocationComponentPlugin, LocationComponentSettingsInterface2 {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static void cleanup(@NotNull LocationComponentPlugin2 locationComponentPlugin2) {
            Intrinsics.j(locationComponentPlugin2, "this");
            LocationComponentPlugin.DefaultImpls.cleanup(locationComponentPlugin2);
        }

        public static void initialize(@NotNull LocationComponentPlugin2 locationComponentPlugin2) {
            Intrinsics.j(locationComponentPlugin2, "this");
            LocationComponentPlugin.DefaultImpls.initialize(locationComponentPlugin2);
        }

        public static void onDelegateProvider(@NotNull LocationComponentPlugin2 locationComponentPlugin2, @NotNull MapDelegateProvider delegateProvider) {
            Intrinsics.j(locationComponentPlugin2, "this");
            Intrinsics.j(delegateProvider, "delegateProvider");
            LocationComponentPlugin.DefaultImpls.onDelegateProvider(locationComponentPlugin2, delegateProvider);
        }

        public static void onStart(@NotNull LocationComponentPlugin2 locationComponentPlugin2) {
            Intrinsics.j(locationComponentPlugin2, "this");
            LocationComponentPlugin.DefaultImpls.onStart(locationComponentPlugin2);
        }

        public static void onStop(@NotNull LocationComponentPlugin2 locationComponentPlugin2) {
            Intrinsics.j(locationComponentPlugin2, "this");
            LocationComponentPlugin.DefaultImpls.onStop(locationComponentPlugin2);
        }
    }

    void addOnIndicatorAccuracyRadiusChangedListener(@NotNull OnIndicatorAccuracyRadiusChangedListener listener);

    void removeOnIndicatorAccuracyRadiusChangedListener(@NotNull OnIndicatorAccuracyRadiusChangedListener listener);
}
