package com.mapbox.maps.plugin.annotation;

import android.view.View;
import com.mapbox.maps.plugin.MapPlugin;
import com.mapbox.maps.plugin.MapSizePlugin;
import com.mapbox.maps.plugin.MapStyleObserverPlugin;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J>\u0010\u0004\u001a\u001e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH'J6\u0010\u0004\u001a\u001e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J,\u0010\f\u001a\u00020\r2\"\u0010\u000e\u001a\u001e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005H&¨\u0006\u000f"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/AnnotationPlugin;", "Lcom/mapbox/maps/plugin/MapPlugin;", "Lcom/mapbox/maps/plugin/MapSizePlugin;", "Lcom/mapbox/maps/plugin/MapStyleObserverPlugin;", "createAnnotationManager", "Lcom/mapbox/maps/plugin/annotation/AnnotationManager;", "mapView", "Landroid/view/View;", "type", "Lcom/mapbox/maps/plugin/annotation/AnnotationType;", "annotationConfig", "Lcom/mapbox/maps/plugin/annotation/AnnotationConfig;", "removeAnnotationManager", "", "annotationManager", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface AnnotationPlugin extends MapPlugin, MapSizePlugin, MapStyleObserverPlugin {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static void cleanup(@NotNull AnnotationPlugin annotationPlugin) {
            Intrinsics.j(annotationPlugin, "this");
            MapPlugin.DefaultImpls.cleanup(annotationPlugin);
        }

        public static void initialize(@NotNull AnnotationPlugin annotationPlugin) {
            Intrinsics.j(annotationPlugin, "this");
            MapPlugin.DefaultImpls.initialize(annotationPlugin);
        }

        public static void onDelegateProvider(@NotNull AnnotationPlugin annotationPlugin, @NotNull MapDelegateProvider delegateProvider) {
            Intrinsics.j(annotationPlugin, "this");
            Intrinsics.j(delegateProvider, "delegateProvider");
            MapPlugin.DefaultImpls.onDelegateProvider(annotationPlugin, delegateProvider);
        }

        public static void onSizeChanged(@NotNull AnnotationPlugin annotationPlugin, int i7, int i8) {
            Intrinsics.j(annotationPlugin, "this");
            MapSizePlugin.DefaultImpls.onSizeChanged(annotationPlugin, i7, i8);
        }
    }

    @Deprecated(message = "mapView parameter is not needed", replaceWith = @ReplaceWith(expression = "createAnnotationManager(AnnotationType, annotationConfig)", imports = {}))
    @NotNull
    AnnotationManager<?, ?, ?, ?, ?, ?, ?> createAnnotationManager(@NotNull View mapView, @NotNull AnnotationType type, @Nullable AnnotationConfig annotationConfig);

    @NotNull
    AnnotationManager<?, ?, ?, ?, ?, ?, ?> createAnnotationManager(@NotNull AnnotationType type, @Nullable AnnotationConfig annotationConfig);

    void removeAnnotationManager(@NotNull AnnotationManager<?, ?, ?, ?, ?, ?, ?> annotationManager);
}
