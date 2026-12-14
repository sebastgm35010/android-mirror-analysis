package com.mapbox.maps.plugin.annotation;

import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.plugin.annotation.generated.CircleAnnotationManager;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationManager;
import com.mapbox.maps.plugin.annotation.generated.PolygonAnnotationManager;
import com.mapbox.maps.plugin.annotation.generated.PolylineAnnotationManager;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J>\u0010\u0011\u001a\u001e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J6\u0010\u0011\u001a\u001e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\n2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\u0018\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J,\u0010\u001d\u001a\u00020\u00102\"\u0010\u001e\u001a\u001e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000RD\u0010\u0007\u001a*\u0012&\u0012$\u0012 \u0012\u001e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\n0\t0\b8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/AnnotationPluginImpl;", "Lcom/mapbox/maps/plugin/annotation/AnnotationPlugin;", "()V", "delegateProvider", "Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;", "height", "", "managerList", "", "Ljava/lang/ref/WeakReference;", "Lcom/mapbox/maps/plugin/annotation/AnnotationManager;", "getManagerList$plugin_annotation_publicRelease$annotations", "getManagerList$plugin_annotation_publicRelease", "()Ljava/util/List;", "width", "cleanup", "", "createAnnotationManager", "mapView", "Landroid/view/View;", "type", "Lcom/mapbox/maps/plugin/annotation/AnnotationType;", "annotationConfig", "Lcom/mapbox/maps/plugin/annotation/AnnotationConfig;", "onDelegateProvider", "onSizeChanged", "onStyleChanged", "styleDelegate", "Lcom/mapbox/maps/extension/style/StyleInterface;", "removeAnnotationManager", "annotationManager", "plugin-annotation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AnnotationPluginImpl implements AnnotationPlugin {
    private MapDelegateProvider delegateProvider;
    private int height;

    @NotNull
    private final List<WeakReference<AnnotationManager<?, ?, ?, ?, ?, ?, ?>>> managerList = new ArrayList();
    private int width;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnnotationType.values().length];
            iArr[AnnotationType.PolygonAnnotation.ordinal()] = 1;
            iArr[AnnotationType.CircleAnnotation.ordinal()] = 2;
            iArr[AnnotationType.PolylineAnnotation.ordinal()] = 3;
            iArr[AnnotationType.PointAnnotation.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getManagerList$plugin_annotation_publicRelease$annotations() {
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void cleanup() {
        Iterator<T> it = this.managerList.iterator();
        while (it.hasNext()) {
            AnnotationManager annotationManager = (AnnotationManager) ((WeakReference) it.next()).get();
            if (annotationManager != null) {
                annotationManager.onDestroy();
            }
        }
        this.managerList.clear();
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationPlugin
    @NotNull
    public AnnotationManager<?, ?, ?, ?, ?, ?, ?> createAnnotationManager(@NotNull View mapView, @NotNull AnnotationType type, @Nullable AnnotationConfig annotationConfig) {
        Intrinsics.j(mapView, "mapView");
        Intrinsics.j(type, "type");
        return createAnnotationManager(type, annotationConfig);
    }

    @NotNull
    public final List<WeakReference<AnnotationManager<?, ?, ?, ?, ?, ?, ?>>> getManagerList$plugin_annotation_publicRelease() {
        return this.managerList;
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void initialize() {
        AnnotationPlugin.DefaultImpls.initialize(this);
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void onDelegateProvider(@NotNull MapDelegateProvider delegateProvider) {
        Intrinsics.j(delegateProvider, "delegateProvider");
        this.delegateProvider = delegateProvider;
    }

    @Override // com.mapbox.maps.plugin.MapSizePlugin
    public void onSizeChanged(int width, int height) {
        this.width = width;
        this.height = height;
        Iterator<T> it = this.managerList.iterator();
        while (it.hasNext()) {
            AnnotationManager annotationManager = (AnnotationManager) ((WeakReference) it.next()).get();
            if (annotationManager != null) {
                annotationManager.onSizeChanged(width, height);
            }
        }
    }

    @Override // com.mapbox.maps.plugin.MapStyleObserverPlugin
    public void onStyleChanged(@NotNull StyleInterface styleDelegate) {
        Intrinsics.j(styleDelegate, "styleDelegate");
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationPlugin
    public void removeAnnotationManager(@NotNull AnnotationManager<?, ?, ?, ?, ?, ?, ?> annotationManager) {
        Intrinsics.j(annotationManager, "annotationManager");
        int i7 = 0;
        for (Object obj : this.managerList) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                f.u();
            }
            AnnotationManager annotationManager2 = (AnnotationManager) ((WeakReference) obj).get();
            if (annotationManager2 != null && Intrinsics.e(annotationManager2, annotationManager)) {
                getManagerList$plugin_annotation_publicRelease().remove(i7);
                annotationManager.onDestroy();
                return;
            }
            i7 = i8;
        }
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationPlugin
    @NotNull
    public AnnotationManager<?, ?, ?, ?, ?, ?, ?> createAnnotationManager(@NotNull AnnotationType type, @Nullable AnnotationConfig annotationConfig) {
        AnnotationManager<?, ?, ?, ?, ?, ?, ?> polygonAnnotationManager;
        Intrinsics.j(type, "type");
        int i7 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        MapDelegateProvider mapDelegateProvider = null;
        if (i7 == 1) {
            MapDelegateProvider mapDelegateProvider2 = this.delegateProvider;
            if (mapDelegateProvider2 == null) {
                Intrinsics.B("delegateProvider");
            } else {
                mapDelegateProvider = mapDelegateProvider2;
            }
            polygonAnnotationManager = new PolygonAnnotationManager(mapDelegateProvider, annotationConfig);
        } else if (i7 == 2) {
            MapDelegateProvider mapDelegateProvider3 = this.delegateProvider;
            if (mapDelegateProvider3 == null) {
                Intrinsics.B("delegateProvider");
            } else {
                mapDelegateProvider = mapDelegateProvider3;
            }
            polygonAnnotationManager = new CircleAnnotationManager(mapDelegateProvider, annotationConfig);
        } else if (i7 == 3) {
            MapDelegateProvider mapDelegateProvider4 = this.delegateProvider;
            if (mapDelegateProvider4 == null) {
                Intrinsics.B("delegateProvider");
            } else {
                mapDelegateProvider = mapDelegateProvider4;
            }
            polygonAnnotationManager = new PolylineAnnotationManager(mapDelegateProvider, annotationConfig);
        } else {
            if (i7 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            MapDelegateProvider mapDelegateProvider5 = this.delegateProvider;
            if (mapDelegateProvider5 == null) {
                Intrinsics.B("delegateProvider");
            } else {
                mapDelegateProvider = mapDelegateProvider5;
            }
            polygonAnnotationManager = new PointAnnotationManager(mapDelegateProvider, annotationConfig);
        }
        polygonAnnotationManager.onSizeChanged(this.width, this.height);
        this.managerList.add(new WeakReference<>(polygonAnnotationManager));
        return polygonAnnotationManager;
    }
}
