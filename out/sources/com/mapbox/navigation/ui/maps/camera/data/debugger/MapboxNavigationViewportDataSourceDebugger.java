package com.mapbox.navigation.ui.maps.camera.data.debugger;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.internal.view.SupportMenu;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.Style;
import com.mapbox.maps.extension.observable.eventdata.CameraChangedEventData;
import com.mapbox.maps.extension.style.layers.LayerUtils;
import com.mapbox.maps.extension.style.layers.generated.LineLayer;
import com.mapbox.maps.extension.style.sources.Source;
import com.mapbox.maps.extension.style.sources.SourceUtils;
import com.mapbox.maps.extension.style.sources.generated.GeoJsonSource;
import com.mapbox.maps.extension.style.sources.generated.GeoJsonSourceKt;
import com.mapbox.maps.plugin.delegates.listeners.OnCameraChangeListener;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.ui.maps.R;
import com.mapbox.navigation.ui.maps.camera.state.NavigationCameraState;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.f;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u00103\u001a\u000204H\u0002J\b\u00105\u001a\u000204H\u0002J\b\u00106\u001a\u000204H\u0002J\b\u00107\u001a\u000204H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e@@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R0\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a@@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\"\u001a\u00020!2\u0006\u0010\r\u001a\u00020!@@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a@@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001e\"\u0004\b,\u0010 R$\u0010-\u001a\u00020!2\u0006\u0010\r\u001a\u00020!@@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010$\"\u0004\b/\u0010&R\u000e\u00100\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/data/debugger/MapboxNavigationViewportDataSourceDebugger;", "", "context", "Landroid/content/Context;", "mapView", "Lcom/mapbox/maps/MapView;", "layerAbove", "", "(Landroid/content/Context;Lcom/mapbox/maps/MapView;Ljava/lang/String;)V", "cameraCenter", "Landroid/view/View;", "cameraChangeListener", "Lcom/mapbox/maps/plugin/delegates/listeners/OnCameraChangeListener;", EasyDriveProp.VALUE, "Lcom/mapbox/navigation/ui/maps/camera/state/NavigationCameraState;", "cameraState", "getCameraState$libnavui_maps_release", "()Lcom/mapbox/navigation/ui/maps/camera/state/NavigationCameraState;", "setCameraState$libnavui_maps_release", "(Lcom/mapbox/navigation/ui/maps/camera/state/NavigationCameraState;)V", "", "enabled", "getEnabled", "()Z", "setEnabled", "(Z)V", "", "Lcom/mapbox/geojson/Point;", "followingPoints", "getFollowingPoints$libnavui_maps_release", "()Ljava/util/List;", "setFollowingPoints$libnavui_maps_release", "(Ljava/util/List;)V", "Lcom/mapbox/maps/EdgeInsets;", "followingUserPadding", "getFollowingUserPadding$libnavui_maps_release", "()Lcom/mapbox/maps/EdgeInsets;", "setFollowingUserPadding$libnavui_maps_release", "(Lcom/mapbox/maps/EdgeInsets;)V", "mapPaddingBorder", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "overviewPoints", "getOverviewPoints$libnavui_maps_release", "setOverviewPoints$libnavui_maps_release", "overviewUserPadding", "getOverviewUserPadding$libnavui_maps_release", "setOverviewUserPadding$libnavui_maps_release", "pointsLayerId", "pointsSourceId", "userPaddingBorder", "updateMapCameraCenter", "", "updateMapPadding", "updatePoints", "updateUserPadding", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class MapboxNavigationViewportDataSourceDebugger {

    @NotNull
    private final View cameraCenter;

    @NotNull
    private final OnCameraChangeListener cameraChangeListener;

    @NotNull
    private NavigationCameraState cameraState;

    @NotNull
    private final Context context;
    private boolean enabled;

    @NotNull
    private List<Point> followingPoints;

    @NotNull
    private EdgeInsets followingUserPadding;

    @Nullable
    private final String layerAbove;

    @NotNull
    private final View mapPaddingBorder;

    @NotNull
    private final MapView mapView;

    @NotNull
    private final MapboxMap mapboxMap;

    @NotNull
    private List<Point> overviewPoints;

    @NotNull
    private EdgeInsets overviewUserPadding;

    @NotNull
    private final String pointsLayerId;

    @NotNull
    private final String pointsSourceId;

    @NotNull
    private final View userPaddingBorder;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NavigationCameraState.values().length];
            iArr[NavigationCameraState.IDLE.ordinal()] = 1;
            iArr[NavigationCameraState.TRANSITION_TO_FOLLOWING.ordinal()] = 2;
            iArr[NavigationCameraState.FOLLOWING.ordinal()] = 3;
            iArr[NavigationCameraState.TRANSITION_TO_OVERVIEW.ordinal()] = 4;
            iArr[NavigationCameraState.OVERVIEW.ordinal()] = 5;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapboxNavigationViewportDataSourceDebugger(@NotNull Context context, @NotNull MapView mapView) {
        this(context, mapView, null, 4, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(mapView, "mapView");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cameraChangeListener$lambda-4, reason: not valid java name */
    public static final void m2102cameraChangeListener$lambda4(final MapboxNavigationViewportDataSourceDebugger this$0, CameraChangedEventData it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        this$0.mapView.post(new Runnable() { // from class: com.mapbox.navigation.ui.maps.camera.data.debugger.a
            @Override // java.lang.Runnable
            public final void run() {
                MapboxNavigationViewportDataSourceDebugger.m2103cameraChangeListener$lambda4$lambda3(this.f45333b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cameraChangeListener$lambda-4$lambda-3, reason: not valid java name */
    public static final void m2103cameraChangeListener$lambda4$lambda3(MapboxNavigationViewportDataSourceDebugger this$0) {
        Intrinsics.j(this$0, "this$0");
        this$0.updateMapCameraCenter();
        this$0.updateMapPadding();
    }

    private final void updateMapCameraCenter() {
        MapboxMap mapboxMap = this.mapboxMap;
        Point center = mapboxMap.getCameraState().getCenter();
        Intrinsics.i(center, "mapboxMap.cameraState.center");
        ScreenCoordinate screenCoordinatePixelForCoordinate = mapboxMap.pixelForCoordinate(center);
        this.cameraCenter.setX(((float) screenCoordinatePixelForCoordinate.getX()) - (this.cameraCenter.getWidth() / 2));
        this.cameraCenter.setY(((float) screenCoordinatePixelForCoordinate.getY()) - (this.cameraCenter.getHeight() / 2));
    }

    private final void updateMapPadding() {
        EdgeInsets padding = this.mapboxMap.getCameraState().getPadding();
        Intrinsics.i(padding, "mapboxMap.cameraState.padding");
        int width = (int) ((((double) this.mapView.getWidth()) - padding.getLeft()) - padding.getRight());
        int height = (int) ((((double) this.mapView.getHeight()) - padding.getTop()) - padding.getBottom());
        ViewGroup.LayoutParams layoutParams = this.mapPaddingBorder.getLayoutParams();
        if (width == 0) {
            layoutParams.width = (int) (10 * this.context.getResources().getDisplayMetrics().density);
            this.mapPaddingBorder.setX(((float) padding.getLeft()) - (layoutParams.width / 2));
        } else {
            layoutParams.width = width;
            this.mapPaddingBorder.setX((float) padding.getLeft());
        }
        if (height == 0) {
            layoutParams.height = (int) (10 * this.context.getResources().getDisplayMetrics().density);
            this.mapPaddingBorder.setY(((float) padding.getTop()) - (layoutParams.height / 2));
        } else {
            layoutParams.height = height;
            this.mapPaddingBorder.setY((float) padding.getTop());
        }
        this.mapPaddingBorder.setLayoutParams(layoutParams);
    }

    private final void updatePoints() {
        List<Point> list;
        if (this.enabled) {
            int i7 = WhenMappings.$EnumSwitchMapping$0[this.cameraState.ordinal()];
            if (i7 == 1) {
                Style style = this.mapboxMap.getStyle();
                if (style != null) {
                    style.removeStyleLayer(this.pointsLayerId);
                }
                Style style2 = this.mapboxMap.getStyle();
                if (style2 == null) {
                    return;
                }
                style2.removeStyleSource(this.pointsSourceId);
                return;
            }
            if (i7 == 2 || i7 == 3) {
                list = this.followingPoints;
            } else {
                if (i7 != 4 && i7 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                list = this.overviewPoints;
            }
            FeatureCollection featureCollection = list.size() > 1 ? FeatureCollection.fromFeature(Feature.fromGeometry(LineString.fromLngLats(list))) : FeatureCollection.fromFeatures((List<Feature>) f.k());
            Style style3 = this.mapboxMap.getStyle();
            if (!this.enabled || style3 == null) {
                return;
            }
            if (!style3.styleSourceExists(this.pointsSourceId)) {
                GeoJsonSource geoJsonSource = GeoJsonSourceKt.geoJsonSource(this.pointsSourceId, new Function1<GeoJsonSource.Builder, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.data.debugger.MapboxNavigationViewportDataSourceDebugger$updatePoints$source$1
                    public final void invoke(@NotNull GeoJsonSource.Builder geoJsonSource2) {
                        Intrinsics.j(geoJsonSource2, "$this$geoJsonSource");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((GeoJsonSource.Builder) obj);
                        return Unit.f48771a;
                    }
                });
                Intrinsics.i(featureCollection, "featureCollection");
                SourceUtils.addSource(style3, GeoJsonSource.featureCollection$default(geoJsonSource, featureCollection, null, 2, null));
            }
            if (!style3.styleLayerExists(this.pointsLayerId)) {
                LineLayer lineLayer = new LineLayer(this.pointsLayerId, this.pointsSourceId);
                lineLayer.lineColor(-16711681);
                lineLayer.lineWidth(5.0d);
                String str = this.layerAbove;
                if (str == null || !style3.styleLayerExists(str)) {
                    LayerUtils.addLayer(style3, lineLayer);
                } else {
                    LayerUtils.addLayerAbove(style3, lineLayer, this.layerAbove);
                }
            }
            Source source = SourceUtils.getSource(style3, this.pointsSourceId);
            if (source == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.maps.extension.style.sources.generated.GeoJsonSource");
            }
            Intrinsics.i(featureCollection, "featureCollection");
            GeoJsonSource.featureCollection$default((GeoJsonSource) source, featureCollection, null, 2, null);
        }
    }

    private final void updateUserPadding() {
        EdgeInsets edgeInsets;
        if (this.enabled) {
            int i7 = WhenMappings.$EnumSwitchMapping$0[this.cameraState.ordinal()];
            if (i7 == 1) {
                this.userPaddingBorder.setVisibility(8);
                return;
            }
            if (i7 == 2 || i7 == 3) {
                this.userPaddingBorder.setVisibility(0);
                edgeInsets = this.followingUserPadding;
            } else {
                if (i7 != 4 && i7 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                this.userPaddingBorder.setVisibility(0);
                edgeInsets = this.overviewUserPadding;
            }
            ViewGroup.LayoutParams layoutParams = this.userPaddingBorder.getLayoutParams();
            layoutParams.width = (int) ((((double) this.mapView.getWidth()) - edgeInsets.getLeft()) - edgeInsets.getRight());
            layoutParams.height = (int) ((((double) this.mapView.getHeight()) - edgeInsets.getTop()) - edgeInsets.getBottom());
            this.userPaddingBorder.setLayoutParams(layoutParams);
            this.userPaddingBorder.setX((float) edgeInsets.getLeft());
            this.userPaddingBorder.setY((float) edgeInsets.getTop());
        }
    }

    @NotNull
    /* JADX INFO: renamed from: getCameraState$libnavui_maps_release, reason: from getter */
    public final NavigationCameraState getCameraState() {
        return this.cameraState;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final List<Point> getFollowingPoints$libnavui_maps_release() {
        return this.followingPoints;
    }

    @NotNull
    /* JADX INFO: renamed from: getFollowingUserPadding$libnavui_maps_release, reason: from getter */
    public final EdgeInsets getFollowingUserPadding() {
        return this.followingUserPadding;
    }

    @NotNull
    public final List<Point> getOverviewPoints$libnavui_maps_release() {
        return this.overviewPoints;
    }

    @NotNull
    /* JADX INFO: renamed from: getOverviewUserPadding$libnavui_maps_release, reason: from getter */
    public final EdgeInsets getOverviewUserPadding() {
        return this.overviewUserPadding;
    }

    public final void setCameraState$libnavui_maps_release(@NotNull NavigationCameraState value) {
        Intrinsics.j(value, "value");
        this.cameraState = value;
        updateUserPadding();
    }

    public final void setEnabled(boolean z6) {
        if (this.enabled == z6) {
            return;
        }
        this.enabled = z6;
        if (z6) {
            this.mapView.addView(this.mapPaddingBorder);
            this.mapView.addView(this.userPaddingBorder);
            this.mapView.addView(this.cameraCenter);
            this.mapboxMap.addOnCameraChangeListener(this.cameraChangeListener);
        } else {
            this.mapView.removeView(this.cameraCenter);
            this.mapView.removeView(this.userPaddingBorder);
            this.mapView.removeView(this.mapPaddingBorder);
            this.mapboxMap.removeOnCameraChangeListener(this.cameraChangeListener);
            Style style = this.mapboxMap.getStyle();
            if (style != null) {
                style.removeStyleLayer(this.pointsLayerId);
            }
            Style style2 = this.mapboxMap.getStyle();
            if (style2 != null) {
                style2.removeStyleSource(this.pointsSourceId);
            }
        }
        updateMapCameraCenter();
        updateMapPadding();
        updateUserPadding();
        updatePoints();
    }

    public final void setFollowingPoints$libnavui_maps_release(@NotNull List<Point> value) {
        Intrinsics.j(value, "value");
        this.followingPoints = value;
        updatePoints();
    }

    public final void setFollowingUserPadding$libnavui_maps_release(@NotNull EdgeInsets value) {
        Intrinsics.j(value, "value");
        this.followingUserPadding = value;
        updateUserPadding();
    }

    public final void setOverviewPoints$libnavui_maps_release(@NotNull List<Point> value) {
        Intrinsics.j(value, "value");
        this.overviewPoints = value;
        updatePoints();
    }

    public final void setOverviewUserPadding$libnavui_maps_release(@NotNull EdgeInsets value) {
        Intrinsics.j(value, "value");
        this.overviewUserPadding = value;
        updateUserPadding();
    }

    @JvmOverloads
    public MapboxNavigationViewportDataSourceDebugger(@NotNull Context context, @NotNull MapView mapView, @Nullable String str) {
        Intrinsics.j(context, "context");
        Intrinsics.j(mapView, "mapView");
        this.context = context;
        this.mapView = mapView;
        this.layerAbove = str;
        this.pointsSourceId = "mbx_viewport_data_source_points_source";
        this.pointsLayerId = "mbx_viewport_data_source_points_layer";
        this.mapboxMap = mapView.getMapboxMap();
        this.followingUserPadding = new EdgeInsets(0.0d, 0.0d, 0.0d, 0.0d);
        this.overviewUserPadding = new EdgeInsets(0.0d, 0.0d, 0.0d, 0.0d);
        this.followingPoints = f.k();
        this.overviewPoints = f.k();
        this.cameraState = NavigationCameraState.IDLE;
        View view = new View(context);
        view.setLayoutParams(new FrameLayout.LayoutParams(mapView.getWidth(), mapView.getHeight()));
        view.setBackground(ContextCompat.getDrawable(view.getContext(), R.drawable.viewport_debugger_border_black));
        Unit unit = Unit.f48771a;
        this.mapPaddingBorder = view;
        View view2 = new View(context);
        view2.setLayoutParams(new FrameLayout.LayoutParams(mapView.getWidth(), mapView.getHeight()));
        view2.setBackground(ContextCompat.getDrawable(view2.getContext(), R.drawable.viewport_debugger_border_green));
        this.userPaddingBorder = view2;
        View view3 = new View(context);
        float f7 = 6;
        view3.setLayoutParams(new FrameLayout.LayoutParams((int) (view3.getContext().getResources().getDisplayMetrics().density * f7), (int) (f7 * view3.getContext().getResources().getDisplayMetrics().density)));
        view3.setBackgroundColor(SupportMenu.CATEGORY_MASK);
        this.cameraCenter = view3;
        this.cameraChangeListener = new OnCameraChangeListener() { // from class: com.mapbox.navigation.ui.maps.camera.data.debugger.b
            @Override // com.mapbox.maps.plugin.delegates.listeners.OnCameraChangeListener
            public final void onCameraChanged(CameraChangedEventData cameraChangedEventData) {
                MapboxNavigationViewportDataSourceDebugger.m2102cameraChangeListener$lambda4(this.f45334a, cameraChangedEventData);
            }
        };
    }

    public /* synthetic */ MapboxNavigationViewportDataSourceDebugger(Context context, MapView mapView, String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, mapView, (i7 & 4) != 0 ? null : str);
    }
}
