package com.mapbox.maps.plugin.lifecycle;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.mapbox.maps.MapboxLifecycleObserver;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\n"}, d2 = {"Lcom/mapbox/maps/plugin/lifecycle/MapboxLifecyclePluginImpl;", "Lcom/mapbox/maps/plugin/lifecycle/MapboxLifecyclePlugin;", "()V", "registerLifecycleObserver", "", "mapView", "Landroid/view/View;", "observer", "Lcom/mapbox/maps/MapboxLifecycleObserver;", "Companion", "plugin-lifecycle_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxLifecyclePluginImpl implements MapboxLifecyclePlugin {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String TAG = "MapboxLifecyclePlugin";

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/maps/plugin/lifecycle/MapboxLifecyclePluginImpl$Companion;", "", "()V", "TAG", "", "plugin-lifecycle_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void cleanup() {
        MapboxLifecyclePlugin.DefaultImpls.cleanup(this);
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void initialize() {
        MapboxLifecyclePlugin.DefaultImpls.initialize(this);
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void onDelegateProvider(@NotNull MapDelegateProvider mapDelegateProvider) {
        MapboxLifecyclePlugin.DefaultImpls.onDelegateProvider(this, mapDelegateProvider);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.ComponentCallbacks, com.mapbox.maps.plugin.lifecycle.MapboxLifecyclePluginImpl$registerLifecycleObserver$componentCallback$1] */
    @Override // com.mapbox.maps.plugin.lifecycle.MapboxLifecyclePlugin
    public void registerLifecycleObserver(@NotNull final View mapView, @NotNull final MapboxLifecycleObserver observer) {
        Intrinsics.j(mapView, "mapView");
        Intrinsics.j(observer, "observer");
        final ViewLifecycleOwner viewLifecycleOwner = new ViewLifecycleOwner(mapView);
        final ?? r6 = new ComponentCallbacks2() { // from class: com.mapbox.maps.plugin.lifecycle.MapboxLifecyclePluginImpl$registerLifecycleObserver$componentCallback$1
            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(@NotNull Configuration newConfig) {
                Intrinsics.j(newConfig, "newConfig");
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
                observer.onLowMemory();
            }

            @Override // android.content.ComponentCallbacks2
            public void onTrimMemory(int level) {
                if (level == 10 || level == 15) {
                    MapboxLogger.logW("MapboxLifecyclePlugin", "onTrimMemory with level " + level + " is received, reduceMemoryUse will be called.");
                    observer.onLowMemory();
                }
            }
        };
        mapView.getContext().registerComponentCallbacks(r6);
        viewLifecycleOwner.getViewLifecycleRegistry().addObserver(new LifecycleObserver() { // from class: com.mapbox.maps.plugin.lifecycle.MapboxLifecyclePluginImpl.registerLifecycleObserver.1
            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                observer.onDestroy();
                viewLifecycleOwner.getViewLifecycleRegistry().removeObserver(this);
                viewLifecycleOwner.cleanUp();
                mapView.getContext().unregisterComponentCallbacks(r6);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onStart() {
                observer.onStart();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onStop() {
                observer.onStop();
            }
        });
    }
}
