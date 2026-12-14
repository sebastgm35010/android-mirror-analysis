package com.carbit.map.sdk.ui.view.track;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.ViewGroupKt;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.CarbitMapSDKKt;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewPreviewDetailBinding;
import com.carbit.map.sdk.db.controller.TrackController;
import com.carbit.map.sdk.db.controller.WayPointController;
import com.carbit.map.sdk.db.entity.TrackEntity;
import com.carbit.map.sdk.db.entity.WayPointEntity;
import com.carbit.map.sdk.enums.PreviewMapType;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.ui.view.common.PreviewMapView;
import com.carbit.map.sdk.ui.view.common.ToolbarView;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.geojson.Feature;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.s1;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u000e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,J\b\u0010-\u001a\u00020*H\u0016J\b\u0010.\u001a\u00020*H\u0016J\b\u0010/\u001a\u00020*H\u0016J\u001e\u00100\u001a\u00020*2\u0006\u00101\u001a\u00020,2\f\u00102\u001a\b\u0012\u0004\u0012\u00020*03H\u0002J\u001c\u00104\u001a\u00020*2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020*05H\u0002J\b\u00107\u001a\u000206H\u0002R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00138FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R(\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R(\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u001a\u001a\u0004\u0018\u00010#@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u00068"}, d2 = {"Lcom/carbit/map/sdk/ui/view/track/PreviewDetailView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewPreviewDetailBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "mapView", "Lcom/mapbox/maps/MapView;", "type", "Lcom/carbit/map/sdk/enums/PreviewMapType;", "toolbar", "Lcom/carbit/map/sdk/ui/view/common/ToolbarView;", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/mapbox/maps/MapView;Lcom/carbit/map/sdk/enums/PreviewMapType;Lcom/carbit/map/sdk/ui/view/common/ToolbarView;)V", "getMapView", "()Lcom/mapbox/maps/MapView;", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "previewMapView", "Lcom/carbit/map/sdk/ui/view/common/PreviewMapView;", "getPreviewMapView", "()Lcom/carbit/map/sdk/ui/view/common/PreviewMapView;", "setPreviewMapView", "(Lcom/carbit/map/sdk/ui/view/common/PreviewMapView;)V", "getToolbar", "()Lcom/carbit/map/sdk/ui/view/common/ToolbarView;", EasyDriveProp.VALUE, "Lcom/carbit/map/sdk/db/entity/TrackEntity;", "trackEntity", "getTrackEntity", "()Lcom/carbit/map/sdk/db/entity/TrackEntity;", "setTrackEntity", "(Lcom/carbit/map/sdk/db/entity/TrackEntity;)V", "getType", "()Lcom/carbit/map/sdk/enums/PreviewMapType;", "Lcom/carbit/map/sdk/db/entity/WayPointEntity;", "wayPointEntity", "getWayPointEntity", "()Lcom/carbit/map/sdk/db/entity/WayPointEntity;", "setWayPointEntity", "(Lcom/carbit/map/sdk/db/entity/WayPointEntity;)V", "enableToolBarImgRight", "", "enable", "", "onStart", "onThemeUpdate", "setToolbarView", "shareImage", "showShare", "doNext", "Lkotlin/Function0;", "snapshot", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "snapshotInfo", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PreviewDetailView extends CustomView<ViewPreviewDetailBinding> {

    @NotNull
    private final MapView mapView;
    private MapboxMap mapboxMap;

    @Nullable
    private PreviewMapView previewMapView;

    @NotNull
    private final ToolbarView toolbar;

    @Nullable
    private TrackEntity trackEntity;

    @NotNull
    private final PreviewMapType type;

    @Nullable
    private WayPointEntity wayPointEntity;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PreviewDetailView(@NotNull Context context, @NotNull MapView mapView, @NotNull PreviewMapType type, @NotNull ToolbarView toolbar) {
        this(context, null, mapView, type, toolbar, 2, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(mapView, "mapView");
        Intrinsics.j(type, "type");
        Intrinsics.j(toolbar, "toolbar");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _set_trackEntity_$lambda-3$lambda-2, reason: not valid java name */
    public static final void m1693_set_trackEntity_$lambda3$lambda2(TrackEntity entity, PreviewDetailView this$0, Feature feature, View view) {
        Intrinsics.j(entity, "$entity");
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(feature, "$feature");
        entity.setVisible(!entity.getVisible());
        this$0.getMBinding().setVisible(Boolean.valueOf(entity.getVisible()));
        TrackController.INSTANCE.update(entity);
        EventBus.getDefault().post(new MessageEvent(MessageType.MODIFY_TRACK_VISIABLE));
        MapboxMap mapboxMap = this$0.mapboxMap;
        if (mapboxMap == null) {
            Intrinsics.B("mapboxMap");
            mapboxMap = null;
        }
        Style style = mapboxMap.getStyle();
        if (style == null) {
            return;
        }
        MapExtensionsKt.removeTrackRoutes(style);
        MapExtensionsKt.showTrackRoutes(style, kotlin.collections.e.e(feature), true, entity.getVisible() ? 1.0d : 0.3d);
        List<Feature> originAndDestinationFeature = MapExtensionsKt.getOriginAndDestinationFeature(feature);
        if (originAndDestinationFeature == null) {
            return;
        }
        MapExtensionsKt.showTrackOriginAndDestinationPoint(style, originAndDestinationFeature);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _set_wayPointEntity_$lambda-6$lambda-5, reason: not valid java name */
    public static final void m1694_set_wayPointEntity_$lambda6$lambda5(WayPointEntity entity, PreviewDetailView this$0, Feature feature, View view) {
        Intrinsics.j(entity, "$entity");
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(feature, "$feature");
        entity.setVisible(!entity.getVisible());
        this$0.getMBinding().setVisible(Boolean.valueOf(entity.getVisible()));
        WayPointController.INSTANCE.update(entity);
        EventBus.getDefault().post(new MessageEvent(MessageType.MODIFY_WAY_POINT_VISIABLE));
        MapboxMap mapboxMap = this$0.mapboxMap;
        if (mapboxMap == null) {
            Intrinsics.B("mapboxMap");
            mapboxMap = null;
        }
        Style style = mapboxMap.getStyle();
        if (style == null) {
            return;
        }
        MapExtensionsKt.removePoints(style);
        MapExtensionsKt.showPoints(style, kotlin.collections.e.e(feature), true, entity.getVisible() ? 1.0d : 0.3d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: enableToolBarImgRight$lambda-16, reason: not valid java name */
    public static final void m1695enableToolBarImgRight$lambda16(PreviewDetailView this$0, boolean z6) {
        Intrinsics.j(this$0, "this$0");
        this$0.getToolbar().setBtnImageRightEnable(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onStart$lambda-15, reason: not valid java name */
    public static final void m1696onStart$lambda15(PreviewDetailView this$0) {
        CarbitMapView carbitMapView;
        CarbitMapView carbitMapView2;
        Intrinsics.j(this$0, "this$0");
        WayPointEntity wayPointEntity = this$0.getWayPointEntity();
        boolean z6 = false;
        if (wayPointEntity != null) {
            this$0.getToolbar().setShowBtnImageRight(wayPointEntity.isMine() || ((carbitMapView2 = this$0.getCarbitMapView()) != null && carbitMapView2.getSupportSharePlatform()));
        }
        TrackEntity trackEntity = this$0.getTrackEntity();
        if (trackEntity == null) {
            return;
        }
        ToolbarView toolbar = this$0.getToolbar();
        if (trackEntity.isMine() || ((carbitMapView = this$0.getCarbitMapView()) != null && carbitMapView.getSupportSharePlatform())) {
            z6 = true;
        }
        toolbar.setShowBtnImageRight(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setToolbarView$lambda-12$lambda-10, reason: not valid java name */
    public static final void m1697setToolbarView$lambda12$lambda10(final PreviewDetailView this$0, final TrackEntity data, View view) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(data, "$data");
        CarbitMapSDKKt.verifyOfflineRights$default(true, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.PreviewDetailView$setToolbarView$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1704invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1704invoke() {
                final PreviewDetailView previewDetailView = this.this$0;
                final TrackEntity trackEntity = data;
                CarbitMapSDKKt.needAccountLogin(new Function3<String, String, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.PreviewDetailView$setToolbarView$2$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((String) obj, (String) obj2, (String) obj3);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull String noName_0, @Nullable String str, @Nullable String str2) {
                        Intrinsics.j(noName_0, "$noName_0");
                        ViewParent parent = previewDetailView.getParent();
                        if (parent == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                        }
                        final ViewGroup viewGroup = (ViewGroup) parent;
                        PreviewDetailView previewDetailView2 = previewDetailView;
                        boolean zIsMine = trackEntity.isMine();
                        final PreviewDetailView previewDetailView3 = previewDetailView;
                        final TrackEntity trackEntity2 = trackEntity;
                        previewDetailView2.shareImage(zIsMine, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.PreviewDetailView.setToolbarView.2.1.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m1705invoke();
                                return Unit.f48771a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m1705invoke() {
                                ViewGroup viewGroup2 = viewGroup;
                                Context context = previewDetailView3.getContext();
                                Intrinsics.i(context, "context");
                                viewGroup2.addView(new ShareDataView(context, null, previewDetailView3.getType(), trackEntity2, previewDetailView3.getToolbar(), 2, null));
                            }
                        });
                    }
                });
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setToolbarView$lambda-12$lambda-11, reason: not valid java name */
    public static final void m1698setToolbarView$lambda12$lambda11(PreviewDetailView this$0, TrackEntity data) {
        CarbitMapView carbitMapView;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(data, "$data");
        ToolbarView toolbar = this$0.getToolbar();
        boolean z6 = true;
        if (!data.isMine() && ((carbitMapView = this$0.getCarbitMapView()) == null || !carbitMapView.getSupportSharePlatform())) {
            z6 = false;
        }
        toolbar.setShowBtnImageRight(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setToolbarView$lambda-9$lambda-7, reason: not valid java name */
    public static final void m1699setToolbarView$lambda9$lambda7(final PreviewDetailView this$0, final WayPointEntity data, View view) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(data, "$data");
        CarbitMapSDKKt.verifyOfflineRights$default(true, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.PreviewDetailView$setToolbarView$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1702invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1702invoke() {
                final PreviewDetailView previewDetailView = this.this$0;
                final WayPointEntity wayPointEntity = data;
                CarbitMapSDKKt.needAccountLogin(new Function3<String, String, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.PreviewDetailView$setToolbarView$1$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((String) obj, (String) obj2, (String) obj3);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull String noName_0, @Nullable String str, @Nullable String str2) {
                        Intrinsics.j(noName_0, "$noName_0");
                        ViewParent parent = previewDetailView.getParent();
                        if (parent == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                        }
                        final ViewGroup viewGroup = (ViewGroup) parent;
                        PreviewDetailView previewDetailView2 = previewDetailView;
                        boolean zIsMine = wayPointEntity.isMine();
                        final PreviewDetailView previewDetailView3 = previewDetailView;
                        final WayPointEntity wayPointEntity2 = wayPointEntity;
                        previewDetailView2.shareImage(zIsMine, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.PreviewDetailView.setToolbarView.1.1.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m1703invoke();
                                return Unit.f48771a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m1703invoke() {
                                ViewGroup viewGroup2 = viewGroup;
                                Context context = previewDetailView3.getContext();
                                Intrinsics.i(context, "context");
                                viewGroup2.addView(new ShareDataView(context, null, previewDetailView3.getType(), wayPointEntity2, previewDetailView3.getToolbar(), 2, null));
                            }
                        });
                    }
                });
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setToolbarView$lambda-9$lambda-8, reason: not valid java name */
    public static final void m1700setToolbarView$lambda9$lambda8(PreviewDetailView this$0, WayPointEntity data) {
        CarbitMapView carbitMapView;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(data, "$data");
        ToolbarView toolbar = this$0.getToolbar();
        boolean z6 = true;
        if (!data.isMine() && ((carbitMapView = this$0.getCarbitMapView()) == null || !carbitMapView.getSupportSharePlatform())) {
            z6 = false;
        }
        toolbar.setShowBtnImageRight(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void shareImage(final boolean showShare, final Function0<Unit> doNext) {
        CarbitMapView carbitMapView = getCarbitMapView();
        if (carbitMapView != null && carbitMapView.getSupportSharePlatform()) {
            snapshot(new Function1<Bitmap, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.PreviewDetailView.shareImage.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Bitmap) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull Bitmap it) {
                    Intrinsics.j(it, "it");
                    CarbitMapView carbitMapView2 = PreviewDetailView.this.getCarbitMapView();
                    if (carbitMapView2 == null) {
                        return;
                    }
                    Context context = PreviewDetailView.this.getContext();
                    Intrinsics.i(context, "context");
                    boolean z6 = showShare;
                    final Function0<Unit> function0 = doNext;
                    CarbitMapView.startView$default(carbitMapView2, new ShareImageView(context, null, it, z6, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.PreviewDetailView.shareImage.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m1706invoke();
                            return Unit.f48771a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m1706invoke() {
                            function0.invoke();
                        }
                    }, 2, null), null, 2, null);
                }
            });
        } else {
            doNext.invoke();
        }
    }

    private final void snapshot(final Function1<? super Bitmap, Unit> doNext) {
        MapView mapView;
        PreviewMapView previewMapView = getPreviewMapView();
        if (previewMapView == null || (mapView = previewMapView.getMapView()) == null) {
            return;
        }
        mapView.snapshot(new MapView.OnSnapshotReady() { // from class: com.carbit.map.sdk.ui.view.track.r
            @Override // com.mapbox.maps.MapView.OnSnapshotReady
            public final void onSnapshotReady(Bitmap bitmap) {
                PreviewDetailView.m1701snapshot$lambda18(this.f2187a, doNext, bitmap);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: snapshot$lambda-18, reason: not valid java name */
    public static final void m1701snapshot$lambda18(PreviewDetailView this$0, Function1 doNext, Bitmap bitmap) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(doNext, "$doNext");
        if (bitmap == null) {
            return;
        }
        Bitmap bitmapSnapshotInfo = this$0.snapshotInfo();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight() + bitmapSnapshotInfo.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setDither(true);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.drawBitmap(bitmapSnapshotInfo, 0.0f, bitmap.getHeight(), paint);
        kotlinx.coroutines.l.d(s1.f53158b, d1.c(), null, new PreviewDetailView$snapshot$1$1$1(doNext, bitmapCreateBitmap, null), 2, null);
    }

    private final Bitmap snapshotInfo() {
        FrameLayout frameLayout = getMBinding().vgInfo;
        Bitmap bitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight() + getResources().getDimensionPixelOffset(R.dimen.dp_16), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(getContext().getColor(R.color.offline_common_bg));
        frameLayout.draw(canvas);
        Intrinsics.i(bitmap, "bitmap");
        return bitmap;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    public final void enableToolBarImgRight(final boolean enable) {
        L.d(MapExtensionsKt.TAG, Intrinsics.s("enableToolBarImgRight enable ", Boolean.valueOf(enable)));
        post(new Runnable() { // from class: com.carbit.map.sdk.ui.view.track.u
            @Override // java.lang.Runnable
            public final void run() {
                PreviewDetailView.m1695enableToolBarImgRight$lambda16(this.f2196b, enable);
            }
        });
    }

    @NotNull
    public final MapView getMapView() {
        return this.mapView;
    }

    @Nullable
    public final PreviewMapView getPreviewMapView() {
        PreviewMapView previewMapView = this.previewMapView;
        if (previewMapView != null) {
            return previewMapView;
        }
        ViewParent parent = getParent();
        for (int i7 = 0; i7 < 10 && parent != null && !(parent instanceof PreviewMapView); i7++) {
            parent = parent.getParent();
        }
        PreviewMapView previewMapView2 = parent instanceof PreviewMapView ? (PreviewMapView) parent : null;
        this.previewMapView = previewMapView2;
        return previewMapView2;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    @NotNull
    public ToolbarView getToolbar() {
        return this.toolbar;
    }

    @Nullable
    public final TrackEntity getTrackEntity() {
        return this.trackEntity;
    }

    @NotNull
    public final PreviewMapType getType() {
        return this.type;
    }

    @Nullable
    public final WayPointEntity getWayPointEntity() {
        return this.wayPointEntity;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onStart() {
        super.onStart();
        postDelayed(new Runnable() { // from class: com.carbit.map.sdk.ui.view.track.t
            @Override // java.lang.Runnable
            public final void run() {
                PreviewDetailView.m1696onStart$lambda15(this.f2194b);
            }
        }, 500L);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onThemeUpdate() {
        super.onThemeUpdate();
        FrameLayout frameLayout = getMBinding().vgInfo;
        Intrinsics.i(frameLayout, "mBinding.vgInfo");
        for (View view : ViewGroupKt.getChildren(frameLayout)) {
            if (view instanceof CustomView) {
                ((CustomView) view).onThemeUpdate();
            }
        }
        getToolbar().onThemeUpdate();
    }

    public final void setPreviewMapView(@Nullable PreviewMapView previewMapView) {
        this.previewMapView = previewMapView;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void setToolbarView() {
        super.setToolbarView();
        getToolbar().clear();
        final WayPointEntity wayPointEntity = this.wayPointEntity;
        if (wayPointEntity != null) {
            getToolbar().setOnBackClickListener(getBackClickListener());
            getToolbar().setTitle(R.string.way_point_title);
            getToolbar().setSubTitle(wayPointEntity.getTimeStr());
            getToolbar().setBtnImageRight(R.drawable.ic_share);
            getToolbar().setOnBtnImageRightClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PreviewDetailView.m1699setToolbarView$lambda9$lambda7(this.f2198b, wayPointEntity, view);
                }
            });
            post(new Runnable() { // from class: com.carbit.map.sdk.ui.view.track.w
                @Override // java.lang.Runnable
                public final void run() {
                    PreviewDetailView.m1700setToolbarView$lambda9$lambda8(this.f2200b, wayPointEntity);
                }
            });
        }
        final TrackEntity trackEntity = this.trackEntity;
        if (trackEntity == null) {
            return;
        }
        getToolbar().setOnBackClickListener(getBackClickListener());
        getToolbar().setTitle(R.string.track_title);
        getToolbar().setSubTitle(trackEntity.getTimeStr());
        getToolbar().setBtnImageRight(R.drawable.ic_share);
        getToolbar().setOnBtnImageRightClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreviewDetailView.m1697setToolbarView$lambda12$lambda10(this.f2203b, trackEntity, view);
            }
        });
        post(new Runnable() { // from class: com.carbit.map.sdk.ui.view.track.y
            @Override // java.lang.Runnable
            public final void run() {
                PreviewDetailView.m1698setToolbarView$lambda12$lambda11(this.f2206b, trackEntity);
            }
        });
    }

    public final void setTrackEntity(@Nullable final TrackEntity trackEntity) {
        this.trackEntity = trackEntity;
        if (trackEntity == null) {
            return;
        }
        getMBinding().vgInfo.removeAllViews();
        FrameLayout frameLayout = getMBinding().vgInfo;
        Context context = getContext();
        Intrinsics.i(context, "context");
        frameLayout.addView(new TrackDetailView(context, null, trackEntity, 2, null));
        getMBinding().setFollowEnable(Boolean.valueOf(CarbitMapSDK.INSTANCE.getTrackFollowEnable()));
        getMBinding().setVisible(Boolean.valueOf(trackEntity.getVisible()));
        final Feature feature = trackEntity.getFeature();
        getMBinding().btnVisible.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreviewDetailView.m1693_set_trackEntity_$lambda3$lambda2(trackEntity, this, feature, view);
            }
        });
        setToolbarView();
    }

    public final void setWayPointEntity(@Nullable final WayPointEntity wayPointEntity) {
        this.wayPointEntity = wayPointEntity;
        if (wayPointEntity == null) {
            return;
        }
        getMBinding().vgInfo.removeAllViews();
        FrameLayout frameLayout = getMBinding().vgInfo;
        Context context = getContext();
        Intrinsics.i(context, "context");
        frameLayout.addView(new WayPointDetailView(context, null, wayPointEntity, 2, null));
        getMBinding().setVisible(Boolean.valueOf(wayPointEntity.getVisible()));
        final Feature feature = wayPointEntity.getFeature();
        getMBinding().btnVisible.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreviewDetailView.m1694_set_wayPointEntity_$lambda6$lambda5(wayPointEntity, this, feature, view);
            }
        });
        setToolbarView();
    }

    public /* synthetic */ PreviewDetailView(Context context, AttributeSet attributeSet, MapView mapView, PreviewMapType previewMapType, ToolbarView toolbarView, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, mapView, previewMapType, toolbarView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PreviewDetailView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull MapView mapView, @NotNull PreviewMapType type, @NotNull ToolbarView toolbar) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(mapView, "mapView");
        Intrinsics.j(type, "type");
        Intrinsics.j(toolbar, "toolbar");
        this.mapView = mapView;
        this.type = type;
        this.toolbar = toolbar;
        inflate(R.layout.view_preview_detail);
        this.mapboxMap = mapView.getMapboxMap();
    }
}
