package com.mapbox.maps.plugin.overlay;

import android.view.View;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CoordinateBounds;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapboxExperimental;
import com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import com.umeng.analytics.pro.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u00012B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000fH\u0002J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"H\u0016J\u0018\u0010#\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\u0012\u0010$\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0010\u0010'\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\fH\u0016J\u0010\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u000fH\u0016J\u0016\u0010+\u001a\u00020\u00182\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000f0-H\u0016J(\u0010.\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0016J\b\u0010/\u001a\u00020\u0018H\u0016J\u0010\u00100\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u000fH\u0016J\u0016\u00101\u001a\u00020\u00182\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000f0-H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0006\"\u0004\b\u0016\u0010\b¨\u00063"}, d2 = {"Lcom/mapbox/maps/plugin/overlay/MapOverlayPluginImpl;", "Lcom/mapbox/maps/plugin/overlay/MapOverlayPlugin;", "()V", "height", "", "getHeight$plugin_overlay_publicRelease", "()I", "setHeight$plugin_overlay_publicRelease", "(I)V", "mapCameraManagerDelegate", "Lcom/mapbox/maps/plugin/delegates/MapCameraManagerDelegate;", "mapOverlayCoordinatesProvider", "Lcom/mapbox/maps/plugin/overlay/MapOverlayCoordinatesProvider;", "mapOverlays", "", "Landroid/view/View;", "marginBottom", "marginLeft", "marginRight", "marginTop", "width", "getWidth$plugin_overlay_publicRelease", "setWidth$plugin_overlay_publicRelease", "cleanup", "", "getEdgeInsets", "Lcom/mapbox/maps/EdgeInsets;", "getMapOverLayRect", "Lcom/mapbox/maps/plugin/overlay/MapOverlayPluginImpl$MapOverLayRect;", "view", "getReframeCameraOption", "Lcom/mapbox/maps/CameraOptions;", "onDelegateProvider", "delegateProvider", "Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;", "onSizeChanged", "reframe", "onReframeFinished", "Lcom/mapbox/maps/plugin/overlay/OnReframeFinished;", "registerMapOverlayCoordinatesProvider", f.M, "registerOverlay", "overlay", "registerOverlays", "overlays", "", "setDisplayingAreaMargins", "unregisterMapOverlayCoordinatesProvider", "unregisterOverlay", "unregisterOverlays", "MapOverLayRect", "plugin-overlay_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@MapboxExperimental
public final class MapOverlayPluginImpl implements MapOverlayPlugin {
    private int height;
    private MapCameraManagerDelegate mapCameraManagerDelegate;

    @Nullable
    private MapOverlayCoordinatesProvider mapOverlayCoordinatesProvider;

    @NotNull
    private final List<View> mapOverlays = new ArrayList();
    private int marginBottom;
    private int marginLeft;
    private int marginRight;
    private int marginTop;
    private int width;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0011\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0000H\u0096\u0002J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0000J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0003J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0003J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0003J\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0003R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/mapbox/maps/plugin/overlay/MapOverlayPluginImpl$MapOverLayRect;", "", "left", "", "top", "right", "bottom", "(IIII)V", "getBottom", "()I", "setBottom", "(I)V", "getLeft", "setLeft", "getRight", "setRight", "getTop", "setTop", "compareTo", "other", "isOverLap", "", "reactAnother", "updateBottom", "newBottom", "updateLeft", "newLeft", "updateRight", "newRight", "updateTop", "newTop", "plugin-overlay_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class MapOverLayRect implements Comparable<MapOverLayRect> {
        private int bottom;
        private int left;
        private int right;
        private int top;

        public MapOverLayRect(int i7, int i8, int i9, int i10) {
            this.left = i7;
            this.top = i8;
            this.right = i9;
            this.bottom = i10;
        }

        public final int getBottom() {
            return this.bottom;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getRight() {
            return this.right;
        }

        public final int getTop() {
            return this.top;
        }

        public final boolean isOverLap(@NotNull MapOverLayRect reactAnother) {
            Intrinsics.j(reactAnother, "reactAnother");
            return this.right > reactAnother.left && this.bottom > reactAnother.top && this.left < reactAnother.right && this.top < reactAnother.bottom;
        }

        public final void setBottom(int i7) {
            this.bottom = i7;
        }

        public final void setLeft(int i7) {
            this.left = i7;
        }

        public final void setRight(int i7) {
            this.right = i7;
        }

        public final void setTop(int i7) {
            this.top = i7;
        }

        @NotNull
        public final MapOverLayRect updateBottom(int newBottom) {
            return new MapOverLayRect(this.left, this.top, this.right, newBottom);
        }

        @NotNull
        public final MapOverLayRect updateLeft(int newLeft) {
            return new MapOverLayRect(newLeft, this.top, this.right, this.bottom);
        }

        @NotNull
        public final MapOverLayRect updateRight(int newRight) {
            return new MapOverLayRect(this.left, this.top, newRight, this.bottom);
        }

        @NotNull
        public final MapOverLayRect updateTop(int newTop) {
            return new MapOverLayRect(this.left, newTop, this.right, this.bottom);
        }

        @Override // java.lang.Comparable
        public int compareTo(@NotNull MapOverLayRect other) {
            Intrinsics.j(other, "other");
            return ((this.right - this.left) * (this.bottom - this.top)) - ((other.right - other.left) * (other.bottom - other.top));
        }
    }

    private final MapOverLayRect getMapOverLayRect(View view) {
        return new MapOverLayRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    private final CameraOptions getReframeCameraOption() {
        MapOverlayCoordinatesProvider mapOverlayCoordinatesProvider = this.mapOverlayCoordinatesProvider;
        if (mapOverlayCoordinatesProvider == null) {
            return null;
        }
        double dMax = -90.0d;
        double dMin = 90.0d;
        double dMin2 = 180.0d;
        double dMax2 = -180.0d;
        for (Point point : mapOverlayCoordinatesProvider.getShownCoordinates()) {
            dMax = Math.max(dMax, point.latitude());
            dMin = Math.min(dMin, point.latitude());
            dMin2 = Math.min(dMin2, point.longitude());
            dMax2 = Math.max(dMax2, point.longitude());
        }
        CoordinateBounds coordinateBounds = new CoordinateBounds(Point.fromLngLat(dMin2, dMin), Point.fromLngLat(dMax2, dMax), false);
        EdgeInsets edgeInsets = getEdgeInsets();
        MapCameraManagerDelegate mapCameraManagerDelegate = this.mapCameraManagerDelegate;
        if (mapCameraManagerDelegate == null) {
            Intrinsics.B("mapCameraManagerDelegate");
            mapCameraManagerDelegate = null;
        }
        return mapCameraManagerDelegate.cameraForCoordinateBounds(coordinateBounds, edgeInsets, null, null);
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void cleanup() {
        unregisterMapOverlayCoordinatesProvider();
        this.mapOverlays.clear();
    }

    @Override // com.mapbox.maps.plugin.overlay.MapOverlayPlugin
    @NotNull
    public EdgeInsets getEdgeInsets() {
        LinkedList linkedList = new LinkedList();
        linkedList.push(new MapOverLayRect(0, 0, this.width, this.height));
        List<View> list = this.mapOverlays;
        ArrayList<MapOverLayRect> arrayList = new ArrayList(g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(getMapOverLayRect((View) it.next()));
        }
        for (MapOverLayRect mapOverLayRect : arrayList) {
            for (int size = linkedList.size(); size > 0; size--) {
                MapOverLayRect subMapRect = (MapOverLayRect) linkedList.pollFirst();
                Intrinsics.i(subMapRect, "subMapRect");
                if (mapOverLayRect.isOverLap(subMapRect)) {
                    if (mapOverLayRect.getTop() - subMapRect.getTop() < subMapRect.getBottom() - mapOverLayRect.getBottom()) {
                        linkedList.offerLast(subMapRect.updateTop(mapOverLayRect.getBottom()));
                    } else if (mapOverLayRect.getTop() - subMapRect.getTop() > subMapRect.getBottom() - mapOverLayRect.getBottom()) {
                        linkedList.offerLast(subMapRect.updateBottom(mapOverLayRect.getTop()));
                    } else {
                        linkedList.offerLast(subMapRect.updateTop(mapOverLayRect.getBottom()));
                        linkedList.offerLast(subMapRect.updateBottom(mapOverLayRect.getTop()));
                    }
                    if (mapOverLayRect.getLeft() - subMapRect.getLeft() < subMapRect.getRight() - mapOverLayRect.getRight()) {
                        linkedList.offerLast(subMapRect.updateLeft(mapOverLayRect.getRight()));
                    } else if (mapOverLayRect.getLeft() - subMapRect.getLeft() < subMapRect.getRight() - mapOverLayRect.getRight()) {
                        linkedList.offerLast(subMapRect.updateRight(mapOverLayRect.getLeft()));
                    } else {
                        linkedList.offerLast(subMapRect.updateLeft(mapOverLayRect.getRight()));
                        linkedList.offerLast(subMapRect.updateRight(mapOverLayRect.getLeft()));
                    }
                } else {
                    linkedList.offerLast(subMapRect);
                }
            }
        }
        MapOverLayRect mapOverLayRect2 = (MapOverLayRect) CollectionsKt___CollectionsKt.v0(linkedList);
        return mapOverLayRect2 == null ? new EdgeInsets(this.marginTop, this.marginLeft, this.marginBottom, this.marginRight) : new EdgeInsets(((double) mapOverLayRect2.getTop()) + ((double) this.marginTop), ((double) mapOverLayRect2.getLeft()) + ((double) this.marginLeft), (this.height - mapOverLayRect2.getBottom()) + this.marginBottom, (this.width - mapOverLayRect2.getRight()) + this.marginRight);
    }

    /* JADX INFO: renamed from: getHeight$plugin_overlay_publicRelease, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: getWidth$plugin_overlay_publicRelease, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void initialize() {
        MapOverlayPlugin.DefaultImpls.initialize(this);
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void onDelegateProvider(@NotNull MapDelegateProvider delegateProvider) {
        Intrinsics.j(delegateProvider, "delegateProvider");
        this.mapCameraManagerDelegate = delegateProvider.getMapCameraManagerDelegate();
    }

    @Override // com.mapbox.maps.plugin.MapSizePlugin
    public void onSizeChanged(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override // com.mapbox.maps.plugin.overlay.MapOverlayPlugin
    public void reframe(@Nullable OnReframeFinished onReframeFinished) {
        CameraOptions reframeCameraOption = getReframeCameraOption();
        if (onReframeFinished != null) {
            onReframeFinished.onReframeFinished(reframeCameraOption);
            return;
        }
        if (reframeCameraOption == null) {
            return;
        }
        MapCameraManagerDelegate mapCameraManagerDelegate = this.mapCameraManagerDelegate;
        if (mapCameraManagerDelegate == null) {
            Intrinsics.B("mapCameraManagerDelegate");
            mapCameraManagerDelegate = null;
        }
        mapCameraManagerDelegate.setCamera(reframeCameraOption);
    }

    @Override // com.mapbox.maps.plugin.overlay.MapOverlayPlugin
    public void registerMapOverlayCoordinatesProvider(@NotNull MapOverlayCoordinatesProvider provider) {
        Intrinsics.j(provider, "provider");
        this.mapOverlayCoordinatesProvider = provider;
    }

    @Override // com.mapbox.maps.plugin.overlay.MapOverlayPlugin
    public void registerOverlay(@NotNull View overlay) {
        Intrinsics.j(overlay, "overlay");
        this.mapOverlays.add(overlay);
    }

    @Override // com.mapbox.maps.plugin.overlay.MapOverlayPlugin
    public void registerOverlays(@NotNull List<? extends View> overlays) {
        Intrinsics.j(overlays, "overlays");
        this.mapOverlays.addAll(overlays);
    }

    @Override // com.mapbox.maps.plugin.overlay.MapOverlayPlugin
    public void setDisplayingAreaMargins(int marginTop, int marginLeft, int marginBottom, int marginRight) {
        this.marginLeft = marginLeft;
        this.marginTop = marginTop;
        this.marginRight = marginRight;
        this.marginBottom = marginBottom;
    }

    public final void setHeight$plugin_overlay_publicRelease(int i7) {
        this.height = i7;
    }

    public final void setWidth$plugin_overlay_publicRelease(int i7) {
        this.width = i7;
    }

    @Override // com.mapbox.maps.plugin.overlay.MapOverlayPlugin
    public void unregisterMapOverlayCoordinatesProvider() {
        this.mapOverlayCoordinatesProvider = null;
    }

    @Override // com.mapbox.maps.plugin.overlay.MapOverlayPlugin
    public void unregisterOverlay(@NotNull View overlay) {
        Intrinsics.j(overlay, "overlay");
        this.mapOverlays.remove(overlay);
    }

    @Override // com.mapbox.maps.plugin.overlay.MapOverlayPlugin
    public void unregisterOverlays(@NotNull List<? extends View> overlays) {
        Intrinsics.j(overlays, "overlays");
        Iterator<T> it = overlays.iterator();
        while (it.hasNext()) {
            this.mapOverlays.remove((View) it.next());
        }
    }
}
