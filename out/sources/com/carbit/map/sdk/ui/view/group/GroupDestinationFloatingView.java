package com.carbit.map.sdk.ui.view.group;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.databinding.ViewDataBinding;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.group.bean.Group;
import com.carbit.group.bean.GroupCoordinate;
import com.carbit.group.bean.GroupDestination;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.CarbitMapSDKKt;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewGroupDestinationFloatingBinding;
import com.carbit.map.sdk.databinding.ViewGroupDestinationFloatingLandBinding;
import com.carbit.map.sdk.entity.SearchResultItem;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.ui.view.search.SearchView;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import com.carbit.map.sdk.utils.CarbitMapSearchEngine;
import com.carbit.map.sdk.utils.GroupUtil;
import com.carbit.map.sdk.utils.GroupUtilKt;
import com.carbit.map.sdk.utils.ImageUtil;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.android.gestures.MoveGestureDetector;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.mapbox.maps.plugin.gestures.GesturesUtils;
import com.mapbox.maps.plugin.gestures.OnMoveListener;
import com.umeng.analytics.AnalyticsConfig;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0019\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0002\u0010\u000bJ\b\u0010&\u001a\u00020'H\u0016J\u0006\u0010(\u001a\u00020'J\b\u0010)\u001a\u00020'H\u0014J\b\u0010*\u001a\u00020\bH\u0016J\b\u0010+\u001a\u00020'H\u0014J\u0010\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020.H\u0007J\u0006\u0010/\u001a\u00020'R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/carbit/map/sdk/ui/view/group/GroupDestinationFloatingView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Landroidx/databinding/ViewDataBinding;", "context", "Landroid/content/Context;", "mapView", "Lcom/mapbox/maps/MapView;", "settingMode", "", "isOffline", "land", "(Landroid/content/Context;Lcom/mapbox/maps/MapView;ZZZ)V", "btnClose", "Landroid/widget/ImageButton;", "btnOk", "Landroid/widget/TextView;", "ivDestination", "Landroid/widget/ImageView;", "landBinding", "Lcom/carbit/map/sdk/databinding/ViewGroupDestinationFloatingLandBinding;", "getMapView", "()Lcom/mapbox/maps/MapView;", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "onMoveListener", "com/carbit/map/sdk/ui/view/group/GroupDestinationFloatingView$onMoveListener$1", "Lcom/carbit/map/sdk/ui/view/group/GroupDestinationFloatingView$onMoveListener$1;", "portBinding", "Lcom/carbit/map/sdk/databinding/ViewGroupDestinationFloatingBinding;", "searchResultItem", "Lcom/carbit/map/sdk/entity/SearchResultItem;", "searchRunnable", "Ljava/lang/Runnable;", AnalyticsConfig.RTD_START_TIME, "", "tvSearch", "vgGroupDestination", "Landroidx/constraintlayout/widget/ConstraintLayout;", "finish", "", "initView", "onAttachedToWindow", "onBackPressed", "onDetachedFromWindow", "onMessageEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/carbit/map/sdk/eventbus/MessageEvent;", "queryFromCenter", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupDestinationFloatingView extends CustomView<ViewDataBinding> {

    @Nullable
    private ImageButton btnClose;

    @Nullable
    private TextView btnOk;
    private final boolean isOffline;

    @Nullable
    private ImageView ivDestination;
    private final boolean land;

    @Nullable
    private ViewGroupDestinationFloatingLandBinding landBinding;

    @NotNull
    private final MapView mapView;

    @NotNull
    private MapboxMap mapboxMap;

    @NotNull
    private GroupDestinationFloatingView$onMoveListener$1 onMoveListener;

    @Nullable
    private ViewGroupDestinationFloatingBinding portBinding;

    @Nullable
    private SearchResultItem searchResultItem;

    @NotNull
    private final Runnable searchRunnable;
    private final boolean settingMode;
    private long startTime;

    @Nullable
    private TextView tvSearch;

    @Nullable
    private ConstraintLayout vgGroupDestination;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MessageType.values().length];
            iArr[MessageType.SETTING_GROUP_DESTINATION_START.ordinal()] = 1;
            iArr[MessageType.SETTING_GROUP_DESTINATION_CANCEL.ordinal()] = 2;
            iArr[MessageType.SETTING_GROUP_DESTINATION_DELETE.ordinal()] = 3;
            iArr[MessageType.SETTING_GROUP_DESTINATION_SCCUESS.ordinal()] = 4;
            iArr[MessageType.SHOW_GROUP_MEMBER.ordinal()] = 5;
            iArr[MessageType.HIDE_GROUP_MEMBER.ordinal()] = 6;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ GroupDestinationFloatingView(Context context, MapView mapView, boolean z6, boolean z7, boolean z8, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, mapView, (i7 & 4) != 0 ? false : z6, (i7 & 8) != 0 ? false : z7, (i7 & 16) != 0 ? true : z8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-0, reason: not valid java name */
    public static final void m1552initView$lambda0(GroupDestinationFloatingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        if (this$0.settingMode) {
            EventBus.getDefault().post(new MessageEvent(MessageType.SETTING_GROUP_DESTINATION_CANCEL));
        } else {
            this$0.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-2, reason: not valid java name */
    public static final void m1553initView$lambda2(GroupDestinationFloatingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        SearchResultItem searchResultItem = this$0.searchResultItem;
        if (searchResultItem == null) {
            return;
        }
        EventBus.getDefault().post(new MessageEvent(MessageType.SETTING_GROUP_DESTINATION_SCCUESS).put(searchResultItem));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-3, reason: not valid java name */
    public static final boolean m1554initView$lambda3(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-6$lambda-4, reason: not valid java name */
    public static final void m1555initView$lambda6$lambda4(final GroupDestination destination, final GroupDestinationFloatingView this$0, View view) {
        Intrinsics.j(destination, "$destination");
        Intrinsics.j(this$0, "this$0");
        if (CarbitMapSDK.INSTANCE.hasLocation()) {
            CarbitMapSDKKt.verifyNavigationPermission(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupDestinationFloatingView$initView$4$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1559invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1559invoke() {
                    EventBus.getDefault().post(new MessageEvent(MessageType.GO_SEARCH_ROUTE).put(GroupUtilKt.toSearchResultItem(destination)));
                    this$0.finish();
                }
            });
        } else {
            XPopupUtil.INSTANCE.showToast(R.string.location_error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-7, reason: not valid java name */
    public static final boolean m1556initView$lambda7(GroupDestinationFloatingView this$0, View view, MotionEvent motionEvent) {
        Intrinsics.j(this$0, "this$0");
        this$0.finish();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-8, reason: not valid java name */
    public static final void m1557initView$lambda8(GroupDestinationFloatingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        if (!CarbitMapSDK.INSTANCE.hasLocation()) {
            XPopupUtil.INSTANCE.showToast(R.string.location_error);
            return;
        }
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        if (carbitMapView == null) {
            return;
        }
        Context context = this$0.getContext();
        Intrinsics.i(context, "context");
        CarbitMapView.startView$default(carbitMapView, new SearchView(context, null, true, this$0.land, 2, null), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: searchRunnable$lambda-10, reason: not valid java name */
    public static final void m1558searchRunnable$lambda10(GroupDestinationFloatingView this$0) {
        Intrinsics.j(this$0, "this$0");
        if (new Date().getTime() - this$0.startTime >= 1000) {
            this$0.queryFromCenter();
        }
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void finish() {
        GroupDestination destination;
        GroupCoordinate coordinate;
        Point point;
        Style style;
        super.finish();
        if (this.settingMode) {
            GesturesUtils.getGestures(this.mapView).removeOnMoveListener(this.onMoveListener);
            return;
        }
        Group joinedGroup = GroupUtil.INSTANCE.getJoinedGroup();
        if (joinedGroup == null || (destination = joinedGroup.getDestination()) == null || (coordinate = destination.getCoordinate()) == null || (point = GroupUtilKt.toPoint(coordinate)) == null || (style = this.mapboxMap.getStyle()) == null) {
            return;
        }
        MapExtensionsKt.showDestination$default(style, point, false, 2, null);
    }

    @NotNull
    public final MapView getMapView() {
        return this.mapView;
    }

    public final void initView() {
        final GroupDestination destination;
        Point point;
        Style style;
        ImageButton imageButton = this.btnClose;
        if (imageButton != null) {
            imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GroupDestinationFloatingView.m1552initView$lambda0(this.f2029b, view);
                }
            });
        }
        ViewGroupDestinationFloatingBinding viewGroupDestinationFloatingBinding = this.portBinding;
        if (viewGroupDestinationFloatingBinding != null) {
            viewGroupDestinationFloatingBinding.setIsSettingMode(Boolean.valueOf(this.settingMode));
        }
        ViewGroupDestinationFloatingLandBinding viewGroupDestinationFloatingLandBinding = this.landBinding;
        if (viewGroupDestinationFloatingLandBinding != null) {
            viewGroupDestinationFloatingLandBinding.setIsSettingMode(Boolean.valueOf(this.settingMode));
        }
        ViewGroupDestinationFloatingLandBinding viewGroupDestinationFloatingLandBinding2 = this.landBinding;
        if (viewGroupDestinationFloatingLandBinding2 != null) {
            viewGroupDestinationFloatingLandBinding2.setIsOffline(Boolean.valueOf(this.isOffline));
        }
        if (this.settingMode) {
            queryFromCenter();
            TextView textView = this.btnOk;
            if (textView != null) {
                textView.setText(R.string.group_destination_confirm);
            }
            TextView textView2 = this.btnOk;
            if (textView2 != null) {
                textView2.setEnabled(false);
            }
            GesturesUtils.getGestures(this.mapView).addOnMoveListener(this.onMoveListener);
            TextView textView3 = this.btnOk;
            if (textView3 != null) {
                textView3.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GroupDestinationFloatingView.m1553initView$lambda2(this.f2031b, view);
                    }
                });
            }
            ConstraintLayout constraintLayout = this.vgGroupDestination;
            if (constraintLayout != null) {
                constraintLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.carbit.map.sdk.ui.view.group.h
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        return GroupDestinationFloatingView.m1554initView$lambda3(view, motionEvent);
                    }
                });
            }
        } else {
            TextView textView4 = this.btnOk;
            if (textView4 != null) {
                textView4.setText(R.string.go);
            }
            Group joinedGroup = GroupUtil.INSTANCE.getJoinedGroup();
            if (joinedGroup != null && (destination = joinedGroup.getDestination()) != null) {
                ViewGroupDestinationFloatingBinding viewGroupDestinationFloatingBinding2 = this.portBinding;
                if (viewGroupDestinationFloatingBinding2 != null) {
                    viewGroupDestinationFloatingBinding2.setDestinationName(destination.getName());
                }
                ViewGroupDestinationFloatingLandBinding viewGroupDestinationFloatingLandBinding3 = this.landBinding;
                if (viewGroupDestinationFloatingLandBinding3 != null) {
                    viewGroupDestinationFloatingLandBinding3.setDestinationName(destination.getName());
                }
                ViewGroupDestinationFloatingBinding viewGroupDestinationFloatingBinding3 = this.portBinding;
                if (viewGroupDestinationFloatingBinding3 != null) {
                    viewGroupDestinationFloatingBinding3.setDestinationAddr(destination.getDescriptionText());
                }
                ViewGroupDestinationFloatingLandBinding viewGroupDestinationFloatingLandBinding4 = this.landBinding;
                if (viewGroupDestinationFloatingLandBinding4 != null) {
                    viewGroupDestinationFloatingLandBinding4.setDestinationAddr(destination.getDescriptionText());
                }
                TextView textView5 = this.btnOk;
                if (textView5 != null) {
                    textView5.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.i
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            GroupDestinationFloatingView.m1555initView$lambda6$lambda4(destination, this, view);
                        }
                    });
                }
                GroupCoordinate coordinate = destination.getCoordinate();
                if (coordinate != null && (point = GroupUtilKt.toPoint(coordinate)) != null && (style = this.mapboxMap.getStyle()) != null) {
                    MapExtensionsKt.showDestination(style, point, true);
                }
            }
            setOnTouchListener(new View.OnTouchListener() { // from class: com.carbit.map.sdk.ui.view.group.j
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return GroupDestinationFloatingView.m1556initView$lambda7(this.f2038b, view, motionEvent);
                }
            });
        }
        TextView textView6 = this.tvSearch;
        if (textView6 == null) {
            return;
        }
        textView6.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupDestinationFloatingView.m1557initView$lambda8(this.f2040b, view);
            }
        });
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBus.getDefault().register(this);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public boolean onBackPressed() {
        if (this.settingMode) {
            EventBus.getDefault().post(new MessageEvent(MessageType.SETTING_GROUP_DESTINATION_CANCEL));
        }
        return super.onBackPressed();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent event) {
        Intrinsics.j(event, "event");
        int i7 = WhenMappings.$EnumSwitchMapping$0[event.getType().ordinal()];
        if (i7 == 2 || i7 == 3 || i7 == 4) {
            finish();
            return;
        }
        if (i7 == 5 || i7 == 6) {
            if (this.settingMode) {
                EventBus.getDefault().post(new MessageEvent(MessageType.SETTING_GROUP_DESTINATION_CANCEL));
            } else {
                finish();
            }
        }
    }

    public final void queryFromCenter() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Point center = this.mapboxMap.getCameraState().getCenter();
        Intrinsics.i(center, "mapboxMap.cameraState.center");
        objectRef.f49119b = center;
        CarbitMapSearchEngine carbitMapSearchEngine = CarbitMapSearchEngine.INSTANCE;
        Point center2 = this.mapboxMap.getCameraState().getCenter();
        Intrinsics.i(center2, "mapboxMap.cameraState.center");
        CarbitMapSearchEngine.queryForPoint$default(carbitMapSearchEngine, center2, null, new Function1<SearchResultItem, Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupDestinationFloatingView.queryFromCenter.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SearchResultItem) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull SearchResultItem item) {
                Intrinsics.j(item, "item");
                GroupDestinationFloatingView.this.searchResultItem = item;
                SearchResultItem searchResultItem = GroupDestinationFloatingView.this.searchResultItem;
                if (searchResultItem != null) {
                    searchResultItem.setCoordinate((Point) objectRef.f49119b);
                }
                TextView textView = GroupDestinationFloatingView.this.btnOk;
                if (textView != null) {
                    textView.setEnabled(true);
                }
                ViewGroupDestinationFloatingBinding viewGroupDestinationFloatingBinding = GroupDestinationFloatingView.this.portBinding;
                if (viewGroupDestinationFloatingBinding != null) {
                    viewGroupDestinationFloatingBinding.setDestinationName(item.getName());
                }
                ViewGroupDestinationFloatingLandBinding viewGroupDestinationFloatingLandBinding = GroupDestinationFloatingView.this.landBinding;
                if (viewGroupDestinationFloatingLandBinding != null) {
                    viewGroupDestinationFloatingLandBinding.setDestinationName(item.getName());
                }
                ViewGroupDestinationFloatingBinding viewGroupDestinationFloatingBinding2 = GroupDestinationFloatingView.this.portBinding;
                if (viewGroupDestinationFloatingBinding2 != null) {
                    viewGroupDestinationFloatingBinding2.setDestinationAddr(item.getDescriptionText());
                }
                ViewGroupDestinationFloatingLandBinding viewGroupDestinationFloatingLandBinding2 = GroupDestinationFloatingView.this.landBinding;
                if (viewGroupDestinationFloatingLandBinding2 == null) {
                    return;
                }
                viewGroupDestinationFloatingLandBinding2.setDestinationAddr(item.getDescriptionText());
            }
        }, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r10v3, types: [com.carbit.map.sdk.ui.view.group.GroupDestinationFloatingView$onMoveListener$1] */
    public GroupDestinationFloatingView(@NotNull Context context, @NotNull MapView mapView, boolean z6, boolean z7, boolean z8) {
        super(context, null, null, 6, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(mapView, "mapView");
        this.mapView = mapView;
        this.settingMode = z6;
        this.isOffline = z7;
        this.land = z8;
        this.startTime = new Date().getTime();
        this.onMoveListener = new OnMoveListener() { // from class: com.carbit.map.sdk.ui.view.group.GroupDestinationFloatingView$onMoveListener$1
            @Override // com.mapbox.maps.plugin.gestures.OnMoveListener
            public boolean onMove(@NotNull MoveGestureDetector detector) {
                Intrinsics.j(detector, "detector");
                return false;
            }

            @Override // com.mapbox.maps.plugin.gestures.OnMoveListener
            public void onMoveBegin(@NotNull MoveGestureDetector detector) {
                Intrinsics.j(detector, "detector");
                TextView textView = this.this$0.btnOk;
                if (textView != null) {
                    textView.setEnabled(false);
                }
                ViewGroupDestinationFloatingBinding viewGroupDestinationFloatingBinding = this.this$0.portBinding;
                if (viewGroupDestinationFloatingBinding != null) {
                    viewGroupDestinationFloatingBinding.setDestinationName(null);
                }
                ViewGroupDestinationFloatingLandBinding viewGroupDestinationFloatingLandBinding = this.this$0.landBinding;
                if (viewGroupDestinationFloatingLandBinding != null) {
                    viewGroupDestinationFloatingLandBinding.setDestinationName(null);
                }
                ViewGroupDestinationFloatingBinding viewGroupDestinationFloatingBinding2 = this.this$0.portBinding;
                if (viewGroupDestinationFloatingBinding2 != null) {
                    viewGroupDestinationFloatingBinding2.setDestinationAddr(null);
                }
                ViewGroupDestinationFloatingLandBinding viewGroupDestinationFloatingLandBinding2 = this.this$0.landBinding;
                if (viewGroupDestinationFloatingLandBinding2 == null) {
                    return;
                }
                viewGroupDestinationFloatingLandBinding2.setDestinationAddr(null);
            }

            @Override // com.mapbox.maps.plugin.gestures.OnMoveListener
            public void onMoveEnd(@NotNull MoveGestureDetector detector) {
                Intrinsics.j(detector, "detector");
                this.this$0.startTime = new Date().getTime();
                GroupDestinationFloatingView groupDestinationFloatingView = this.this$0;
                groupDestinationFloatingView.postDelayed(groupDestinationFloatingView.searchRunnable, 1000L);
            }
        };
        inflate(z8 ? R.layout.view_group_destination_floating_land : R.layout.view_group_destination_floating);
        if (z8) {
            this.landBinding = (ViewGroupDestinationFloatingLandBinding) getMBinding();
        } else {
            this.portBinding = (ViewGroupDestinationFloatingBinding) getMBinding();
        }
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(getMBinding().getRoot().findViewById(R.id.tv_search), 0);
        }
        ViewGroupDestinationFloatingBinding viewGroupDestinationFloatingBinding = this.portBinding;
        TextView textView = null;
        TextView textView2 = viewGroupDestinationFloatingBinding == null ? null : viewGroupDestinationFloatingBinding.tvSearch;
        if (textView2 == null) {
            ViewGroupDestinationFloatingLandBinding viewGroupDestinationFloatingLandBinding = this.landBinding;
            textView2 = viewGroupDestinationFloatingLandBinding == null ? null : viewGroupDestinationFloatingLandBinding.tvSearch;
        }
        this.tvSearch = textView2;
        ImageButton imageButton = viewGroupDestinationFloatingBinding == null ? null : viewGroupDestinationFloatingBinding.btnClose;
        if (imageButton == null) {
            ViewGroupDestinationFloatingLandBinding viewGroupDestinationFloatingLandBinding2 = this.landBinding;
            imageButton = viewGroupDestinationFloatingLandBinding2 == null ? null : viewGroupDestinationFloatingLandBinding2.btnClose;
        }
        this.btnClose = imageButton;
        ImageView imageView = viewGroupDestinationFloatingBinding == null ? null : viewGroupDestinationFloatingBinding.ivDestination;
        if (imageView == null) {
            ViewGroupDestinationFloatingLandBinding viewGroupDestinationFloatingLandBinding3 = this.landBinding;
            imageView = viewGroupDestinationFloatingLandBinding3 == null ? null : viewGroupDestinationFloatingLandBinding3.ivDestination;
        }
        this.ivDestination = imageView;
        if (imageView != null) {
            imageView.setImageBitmap(ImageUtil.INSTANCE.getBitmap(context, R.drawable.ic_destination, R.dimen.dp_18, R.dimen.dp_50));
        }
        ViewGroupDestinationFloatingBinding viewGroupDestinationFloatingBinding2 = this.portBinding;
        ConstraintLayout constraintLayout = viewGroupDestinationFloatingBinding2 == null ? null : viewGroupDestinationFloatingBinding2.vgGroupDestination;
        if (constraintLayout == null) {
            ViewGroupDestinationFloatingLandBinding viewGroupDestinationFloatingLandBinding4 = this.landBinding;
            constraintLayout = viewGroupDestinationFloatingLandBinding4 == null ? null : viewGroupDestinationFloatingLandBinding4.vgGroupDestination;
        }
        this.vgGroupDestination = constraintLayout;
        TextView textView3 = viewGroupDestinationFloatingBinding2 == null ? null : viewGroupDestinationFloatingBinding2.btnOk;
        if (textView3 == null) {
            ViewGroupDestinationFloatingLandBinding viewGroupDestinationFloatingLandBinding5 = this.landBinding;
            if (viewGroupDestinationFloatingLandBinding5 != null) {
                textView = viewGroupDestinationFloatingLandBinding5.btnOk;
            }
        } else {
            textView = textView3;
        }
        this.btnOk = textView;
        this.mapboxMap = mapView.getMapboxMap();
        initView();
        this.searchRunnable = new Runnable() { // from class: com.carbit.map.sdk.ui.view.group.e
            @Override // java.lang.Runnable
            public final void run() {
                GroupDestinationFloatingView.m1558searchRunnable$lambda10(this.f2027b);
            }
        };
    }
}
