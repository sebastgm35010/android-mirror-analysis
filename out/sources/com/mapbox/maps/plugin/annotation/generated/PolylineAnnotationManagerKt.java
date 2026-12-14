package com.mapbox.maps.plugin.annotation.generated;

import android.view.View;
import com.mapbox.maps.plugin.annotation.AnnotationConfig;
import com.mapbox.maps.plugin.annotation.AnnotationPlugin;
import com.mapbox.maps.plugin.annotation.AnnotationType;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"createPolylineAnnotationManager", "Lcom/mapbox/maps/plugin/annotation/generated/PolylineAnnotationManager;", "Lcom/mapbox/maps/plugin/annotation/AnnotationPlugin;", "mapView", "Landroid/view/View;", "annotationConfig", "Lcom/mapbox/maps/plugin/annotation/AnnotationConfig;", "plugin-annotation_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class PolylineAnnotationManagerKt {
    @Deprecated(message = "mapView parameter is not needed", replaceWith = @ReplaceWith(expression = "createPolylineAnnotationManager(annotationConfig)", imports = {}))
    @JvmOverloads
    @NotNull
    public static final PolylineAnnotationManager createPolylineAnnotationManager(@NotNull AnnotationPlugin annotationPlugin, @NotNull View mapView) {
        Intrinsics.j(annotationPlugin, "<this>");
        Intrinsics.j(mapView, "mapView");
        return createPolylineAnnotationManager$default(annotationPlugin, mapView, null, 2, null);
    }

    public static /* synthetic */ PolylineAnnotationManager createPolylineAnnotationManager$default(AnnotationPlugin annotationPlugin, View view, AnnotationConfig annotationConfig, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            annotationConfig = null;
        }
        return createPolylineAnnotationManager(annotationPlugin, view, annotationConfig);
    }

    @Deprecated(message = "mapView parameter is not needed", replaceWith = @ReplaceWith(expression = "createPolylineAnnotationManager(annotationConfig)", imports = {}))
    @JvmOverloads
    @NotNull
    public static final PolylineAnnotationManager createPolylineAnnotationManager(@NotNull AnnotationPlugin annotationPlugin, @NotNull View mapView, @Nullable AnnotationConfig annotationConfig) {
        Intrinsics.j(annotationPlugin, "<this>");
        Intrinsics.j(mapView, "mapView");
        return createPolylineAnnotationManager(annotationPlugin, annotationConfig);
    }

    public static /* synthetic */ PolylineAnnotationManager createPolylineAnnotationManager$default(AnnotationPlugin annotationPlugin, AnnotationConfig annotationConfig, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            annotationConfig = null;
        }
        return createPolylineAnnotationManager(annotationPlugin, annotationConfig);
    }

    @NotNull
    public static final PolylineAnnotationManager createPolylineAnnotationManager(@NotNull AnnotationPlugin annotationPlugin, @Nullable AnnotationConfig annotationConfig) {
        Intrinsics.j(annotationPlugin, "<this>");
        return (PolylineAnnotationManager) annotationPlugin.createAnnotationManager(AnnotationType.PolylineAnnotation, annotationConfig);
    }
}
