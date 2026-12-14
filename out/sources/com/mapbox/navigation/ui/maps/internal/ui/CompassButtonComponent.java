package com.mapbox.navigation.ui.maps.internal.ui;

import android.view.View;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.extension.observable.eventdata.CameraChangedEventData;
import com.mapbox.maps.plugin.animation.CameraAnimationsUtils;
import com.mapbox.maps.plugin.delegates.listeners.OnCameraChangeListener;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import com.mapbox.navigation.ui.base.view.MapboxExtendableButton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/CompassButtonComponent;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "compassButton", "Lcom/mapbox/navigation/ui/base/view/MapboxExtendableButton;", "mapView", "Lcom/mapbox/maps/MapView;", "(Lcom/mapbox/navigation/ui/base/view/MapboxExtendableButton;Lcom/mapbox/maps/MapView;)V", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "onCameraChangeListener", "Lcom/mapbox/maps/plugin/delegates/listeners/OnCameraChangeListener;", "onAttached", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "onDetached", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CompassButtonComponent extends UIComponent {

    @NotNull
    private final MapboxExtendableButton compassButton;

    @Nullable
    private final MapboxMap mapboxMap;

    @Nullable
    private OnCameraChangeListener onCameraChangeListener;

    public CompassButtonComponent(@NotNull MapboxExtendableButton compassButton, @Nullable MapView mapView) {
        Intrinsics.j(compassButton, "compassButton");
        this.compassButton = compassButton;
        this.mapboxMap = mapView == null ? null : mapView.getMapboxMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onAttached$lambda-0, reason: not valid java name */
    public static final void m2138onAttached$lambda0(CompassButtonComponent this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        MapboxMap mapboxMap = this$0.mapboxMap;
        CameraOptions cameraOptionsBuild = new CameraOptions.Builder().bearing(Double.valueOf(0.0d)).build();
        Intrinsics.i(cameraOptionsBuild, "Builder().bearing(.0).build()");
        CameraAnimationsUtils.flyTo$default(mapboxMap, cameraOptionsBuild, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onAttached$lambda-1, reason: not valid java name */
    public static final void m2139onAttached$lambda1(CompassButtonComponent this$0, CameraChangedEventData it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        this$0.compassButton.getIconImage().setRotation(-((float) this$0.mapboxMap.getCameraState().getBearing()));
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        if (this.mapboxMap != null) {
            this.compassButton.setOnClickListener(new View.OnClickListener() { // from class: com.mapbox.navigation.ui.maps.internal.ui.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CompassButtonComponent.m2138onAttached$lambda0(this.f45368b, view);
                }
            });
            OnCameraChangeListener onCameraChangeListener = new OnCameraChangeListener() { // from class: com.mapbox.navigation.ui.maps.internal.ui.c
                @Override // com.mapbox.maps.plugin.delegates.listeners.OnCameraChangeListener
                public final void onCameraChanged(CameraChangedEventData cameraChangedEventData) {
                    CompassButtonComponent.m2139onAttached$lambda1(this.f45369a, cameraChangedEventData);
                }
            };
            this.mapboxMap.addOnCameraChangeListener(onCameraChangeListener);
            Unit unit = Unit.f48771a;
            this.onCameraChangeListener = onCameraChangeListener;
        }
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
        MapboxMap mapboxMap;
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onDetached(mapboxNavigation);
        this.compassButton.setOnClickListener(null);
        OnCameraChangeListener onCameraChangeListener = this.onCameraChangeListener;
        if (onCameraChangeListener != null && (mapboxMap = this.mapboxMap) != null) {
            mapboxMap.removeOnCameraChangeListener(onCameraChangeListener);
        }
        this.onCameraChangeListener = null;
    }
}
