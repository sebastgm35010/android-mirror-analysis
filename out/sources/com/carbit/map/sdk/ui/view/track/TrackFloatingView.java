package com.carbit.map.sdk.ui.view.track;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.databinding.ViewDataBinding;
import com.carbit.base.utils.NumberUtilsKt;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.CarbitMapSDKKt;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewTrackFloatingBinding;
import com.carbit.map.sdk.databinding.ViewTrackFloatingLandBinding;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.utils.DistanceCalculator;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.carbit.map.sdk.utils.MapSettingUtil;
import com.carbit.map.sdk.utils.TrackUtil;
import com.mapbox.geojson.Feature;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001;B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0006\u00101\u001a\u000202J\b\u00103\u001a\u000202H\u0014J\b\u00104\u001a\u000202H\u0014J\u0010\u00105\u001a\u0002022\u0006\u00106\u001a\u000207H\u0007J\u000e\u00108\u001a\u0002022\u0006\u00109\u001a\u00020\bJ\u0006\u0010:\u001a\u000202R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011Ra\u0010\u0012\u001aI\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0019\u0012\u0015\u0012\u0013\u0018\u00010\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\b0\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/carbit/map/sdk/ui/view/track/TrackFloatingView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Landroidx/databinding/ViewDataBinding;", "context", "Landroid/content/Context;", "mapView", "Lcom/mapbox/maps/MapView;", "land", "", "(Landroid/content/Context;Lcom/mapbox/maps/MapView;Z)V", "getMapView", "()Lcom/mapbox/maps/MapView;", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "getMapboxMap", "()Lcom/mapbox/maps/MapboxMap;", "setMapboxMap", "(Lcom/mapbox/maps/MapboxMap;)V", "onMapClickCallback", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "source", "Lcom/mapbox/geojson/Feature;", "feature", "id", "getOnMapClickCallback", "()Lkotlin/jvm/functions/Function3;", "setOnMapClickCallback", "(Lkotlin/jvm/functions/Function3;)V", "showMenuState", "getShowMenuState", "()Z", "setShowMenuState", "(Z)V", "showMenuTime", "", "getShowMenuTime", "()J", "setShowMenuTime", "(J)V", "showTrackBarTime", "getShowTrackBarTime", "setShowTrackBarTime", "viewTrackFloatingBinding", "Lcom/carbit/map/sdk/databinding/ViewTrackFloatingBinding;", "viewTrackFloatingBindingLand", "Lcom/carbit/map/sdk/databinding/ViewTrackFloatingLandBinding;", "initView", "", "onAttachedToWindow", "onDetachedFromWindow", "onMessageEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/carbit/map/sdk/eventbus/MessageEvent;", "showMenu", "show", "showTrackingTimeAndDistance", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TrackFloatingView extends CustomView<ViewDataBinding> {

    @NotNull
    private static final String TAG = "TrackFloatingView";
    private final boolean land;

    @NotNull
    private final MapView mapView;
    public MapboxMap mapboxMap;

    @NotNull
    private Function3<? super String, ? super Feature, ? super String, Boolean> onMapClickCallback;
    private boolean showMenuState;
    private long showMenuTime;
    private long showTrackBarTime;

    @Nullable
    private ViewTrackFloatingBinding viewTrackFloatingBinding;

    @Nullable
    private ViewTrackFloatingLandBinding viewTrackFloatingBindingLand;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MessageType.values().length];
            iArr[MessageType.SETTING_GROUP_DESTINATION_START.ordinal()] = 1;
            iArr[MessageType.SETTING_GROUP_DESTINATION_CANCEL.ordinal()] = 2;
            iArr[MessageType.SETTING_GROUP_DESTINATION_SCCUESS.ordinal()] = 3;
            iArr[MessageType.SHOW_TRACK_MENU.ordinal()] = 4;
            iArr[MessageType.START_TRACKING.ordinal()] = 5;
            iArr[MessageType.SHOW_TRACKING_ROUTE.ordinal()] = 6;
            iArr[MessageType.STOP_TRACKING.ordinal()] = 7;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ TrackFloatingView(Context context, MapView mapView, boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, mapView, (i7 & 4) != 0 ? true : z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-0, reason: not valid java name */
    public static final void m1732initView$lambda0(Function1 tmp0, View view) {
        Intrinsics.j(tmp0, "$tmp0");
        tmp0.invoke(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-1, reason: not valid java name */
    public static final void m1733initView$lambda1(Function1 tmp0, View view) {
        Intrinsics.j(tmp0, "$tmp0");
        tmp0.invoke(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-2, reason: not valid java name */
    public static final void m1734initView$lambda2(final TrackFloatingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapSDKKt.verifyTrackPermission(1, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.TrackFloatingView$initView$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1742invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1742invoke() {
                this.this$0.showMenu(false);
                CarbitMapSDKKt.verifyOfflineRights$default(false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.TrackFloatingView$initView$1$1.1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1743invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1743invoke() {
                        if (!CarbitMapSDK.INSTANCE.hasLocation()) {
                            XPopupUtil.INSTANCE.showToast(R.string.location_error);
                        } else {
                            if (TrackUtil.INSTANCE.isTracking()) {
                                return;
                            }
                            EventBus.getDefault().post(new MessageEvent(MessageType.START_TRACKING));
                        }
                    }
                }, 2, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-3, reason: not valid java name */
    public static final void m1735initView$lambda3(final TrackFloatingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapSDKKt.verifyTrackPermission(1, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.TrackFloatingView$initView$2$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1744invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1744invoke() {
                this.this$0.showMenu(false);
                final TrackFloatingView trackFloatingView = this.this$0;
                CarbitMapSDKKt.verifyOfflineRights$default(false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.TrackFloatingView$initView$2$1.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1745invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1745invoke() {
                        CarbitMapView carbitMapView = trackFloatingView.getCarbitMapView();
                        if (carbitMapView == null) {
                            return;
                        }
                        carbitMapView.showWayPointEdit();
                    }
                }, 2, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-4, reason: not valid java name */
    public static final void m1736initView$lambda4(final TrackFloatingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapSDKKt.verifyTrackPermission(1, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.TrackFloatingView$initView$3$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1746invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1746invoke() {
                this.this$0.showMenu(false);
                final TrackFloatingView trackFloatingView = this.this$0;
                CarbitMapSDKKt.verifyOfflineRights$default(false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.TrackFloatingView$initView$3$1.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1747invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1747invoke() {
                        CarbitMapView carbitMapView = trackFloatingView.getCarbitMapView();
                        if (carbitMapView == null) {
                            return;
                        }
                        Context context = trackFloatingView.getContext();
                        Intrinsics.i(context, "context");
                        CarbitMapView.startView$default(carbitMapView, new SavedDataView(context, null, trackFloatingView.land, 2, null), null, 2, null);
                    }
                }, 2, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-5, reason: not valid java name */
    public static final void m1737initView$lambda5(final TrackFloatingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapSDKKt.verifyTrackPermission(1, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.TrackFloatingView$initView$4$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1748invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1748invoke() {
                final TrackFloatingView trackFloatingView = this.this$0;
                CarbitMapSDKKt.needAccountLogin(new Function3<String, String, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.TrackFloatingView$initView$4$1.1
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
                        trackFloatingView.showMenu(false);
                        final TrackFloatingView trackFloatingView2 = trackFloatingView;
                        CarbitMapSDKKt.verifyOfflineRights$default(true, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.TrackFloatingView.initView.4.1.1.1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m1749invoke();
                                return Unit.f48771a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m1749invoke() {
                                CarbitMapView carbitMapView = trackFloatingView2.getCarbitMapView();
                                if (carbitMapView == null) {
                                    return;
                                }
                                Context context = trackFloatingView2.getContext();
                                Intrinsics.i(context, "context");
                                CarbitMapView.startView$default(carbitMapView, new ExploreView(context, null, trackFloatingView2.land, 2, null), null, 2, null);
                            }
                        }, 2, null);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-6, reason: not valid java name */
    public static final void m1738initView$lambda6(TrackFloatingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.setShowTrackBarTime(new Date().getTime());
        TrackUtil trackUtil = TrackUtil.INSTANCE;
        trackUtil.startOrPauseTracking();
        ViewTrackFloatingBinding viewTrackFloatingBinding = this$0.viewTrackFloatingBinding;
        if (viewTrackFloatingBinding != null) {
            viewTrackFloatingBinding.setIsPause(Boolean.valueOf(trackUtil.isPause()));
        }
        ViewTrackFloatingLandBinding viewTrackFloatingLandBinding = this$0.viewTrackFloatingBindingLand;
        if (viewTrackFloatingLandBinding == null) {
            return;
        }
        viewTrackFloatingLandBinding.setIsPause(Boolean.valueOf(trackUtil.isPause()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-7, reason: not valid java name */
    public static final void m1739initView$lambda7(View view) {
        TrackUtil.stopTracking$default(TrackUtil.INSTANCE, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-8, reason: not valid java name */
    public static final void m1740initView$lambda8(View view) {
        TrackUtil.stopTracking$default(TrackUtil.INSTANCE, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-9, reason: not valid java name */
    public static final boolean m1741initView$lambda9(TrackFloatingView this$0, View view, MotionEvent motionEvent) {
        Intrinsics.j(this$0, "this$0");
        if (this$0.getShowMenuState()) {
            this$0.showMenu(false);
        }
        return false;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @NotNull
    public final MapView getMapView() {
        return this.mapView;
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
    public final Function3<String, Feature, String, Boolean> getOnMapClickCallback() {
        return this.onMapClickCallback;
    }

    public final boolean getShowMenuState() {
        return this.showMenuState;
    }

    public final long getShowMenuTime() {
        return this.showMenuTime;
    }

    public final long getShowTrackBarTime() {
        return this.showTrackBarTime;
    }

    public final void initView() {
        Button button;
        View view;
        showMenu(false);
        ViewTrackFloatingBinding viewTrackFloatingBinding = this.viewTrackFloatingBinding;
        if (viewTrackFloatingBinding != null) {
            viewTrackFloatingBinding.setShowTrack(Boolean.FALSE);
        }
        ViewTrackFloatingLandBinding viewTrackFloatingLandBinding = this.viewTrackFloatingBindingLand;
        if (viewTrackFloatingLandBinding != null) {
            viewTrackFloatingLandBinding.setShowTrack(Boolean.FALSE);
        }
        ViewTrackFloatingBinding viewTrackFloatingBinding2 = this.viewTrackFloatingBinding;
        TextView textView = null;
        TextView textView2 = viewTrackFloatingBinding2 == null ? null : viewTrackFloatingBinding2.btnMenuTrack;
        if (textView2 == null) {
            ViewTrackFloatingLandBinding viewTrackFloatingLandBinding2 = this.viewTrackFloatingBindingLand;
            textView2 = viewTrackFloatingLandBinding2 == null ? null : viewTrackFloatingLandBinding2.btnMenuTrack;
        }
        ViewTrackFloatingLandBinding viewTrackFloatingLandBinding3 = this.viewTrackFloatingBindingLand;
        ConstraintLayout constraintLayout = viewTrackFloatingLandBinding3 == null ? null : viewTrackFloatingLandBinding3.vgTrackBar;
        final Function1<View, Unit> function1 = new Function1<View, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.TrackFloatingView$initView$showTrackBarOnClickListener$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull View noName_0) {
                Intrinsics.j(noName_0, "$noName_0");
                this.this$0.setShowTrackBarTime(new Date().getTime());
                ViewTrackFloatingLandBinding viewTrackFloatingLandBinding4 = this.this$0.viewTrackFloatingBindingLand;
                if (viewTrackFloatingLandBinding4 == null) {
                    return;
                }
                ViewTrackFloatingLandBinding viewTrackFloatingLandBinding5 = this.this$0.viewTrackFloatingBindingLand;
                Boolean showTrackBar = viewTrackFloatingLandBinding5 == null ? null : viewTrackFloatingLandBinding5.getShowTrackBar();
                Intrinsics.g(showTrackBar);
                viewTrackFloatingLandBinding4.setShowTrackBar(Boolean.valueOf(!showTrackBar.booleanValue()));
            }
        };
        ViewTrackFloatingLandBinding viewTrackFloatingLandBinding4 = this.viewTrackFloatingBindingLand;
        if (viewTrackFloatingLandBinding4 != null && (view = viewTrackFloatingLandBinding4.vgTrackBarPlus) != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.n0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TrackFloatingView.m1732initView$lambda0(function1, view2);
                }
            });
        }
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.o0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TrackFloatingView.m1733initView$lambda1(function1, view2);
                }
            });
        }
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.p0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TrackFloatingView.m1734initView$lambda2(this.f2182b, view2);
                }
            });
        }
        ViewTrackFloatingBinding viewTrackFloatingBinding3 = this.viewTrackFloatingBinding;
        TextView textView3 = viewTrackFloatingBinding3 == null ? null : viewTrackFloatingBinding3.btnMenuAddWaypoint;
        if (textView3 == null) {
            ViewTrackFloatingLandBinding viewTrackFloatingLandBinding5 = this.viewTrackFloatingBindingLand;
            textView3 = viewTrackFloatingLandBinding5 == null ? null : viewTrackFloatingLandBinding5.btnMenuAddWaypoint;
        }
        if (textView3 != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.q0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TrackFloatingView.m1735initView$lambda3(this.f2186b, view2);
                }
            });
        }
        ViewTrackFloatingBinding viewTrackFloatingBinding4 = this.viewTrackFloatingBinding;
        TextView textView4 = viewTrackFloatingBinding4 == null ? null : viewTrackFloatingBinding4.btnMenuSaved;
        if (textView4 == null) {
            ViewTrackFloatingLandBinding viewTrackFloatingLandBinding6 = this.viewTrackFloatingBindingLand;
            textView4 = viewTrackFloatingLandBinding6 == null ? null : viewTrackFloatingLandBinding6.btnMenuSaved;
        }
        if (textView4 != null) {
            textView4.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.r0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TrackFloatingView.m1736initView$lambda4(this.f2189b, view2);
                }
            });
        }
        ViewTrackFloatingBinding viewTrackFloatingBinding5 = this.viewTrackFloatingBinding;
        TextView textView5 = viewTrackFloatingBinding5 == null ? null : viewTrackFloatingBinding5.btnMenuExplore;
        if (textView5 == null) {
            ViewTrackFloatingLandBinding viewTrackFloatingLandBinding7 = this.viewTrackFloatingBindingLand;
            textView5 = viewTrackFloatingLandBinding7 == null ? null : viewTrackFloatingLandBinding7.btnMenuExplore;
        }
        if (textView5 != null) {
            textView5.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.s0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TrackFloatingView.m1737initView$lambda5(this.f2193b, view2);
                }
            });
        }
        ViewTrackFloatingBinding viewTrackFloatingBinding6 = this.viewTrackFloatingBinding;
        TextView textView6 = viewTrackFloatingBinding6 == null ? null : viewTrackFloatingBinding6.btnTrackStartOrPause;
        if (textView6 == null) {
            ViewTrackFloatingLandBinding viewTrackFloatingLandBinding8 = this.viewTrackFloatingBindingLand;
            textView6 = viewTrackFloatingLandBinding8 == null ? null : viewTrackFloatingLandBinding8.btnTrackStartOrPause;
        }
        if (textView6 != null) {
            textView6.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.t0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TrackFloatingView.m1738initView$lambda6(this.f2195b, view2);
                }
            });
        }
        ViewTrackFloatingBinding viewTrackFloatingBinding7 = this.viewTrackFloatingBinding;
        TextView textView7 = viewTrackFloatingBinding7 == null ? null : viewTrackFloatingBinding7.btnTrackStop;
        if (textView7 == null) {
            ViewTrackFloatingLandBinding viewTrackFloatingLandBinding9 = this.viewTrackFloatingBindingLand;
            if (viewTrackFloatingLandBinding9 != null) {
                textView = viewTrackFloatingLandBinding9.btnTrackStop;
            }
        } else {
            textView = textView7;
        }
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.u0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TrackFloatingView.m1739initView$lambda7(view2);
                }
            });
        }
        ViewTrackFloatingLandBinding viewTrackFloatingLandBinding10 = this.viewTrackFloatingBindingLand;
        if (viewTrackFloatingLandBinding10 != null && (button = viewTrackFloatingLandBinding10.btnTrackStopMini) != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.v0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TrackFloatingView.m1740initView$lambda8(view2);
                }
            });
        }
        setOnTouchListener(new View.OnTouchListener() { // from class: com.carbit.map.sdk.ui.view.track.w0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return TrackFloatingView.m1741initView$lambda9(this.f2202b, view2, motionEvent);
            }
        });
        TrackUtil trackUtil = TrackUtil.INSTANCE;
        if (trackUtil.isTracking()) {
            ViewTrackFloatingBinding viewTrackFloatingBinding8 = this.viewTrackFloatingBinding;
            if (viewTrackFloatingBinding8 != null) {
                viewTrackFloatingBinding8.setShowTrack(Boolean.TRUE);
            }
            ViewTrackFloatingLandBinding viewTrackFloatingLandBinding11 = this.viewTrackFloatingBindingLand;
            if (viewTrackFloatingLandBinding11 != null) {
                viewTrackFloatingLandBinding11.setShowTrack(Boolean.TRUE);
            }
            ViewTrackFloatingLandBinding viewTrackFloatingLandBinding12 = this.viewTrackFloatingBindingLand;
            if (viewTrackFloatingLandBinding12 != null) {
                viewTrackFloatingLandBinding12.setShowTrackBar(Boolean.TRUE);
            }
            this.showTrackBarTime = new Date().getTime();
            ViewTrackFloatingBinding viewTrackFloatingBinding9 = this.viewTrackFloatingBinding;
            if (viewTrackFloatingBinding9 != null) {
                viewTrackFloatingBinding9.setIsPause(Boolean.valueOf(trackUtil.isPause()));
            }
            ViewTrackFloatingLandBinding viewTrackFloatingLandBinding13 = this.viewTrackFloatingBindingLand;
            if (viewTrackFloatingLandBinding13 != null) {
                viewTrackFloatingLandBinding13.setIsPause(Boolean.valueOf(trackUtil.isPause()));
            }
            showTrackingTimeAndDistance();
            EventBus.getDefault().post(new MessageEvent(MessageType.SHOW_TRACKING_ROUTE));
        }
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        EventBus.getDefault().register(this);
        super.onAttachedToWindow();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        EventBus.getDefault().unregister(this);
        super.onDetachedFromWindow();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent event) {
        Intrinsics.j(event, "event");
        switch (WhenMappings.$EnumSwitchMapping$0[event.getType().ordinal()]) {
            case 1:
                setVisibility(8);
                break;
            case 2:
            case 3:
                setVisibility(0);
                break;
            case 4:
                showMenu(true);
                break;
            case 5:
                showMenu(false);
                ViewTrackFloatingBinding viewTrackFloatingBinding = this.viewTrackFloatingBinding;
                if (viewTrackFloatingBinding != null) {
                    viewTrackFloatingBinding.setShowTrack(Boolean.TRUE);
                }
                ViewTrackFloatingBinding viewTrackFloatingBinding2 = this.viewTrackFloatingBinding;
                if (viewTrackFloatingBinding2 != null) {
                    viewTrackFloatingBinding2.setIsPause(Boolean.FALSE);
                }
                ViewTrackFloatingLandBinding viewTrackFloatingLandBinding = this.viewTrackFloatingBindingLand;
                if (viewTrackFloatingLandBinding != null) {
                    viewTrackFloatingLandBinding.setShowTrack(Boolean.TRUE);
                }
                ViewTrackFloatingLandBinding viewTrackFloatingLandBinding2 = this.viewTrackFloatingBindingLand;
                if (viewTrackFloatingLandBinding2 != null) {
                    viewTrackFloatingLandBinding2.setShowTrackBar(Boolean.TRUE);
                }
                ViewTrackFloatingLandBinding viewTrackFloatingLandBinding3 = this.viewTrackFloatingBindingLand;
                if (viewTrackFloatingLandBinding3 != null) {
                    viewTrackFloatingLandBinding3.setBlinkTrackBar(Boolean.FALSE);
                }
                this.showTrackBarTime = new Date().getTime();
                ViewTrackFloatingLandBinding viewTrackFloatingLandBinding4 = this.viewTrackFloatingBindingLand;
                if (viewTrackFloatingLandBinding4 != null) {
                    viewTrackFloatingLandBinding4.setIsPause(Boolean.FALSE);
                }
                TrackUtil trackUtil = TrackUtil.INSTANCE;
                if (!trackUtil.isTracking()) {
                    trackUtil.startTracking(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.TrackFloatingView.onMessageEvent.1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m1750invoke();
                            return Unit.f48771a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m1750invoke() {
                            ViewTrackFloatingLandBinding viewTrackFloatingLandBinding5;
                            ViewTrackFloatingLandBinding viewTrackFloatingLandBinding6;
                            EventBus.getDefault().post(new MessageEvent(MessageType.SHOW_TRACKING_ROUTE));
                            if (!TrackFloatingView.this.land || (viewTrackFloatingLandBinding5 = TrackFloatingView.this.viewTrackFloatingBindingLand) == null || !Intrinsics.e(viewTrackFloatingLandBinding5.getShowTrackBar(), Boolean.TRUE) || new Date().getTime() - TrackFloatingView.this.getShowTrackBarTime() <= 5000 || (viewTrackFloatingLandBinding6 = TrackFloatingView.this.viewTrackFloatingBindingLand) == null) {
                                return;
                            }
                            viewTrackFloatingLandBinding6.setShowTrackBar(Boolean.FALSE);
                        }
                    });
                    break;
                }
                break;
            case 6:
                showTrackingTimeAndDistance();
                break;
            case 7:
                ViewTrackFloatingBinding viewTrackFloatingBinding3 = this.viewTrackFloatingBinding;
                if (viewTrackFloatingBinding3 != null) {
                    viewTrackFloatingBinding3.setShowTrack(Boolean.FALSE);
                }
                ViewTrackFloatingLandBinding viewTrackFloatingLandBinding5 = this.viewTrackFloatingBindingLand;
                if (viewTrackFloatingLandBinding5 != null) {
                    viewTrackFloatingLandBinding5.setShowTrack(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public final void setMapboxMap(@NotNull MapboxMap mapboxMap) {
        Intrinsics.j(mapboxMap, "<set-?>");
        this.mapboxMap = mapboxMap;
    }

    public final void setOnMapClickCallback(@NotNull Function3<? super String, ? super Feature, ? super String, Boolean> function3) {
        Intrinsics.j(function3, "<set-?>");
        this.onMapClickCallback = function3;
    }

    public final void setShowMenuState(boolean z6) {
        this.showMenuState = z6;
    }

    public final void setShowMenuTime(long j7) {
        this.showMenuTime = j7;
    }

    public final void setShowTrackBarTime(long j7) {
        this.showTrackBarTime = j7;
    }

    public final void showMenu(boolean show) {
        if (new Date().getTime() - this.showMenuTime < 200) {
            return;
        }
        this.showMenuState = show;
        ViewTrackFloatingBinding viewTrackFloatingBinding = this.viewTrackFloatingBinding;
        if (viewTrackFloatingBinding != null) {
            viewTrackFloatingBinding.setShowMenu(Boolean.valueOf(show));
        }
        ViewTrackFloatingLandBinding viewTrackFloatingLandBinding = this.viewTrackFloatingBindingLand;
        if (viewTrackFloatingLandBinding != null) {
            viewTrackFloatingLandBinding.setShowMenu(Boolean.valueOf(this.showMenuState));
        }
        this.showMenuTime = new Date().getTime();
    }

    public final void showTrackingTimeAndDistance() {
        ViewTrackFloatingBinding viewTrackFloatingBinding = this.viewTrackFloatingBinding;
        if (viewTrackFloatingBinding != null) {
            viewTrackFloatingBinding.setTrackDuration(DistanceCalculator.INSTANCE.getDurationStr(TrackUtil.INSTANCE.getDuration()));
        }
        ViewTrackFloatingLandBinding viewTrackFloatingLandBinding = this.viewTrackFloatingBindingLand;
        if (viewTrackFloatingLandBinding != null) {
            viewTrackFloatingLandBinding.setTrackDuration(DistanceCalculator.INSTANCE.getDurationStr(TrackUtil.INSTANCE.getDuration()));
        }
        String strS = !MapSettingUtil.INSTANCE.isMetricUnits() ? Intrinsics.s(NumberUtilsKt.digits$default(DistanceCalculator.INSTANCE.kmToMiles(TrackUtil.INSTANCE.getDistance()), 1, 0, 2, (Object) null), "mi") : Intrinsics.s(NumberUtilsKt.digits$default(TrackUtil.INSTANCE.getDistance(), 1, 0, 2, (Object) null), "km");
        ViewTrackFloatingBinding viewTrackFloatingBinding2 = this.viewTrackFloatingBinding;
        if (viewTrackFloatingBinding2 != null) {
            viewTrackFloatingBinding2.setTrackDistance(strS);
        }
        ViewTrackFloatingLandBinding viewTrackFloatingLandBinding2 = this.viewTrackFloatingBindingLand;
        if (viewTrackFloatingLandBinding2 != null) {
            viewTrackFloatingLandBinding2.setTrackDistance(strS);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("time: ");
        TrackUtil trackUtil = TrackUtil.INSTANCE;
        sb.append(trackUtil.getDuration());
        sb.append(" distance: ");
        sb.append(trackUtil.getDistance());
        L.e(TAG, sb.toString());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackFloatingView(@NotNull Context context, @NotNull MapView mapView, boolean z6) {
        super(context, null, null, 6, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(mapView, "mapView");
        this.mapView = mapView;
        this.land = z6;
        this.showTrackBarTime = new Date().getTime();
        inflate(z6 ? R.layout.view_track_floating_land : R.layout.view_track_floating);
        if (z6) {
            this.viewTrackFloatingBindingLand = (ViewTrackFloatingLandBinding) getMBinding();
        } else {
            this.viewTrackFloatingBinding = (ViewTrackFloatingBinding) getMBinding();
        }
        setMapboxMap(mapView.getMapboxMap());
        initView();
        this.onMapClickCallback = new Function3<String, Feature, String, Boolean>() { // from class: com.carbit.map.sdk.ui.view.track.TrackFloatingView$onMapClickCallback$1
            {
                super(3);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x003d  */
            /* JADX WARN: Code duplicated, block: B:23:0x0046  */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // kotlin.jvm.functions.Function3
            @NotNull
            public final Boolean invoke(@NotNull String source, @NotNull Feature feature, @Nullable String str) {
                CarbitMapView carbitMapView;
                CarbitMapView carbitMapView2;
                CarbitMapView carbitMapView3;
                Intrinsics.j(source, "source");
                Intrinsics.j(feature, "feature");
                switch (source.hashCode()) {
                    case -2017494641:
                        if (source.equals(MapExtensionsKt.TRACK_SOURCE) && str != null && (carbitMapView = this.this$0.getCarbitMapView()) != null) {
                            carbitMapView.showTrackDetail(str);
                        }
                        break;
                    case -925132982:
                        if (source.equals(MapExtensionsKt.ROUTES_SOURCE)) {
                            carbitMapView3 = this.this$0.getCarbitMapView();
                            if (carbitMapView3 != null) {
                                carbitMapView3.showTrailDetail(feature);
                            }
                        }
                        break;
                    case 1383181738:
                        if (source.equals(MapExtensionsKt.POINT_SOURCE) && str != null && (carbitMapView2 = this.this$0.getCarbitMapView()) != null) {
                            carbitMapView2.showWayPointDetail(str);
                        }
                        break;
                    case 1765490804:
                        if (source.equals(MapExtensionsKt.TRAIL_SOURCE)) {
                            carbitMapView3 = this.this$0.getCarbitMapView();
                            if (carbitMapView3 != null) {
                                carbitMapView3.showTrailDetail(feature);
                            }
                        }
                        break;
                }
                return Boolean.TRUE;
            }
        };
    }
}
