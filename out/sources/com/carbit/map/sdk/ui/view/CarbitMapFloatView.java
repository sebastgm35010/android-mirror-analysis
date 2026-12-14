package com.carbit.map.sdk.ui.view;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.ServiceUtils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.db.controller.TrackController;
import com.carbit.map.sdk.db.controller.WayPointController;
import com.carbit.map.sdk.db.entity.TrackEntity;
import com.carbit.map.sdk.db.entity.WayPointEntity;
import com.carbit.map.sdk.enums.MapStyle;
import com.carbit.map.sdk.enums.OsmMapStyle;
import com.carbit.map.sdk.enums.ShowTrackMode;
import com.carbit.map.sdk.enums.SkinType;
import com.carbit.map.sdk.enums.TrackingMode;
import com.carbit.map.sdk.utils.GroupUtil;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.carbit.map.sdk.utils.MapSettingUtil;
import com.carbit.map.sdk.utils.MapSettingUtilKt;
import com.carbit.map.server.MapDataService;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.maps.android.BuildConfig;
import com.mapbox.android.gestures.MoveGestureDetector;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.ResourceOptionsManager;
import com.mapbox.maps.Style;
import com.mapbox.maps.extension.observable.eventdata.CameraChangedEventData;
import com.mapbox.maps.extension.observable.eventdata.MapLoadingErrorEventData;
import com.mapbox.maps.plugin.animation.CameraAnimationsUtils;
import com.mapbox.maps.plugin.animation.MapAnimationOptions;
import com.mapbox.maps.plugin.delegates.listeners.OnCameraChangeListener;
import com.mapbox.maps.plugin.delegates.listeners.OnMapLoadErrorListener;
import com.mapbox.maps.plugin.gestures.GesturesUtils;
import com.mapbox.maps.plugin.gestures.OnMapClickListener;
import com.mapbox.maps.plugin.gestures.OnMoveListener;
import com.mapbox.maps.plugin.locationcomponent.LocationComponentPlugin;
import com.mapbox.maps.plugin.locationcomponent.LocationComponentUtils;
import com.mapbox.maps.plugin.locationcomponent.LocationConsumer;
import com.mapbox.maps.plugin.locationcomponent.LocationProvider;
import com.mapbox.maps.plugin.locationcomponent.OnIndicatorBearingChangedListener;
import com.mapbox.maps.plugin.locationcomponent.OnIndicatorPositionChangedListener;
import com.mapbox.maps.plugin.scalebar.ScaleBarUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¥\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001+\u0018\u0000 m2\u00020\u0001:\u0001mB5\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\u0010\u0010\\\u001a\u00020N2\u0006\u0010]\u001a\u00020^H\u0002J\u0010\u0010_\u001a\u00020N2\u0006\u0010]\u001a\u00020^H\u0002J\u0006\u0010`\u001a\u00020NJ\u0006\u0010a\u001a\u00020NJ9\u0010b\u001a\u00020N2\n\b\u0002\u0010]\u001a\u0004\u0018\u00010c2%\b\u0002\u0010d\u001a\u001f\u0012\u0013\u0012\u00110^¢\u0006\f\bf\u0012\b\bg\u0012\u0004\b\b(]\u0012\u0004\u0012\u00020N\u0018\u00010eJ\u0018\u0010h\u001a\u00020N2\u0010\b\u0002\u0010i\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010MJ\u0006\u0010j\u001a\u00020NJ\u0006\u0010k\u001a\u00020NJ\u0006\u0010l\u001a\u00020NR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0010\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010,R(\u0010.\u001a\u0004\u0018\u00010-2\b\u0010$\u001a\u0004\u0018\u00010-@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00107\u001a\u000208X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010=\u001a\u00020>X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010G\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u000e\u0010H\u001a\u00020IX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010L\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010MX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010S\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010!\"\u0004\bU\u0010#R\u001a\u0010V\u001a\u00020WX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[¨\u0006n"}, d2 = {"Lcom/carbit/map/sdk/ui/view/CarbitMapFloatView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "land", "", "offsets", "", "", "(Landroid/content/Context;Landroid/util/AttributeSet;Z[Ljava/lang/Double;)V", "flying", "getFlying", "()Z", "setFlying", "(Z)V", "identity", "", "getIdentity", "()I", "isOffline", "setOffline", "getLand", "lastTime", "", "getLastTime", "()J", "setLastTime", "(J)V", "lastTrackingMode", "Lcom/carbit/map/sdk/enums/TrackingMode;", "getLastTrackingMode", "()Lcom/carbit/map/sdk/enums/TrackingMode;", "setLastTrackingMode", "(Lcom/carbit/map/sdk/enums/TrackingMode;)V", EasyDriveProp.VALUE, "locationBearing", "getLocationBearing", "()D", "setLocationBearing", "(D)V", "locationConsumer", "com/carbit/map/sdk/ui/view/CarbitMapFloatView$locationConsumer$1", "Lcom/carbit/map/sdk/ui/view/CarbitMapFloatView$locationConsumer$1;", "Lcom/mapbox/geojson/Point;", "locationPoint", "getLocationPoint", "()Lcom/mapbox/geojson/Point;", "setLocationPoint", "(Lcom/mapbox/geojson/Point;)V", "mTimer", "Ljava/util/Timer;", "mTimerTask", "Ljava/util/TimerTask;", "mapView", "Lcom/mapbox/maps/MapView;", "getMapView", "()Lcom/mapbox/maps/MapView;", "setMapView", "(Lcom/mapbox/maps/MapView;)V", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "getMapboxMap", "()Lcom/mapbox/maps/MapboxMap;", "setMapboxMap", "(Lcom/mapbox/maps/MapboxMap;)V", "getOffsets", "()[Ljava/lang/Double;", "setOffsets", "([Ljava/lang/Double;)V", "[Ljava/lang/Double;", "onIndicatorBearingChangedListener", "Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorBearingChangedListener;", "onIndicatorPositionChangedListener", "Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorPositionChangedListener;", "onStyleLoadedListener", "Lkotlin/Function0;", "", "getOnStyleLoadedListener", "()Lkotlin/jvm/functions/Function0;", "setOnStyleLoadedListener", "(Lkotlin/jvm/functions/Function0;)V", "trackingMode", "getTrackingMode", "setTrackingMode", "tv_line", "Landroid/widget/TextView;", "getTv_line", "()Landroid/widget/TextView;", "setTv_line", "(Landroid/widget/TextView;)V", "onOfflineStyleLoaded", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/Style;", "onOnlineStyleLoaded", "onStart", "onThemeUpdate", "setOfflineMode", "Lcom/carbit/map/sdk/enums/OsmMapStyle;", "onStyleLoaded", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "setOnlineMode", "doNext", "setupMapView", "startTimer", "stopTimer", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CarbitMapFloatView extends FrameLayout {

    @NotNull
    private static final String TAG = "CarbitMapFloatView";
    private boolean flying;
    private final int identity;
    private boolean isOffline;
    private final boolean land;
    private long lastTime;

    @NotNull
    private TrackingMode lastTrackingMode;
    private double locationBearing;

    @NotNull
    private final CarbitMapFloatView$locationConsumer$1 locationConsumer;

    @Nullable
    private Point locationPoint;

    @Nullable
    private Timer mTimer;

    @Nullable
    private TimerTask mTimerTask;
    public MapView mapView;
    public MapboxMap mapboxMap;

    @NotNull
    private Double[] offsets;

    @NotNull
    private final OnIndicatorBearingChangedListener onIndicatorBearingChangedListener;

    @NotNull
    private final OnIndicatorPositionChangedListener onIndicatorPositionChangedListener;

    @Nullable
    private Function0<Unit> onStyleLoadedListener;

    @NotNull
    private TrackingMode trackingMode;
    public TextView tv_line;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TrackingMode.values().length];
            iArr[TrackingMode.NO_TRACKING.ordinal()] = 1;
            iArr[TrackingMode.TRACKING_NORTH.ordinal()] = 2;
            iArr[TrackingMode.TRACKING.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.ui.view.CarbitMapFloatView$onThemeUpdate$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.ui.view.CarbitMapFloatView$onThemeUpdate$1", f = "CarbitMapFloatView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CarbitMapFloatView.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            if (!CarbitMapFloatView.this.getIsOffline()) {
                MapSettingUtil mapSettingUtil = MapSettingUtil.INSTANCE;
                if (mapSettingUtil.getMapStyle() == MapStyle.DEFAULT) {
                    MapboxMap mapboxMap = CarbitMapFloatView.this.getMapboxMap();
                    Context context = CarbitMapFloatView.this.getContext();
                    Intrinsics.i(context, "context");
                    MapStyle mapStyle = mapSettingUtil.getMapStyle();
                    boolean z6 = mapSettingUtil.get3DSwitch();
                    SkinType skinType = mapSettingUtil.getSkinType();
                    final CarbitMapFloatView carbitMapFloatView = CarbitMapFloatView.this;
                    MapSettingUtilKt.loadMyStyle(mapboxMap, context, mapStyle, z6, skinType, new Function1<Style, Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapFloatView.onThemeUpdate.1.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((Style) obj2);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull Style it) {
                            Intrinsics.j(it, "it");
                            carbitMapFloatView.onOnlineStyleLoaded(it);
                        }
                    });
                }
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CarbitMapFloatView(@NotNull Context context) {
        this(context, null, false, null, 14, null);
        Intrinsics.j(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-1, reason: not valid java name */
    public static final void m1386_init_$lambda1(CarbitMapFloatView this$0, View view) throws Throwable {
        Intrinsics.j(this$0, "this$0");
        if (this$0.getIsOffline()) {
            this$0.getTv_line().setText("ON LINE");
            setOnlineMode$default(this$0, null, 1, null);
        } else {
            this$0.getTv_line().setText("OFF LINE");
            setOfflineMode$default(this$0, null, new Function1<Style, Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapFloatView$1$1
                public final void invoke(@NotNull Style it) {
                    Intrinsics.j(it, "it");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Style) obj);
                    return Unit.f48771a;
                }
            }, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onIndicatorBearingChangedListener$lambda-14, reason: not valid java name */
    public static final void m1387onIndicatorBearingChangedListener$lambda14(CarbitMapFloatView this$0, double d7) {
        Intrinsics.j(this$0, "this$0");
        this$0.setLocationBearing(d7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onIndicatorPositionChangedListener$lambda-15, reason: not valid java name */
    public static final void m1388onIndicatorPositionChangedListener$lambda15(CarbitMapFloatView this$0, Point it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        this$0.setLocationPoint(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onOfflineStyleLoaded(Style style) {
        ScaleBarUtils.getScaleBar(getMapView()).setTextColor(getResources().getColor(R.color.black));
        MapExtensionsKt.showTrailOffline(style);
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        if (carbitMapSDK.getShowTrackMode() == ShowTrackMode.OFFLINE || carbitMapSDK.getShowTrackMode() == ShowTrackMode.BOTH) {
            List<TrackEntity> allVisible = TrackController.INSTANCE.getAllVisible();
            ArrayList arrayList = new ArrayList(kotlin.collections.g.v(allVisible, 10));
            Iterator<T> it = allVisible.iterator();
            while (it.hasNext()) {
                arrayList.add(((TrackEntity) it.next()).getFeature());
            }
            MapExtensionsKt.showTrackRoutes$default(style, arrayList, false, 0.0d, 6, null);
            List<WayPointEntity> allVisible2 = WayPointController.INSTANCE.getAllVisible();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(allVisible2, 10));
            Iterator<T> it2 = allVisible2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((WayPointEntity) it2.next()).getFeature());
            }
            MapExtensionsKt.showPoints$default(style, arrayList2, false, 0.0d, 6, null);
        }
        MapExtensionsKt.switch3dMode(getMapboxMap(), false);
        MapExtensionsKt.loadGeojson(style);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onOnlineStyleLoaded(Style style) {
        ScaleBarUtils.getScaleBar(getMapView()).setTextColor(getResources().getColor(Intrinsics.e(style.getStyleURI(), "mapbox://styles/carbit/ckphmfaac2t5y17qnbt11jkn7") ? R.color.white : R.color.black));
        Function0<Unit> function0 = this.onStyleLoadedListener;
        if (function0 != null) {
            function0.invoke();
        }
        MapExtensionsKt.switchTraffic(getMapboxMap(), Boolean.valueOf(MapSettingUtil.INSTANCE.getTrafficSwitch()));
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        if (carbitMapSDK.getShowTrackMode() == ShowTrackMode.ONLINE || carbitMapSDK.getShowTrackMode() == ShowTrackMode.BOTH) {
            List<TrackEntity> allVisible = TrackController.INSTANCE.getAllVisible();
            ArrayList arrayList = new ArrayList(kotlin.collections.g.v(allVisible, 10));
            Iterator<T> it = allVisible.iterator();
            while (it.hasNext()) {
                arrayList.add(((TrackEntity) it.next()).getFeature());
            }
            MapExtensionsKt.showTrackRoutes$default(style, arrayList, false, 0.0d, 6, null);
            List<WayPointEntity> allVisible2 = WayPointController.INSTANCE.getAllVisible();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(allVisible2, 10));
            Iterator<T> it2 = allVisible2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((WayPointEntity) it2.next()).getFeature());
            }
            MapExtensionsKt.showPoints$default(style, arrayList2, false, 0.0d, 6, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setOfflineMode$default(CarbitMapFloatView carbitMapFloatView, OsmMapStyle osmMapStyle, Function1 function1, int i7, Object obj) throws Throwable {
        if ((i7 & 1) != 0) {
            osmMapStyle = null;
        }
        if ((i7 & 2) != 0) {
            function1 = null;
        }
        carbitMapFloatView.setOfflineMode(osmMapStyle, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setOnlineMode$default(CarbitMapFloatView carbitMapFloatView, Function0 function0, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            function0 = null;
        }
        carbitMapFloatView.setOnlineMode(function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupMapView$lambda-6, reason: not valid java name */
    public static final void m1389setupMapView$lambda6(CarbitMapFloatView this$0, CameraChangedEventData it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        kotlinx.coroutines.l.d(kotlinx.coroutines.s1.f53158b, kotlinx.coroutines.d1.c(), null, new CarbitMapFloatView$setupMapView$4$1(this$0, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupMapView$lambda-9, reason: not valid java name */
    public static final boolean m1390setupMapView$lambda9(Point it) {
        Intrinsics.j(it, "it");
        L.d(TAG, "addOnMapClickListener");
        return true;
    }

    public void _$_clearFindViewByIdCache() {
    }

    public final boolean getFlying() {
        return this.flying;
    }

    public final int getIdentity() {
        return this.identity;
    }

    public final boolean getLand() {
        return this.land;
    }

    public final long getLastTime() {
        return this.lastTime;
    }

    @NotNull
    public final TrackingMode getLastTrackingMode() {
        return this.lastTrackingMode;
    }

    public final double getLocationBearing() {
        return this.locationBearing;
    }

    @Nullable
    public final Point getLocationPoint() {
        return this.locationPoint;
    }

    @NotNull
    public final MapView getMapView() {
        MapView mapView = this.mapView;
        if (mapView != null) {
            return mapView;
        }
        Intrinsics.B("mapView");
        return null;
    }

    @NotNull
    public final MapboxMap getMapboxMap() {
        MapboxMap mapboxMap = this.mapboxMap;
        if (mapboxMap != null) {
            return mapboxMap;
        }
        Intrinsics.B("mapboxMap");
        return null;
    }

    @NotNull
    public final Double[] getOffsets() {
        return this.offsets;
    }

    @Nullable
    public final Function0<Unit> getOnStyleLoadedListener() {
        return this.onStyleLoadedListener;
    }

    @NotNull
    public final TrackingMode getTrackingMode() {
        return this.trackingMode;
    }

    @NotNull
    public final TextView getTv_line() {
        TextView textView = this.tv_line;
        if (textView != null) {
            return textView;
        }
        Intrinsics.B("tv_line");
        return null;
    }

    /* JADX INFO: renamed from: isOffline, reason: from getter */
    public final boolean getIsOffline() {
        return this.isOffline;
    }

    public final void onStart() {
        getMapView().onStart();
        LocationProvider locationProvider = LocationComponentUtils.getLocationComponent(getMapView()).getLocationProvider();
        L.d(TAG, Intrinsics.s("locationProvidver is ", locationProvider == null ? BuildConfig.TRAVIS : locationProvider.getClass().getName()));
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        if (carbitMapSDK.getLocationProvider() == null) {
            carbitMapSDK.setLocationProvider(LocationComponentUtils.getLocationComponent(getMapView()).getLocationProvider());
        }
        LocationProvider locationProvider2 = carbitMapSDK.getLocationProvider();
        if (locationProvider2 != null) {
            locationProvider2.registerLocationConsumer(this.locationConsumer);
        }
        LocationComponentUtils.getLocationComponent(getMapView()).addOnIndicatorBearingChangedListener(this.onIndicatorBearingChangedListener);
        LocationComponentUtils.getLocationComponent(getMapView()).addOnIndicatorPositionChangedListener(this.onIndicatorPositionChangedListener);
    }

    public final void onThemeUpdate() {
        kotlinx.coroutines.l.d(kotlinx.coroutines.s1.f53158b, kotlinx.coroutines.d1.c(), null, new AnonymousClass1(null), 2, null);
    }

    public final void setFlying(boolean z6) {
        this.flying = z6;
    }

    public final void setLastTime(long j7) {
        this.lastTime = j7;
    }

    public final void setLastTrackingMode(@NotNull TrackingMode trackingMode) {
        Intrinsics.j(trackingMode, "<set-?>");
        this.lastTrackingMode = trackingMode;
    }

    public final void setLocationBearing(double d7) {
        MapboxMap mapboxMap = getMapboxMap();
        CameraOptions cameraOptionsBuild = new CameraOptions.Builder().bearing(Double.valueOf(d7)).build();
        Intrinsics.i(cameraOptionsBuild, "Builder().bearing(value).build()");
        mapboxMap.setCamera(cameraOptionsBuild);
        this.locationBearing = d7;
    }

    public final void setLocationPoint(@Nullable Point point) {
        if (point != null) {
            if (point.latitude() > 90.0d || point.latitude() < -90.0d || point.longitude() > 180.0d || point.longitude() < -180.0d) {
                XPopupUtil.INSTANCE.showToast(com.carbit.map.sdk.R.string.point_error);
                return;
            }
            MapboxMap mapboxMap = getMapboxMap();
            CameraOptions cameraOptionsBuild = new CameraOptions.Builder().center(point).padding(new EdgeInsets(getOffsets()[0].doubleValue(), getOffsets()[1].doubleValue(), getOffsets()[2].doubleValue(), getOffsets()[3].doubleValue())).build();
            Intrinsics.i(cameraOptionsBuild, "Builder().center(value)\n…                 .build()");
            mapboxMap.setCamera(cameraOptionsBuild);
        }
        this.locationPoint = point;
    }

    public final void setMapView(@NotNull MapView mapView) {
        Intrinsics.j(mapView, "<set-?>");
        this.mapView = mapView;
    }

    public final void setMapboxMap(@NotNull MapboxMap mapboxMap) {
        Intrinsics.j(mapboxMap, "<set-?>");
        this.mapboxMap = mapboxMap;
    }

    public final void setOffline(boolean z6) {
        this.isOffline = z6;
    }

    public final void setOfflineMode(@Nullable OsmMapStyle style, @Nullable final Function1<? super Style, Unit> onStyleLoaded) throws Throwable {
        this.isOffline = true;
        MapboxMap mapboxMap = getMapboxMap();
        Context context = getContext();
        Intrinsics.i(context, "context");
        MapSettingUtilKt.loadOfflineStyle(mapboxMap, context, style, new Function1<Style, Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapFloatView.setOfflineMode.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Style) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Style style2) {
                Intrinsics.j(style2, "style");
                Context context2 = CarbitMapFloatView.this.getContext();
                Intrinsics.i(context2, "context");
                MapExtensionsKt.loadAvatarDefaultImages(style2, context2);
                CarbitMapFloatView.this.onOfflineStyleLoaded(style2);
                Function1<Style, Unit> function1 = onStyleLoaded;
                if (function1 == null) {
                    return;
                }
                function1.invoke(style2);
            }
        });
        ScaleBarUtils.getScaleBar(getMapView()).setTextColor(getResources().getColor(R.color.black));
    }

    public final void setOffsets(@NotNull Double[] dArr) {
        Intrinsics.j(dArr, "<set-?>");
        this.offsets = dArr;
    }

    public final void setOnStyleLoadedListener(@Nullable Function0<Unit> function0) {
        this.onStyleLoadedListener = function0;
    }

    public final void setOnlineMode(@Nullable final Function0<Unit> doNext) {
        this.isOffline = false;
        MapboxMap mapboxMap = getMapboxMap();
        Context context = getContext();
        Intrinsics.i(context, "context");
        MapSettingUtil mapSettingUtil = MapSettingUtil.INSTANCE;
        MapSettingUtilKt.loadMyStyle(mapboxMap, context, mapSettingUtil.getMapStyle(), mapSettingUtil.get3DSwitch(), mapSettingUtil.getSkinType(), new Function1<Style, Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapFloatView.setOnlineMode.1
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
                Context context2 = CarbitMapFloatView.this.getContext();
                Intrinsics.i(context2, "context");
                MapExtensionsKt.loadAvatarDefaultImages(style, context2);
                Function0<Unit> function0 = doNext;
                if (function0 != null) {
                    function0.invoke();
                }
                CarbitMapFloatView.this.onOnlineStyleLoaded(style);
                MapExtensionsKt.loadGeojson(style);
            }
        });
    }

    public final void setTrackingMode(@NotNull final TrackingMode value) {
        Intrinsics.j(value, "value");
        MapAnimationOptions.Builder builderAnimatorListener = new MapAnimationOptions.Builder().duration(1000L).animatorListener(new Animator.AnimatorListener() { // from class: com.carbit.map.sdk.ui.view.CarbitMapFloatView$trackingMode$animationOptions$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@Nullable Animator p6) {
                this.this$0.setFlying(false);
                this.this$0.trackingMode = value;
                L.d("CarbitMapFloatView", "onAnimationCancel");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@Nullable Animator p6) {
                this.this$0.setFlying(false);
                this.this$0.trackingMode = value;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@Nullable Animator p6) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@Nullable Animator p6) {
                this.this$0.setFlying(true);
            }
        });
        L.d(TAG, Intrinsics.s("trackingMode: ", this.trackingMode));
        int i7 = WhenMappings.$EnumSwitchMapping$0[value.ordinal()];
        if (i7 == 1) {
            startTimer();
            this.trackingMode = value;
            return;
        }
        if (i7 == 2) {
            stopTimer();
            CameraOptions cameraOptions = new CameraOptions.Builder().center(this.locationPoint).zoom(Double.valueOf(16.0d)).padding(new EdgeInsets(this.offsets[0].doubleValue(), this.offsets[1].doubleValue(), this.offsets[2].doubleValue(), this.offsets[3].doubleValue())).bearing(Double.valueOf(0.0d)).build();
            try {
                MapboxMap mapboxMap = getMapboxMap();
                Intrinsics.i(cameraOptions, "cameraOptions");
                CameraAnimationsUtils.flyTo(mapboxMap, cameraOptions, builderAnimatorListener.build());
                return;
            } catch (Exception unused) {
                MapboxMap mapboxMap2 = getMapboxMap();
                Intrinsics.i(cameraOptions, "cameraOptions");
                mapboxMap2.setCamera(cameraOptions);
                this.trackingMode = value;
                return;
            }
        }
        if (i7 != 3) {
            return;
        }
        stopTimer();
        CameraOptions cameraOptions2 = new CameraOptions.Builder().center(this.locationPoint).padding(new EdgeInsets(this.offsets[0].doubleValue(), this.offsets[1].doubleValue(), this.offsets[2].doubleValue(), this.offsets[3].doubleValue())).bearing(Double.valueOf(this.locationBearing)).zoom(Double.valueOf(16.0d)).build();
        try {
            MapboxMap mapboxMap3 = getMapboxMap();
            Intrinsics.i(cameraOptions2, "cameraOptions");
            CameraAnimationsUtils.flyTo(mapboxMap3, cameraOptions2, builderAnimatorListener.build());
        } catch (Exception unused2) {
            MapboxMap mapboxMap4 = getMapboxMap();
            Intrinsics.i(cameraOptions2, "cameraOptions");
            mapboxMap4.setCamera(cameraOptions2);
            this.trackingMode = value;
        }
    }

    public final void setTv_line(@NotNull TextView textView) {
        Intrinsics.j(textView, "<set-?>");
        this.tv_line = textView;
    }

    public final void setupMapView() {
        Unit unit;
        L.d(TAG, Intrinsics.s("isLandscape: ", Boolean.valueOf(this.land)));
        ResourceOptionsManager.Companion companion = ResourceOptionsManager.INSTANCE;
        Context context = getContext();
        Intrinsics.i(context, "context");
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        companion.getDefault(context, carbitMapSDK.getMapboxAccessToken());
        MapSettingUtil mapSettingUtil = MapSettingUtil.INSTANCE;
        Point location = mapSettingUtil.getLocation();
        Unit unit2 = null;
        Double dValueOf = Double.valueOf(0.0d);
        Double dValueOf2 = Double.valueOf(16.0d);
        if (location == null) {
            unit = null;
        } else {
            MapboxMap mapboxMap = getMapboxMap();
            CameraOptions cameraOptionsBuild = new CameraOptions.Builder().zoom(dValueOf2).center(location).bearing(dValueOf).build();
            Intrinsics.i(cameraOptionsBuild, "Builder().zoom(16.0).cen…    .bearing(0.0).build()");
            mapboxMap.setCamera(cameraOptionsBuild);
            unit = Unit.f48771a;
        }
        if (unit == null) {
            L.w(TAG, "no location info");
            MapboxMap mapboxMap2 = getMapboxMap();
            CameraOptions cameraOptionsBuild2 = new CameraOptions.Builder().zoom(dValueOf2).bearing(dValueOf).build();
            Intrinsics.i(cameraOptionsBuild2, "Builder().zoom(16.0).bea…                 .build()");
            mapboxMap2.setCamera(cameraOptionsBuild2);
        }
        LocationComponentPlugin locationComponent = LocationComponentUtils.getLocationComponent(getMapView());
        LocationProvider locationProvider = carbitMapSDK.getLocationProvider();
        if (locationProvider != null) {
            locationComponent.setLocationProvider(locationProvider);
        }
        getMapboxMap().addOnCameraChangeListener(new OnCameraChangeListener() { // from class: com.carbit.map.sdk.ui.view.d
            @Override // com.mapbox.maps.plugin.delegates.listeners.OnCameraChangeListener
            public final void onCameraChanged(CameraChangedEventData cameraChangedEventData) {
                CarbitMapFloatView.m1389setupMapView$lambda6(this.f2004a, cameraChangedEventData);
            }
        });
        setMapboxMap(getMapView().getMapboxMap());
        Point location2 = mapSettingUtil.getLocation();
        if (location2 != null) {
            MapboxMap mapboxMap3 = getMapboxMap();
            CameraOptions cameraOptionsBuild3 = new CameraOptions.Builder().zoom(dValueOf2).center(location2).bearing(dValueOf).build();
            Intrinsics.i(cameraOptionsBuild3, "Builder().zoom(16.0).cen…    .bearing(0.0).build()");
            mapboxMap3.setCamera(cameraOptionsBuild3);
            unit2 = Unit.f48771a;
        }
        if (unit2 == null) {
            L.w(TAG, "no location info");
            MapboxMap mapboxMap4 = getMapboxMap();
            CameraOptions cameraOptionsBuild4 = new CameraOptions.Builder().zoom(dValueOf2).bearing(dValueOf).build();
            Intrinsics.i(cameraOptionsBuild4, "Builder().zoom(16.0).bea…                 .build()");
            mapboxMap4.setCamera(cameraOptionsBuild4);
        }
        getMapboxMap().addOnMapLoadErrorListener(new OnMapLoadErrorListener() { // from class: com.carbit.map.sdk.ui.view.CarbitMapFloatView.setupMapView.7
            @Override // com.mapbox.maps.plugin.delegates.listeners.OnMapLoadErrorListener
            public void onMapLoadError(@NotNull MapLoadingErrorEventData eventData) {
                Intrinsics.j(eventData, "eventData");
                L.e(CarbitMapFloatView.TAG, kotlin.text.f.f("\n                    type:" + eventData.getType() + "\n                    source-id:" + ((Object) eventData.getSourceId()) + "\n                    tile-id:" + eventData.getTileId() + "\n                    begin:" + eventData.getBegin() + "\n                    end:" + eventData.getEnd() + "\n                    message:" + eventData.getMessage() + "\n                "));
                if (!StringsKt__StringsKt.N(eventData.getMessage(), "Failed to connect to localhost", false, 2, null) || ServiceUtils.isServiceRunning((Class<?>) MapDataService.class)) {
                    return;
                }
                L.e(CarbitMapFloatView.TAG, "MapDataService 已停止");
                CarbitMapFloatView.this.getContext().startService(new Intent(CarbitMapFloatView.this.getContext(), (Class<?>) MapDataService.class));
            }
        });
        GesturesUtils.addOnMapClickListener(getMapboxMap(), new OnMapClickListener() { // from class: com.carbit.map.sdk.ui.view.e
            @Override // com.mapbox.maps.plugin.gestures.OnMapClickListener
            public final boolean onMapClick(Point point) {
                return CarbitMapFloatView.m1390setupMapView$lambda9(point);
            }
        });
        MapExtensionsKt.setDefaultLocationType(getMapView());
        LocationComponentUtils.getLocationComponent(getMapView()).setEnabled(true);
        GesturesUtils.getGestures(getMapView()).addOnMoveListener(new OnMoveListener() { // from class: com.carbit.map.sdk.ui.view.CarbitMapFloatView.setupMapView.9
            @Override // com.mapbox.maps.plugin.gestures.OnMoveListener
            public boolean onMove(@NotNull MoveGestureDetector detector) {
                Intrinsics.j(detector, "detector");
                TrackingMode trackingMode = CarbitMapFloatView.this.getTrackingMode();
                TrackingMode trackingMode2 = TrackingMode.NO_TRACKING;
                if (trackingMode != trackingMode2) {
                    CarbitMapFloatView carbitMapFloatView = CarbitMapFloatView.this;
                    carbitMapFloatView.setLastTrackingMode(carbitMapFloatView.getTrackingMode());
                }
                CarbitMapFloatView.this.setLastTime(new Date().getTime());
                CarbitMapFloatView.this.setTrackingMode(trackingMode2);
                return false;
            }

            @Override // com.mapbox.maps.plugin.gestures.OnMoveListener
            public void onMoveBegin(@NotNull MoveGestureDetector detector) {
                Intrinsics.j(detector, "detector");
            }

            @Override // com.mapbox.maps.plugin.gestures.OnMoveListener
            public void onMoveEnd(@NotNull MoveGestureDetector detector) {
                Intrinsics.j(detector, "detector");
            }
        });
    }

    public final void startTimer() {
        if (this.mTimer == null && this.mTimerTask == null) {
            this.mTimer = new Timer();
            this.mTimerTask = new TimerTask() { // from class: com.carbit.map.sdk.ui.view.CarbitMapFloatView$startTimer$$inlined$timerTask$1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    if (new Date().getTime() - this.this$0.getLastTime() > 7000) {
                        kotlinx.coroutines.l.d(kotlinx.coroutines.s1.f53158b, kotlinx.coroutines.d1.c(), null, new CarbitMapFloatView$startTimer$1$1(this.this$0, null), 2, null);
                    }
                }
            };
            Timer timer = this.mTimer;
            Intrinsics.g(timer);
            timer.schedule(this.mTimerTask, 1000L, 1000L);
        }
    }

    public final void stopTimer() {
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
        TimerTask timerTask = this.mTimerTask;
        if (timerTask != null) {
            timerTask.cancel();
        }
        this.mTimer = null;
        this.mTimerTask = null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CarbitMapFloatView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, false, null, 12, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CarbitMapFloatView(@NotNull Context context, @Nullable AttributeSet attributeSet, boolean z6) {
        this(context, attributeSet, z6, null, 8, null);
        Intrinsics.j(context, "context");
    }

    public /* synthetic */ CarbitMapFloatView(Context context, AttributeSet attributeSet, boolean z6, Double[] dArr, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, (i7 & 4) != 0 ? true : z6, (i7 & 8) != 0 ? new Double[]{Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d)} : dArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.carbit.map.sdk.ui.view.CarbitMapFloatView$locationConsumer$1] */
    @JvmOverloads
    public CarbitMapFloatView(@NotNull Context context, @Nullable AttributeSet attributeSet, boolean z6, @NotNull Double[] offsets) {
        super(context, attributeSet);
        Intrinsics.j(context, "context");
        Intrinsics.j(offsets, "offsets");
        this.land = z6;
        this.offsets = offsets;
        this.identity = hashCode();
        this.lastTime = new Date().getTime();
        TrackingMode trackingMode = TrackingMode.TRACKING_NORTH;
        this.lastTrackingMode = trackingMode;
        this.trackingMode = trackingMode;
        View.inflate(context, com.carbit.map.sdk.R.layout.view_carbit_float_map, this);
        View viewFindViewById = findViewById(com.carbit.map.sdk.R.id.map_view);
        Intrinsics.i(viewFindViewById, "findViewById(R.id.map_view)");
        setMapView((MapView) viewFindViewById);
        View viewFindViewById2 = findViewById(com.carbit.map.sdk.R.id.tv_line);
        Intrinsics.i(viewFindViewById2, "findViewById(R.id.tv_line)");
        setTv_line((TextView) viewFindViewById2);
        getTv_line().setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                CarbitMapFloatView.m1386_init_$lambda1(this.f1942b, view);
            }
        });
        setMapboxMap(getMapView().getMapboxMap());
        setupMapView();
        if (CarbitMapSDK.INSTANCE.getGroupEnable()) {
            GroupUtil.INSTANCE.init();
        }
        this.onIndicatorBearingChangedListener = new OnIndicatorBearingChangedListener() { // from class: com.carbit.map.sdk.ui.view.b
            @Override // com.mapbox.maps.plugin.locationcomponent.OnIndicatorBearingChangedListener
            public final void onIndicatorBearingChanged(double d7) {
                CarbitMapFloatView.m1387onIndicatorBearingChangedListener$lambda14(this.f1946a, d7);
            }
        };
        this.onIndicatorPositionChangedListener = new OnIndicatorPositionChangedListener() { // from class: com.carbit.map.sdk.ui.view.c
            @Override // com.mapbox.maps.plugin.locationcomponent.OnIndicatorPositionChangedListener
            public final void onIndicatorPositionChanged(Point point) {
                CarbitMapFloatView.m1388onIndicatorPositionChangedListener$lambda15(this.f1950a, point);
            }
        };
        this.locationConsumer = new LocationConsumer() { // from class: com.carbit.map.sdk.ui.view.CarbitMapFloatView$locationConsumer$1
            @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
            public void onBearingUpdated(@NotNull double[] bearing, @Nullable Function1<? super ValueAnimator, Unit> options) {
                Intrinsics.j(bearing, "bearing");
            }

            @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
            public void onLocationUpdated(@NotNull Point[] location, @Nullable Function1<? super ValueAnimator, Unit> options) {
                Intrinsics.j(location, "location");
                L.d("CarbitMapFloatView", Intrinsics.s("locationPoint:", this.this$0.getLocationPoint()));
                CarbitMapSDK.INSTANCE.setLocationPoint((Point) ArraysKt___ArraysKt.c0(location));
            }

            @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
            public void onPuckBearingAnimatorDefaultOptionsUpdated(@NotNull Function1<? super ValueAnimator, Unit> options) {
                Intrinsics.j(options, "options");
            }

            @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
            public void onPuckLocationAnimatorDefaultOptionsUpdated(@NotNull Function1<? super ValueAnimator, Unit> options) {
                Intrinsics.j(options, "options");
            }
        };
    }
}
