package com.carbit.map.sdk.ui.view.common;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewGroupKt;
import androidx.databinding.ViewDataBinding;
import com.blankj.utilcode.util.ClickUtils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.http.data.ApiRequest;
import com.carbit.http.data.ApiResponse;
import com.carbit.http.data.ApiResponseCallback;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.CarbitMapSDKKt;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewPreviewMapBinding;
import com.carbit.map.sdk.databinding.ViewPreviewMapLandBinding;
import com.carbit.map.sdk.db.controller.TrackController;
import com.carbit.map.sdk.db.controller.WayPointController;
import com.carbit.map.sdk.db.entity.TrackEntity;
import com.carbit.map.sdk.db.entity.WayPointEntity;
import com.carbit.map.sdk.entity.ExploreItem;
import com.carbit.map.sdk.entity.ExploreTrackData;
import com.carbit.map.sdk.entity.TrackRequest;
import com.carbit.map.sdk.entity.WayPointRequest;
import com.carbit.map.sdk.enums.LayerColorType;
import com.carbit.map.sdk.enums.LayerIconType;
import com.carbit.map.sdk.enums.PreviewMapType;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.service.MapServiceKt;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.ui.view.CustomViewKt;
import com.carbit.map.sdk.ui.view.track.ExplorePointDetailView;
import com.carbit.map.sdk.ui.view.track.ExploreTrackDetailView;
import com.carbit.map.sdk.ui.view.track.PreviewDetailView;
import com.carbit.map.sdk.ui.view.track.TrailDetailView;
import com.carbit.map.sdk.ui.view.track.WayPointEditView;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import com.carbit.map.sdk.utils.ImageUtil;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.carbit.map.sdk.utils.MapSettingUtilKt;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.lxj.xpopup.impl.LoadingPopupView;
import com.mapbox.api.directions.v5.models.BannerComponents;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.mapbox.maps.extension.observable.eventdata.CameraChangedEventData;
import com.mapbox.maps.plugin.animation.CameraAnimationsUtils;
import com.mapbox.maps.plugin.delegates.listeners.OnCameraChangeListener;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000 R2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001RB]\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0002\u0010\u0012J\"\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u00102\u0010\b\u0002\u00109\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010:H\u0002J\b\u0010;\u001a\u000207H\u0002J\b\u0010<\u001a\u000207H\u0014J\b\u0010=\u001a\u00020\u0010H\u0016J\b\u0010>\u001a\u000207H\u0016J\b\u0010?\u001a\u000207H\u0014J\u0010\u0010@\u001a\u0002072\u0006\u0010A\u001a\u00020BH\u0007J\b\u0010C\u001a\u000207H\u0016J\b\u0010D\u001a\u000207H\u0016J\b\u0010E\u001a\u000207H\u0016J \u0010F\u001a\u0002072\b\b\u0001\u0010G\u001a\u00020H2\f\u0010I\u001a\b\u0012\u0004\u0012\u0002070:H\u0002J\b\u0010J\u001a\u000207H\u0002J\b\u0010K\u001a\u000207H\u0002J\b\u0010L\u001a\u000207H\u0002J\u0010\u0010M\u001a\u0002072\u0006\u0010N\u001a\u00020\u0010H\u0002J\b\u0010O\u001a\u000207H\u0002J\b\u0010P\u001a\u000207H\u0002J\b\u0010Q\u001a\u000207H\u0002R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u000e\u0010-\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lcom/carbit/map/sdk/ui/view/common/PreviewMapView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Landroidx/databinding/ViewDataBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "type", "Lcom/carbit/map/sdk/enums/PreviewMapType;", "id", "", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "feature", "Lcom/mapbox/geojson/Feature;", "isOffline", "", "land", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/carbit/map/sdk/enums/PreviewMapType;Ljava/lang/String;Lcom/mapbox/geojson/Point;Lcom/mapbox/geojson/Feature;ZZ)V", "detailView", "Lcom/carbit/map/sdk/ui/view/track/PreviewDetailView;", "getFeature", "()Lcom/mapbox/geojson/Feature;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "()Z", "ivPointIcon", "Landroid/widget/ImageView;", "getLand", "mapView", "Lcom/mapbox/maps/MapView;", "getMapView", "()Lcom/mapbox/maps/MapView;", "setMapView", "(Lcom/mapbox/maps/MapView;)V", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "getPoint", "()Lcom/mapbox/geojson/Point;", "toolbarView", "Lcom/carbit/map/sdk/ui/view/common/ToolbarView;", "getType", "()Lcom/carbit/map/sdk/enums/PreviewMapType;", "vgDetail", "Landroid/widget/FrameLayout;", "vgNext", "viewPreviewMapBinding", "Lcom/carbit/map/sdk/databinding/ViewPreviewMapBinding;", "viewPreviewMapLandBinding", "Lcom/carbit/map/sdk/databinding/ViewPreviewMapLandBinding;", "wayPointEditView", "Lcom/carbit/map/sdk/ui/view/track/WayPointEditView;", "addPointEditView", "", "isEdit", "onBackCallback", "Lkotlin/Function0;", "initView", "onAttachedToWindow", "onBackPressed", "onDestroy", "onDetachedFromWindow", "onMessageEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/carbit/map/sdk/eventbus/MessageEvent;", "onStart", "onStop", "onThemeUpdate", "showDeleteDialog", "resId", "", "doDelete", "showExplorePoint", "showExploreTrack", "showPointEditType", "showPointIcon", "show", "showPointType", "showTrackType", "showTrailType", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PreviewMapView extends CustomView<ViewDataBinding> {

    @NotNull
    private static final String TAG = "PreviewMapView";

    @Nullable
    private PreviewDetailView detailView;

    @Nullable
    private final Feature feature;

    @Nullable
    private String id;
    private final boolean isOffline;

    @NotNull
    private ImageView ivPointIcon;
    private final boolean land;

    @NotNull
    private MapView mapView;
    private MapboxMap mapboxMap;

    @Nullable
    private final Point point;

    @NotNull
    private ToolbarView toolbarView;

    @NotNull
    private final PreviewMapType type;

    @NotNull
    private FrameLayout vgDetail;

    @NotNull
    private FrameLayout vgNext;

    @Nullable
    private ViewPreviewMapBinding viewPreviewMapBinding;

    @Nullable
    private ViewPreviewMapLandBinding viewPreviewMapLandBinding;

    @Nullable
    private WayPointEditView wayPointEditView;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PreviewMapType.values().length];
            iArr[PreviewMapType.TRAIL.ordinal()] = 1;
            iArr[PreviewMapType.TRACK.ordinal()] = 2;
            iArr[PreviewMapType.POINT_EDIT.ordinal()] = 3;
            iArr[PreviewMapType.POINT.ordinal()] = 4;
            iArr[PreviewMapType.EXPLORE_TRACK.ordinal()] = 5;
            iArr[PreviewMapType.EXPLORE_POINT.ordinal()] = 6;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[MessageType.values().length];
            iArr2[MessageType.MODIFY_TRACK_DETAIL.ordinal()] = 1;
            iArr2[MessageType.MODIFY_WAY_POINT_ICON.ordinal()] = 2;
            iArr2[MessageType.MODIFY_WAY_POINT_DETAIL.ordinal()] = 3;
            iArr2[MessageType.UPDATE_IMG.ordinal()] = 4;
            iArr2[MessageType.MODIFY_WAY_POINT_LNGLAT.ordinal()] = 5;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PreviewMapView(@NotNull Context context) {
        this(context, null, null, null, null, null, false, false, 254, null);
        Intrinsics.j(context, "context");
    }

    private final void addPointEditView(boolean isEdit, final Function0<Unit> onBackCallback) {
        MapboxMap mapboxMap = this.mapboxMap;
        MapboxMap mapboxMap2 = null;
        if (mapboxMap == null) {
            Intrinsics.B("mapboxMap");
            mapboxMap = null;
        }
        Style style = mapboxMap.getStyle();
        if (style != null) {
            MapExtensionsKt.removePoints(style);
        }
        this.toolbarView.clear();
        this.toolbarView.setTitle(isEdit ? R.string.edit_way_point : R.string.add_way_point);
        this.toolbarView.setOnBackClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.common.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreviewMapView.m1520addPointEditView$lambda5(this.f1993b, onBackCallback, view);
            }
        });
        WayPointEditView wayPointEditView = this.wayPointEditView;
        Intrinsics.g(wayPointEditView);
        wayPointEditView.getMBinding().btnIcon.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.common.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreviewMapView.m1521addPointEditView$lambda6(this.f1995b, view);
            }
        });
        showPointIcon(true);
        ImageView imageView = this.ivPointIcon;
        WayPointEditView wayPointEditView2 = this.wayPointEditView;
        Intrinsics.g(wayPointEditView2);
        WayPointEntity entity = wayPointEditView2.getEntity();
        Intrinsics.g(entity);
        Context context = getContext();
        Intrinsics.i(context, "context");
        imageView.setImageDrawable(WayPointEntity.getDrawable$default(entity, context, 0, 2, null));
        WayPointEditView wayPointEditView3 = this.wayPointEditView;
        Intrinsics.g(wayPointEditView3);
        wayPointEditView3.getMBinding().btnSave.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.common.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreviewMapView.m1522addPointEditView$lambda7(this.f1996b, view);
            }
        });
        this.vgDetail.addView(this.wayPointEditView);
        MapboxMap mapboxMap3 = this.mapboxMap;
        if (mapboxMap3 == null) {
            Intrinsics.B("mapboxMap");
        } else {
            mapboxMap2 = mapboxMap3;
        }
        mapboxMap2.addOnCameraChangeListener(new OnCameraChangeListener() { // from class: com.carbit.map.sdk.ui.view.common.w
            @Override // com.mapbox.maps.plugin.delegates.listeners.OnCameraChangeListener
            public final void onCameraChanged(CameraChangedEventData cameraChangedEventData) {
                PreviewMapView.m1523addPointEditView$lambda8(this.f1997a, cameraChangedEventData);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void addPointEditView$default(PreviewMapView previewMapView, boolean z6, Function0 function0, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            function0 = null;
        }
        previewMapView.addPointEditView(z6, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addPointEditView$lambda-5, reason: not valid java name */
    public static final void m1520addPointEditView$lambda5(PreviewMapView this$0, Function0 function0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.showPointIcon(false);
        this$0.onBackPressed();
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addPointEditView$lambda-6, reason: not valid java name */
    public static final void m1521addPointEditView$lambda6(PreviewMapView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        Context context = this$0.getContext();
        Intrinsics.i(context, "context");
        ColorPickerView colorPickerView = new ColorPickerView(context, null, PreviewMapType.POINT_EDIT, this$0.getLand(), 2, null);
        WayPointEditView wayPointEditView = this$0.wayPointEditView;
        Intrinsics.g(wayPointEditView);
        colorPickerView.setPointEntity(wayPointEditView.getEntity());
        this$0.vgNext.addView(colorPickerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addPointEditView$lambda-7, reason: not valid java name */
    public static final void m1522addPointEditView$lambda7(PreviewMapView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        WayPointEditView wayPointEditView = this$0.wayPointEditView;
        Intrinsics.g(wayPointEditView);
        wayPointEditView.save();
        this$0.showPointIcon(false);
        if (this$0.getType() == PreviewMapType.POINT) {
            MapboxMap mapboxMap = this$0.mapboxMap;
            if (mapboxMap == null) {
                Intrinsics.B("mapboxMap");
                mapboxMap = null;
            }
            Style style = mapboxMap.getStyle();
            if (style != null) {
                PreviewDetailView previewDetailView = this$0.detailView;
                Intrinsics.g(previewDetailView);
                WayPointEntity wayPointEntity = previewDetailView.getWayPointEntity();
                Intrinsics.g(wayPointEntity);
                List listE = kotlin.collections.e.e(wayPointEntity.getFeature());
                PreviewDetailView previewDetailView2 = this$0.detailView;
                Intrinsics.g(previewDetailView2);
                WayPointEntity wayPointEntity2 = previewDetailView2.getWayPointEntity();
                Intrinsics.g(wayPointEntity2);
                MapExtensionsKt.showPoints(style, listE, true, wayPointEntity2.getVisible() ? 1.0d : 0.3d);
            }
        }
        this$0.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addPointEditView$lambda-8, reason: not valid java name */
    public static final void m1523addPointEditView$lambda8(PreviewMapView this$0, CameraChangedEventData it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        WayPointEditView wayPointEditView = this$0.wayPointEditView;
        Intrinsics.g(wayPointEditView);
        MapboxMap mapboxMap = this$0.mapboxMap;
        if (mapboxMap == null) {
            Intrinsics.B("mapboxMap");
            mapboxMap = null;
        }
        Point center = mapboxMap.getCameraState().getCenter();
        Intrinsics.i(center, "mapboxMap.cameraState.center");
        wayPointEditView.update(center);
    }

    private final void initView() throws Throwable {
        switch (WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()]) {
            case 1:
                showTrailType();
                break;
            case 2:
                showTrackType();
                break;
            case 3:
                showPointEditType();
                break;
            case 4:
                showPointType();
                break;
            case 5:
                showExploreTrack();
                break;
            case 6:
                showExplorePoint();
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onMessageEvent$lambda-13$lambda-12, reason: not valid java name */
    public static final void m1524onMessageEvent$lambda13$lambda12(String id, PreviewMapView this$0, Style style) {
        Intrinsics.j(id, "$id");
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(style, "style");
        TrackEntity entityById = TrackController.INSTANCE.getEntityById(id);
        PreviewDetailView previewDetailView = this$0.detailView;
        if (previewDetailView != null) {
            previewDetailView.setTrackEntity(entityById);
        }
        MapExtensionsKt.showTrackRoutes$default(style, kotlin.collections.e.e(Feature.fromJson(entityById.getGeojson())), true, 0.0d, 4, null);
    }

    private final void showDeleteDialog(@StringRes int resId, final Function0<Unit> doDelete) {
        XPopupUtil.showConfirm$default(XPopupUtil.INSTANCE, null, getContext().getString(resId), getContext().getString(R.string.delete), getContext().getString(R.string.mapbox_cancel), false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView.showDeleteDialog.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1530invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1530invoke() {
                doDelete.invoke();
            }
        }, 48, null);
    }

    private final void showExplorePoint() {
        Context context = getContext();
        Intrinsics.i(context, "context");
        final ExplorePointDetailView explorePointDetailView = new ExplorePointDetailView(context, null, this.toolbarView, 2, null);
        explorePointDetailView.setBackClickListener(getBackClickListener());
        this.vgDetail.addView(explorePointDetailView);
        CarbitMapSDKKt.verifyNetWork$default(null, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView.showExplorePoint.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1531invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1531invoke() {
                final PreviewMapView previewMapView = PreviewMapView.this;
                final ExplorePointDetailView explorePointDetailView2 = explorePointDetailView;
                CarbitMapSDKKt.needAccountLogin(new Function3<String, String, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView.showExplorePoint.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((String) obj, (String) obj2, (String) obj3);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull final String userId, @Nullable final String str, @Nullable String str2) {
                        Intrinsics.j(userId, "userId");
                        final PreviewMapView previewMapView2 = previewMapView;
                        final ExplorePointDetailView explorePointDetailView3 = explorePointDetailView2;
                        CarbitMapSDKKt.verifyAccountToken(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView.showExplorePoint.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m1532invoke();
                                return Unit.f48771a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m1532invoke() {
                                final LoadingPopupView loadingPopupViewShowLoadingDialog$default = XPopupUtil.showLoadingDialog$default(XPopupUtil.INSTANCE, null, 1, null);
                                Call<ApiResponse<ExploreTrackData>> explorePointInfo = MapServiceKt.createMapService().getExplorePointInfo(new ApiRequest<>("way_point_info", new WayPointRequest(userId, str, null, null, null, null, null, null, null, previewMapView2.getId(), null, 1532, null)));
                                Function2<Integer, String, Unit> function2 = new Function2<Integer, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView.showExplorePoint.1.1.1.1
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke(((Number) obj).intValue(), (String) obj2);
                                        return Unit.f48771a;
                                    }

                                    public final void invoke(int i7, @NotNull String noName_1) {
                                        Intrinsics.j(noName_1, "$noName_1");
                                        XPopupUtil.INSTANCE.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
                                    }
                                };
                                final ExplorePointDetailView explorePointDetailView4 = explorePointDetailView3;
                                final PreviewMapView previewMapView3 = previewMapView2;
                                explorePointInfo.enqueue(new ApiResponseCallback(function2, null, new Function1<ExploreTrackData, Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView.showExplorePoint.1.1.1.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
                                        invoke((ExploreTrackData) obj);
                                        return Unit.f48771a;
                                    }

                                    public final void invoke(@Nullable ExploreTrackData exploreTrackData) throws Throwable {
                                        ExploreItem info;
                                        String geojson;
                                        XPopupUtil.INSTANCE.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
                                        try {
                                            MapboxMap mapboxMap = null;
                                            explorePointDetailView4.setItem(exploreTrackData == null ? null : exploreTrackData.getInfo());
                                            if (exploreTrackData != null && (info = exploreTrackData.getInfo()) != null && (geojson = info.getGeojson()) != null) {
                                                final PreviewMapView previewMapView4 = previewMapView3;
                                                if (TextUtils.isEmpty(geojson)) {
                                                    L.w(PreviewMapView.TAG, "geojson data is null");
                                                    return;
                                                }
                                                final Feature featureFromJson = Feature.fromJson(geojson);
                                                MapboxMap mapboxMap2 = previewMapView4.mapboxMap;
                                                if (mapboxMap2 == null) {
                                                    Intrinsics.B("mapboxMap");
                                                } else {
                                                    mapboxMap = mapboxMap2;
                                                }
                                                Context context2 = previewMapView4.getContext();
                                                Intrinsics.i(context2, "context");
                                                MapExtensionsKt.loadStyle(mapboxMap, context2, previewMapView4.getIsOffline(), new Function1<Style, Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView$showExplorePoint$1$1$1$2$1$1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                        invoke((Style) obj);
                                                        return Unit.f48771a;
                                                    }

                                                    public final void invoke(@NotNull Style style) {
                                                        Intrinsics.j(style, "style");
                                                        MapExtensionsKt.removeTrailRoute(style);
                                                        MapExtensionsKt.showPoints$default(style, kotlin.collections.e.e(featureFromJson), true, 0.0d, 4, null);
                                                        MapboxMap mapboxMap3 = previewMapView4.mapboxMap;
                                                        if (mapboxMap3 == null) {
                                                            Intrinsics.B("mapboxMap");
                                                            mapboxMap3 = null;
                                                        }
                                                        Feature feature = featureFromJson;
                                                        Intrinsics.i(feature, "feature");
                                                        MapExtensionsKt.cameraForPoint$default(mapboxMap3, feature, null, 2, null);
                                                    }
                                                });
                                            }
                                        } catch (Exception e7) {
                                            XPopupUtil.INSTANCE.showToast(e7.toString(), 5000L);
                                        }
                                    }
                                }, 2, null));
                            }
                        });
                    }
                });
            }
        }, 3, null);
    }

    private final void showExploreTrack() {
        Context context = getContext();
        Intrinsics.i(context, "context");
        final ExploreTrackDetailView exploreTrackDetailView = new ExploreTrackDetailView(context, null, this.toolbarView, 2, null);
        exploreTrackDetailView.setBackClickListener(getBackClickListener());
        this.vgDetail.addView(exploreTrackDetailView);
        CarbitMapSDKKt.verifyNetWork$default(null, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView.showExploreTrack.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1533invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1533invoke() {
                final PreviewMapView previewMapView = PreviewMapView.this;
                final ExploreTrackDetailView exploreTrackDetailView2 = exploreTrackDetailView;
                CarbitMapSDKKt.needAccountLogin(new Function3<String, String, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView.showExploreTrack.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((String) obj, (String) obj2, (String) obj3);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull final String userId, @Nullable final String str, @Nullable String str2) {
                        Intrinsics.j(userId, "userId");
                        final PreviewMapView previewMapView2 = previewMapView;
                        final ExploreTrackDetailView exploreTrackDetailView3 = exploreTrackDetailView2;
                        CarbitMapSDKKt.verifyAccountToken(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView.showExploreTrack.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m1534invoke();
                                return Unit.f48771a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m1534invoke() {
                                final LoadingPopupView loadingPopupViewShowLoadingDialog$default = XPopupUtil.showLoadingDialog$default(XPopupUtil.INSTANCE, null, 1, null);
                                Call<ApiResponse<ExploreTrackData>> exploreTrackInfo = MapServiceKt.createMapService().getExploreTrackInfo(new ApiRequest<>("track_info", new TrackRequest(previewMapView2.getId(), userId, str, null, null, null, null, null, null, null, null, null, null, null, null, 32760, null)));
                                Function2<Integer, String, Unit> function2 = new Function2<Integer, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView.showExploreTrack.1.1.1.1
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke(((Number) obj).intValue(), (String) obj2);
                                        return Unit.f48771a;
                                    }

                                    public final void invoke(int i7, @NotNull String noName_1) {
                                        Intrinsics.j(noName_1, "$noName_1");
                                        XPopupUtil.INSTANCE.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
                                    }
                                };
                                final ExploreTrackDetailView exploreTrackDetailView4 = exploreTrackDetailView3;
                                final PreviewMapView previewMapView3 = previewMapView2;
                                exploreTrackInfo.enqueue(new ApiResponseCallback(function2, null, new Function1<ExploreTrackData, Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView.showExploreTrack.1.1.1.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
                                        invoke((ExploreTrackData) obj);
                                        return Unit.f48771a;
                                    }

                                    public final void invoke(@Nullable ExploreTrackData exploreTrackData) throws Throwable {
                                        ExploreItem info;
                                        String strM1376getTrackGeojson;
                                        XPopupUtil.INSTANCE.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
                                        try {
                                            MapboxMap mapboxMap = null;
                                            exploreTrackDetailView4.setItem(exploreTrackData == null ? null : exploreTrackData.getInfo());
                                            if (exploreTrackData != null && (info = exploreTrackData.getInfo()) != null && (strM1376getTrackGeojson = info.m1376getTrackGeojson()) != null) {
                                                final PreviewMapView previewMapView4 = previewMapView3;
                                                final Feature featureFromJson = Feature.fromJson(strM1376getTrackGeojson);
                                                MapboxMap mapboxMap2 = previewMapView4.mapboxMap;
                                                if (mapboxMap2 == null) {
                                                    Intrinsics.B("mapboxMap");
                                                } else {
                                                    mapboxMap = mapboxMap2;
                                                }
                                                Context context2 = previewMapView4.getContext();
                                                Intrinsics.i(context2, "context");
                                                MapExtensionsKt.loadStyle(mapboxMap, context2, previewMapView4.getIsOffline(), new Function1<Style, Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView$showExploreTrack$1$1$1$2$1$1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                        invoke((Style) obj);
                                                        return Unit.f48771a;
                                                    }

                                                    public final void invoke(@NotNull Style style) {
                                                        Intrinsics.j(style, "style");
                                                        MapExtensionsKt.removeTrailRoute(style);
                                                        MapExtensionsKt.showTrackRoutes$default(style, kotlin.collections.e.e(featureFromJson), true, 0.0d, 4, null);
                                                        Feature feature = featureFromJson;
                                                        Intrinsics.i(feature, "feature");
                                                        List<Feature> originAndDestinationFeature = MapExtensionsKt.getOriginAndDestinationFeature(feature);
                                                        if (originAndDestinationFeature != null) {
                                                            MapExtensionsKt.showTrackOriginAndDestinationPoint(style, originAndDestinationFeature);
                                                        }
                                                        MapboxMap mapboxMap3 = previewMapView4.mapboxMap;
                                                        if (mapboxMap3 == null) {
                                                            Intrinsics.B("mapboxMap");
                                                            mapboxMap3 = null;
                                                        }
                                                        Context context3 = previewMapView4.getContext();
                                                        Intrinsics.i(context3, "context");
                                                        Feature feature2 = featureFromJson;
                                                        Intrinsics.i(feature2, "feature");
                                                        MapExtensionsKt.cameraForTrack$default(mapboxMap3, context3, feature2, 0.0d, null, 12, null);
                                                    }
                                                });
                                            }
                                        } catch (Exception e7) {
                                            XPopupUtil.INSTANCE.showToast(e7.toString(), 5000L);
                                        }
                                    }
                                }, 2, null));
                            }
                        });
                    }
                });
            }
        }, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showPointEditType() throws Throwable {
        Context context = getContext();
        Intrinsics.i(context, "context");
        MapboxMap mapboxMap = null;
        Object[] objArr = 0 == true ? 1 : 0;
        this.wayPointEditView = new WayPointEditView(context, objArr, this.mapView, false, this.point, null, 34, null);
        addPointEditView$default(this, false, null, 2, null);
        MapboxMap mapboxMap2 = this.mapboxMap;
        if (mapboxMap2 == null) {
            Intrinsics.B("mapboxMap");
        } else {
            mapboxMap = mapboxMap2;
        }
        Context context2 = getContext();
        Intrinsics.i(context2, "context");
        MapExtensionsKt.loadStyle(mapboxMap, context2, this.isOffline, new Function1<Style, Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView.showPointEditType.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Style) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Style it) {
                Intrinsics.j(it, "it");
                MapExtensionsKt.removeTrailRoute(it);
                MapboxMap mapboxMap3 = PreviewMapView.this.mapboxMap;
                if (mapboxMap3 == null) {
                    Intrinsics.B("mapboxMap");
                    mapboxMap3 = null;
                }
                CameraOptions cameraOptionsBuild = new CameraOptions.Builder().center(PreviewMapView.this.getPoint()).zoom(Double.valueOf(14.0d)).build();
                Intrinsics.i(cameraOptionsBuild, "Builder().center(point).zoom(14.0).build()");
                mapboxMap3.setCamera(cameraOptionsBuild);
            }
        });
    }

    private final void showPointIcon(boolean show) {
        ViewPreviewMapBinding viewPreviewMapBinding = this.viewPreviewMapBinding;
        if (viewPreviewMapBinding != null) {
            viewPreviewMapBinding.setShowPointIcon(Boolean.valueOf(show));
        }
        ViewPreviewMapLandBinding viewPreviewMapLandBinding = this.viewPreviewMapLandBinding;
        if (viewPreviewMapLandBinding == null) {
            return;
        }
        viewPreviewMapLandBinding.setShowPointIcon(Boolean.valueOf(show));
    }

    private final void showPointType() throws Throwable {
        final String str = this.id;
        if (str == null) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f49119b = WayPointController.INSTANCE.getEntityById(str);
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.f49119b = ((WayPointEntity) objectRef.f49119b).getFeature();
        MapboxMap mapboxMap = this.mapboxMap;
        if (mapboxMap == null) {
            Intrinsics.B("mapboxMap");
            mapboxMap = null;
        }
        Context context = getContext();
        Intrinsics.i(context, "context");
        MapExtensionsKt.loadStyle(mapboxMap, context, getIsOffline(), new Function1<Style, Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView$showPointType$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Style) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Style style) {
                Intrinsics.j(style, "style");
                MapExtensionsKt.removeTrailRoute(style);
                MapExtensionsKt.showPoints(style, kotlin.collections.e.e(objectRef2.f49119b), true, ((WayPointEntity) objectRef.f49119b).getVisible() ? 1.0d : 0.3d);
                MapboxMap mapboxMap2 = this.mapboxMap;
                if (mapboxMap2 == null) {
                    Intrinsics.B("mapboxMap");
                    mapboxMap2 = null;
                }
                MapExtensionsKt.cameraForPoint$default(mapboxMap2, (Feature) objectRef2.f49119b, null, 2, null);
            }
        });
        Context context2 = getContext();
        Intrinsics.i(context2, "context");
        PreviewDetailView previewDetailView = new PreviewDetailView(context2, null, getMapView(), PreviewMapType.POINT, this.toolbarView, 2, null);
        this.detailView = previewDetailView;
        Intrinsics.g(previewDetailView);
        previewDetailView.setBackClickListener(getBackClickListener());
        PreviewDetailView previewDetailView2 = this.detailView;
        Intrinsics.g(previewDetailView2);
        previewDetailView2.setWayPointEntity((WayPointEntity) objectRef.f49119b);
        this.vgDetail.addView(this.detailView);
        PreviewDetailView previewDetailView3 = this.detailView;
        Intrinsics.g(previewDetailView3);
        previewDetailView3.getMBinding().btnModify.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.common.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreviewMapView.m1526showPointType$lambda11$lambda9(this.f1958b, objectRef, str, objectRef2, view);
            }
        });
        PreviewDetailView previewDetailView4 = this.detailView;
        Intrinsics.g(previewDetailView4);
        ClickUtils.applySingleDebouncing(previewDetailView4.getMBinding().btnDelete, new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.common.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreviewMapView.m1525showPointType$lambda11$lambda10(this.f1963b, objectRef, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showPointType$lambda-11$lambda-10, reason: not valid java name */
    public static final void m1525showPointType$lambda11$lambda10(final PreviewMapView this$0, final Ref.ObjectRef entity, View view) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(entity, "$entity");
        this$0.showDeleteDialog(R.string.delete_point_confirm, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView$showPointType$1$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1536invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1536invoke() {
                WayPointController.INSTANCE.remove((WayPointEntity) entity.f49119b);
                EventBus.getDefault().post(new MessageEvent(MessageType.DELETE_WAY_POINT));
                this$0.finish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showPointType$lambda-11$lambda-9, reason: not valid java name */
    public static final void m1526showPointType$lambda11$lambda9(final PreviewMapView this$0, final Ref.ObjectRef entity, final String id, final Ref.ObjectRef feature, View view) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(entity, "$entity");
        Intrinsics.j(id, "$id");
        Intrinsics.j(feature, "$feature");
        MapboxMap mapboxMap = this$0.mapboxMap;
        if (mapboxMap == null) {
            Intrinsics.B("mapboxMap");
            mapboxMap = null;
        }
        CameraOptions.Builder builder = new CameraOptions.Builder();
        PreviewDetailView previewDetailView = this$0.detailView;
        Intrinsics.g(previewDetailView);
        WayPointEntity wayPointEntity = previewDetailView.getWayPointEntity();
        CameraOptions cameraOptionsBuild = builder.center(wayPointEntity != null ? wayPointEntity.getPoint() : null).zoom(Double.valueOf(14.0d)).build();
        Intrinsics.i(cameraOptionsBuild, "Builder().center(detailV…                 .build()");
        mapboxMap.setCamera(cameraOptionsBuild);
        Context context = this$0.getContext();
        Intrinsics.i(context, "context");
        this$0.wayPointEditView = new WayPointEditView(context, null, this$0.getMapView(), true, null, (WayPointEntity) entity.f49119b, 18, null);
        this$0.addPointEditView(true, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView$showPointType$1$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1535invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1535invoke() {
                entity.f49119b = WayPointController.INSTANCE.getEntityById(id);
                PreviewDetailView previewDetailView2 = this$0.detailView;
                Intrinsics.g(previewDetailView2);
                previewDetailView2.setWayPointEntity((WayPointEntity) entity.f49119b);
                feature.f49119b = ((WayPointEntity) entity.f49119b).getFeature();
                MapboxMap mapboxMap2 = this$0.mapboxMap;
                if (mapboxMap2 == null) {
                    Intrinsics.B("mapboxMap");
                    mapboxMap2 = null;
                }
                Style style = mapboxMap2.getStyle();
                if (style != null) {
                    MapExtensionsKt.showPoints(style, kotlin.collections.e.e(feature.f49119b), true, ((WayPointEntity) entity.f49119b).getVisible() ? 1.0d : 0.3d);
                }
                MapboxMap mapboxMap3 = this$0.mapboxMap;
                if (mapboxMap3 == null) {
                    Intrinsics.B("mapboxMap");
                    mapboxMap3 = null;
                }
                MapExtensionsKt.cameraForPoint$default(mapboxMap3, (Feature) feature.f49119b, null, 2, null);
            }
        });
    }

    private final void showTrackType() throws Throwable {
        String str = this.id;
        if (str == null) {
            return;
        }
        final TrackEntity entityById = TrackController.INSTANCE.getEntityById(str);
        final Feature feature = entityById.getFeature();
        MapboxMap mapboxMap = this.mapboxMap;
        if (mapboxMap == null) {
            Intrinsics.B("mapboxMap");
            mapboxMap = null;
        }
        Context context = getContext();
        Intrinsics.i(context, "context");
        MapExtensionsKt.loadStyle(mapboxMap, context, getIsOffline(), new Function1<Style, Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView$showTrackType$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Style) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Style style) {
                Intrinsics.j(style, "style");
                MapExtensionsKt.removeTrailRoute(style);
                MapExtensionsKt.showTrackRoutes(style, kotlin.collections.e.e(feature), true, entityById.getVisible() ? 1.0d : 0.3d);
                List<Feature> originAndDestinationFeature = MapExtensionsKt.getOriginAndDestinationFeature(feature);
                if (originAndDestinationFeature != null) {
                    MapExtensionsKt.showTrackOriginAndDestinationPoint(style, originAndDestinationFeature);
                }
                MapboxMap mapboxMap2 = this.mapboxMap;
                if (mapboxMap2 == null) {
                    Intrinsics.B("mapboxMap");
                    mapboxMap2 = null;
                }
                Context context2 = this.getContext();
                Intrinsics.i(context2, "context");
                MapExtensionsKt.cameraForTrack$default(mapboxMap2, context2, feature, 0.0d, null, 12, null);
            }
        });
        Context context2 = getContext();
        Intrinsics.i(context2, "context");
        PreviewDetailView previewDetailView = new PreviewDetailView(context2, null, getMapView(), PreviewMapType.TRACK, this.toolbarView, 2, null);
        this.detailView = previewDetailView;
        Intrinsics.g(previewDetailView);
        previewDetailView.setBackClickListener(getBackClickListener());
        PreviewDetailView previewDetailView2 = this.detailView;
        Intrinsics.g(previewDetailView2);
        previewDetailView2.setTrackEntity(entityById);
        this.vgDetail.addView(this.detailView);
        PreviewDetailView previewDetailView3 = this.detailView;
        Intrinsics.g(previewDetailView3);
        previewDetailView3.getMBinding().btnModify.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.common.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreviewMapView.m1527showTrackType$lambda4$lambda1(this.f1998b, entityById, view);
            }
        });
        PreviewDetailView previewDetailView4 = this.detailView;
        Intrinsics.g(previewDetailView4);
        ClickUtils.applySingleDebouncing(previewDetailView4.getMBinding().btnDelete, new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.common.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreviewMapView.m1528showTrackType$lambda4$lambda2(this.f2000b, entityById, view);
            }
        });
        PreviewDetailView previewDetailView5 = this.detailView;
        Intrinsics.g(previewDetailView5);
        previewDetailView5.getMBinding().btnFollow.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.common.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreviewMapView.m1529showTrackType$lambda4$lambda3(entityById, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showTrackType$lambda-4$lambda-1, reason: not valid java name */
    public static final void m1527showTrackType$lambda4$lambda1(PreviewMapView this$0, TrackEntity entity, View view) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(entity, "$entity");
        Context context = this$0.getContext();
        Intrinsics.i(context, "context");
        ColorPickerView colorPickerView = new ColorPickerView(context, null, PreviewMapType.TRACK, this$0.getLand(), 2, null);
        colorPickerView.setTrackEntity(TrackController.INSTANCE.getEntityById(entity.getId()));
        this$0.vgNext.addView(colorPickerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showTrackType$lambda-4$lambda-2, reason: not valid java name */
    public static final void m1528showTrackType$lambda4$lambda2(final PreviewMapView this$0, final TrackEntity entity, View view) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(entity, "$entity");
        this$0.showDeleteDialog(R.string.delete_track_confirm, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView$showTrackType$1$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1537invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1537invoke() {
                TrackController.INSTANCE.remove(entity);
                EventBus.getDefault().post(new MessageEvent(MessageType.DELETE_TRACK));
                this$0.finish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showTrackType$lambda-4$lambda-3, reason: not valid java name */
    public static final void m1529showTrackType$lambda4$lambda3(TrackEntity entity, PreviewMapView this$0, View view) {
        Intrinsics.j(entity, "$entity");
        Intrinsics.j(this$0, "this$0");
        if (!entity.getVisible()) {
            entity.setVisible(true);
            TrackController.INSTANCE.update(entity);
        }
        EventBus.getDefault().post(new MessageEvent(MessageType.FOLLOW_TRACK).put(entity.getId()));
        this$0.finish();
    }

    private final void showTrailType() throws Throwable {
        MapboxMap mapboxMap = this.mapboxMap;
        if (mapboxMap == null) {
            Intrinsics.B("mapboxMap");
            mapboxMap = null;
        }
        Context context = getContext();
        Intrinsics.i(context, "context");
        MapExtensionsKt.loadStyle(mapboxMap, context, this.isOffline, new Function1<Style, Unit>() { // from class: com.carbit.map.sdk.ui.view.common.PreviewMapView.showTrailType.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Style) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Style it) {
                Intrinsics.j(it, "it");
                MapboxMap mapboxMap2 = PreviewMapView.this.mapboxMap;
                if (mapboxMap2 == null) {
                    Intrinsics.B("mapboxMap");
                    mapboxMap2 = null;
                }
                Context context2 = PreviewMapView.this.getContext();
                Intrinsics.i(context2, "context");
                Feature feature = PreviewMapView.this.getFeature();
                Intrinsics.g(feature);
                MapExtensionsKt.cameraForTrack$default(mapboxMap2, context2, feature, 0.0d, null, 12, null);
            }
        });
        Context context2 = getContext();
        Intrinsics.i(context2, "context");
        Feature feature = this.feature;
        Intrinsics.g(feature);
        TrailDetailView trailDetailView = new TrailDetailView(context2, null, feature, this.toolbarView, 2, null);
        trailDetailView.setBackClickListener(getBackClickListener());
        this.vgDetail.addView(trailDetailView);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public final Feature getFeature() {
        return this.feature;
    }

    @Override // android.view.View
    @Nullable
    public final String getId() {
        return this.id;
    }

    public final boolean getLand() {
        return this.land;
    }

    @NotNull
    public final MapView getMapView() {
        return this.mapView;
    }

    @Nullable
    public final Point getPoint() {
        return this.point;
    }

    @NotNull
    public final PreviewMapType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: isOffline, reason: from getter */
    public final boolean getIsOffline() {
        return this.isOffline;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        EventBus.getDefault().register(this);
        super.onAttachedToWindow();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public boolean onBackPressed() {
        if (CustomViewKt.onBackPressed$default(this.vgNext, 0, 1, null) && CustomViewKt.onBackPressed(this.vgDetail, 1)) {
            return super.onBackPressed();
        }
        return false;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onDestroy() {
        super.onDestroy();
        PreviewDetailView previewDetailView = this.detailView;
        if (previewDetailView != null) {
            previewDetailView.onDestroy();
        }
        this.mapView.onDestroy();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        EventBus.getDefault().unregister(this);
        super.onDetachedFromWindow();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent event) {
        WayPointEntity entity;
        PreviewDetailView previewDetailView;
        Intrinsics.j(event, "event");
        int i7 = WhenMappings.$EnumSwitchMapping$1[event.getType().ordinal()];
        MapboxMap mapboxMap = null;
        if (i7 == 1) {
            final String str = this.id;
            if (str == null) {
                return;
            }
            MapboxMap mapboxMap2 = this.mapboxMap;
            if (mapboxMap2 == null) {
                Intrinsics.B("mapboxMap");
            } else {
                mapboxMap = mapboxMap2;
            }
            mapboxMap.getStyle(new Style.OnStyleLoaded() { // from class: com.carbit.map.sdk.ui.view.common.a0
                @Override // com.mapbox.maps.Style.OnStyleLoaded
                public final void onStyleLoaded(Style style) {
                    PreviewMapView.m1524onMessageEvent$lambda13$lambda12(str, this, style);
                }
            });
            PreviewDetailView previewDetailView2 = this.detailView;
            if (previewDetailView2 == null) {
                return;
            }
            previewDetailView2.enableToolBarImgRight(false);
            return;
        }
        if (i7 == 2) {
            LayerColorType layerColorType = (LayerColorType) event.getSerializable("color");
            LayerIconType layerIconType = (LayerIconType) event.getSerializable(BannerComponents.ICON);
            ImageView imageView = this.ivPointIcon;
            ImageUtil imageUtil = ImageUtil.INSTANCE;
            Context context = getContext();
            Intrinsics.i(context, "context");
            imageView.setImageDrawable(ImageUtil.getPointDrawable$default(imageUtil, context, layerColorType, layerIconType, 0, false, 8, null));
            return;
        }
        if (i7 == 3) {
            WayPointEditView wayPointEditView = this.wayPointEditView;
            if (wayPointEditView == null || (entity = wayPointEditView.getEntity()) == null) {
                return;
            }
            PreviewDetailView previewDetailView3 = this.detailView;
            if (previewDetailView3 != null) {
                previewDetailView3.setWayPointEntity(entity);
            }
            PreviewDetailView previewDetailView4 = this.detailView;
            if (previewDetailView4 == null) {
                return;
            }
            previewDetailView4.enableToolBarImgRight(false);
            return;
        }
        if (i7 == 4) {
            PreviewMapType previewMapType = this.type;
            if ((previewMapType == PreviewMapType.POINT || previewMapType == PreviewMapType.TRACK) && (previewDetailView = this.detailView) != null) {
                previewDetailView.enableToolBarImgRight(true);
                return;
            }
            return;
        }
        if (i7 != 5) {
            return;
        }
        Point point = (Point) event.getSerializable();
        MapboxMap mapboxMap3 = this.mapboxMap;
        if (mapboxMap3 == null) {
            Intrinsics.B("mapboxMap");
            mapboxMap3 = null;
        }
        CameraOptions cameraOptionsBuild = new CameraOptions.Builder().center(point).build();
        Intrinsics.i(cameraOptionsBuild, "Builder().center(point).build()");
        CameraAnimationsUtils.easeTo$default(mapboxMap3, cameraOptionsBuild, null, 2, null);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onStart() {
        super.onStart();
        PreviewDetailView previewDetailView = this.detailView;
        if (previewDetailView != null) {
            previewDetailView.onStart();
        }
        this.mapView.onStart();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onStop() {
        super.onStop();
        PreviewDetailView previewDetailView = this.detailView;
        if (previewDetailView != null) {
            previewDetailView.onStop();
        }
        this.mapView.onStop();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onThemeUpdate() {
        super.onThemeUpdate();
        for (View view : ViewGroupKt.getChildren(this.vgDetail)) {
            if (view instanceof CustomView) {
                ((CustomView) view).onThemeUpdate();
            }
        }
        for (View view2 : ViewGroupKt.getChildren(this.vgNext)) {
            if (view2 instanceof CustomView) {
                ((CustomView) view2).onThemeUpdate();
            }
        }
    }

    public final void setId(@Nullable String str) {
        this.id = str;
    }

    public final void setMapView(@NotNull MapView mapView) {
        Intrinsics.j(mapView, "<set-?>");
        this.mapView = mapView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PreviewMapView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, null, null, null, null, false, false, 252, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PreviewMapView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull PreviewMapType type) {
        this(context, attributeSet, type, null, null, null, false, false, 248, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PreviewMapView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull PreviewMapType type, @Nullable String str) {
        this(context, attributeSet, type, str, null, null, false, false, PsExtractor.VIDEO_STREAM_MASK, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PreviewMapView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull PreviewMapType type, @Nullable String str, @Nullable Point point) {
        this(context, attributeSet, type, str, point, null, false, false, 224, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PreviewMapView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull PreviewMapType type, @Nullable String str, @Nullable Point point, @Nullable Feature feature) {
        this(context, attributeSet, type, str, point, feature, false, false, PsExtractor.AUDIO_STREAM, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PreviewMapView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull PreviewMapType type, @Nullable String str, @Nullable Point point, @Nullable Feature feature, boolean z6) {
        this(context, attributeSet, type, str, point, feature, z6, false, 128, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
    }

    public /* synthetic */ PreviewMapView(Context context, AttributeSet attributeSet, PreviewMapType previewMapType, String str, Point point, Feature feature, boolean z6, boolean z7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, (i7 & 4) != 0 ? PreviewMapType.TRACK : previewMapType, (i7 & 8) != 0 ? null : str, (i7 & 16) != 0 ? null : point, (i7 & 32) == 0 ? feature : null, (i7 & 64) != 0 ? false : z6, (i7 & 128) != 0 ? true : z7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PreviewMapView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull PreviewMapType type, @Nullable String str, @Nullable Point point, @Nullable Feature feature, boolean z6, boolean z7) throws Throwable {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
        this.type = type;
        this.id = str;
        this.point = point;
        this.feature = feature;
        this.isOffline = z6;
        this.land = z7;
        inflate(z7 ? R.layout.view_preview_map_land : R.layout.view_preview_map);
        if (z7) {
            this.viewPreviewMapLandBinding = (ViewPreviewMapLandBinding) getMBinding();
        } else {
            this.viewPreviewMapBinding = (ViewPreviewMapBinding) getMBinding();
        }
        ViewPreviewMapLandBinding viewPreviewMapLandBinding = this.viewPreviewMapLandBinding;
        MapboxMap mapboxMap = null;
        MapView mapView = viewPreviewMapLandBinding == null ? null : viewPreviewMapLandBinding.mapView;
        if (mapView == null) {
            ViewPreviewMapBinding viewPreviewMapBinding = this.viewPreviewMapBinding;
            Intrinsics.g(viewPreviewMapBinding);
            mapView = viewPreviewMapBinding.mapView;
            Intrinsics.i(mapView, "viewPreviewMapBinding!!.mapView");
        }
        this.mapView = mapView;
        ViewPreviewMapLandBinding viewPreviewMapLandBinding2 = this.viewPreviewMapLandBinding;
        ToolbarView toolbarView = viewPreviewMapLandBinding2 == null ? null : viewPreviewMapLandBinding2.toolbar;
        if (toolbarView == null) {
            ViewPreviewMapBinding viewPreviewMapBinding2 = this.viewPreviewMapBinding;
            Intrinsics.g(viewPreviewMapBinding2);
            toolbarView = viewPreviewMapBinding2.toolbar;
            Intrinsics.i(toolbarView, "viewPreviewMapBinding!!.toolbar");
        }
        this.toolbarView = toolbarView;
        ViewPreviewMapLandBinding viewPreviewMapLandBinding3 = this.viewPreviewMapLandBinding;
        FrameLayout frameLayout = viewPreviewMapLandBinding3 == null ? null : viewPreviewMapLandBinding3.vgNext;
        if (frameLayout == null) {
            ViewPreviewMapBinding viewPreviewMapBinding3 = this.viewPreviewMapBinding;
            Intrinsics.g(viewPreviewMapBinding3);
            frameLayout = viewPreviewMapBinding3.vgNext;
            Intrinsics.i(frameLayout, "viewPreviewMapBinding!!.vgNext");
        }
        this.vgNext = frameLayout;
        ViewPreviewMapLandBinding viewPreviewMapLandBinding4 = this.viewPreviewMapLandBinding;
        FrameLayout frameLayout2 = viewPreviewMapLandBinding4 == null ? null : viewPreviewMapLandBinding4.vgDetail;
        if (frameLayout2 == null) {
            ViewPreviewMapBinding viewPreviewMapBinding4 = this.viewPreviewMapBinding;
            Intrinsics.g(viewPreviewMapBinding4);
            frameLayout2 = viewPreviewMapBinding4.vgDetail;
            Intrinsics.i(frameLayout2, "viewPreviewMapBinding!!.vgDetail");
        }
        this.vgDetail = frameLayout2;
        ViewPreviewMapLandBinding viewPreviewMapLandBinding5 = this.viewPreviewMapLandBinding;
        MapView mapView2 = viewPreviewMapLandBinding5 == null ? null : viewPreviewMapLandBinding5.mapView;
        if (mapView2 == null) {
            ViewPreviewMapBinding viewPreviewMapBinding5 = this.viewPreviewMapBinding;
            Intrinsics.g(viewPreviewMapBinding5);
            mapView2 = viewPreviewMapBinding5.mapView;
            Intrinsics.i(mapView2, "viewPreviewMapBinding!!.mapView");
        }
        this.mapView = mapView2;
        ViewPreviewMapLandBinding viewPreviewMapLandBinding6 = this.viewPreviewMapLandBinding;
        ImageView imageView = viewPreviewMapLandBinding6 == null ? null : viewPreviewMapLandBinding6.ivPointIcon;
        if (imageView == null) {
            ViewPreviewMapBinding viewPreviewMapBinding6 = this.viewPreviewMapBinding;
            Intrinsics.g(viewPreviewMapBinding6);
            imageView = viewPreviewMapBinding6.ivPointIcon;
            Intrinsics.i(imageView, "viewPreviewMapBinding!!.ivPointIcon");
        }
        this.ivPointIcon = imageView;
        imageView.setPadding(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.dp_32));
        MapSettingUtilKt.initPreviewSettings(this.mapView);
        this.mapboxMap = this.mapView.getMapboxMap();
        CameraOptions.Builder builderBearing = new CameraOptions.Builder().zoom(Double.valueOf(14.0d)).pitch(Double.valueOf(0.0d)).bearing(Double.valueOf(0.0d));
        Point locationPoint = CarbitMapSDK.INSTANCE.getLocationPoint();
        if (locationPoint != null) {
            builderBearing.center(locationPoint);
        }
        MapboxMap mapboxMap2 = this.mapboxMap;
        if (mapboxMap2 == null) {
            Intrinsics.B("mapboxMap");
        } else {
            mapboxMap = mapboxMap2;
        }
        CameraOptions cameraOptionsBuild = builderBearing.build();
        Intrinsics.i(cameraOptionsBuild, "options.build()");
        mapboxMap.setCamera(cameraOptionsBuild);
        showPointIcon(false);
        initView();
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(findViewById(R.id.toolbar), 0);
        }
    }
}
