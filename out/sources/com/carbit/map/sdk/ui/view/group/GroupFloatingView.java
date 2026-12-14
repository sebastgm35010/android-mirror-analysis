package com.carbit.map.sdk.ui.view.group;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.databinding.ViewDataBinding;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.group.GroupManager;
import com.carbit.group.bean.ErrorResponse;
import com.carbit.group.bean.Group;
import com.carbit.group.bean.GroupCoordinate;
import com.carbit.group.bean.GroupDestination;
import com.carbit.group.bean.GroupRadioInfo;
import com.carbit.group.bean.GroupUser;
import com.carbit.group.bean.socket.OnlineMembersResponse;
import com.carbit.group.callback.ResponseUiCallback;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.listener.OnItemClickListener;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.CarbitMapSDKKt;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.business.GroupObserver;
import com.carbit.map.sdk.databinding.ViewGroupFloatingBinding;
import com.carbit.map.sdk.databinding.ViewGroupFloatingLandBinding;
import com.carbit.map.sdk.entity.GroupMember;
import com.carbit.map.sdk.enums.TrackingMode;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.eventbus.MessageTypeKt;
import com.carbit.map.sdk.ui.adapter.group.GroupMemberAdapter;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.ui.view.common.ToolbarView;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import com.carbit.map.sdk.utils.GroupAvatarUtil;
import com.carbit.map.sdk.utils.GroupUtil;
import com.carbit.map.sdk.utils.GroupUtilKt;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.mapbox.maps.plugin.animation.CameraAnimationsUtils;
import com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.s1;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 l2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001lBb\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012%\b\u0002\u0010\r\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000e¢\u0006\u0002\u0010\u0013J\u0010\u0010Q\u001a\u00020\u00122\b\u0010R\u001a\u0004\u0018\u00010.J\u0014\u0010S\u001a\u00020\u00122\f\u0010T\u001a\b\u0012\u0004\u0012\u00020.0UJ!\u0010V\u001a\u00020\u00122\u0006\u0010W\u001a\u00020\n2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010XJ\u0006\u0010Y\u001a\u00020\u0012J\b\u0010Z\u001a\u00020\nH\u0016J\b\u0010[\u001a\u00020\u0012H\u0016J\u0010\u0010\\\u001a\u00020\u00122\u0006\u0010]\u001a\u00020^H\u0007J\b\u0010_\u001a\u00020\u0012H\u0016J\b\u0010`\u001a\u00020\u0012H\u0016J\u000e\u0010a\u001a\u00020\u00122\u0006\u0010b\u001a\u00020cJ\b\u0010d\u001a\u00020\u0012H\u0016J\u000e\u0010e\u001a\u00020\u00122\u0006\u0010f\u001a\u00020\nJ\b\u0010g\u001a\u00020\u0012H\u0002J\u0010\u0010h\u001a\u00020\u00122\u0006\u0010@\u001a\u00020\bH\u0003J\u001a\u0010i\u001a\u00020\u00122\u0006\u0010@\u001a\u00020\b2\b\u0010j\u001a\u0004\u0018\u00010<H\u0002J\u000e\u0010E\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\nJ\u0006\u0010k\u001a\u00020\u0012R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010,R(\u0010/\u001a\u0004\u0018\u00010.2\b\u0010-\u001a\u0004\u0018\u00010.@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u000e\u00104\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u000e\u00108\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000Ra\u0010:\u001aI\u0012\u0013\u0012\u00110<¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(=\u0012\u0013\u0012\u00110>¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(?\u0012\u0015\u0012\u0013\u0018\u00010<¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(@\u0012\u0004\u0012\u00020\n0;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001a\u0010E\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010 \"\u0004\bG\u0010\"R+\u0010\r\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010IX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010NX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010PX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006m"}, d2 = {"Lcom/carbit/map/sdk/ui/view/group/GroupFloatingView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Landroidx/databinding/ViewDataBinding;", "context", "Landroid/content/Context;", "mapView", "Lcom/mapbox/maps/MapView;", "groupId", "", "land", "", "inoperable", "isOffline", "showGroupInfoCallback", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "show", "", "(Landroid/content/Context;Lcom/mapbox/maps/MapView;JZZZLkotlin/jvm/functions/Function1;)V", "btnGroupDestinationGo", "Landroid/widget/TextView;", "btnStop", "getGroupId", "()J", "groupObserver", "Lcom/carbit/map/sdk/business/GroupObserver;", "getGroupObserver", "()Lcom/carbit/map/sdk/business/GroupObserver;", "setGroupObserver", "(Lcom/carbit/map/sdk/business/GroupObserver;)V", "isFollow", "()Z", "setFollow", "(Z)V", "locationBearing", "", "getLocationBearing", "()D", "setLocationBearing", "(D)V", "locationChangeTime", "getLocationChangeTime", "setLocationChangeTime", "(J)V", EasyDriveProp.VALUE, "Lcom/mapbox/geojson/Point;", "locationPoint", "getLocationPoint", "()Lcom/mapbox/geojson/Point;", "setLocationPoint", "(Lcom/mapbox/geojson/Point;)V", "mAdapter", "Lcom/carbit/map/sdk/ui/adapter/group/GroupMemberAdapter;", "getMapView", "()Lcom/mapbox/maps/MapView;", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "onMapClickCallback", "Lkotlin/Function3;", "", "source", "Lcom/mapbox/geojson/Feature;", "feature", "id", "getOnMapClickCallback", "()Lkotlin/jvm/functions/Function3;", "setOnMapClickCallback", "(Lkotlin/jvm/functions/Function3;)V", "showGroupInfo", "getShowGroupInfo", "setShowGroupInfo", "toolbarView", "Lcom/carbit/map/sdk/ui/view/common/ToolbarView;", "vgGroupDestinationInfo", "Landroidx/constraintlayout/widget/ConstraintLayout;", "vgGroupShortInfo", "viewGroupFloatingBinding", "Lcom/carbit/map/sdk/databinding/ViewGroupFloatingBinding;", "viewGroupFloatingLandBinding", "Lcom/carbit/map/sdk/databinding/ViewGroupFloatingLandBinding;", "cameraForFollowing", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "cameraForGroup", "coordinates", "", "changeMemberFollowState", "follow", "(ZLjava/lang/Long;)V", "initView", "onBackPressed", "onDestroy", "onMessageEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/carbit/map/sdk/eventbus/MessageEvent;", "onStart", "onStop", "onStyleLoaded", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/Style;", "onThemeUpdate", "refreshUI", "onlyMap", "selectGroupDestination", "selectMember", "selectMemberDialog", "nickName", "showRadioInfo", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupFloatingView extends CustomView<ViewDataBinding> {

    @NotNull
    private static final String TAG = "GroupFloatingView";

    @Nullable
    private TextView btnGroupDestinationGo;

    @Nullable
    private TextView btnStop;
    private final long groupId;
    public GroupObserver groupObserver;
    private final boolean inoperable;
    private boolean isFollow;
    private final boolean isOffline;
    private final boolean land;
    private double locationBearing;
    private long locationChangeTime;

    @Nullable
    private Point locationPoint;
    private GroupMemberAdapter mAdapter;

    @NotNull
    private final MapView mapView;

    @NotNull
    private MapboxMap mapboxMap;

    @NotNull
    private Function3<? super String, ? super Feature, ? super String, Boolean> onMapClickCallback;
    private boolean showGroupInfo;

    @Nullable
    private final Function1<Boolean, Unit> showGroupInfoCallback;

    @Nullable
    private ToolbarView toolbarView;

    @Nullable
    private ConstraintLayout vgGroupDestinationInfo;

    @Nullable
    private ConstraintLayout vgGroupShortInfo;

    @Nullable
    private ViewGroupFloatingBinding viewGroupFloatingBinding;

    @Nullable
    private ViewGroupFloatingLandBinding viewGroupFloatingLandBinding;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MessageType.values().length];
            iArr[MessageType.GROUP_OVERVIEW.ordinal()] = 1;
            iArr[MessageType.SETTING_GROUP_DESTINATION_START.ordinal()] = 2;
            iArr[MessageType.START_NAVIGATION_FORM_ROUTE.ordinal()] = 3;
            iArr[MessageType.SETTING_GROUP_DESTINATION_CANCEL.ordinal()] = 4;
            iArr[MessageType.SETTING_GROUP_DESTINATION_SCCUESS.ordinal()] = 5;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ GroupFloatingView(Context context, MapView mapView, long j7, boolean z6, boolean z7, boolean z8, Function1 function1, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, mapView, j7, (i7 & 8) != 0 ? true : z6, (i7 & 16) != 0 ? false : z7, (i7 & 32) != 0 ? false : z8, (i7 & 64) != 0 ? null : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeMemberFollowState(boolean follow, Long id) {
        GroupMemberAdapter groupMemberAdapter = null;
        if (follow) {
            this.isFollow = true;
            for (GroupMember groupMember : GroupUtil.INSTANCE.getGroupMembers()) {
                long userId = groupMember.getUserId();
                if (id != null && id.longValue() == userId) {
                    groupMember.setSelect(true);
                    GroupUtil.INSTANCE.setSelectedMember(groupMember);
                    Point point = groupMember.getPoint();
                    if (point != null) {
                        cameraForFollowing(point);
                        CarbitMapView carbitMapView = getCarbitMapView();
                        if (carbitMapView != null) {
                            carbitMapView.setTrackingMode(TrackingMode.NO_TRACKING);
                        }
                    }
                } else {
                    groupMember.setSelect(false);
                }
            }
        } else {
            this.isFollow = false;
            GroupUtil groupUtil = GroupUtil.INSTANCE;
            groupUtil.setSelectedMember(null);
            Iterator<T> it = groupUtil.getGroupMembers().iterator();
            while (it.hasNext()) {
                ((GroupMember) it.next()).setSelect(false);
            }
        }
        GroupMemberAdapter groupMemberAdapter2 = this.mAdapter;
        if (groupMemberAdapter2 == null) {
            Intrinsics.B("mAdapter");
        } else {
            groupMemberAdapter = groupMemberAdapter2;
        }
        groupMemberAdapter.notifyDataSetChanged();
        Style style = this.mapboxMap.getStyle();
        if (style == null) {
            return;
        }
        Context context = getContext();
        Intrinsics.i(context, "context");
        MapExtensionsKt.showMembers(style, context, GroupUtil.INSTANCE.getMemberFeatures());
    }

    static /* synthetic */ void changeMemberFollowState$default(GroupFloatingView groupFloatingView, boolean z6, Long l6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            l6 = null;
        }
        groupFloatingView.changeMemberFollowState(z6, l6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-11, reason: not valid java name */
    public static final void m1560initView$lambda11(GroupFloatingView this$0, BaseQuickAdapter noName_0, View noName_1, int i7) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(noName_0, "$noName_0");
        Intrinsics.j(noName_1, "$noName_1");
        this$0.showGroupInfo(false);
        GroupMember groupMember = GroupUtil.INSTANCE.getGroupMembers().get(i7);
        if (groupMember.getPoint() == null) {
            return;
        }
        this$0.selectMemberDialog(groupMember.getUserId(), groupMember.getNickName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-2, reason: not valid java name */
    public static final void m1561initView$lambda2(GroupFloatingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.selectGroupDestination();
        this$0.showGroupInfo(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-4, reason: not valid java name */
    public static final void m1562initView$lambda4(View view) {
        final GroupDestination destination;
        if (!CarbitMapSDK.INSTANCE.hasLocation()) {
            XPopupUtil.INSTANCE.showToast(R.string.location_error);
            return;
        }
        Group joinedGroup = GroupUtil.INSTANCE.getJoinedGroup();
        if (joinedGroup == null || (destination = joinedGroup.getDestination()) == null) {
            return;
        }
        CarbitMapSDKKt.verifyNavigationPermission(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupFloatingView$initView$4$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1568invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1568invoke() {
                EventBus.getDefault().post(new MessageEvent(MessageType.GO_SEARCH_ROUTE).put(GroupUtilKt.toSearchResultItem(destination)));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-5, reason: not valid java name */
    public static final void m1563initView$lambda5(GroupFloatingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.showGroupInfo(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-6, reason: not valid java name */
    public static final void m1564initView$lambda6(GroupFloatingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.showGroupInfo(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-7, reason: not valid java name */
    public static final boolean m1565initView$lambda7(GroupFloatingView this$0, View view, MotionEvent motionEvent) {
        Intrinsics.j(this$0, "this$0");
        this$0.showGroupInfo(false);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-8, reason: not valid java name */
    public static final void m1566initView$lambda8(GroupFloatingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        if (carbitMapView == null) {
            return;
        }
        Context context = this$0.getContext();
        Intrinsics.i(context, "context");
        Group joinedGroup = GroupUtil.INSTANCE.getJoinedGroup();
        Intrinsics.g(joinedGroup);
        CarbitMapView.startView$default(carbitMapView, new GroupSettingView(context, null, joinedGroup, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupFloatingView$initView$8$1
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1569invoke() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1569invoke();
                return Unit.f48771a;
            }
        }, 2, null), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-9, reason: not valid java name */
    public static final void m1567initView$lambda9(GroupFloatingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        XPopupUtil.showConfirm$default(XPopupUtil.INSTANCE, null, this$0.getContext().getString(R.string.group_exit_confirm), this$0.getContext().getString(R.string.mapbox_ok), this$0.getContext().getString(R.string.mapbox_cancel), false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupFloatingView$initView$9$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1570invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1570invoke() {
                GroupUtil.INSTANCE.exitGroup();
            }
        }, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void selectGroupDestination() {
        GroupDestination destination;
        GroupCoordinate coordinate;
        Group joinedGroup = GroupUtil.INSTANCE.getJoinedGroup();
        if (joinedGroup != null && (destination = joinedGroup.getDestination()) != null && (coordinate = destination.getCoordinate()) != null) {
            MapboxMap mapboxMap = this.mapboxMap;
            CameraOptions cameraOptionsBuild = new CameraOptions.Builder().center(GroupUtilKt.toPoint(coordinate)).build();
            Intrinsics.i(cameraOptionsBuild, "Builder().center(\n      …                ).build()");
            CameraAnimationsUtils.easeTo$default(mapboxMap, cameraOptionsBuild, null, 2, null);
        }
        EventBus.getDefault().post(new MessageEvent(MessageType.SHOW_GROUP_DESTINATION_DETAIL));
    }

    @Deprecated(message = "使用selectMemberDialog")
    private final void selectMember(long id) {
        GroupMemberAdapter groupMemberAdapter;
        Iterator<T> it = GroupUtil.INSTANCE.getGroupMembers().iterator();
        while (true) {
            groupMemberAdapter = null;
            if (!it.hasNext()) {
                break;
            }
            GroupMember groupMember = (GroupMember) it.next();
            if (groupMember.getUserId() == id) {
                GroupUtil groupUtil = GroupUtil.INSTANCE;
                if (id == groupUtil.getUserId()) {
                    groupMember.setSelect(false);
                    setFollow(false);
                    groupUtil.setSelectedMember(null);
                } else if (groupMember.getSelect() && getIsFollow()) {
                    groupMember.setSelect(false);
                    setFollow(false);
                    groupUtil.setSelectedMember(null);
                } else {
                    groupMember.setSelect(true);
                    setFollow(true);
                    groupUtil.setSelectedMember(groupMember);
                    Point point = groupMember.getPoint();
                    if (point != null) {
                        cameraForFollowing(point);
                        CarbitMapView carbitMapView = getCarbitMapView();
                        if (carbitMapView != null) {
                            carbitMapView.setTrackingMode(TrackingMode.NO_TRACKING);
                        }
                    }
                }
            } else {
                groupMember.setSelect(false);
            }
        }
        GroupMemberAdapter groupMemberAdapter2 = this.mAdapter;
        if (groupMemberAdapter2 == null) {
            Intrinsics.B("mAdapter");
        } else {
            groupMemberAdapter = groupMemberAdapter2;
        }
        groupMemberAdapter.notifyDataSetChanged();
        Style style = this.mapboxMap.getStyle();
        if (style == null) {
            return;
        }
        Context context = getContext();
        Intrinsics.i(context, "context");
        MapExtensionsKt.showMembers(style, context, GroupUtil.INSTANCE.getMemberFeatures());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void selectMemberDialog(final long id, String nickName) {
        GroupUtil groupUtil = GroupUtil.INSTANCE;
        if (id == groupUtil.getUserId()) {
            return;
        }
        GroupMember selectedMember = groupUtil.getSelectedMember();
        if (selectedMember == null || id != selectedMember.getUserId()) {
            XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
            Context context = getContext();
            int i7 = R.string.group_follow_dialog_msg;
            Object[] objArr = new Object[1];
            objArr[0] = nickName == null ? Long.valueOf(id) : nickName;
            XPopupUtil.showConfirm$default(xPopupUtil, null, context.getString(i7, objArr), getContext().getString(R.string.mapbox_ok), getContext().getString(R.string.mapbox_cancel), false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupFloatingView.selectMemberDialog.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1572invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1572invoke() {
                    GroupFloatingView.this.changeMemberFollowState(true, Long.valueOf(id));
                }
            }, 48, null);
            return;
        }
        if (!this.isFollow) {
            changeMemberFollowState(true, Long.valueOf(id));
            return;
        }
        XPopupUtil xPopupUtil2 = XPopupUtil.INSTANCE;
        Context context2 = getContext();
        int i8 = R.string.group_unfollow_dialog_msg;
        Object[] objArr2 = new Object[1];
        objArr2[0] = nickName == null ? Long.valueOf(id) : nickName;
        XPopupUtil.showConfirm$default(xPopupUtil2, null, context2.getString(i8, objArr2), getContext().getString(R.string.mapbox_ok), getContext().getString(R.string.mapbox_cancel), false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupFloatingView.selectMemberDialog.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1571invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1571invoke() {
                GroupFloatingView.changeMemberFollowState$default(GroupFloatingView.this, false, null, 2, null);
            }
        }, 48, null);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    public final void cameraForFollowing(@Nullable Point point) {
        Point point2 = this.locationPoint;
        if (point2 == null || point == null) {
            return;
        }
        cameraForGroup(kotlin.collections.f.g(point2, point));
    }

    public final void cameraForGroup(@NotNull List<Point> coordinates) {
        double dDoubleValue;
        Intrinsics.j(coordinates, "coordinates");
        this.locationChangeTime = 1000L;
        MapboxMap mapboxMap = this.mapboxMap;
        CameraOptions cameraOptionsCameraForCoordinates$default = MapCameraManagerDelegate.DefaultImpls.cameraForCoordinates$default(mapboxMap, coordinates, null, Double.valueOf(mapboxMap.getCameraState().getBearing()), Double.valueOf(this.mapboxMap.getCameraState().getPitch()), 2, null);
        if (cameraOptionsCameraForCoordinates$default.getZoom() == null) {
            dDoubleValue = 14.0d;
        } else {
            Double zoom = cameraOptionsCameraForCoordinates$default.getZoom();
            Intrinsics.g(zoom);
            Intrinsics.i(zoom, "cameraOptions.zoom!!");
            if (zoom.doubleValue() > 18.0d) {
                dDoubleValue = 18.0d;
            } else {
                Double zoom2 = cameraOptionsCameraForCoordinates$default.getZoom();
                Intrinsics.g(zoom2);
                dDoubleValue = zoom2.doubleValue() - ((double) 1);
            }
        }
        MapboxMap mapboxMap2 = this.mapboxMap;
        CameraOptions cameraOptionsBuild = new CameraOptions.Builder().center(cameraOptionsCameraForCoordinates$default.getCenter()).zoom(Double.valueOf(dDoubleValue)).build();
        Intrinsics.i(cameraOptionsBuild, "Builder().center(cameraO…enter).zoom(zoom).build()");
        mapboxMap2.setCamera(cameraOptionsBuild);
    }

    public final long getGroupId() {
        return this.groupId;
    }

    @NotNull
    public final GroupObserver getGroupObserver() {
        GroupObserver groupObserver = this.groupObserver;
        if (groupObserver != null) {
            return groupObserver;
        }
        Intrinsics.B("groupObserver");
        return null;
    }

    public final double getLocationBearing() {
        return this.locationBearing;
    }

    public final long getLocationChangeTime() {
        return this.locationChangeTime;
    }

    @Nullable
    public final Point getLocationPoint() {
        return this.locationPoint;
    }

    @NotNull
    public final MapView getMapView() {
        return this.mapView;
    }

    @NotNull
    public final Function3<String, Feature, String, Boolean> getOnMapClickCallback() {
        return this.onMapClickCallback;
    }

    public final boolean getShowGroupInfo() {
        return this.showGroupInfo;
    }

    public final void initView() {
        ViewGroupFloatingBinding viewGroupFloatingBinding = this.viewGroupFloatingBinding;
        if (viewGroupFloatingBinding != null) {
            viewGroupFloatingBinding.setInoperable(Boolean.valueOf(this.inoperable));
        }
        ViewGroupFloatingLandBinding viewGroupFloatingLandBinding = this.viewGroupFloatingLandBinding;
        if (viewGroupFloatingLandBinding != null) {
            viewGroupFloatingLandBinding.setInoperable(Boolean.valueOf(this.inoperable));
        }
        ViewGroupFloatingBinding viewGroupFloatingBinding2 = this.viewGroupFloatingBinding;
        GroupMemberAdapter groupMemberAdapter = null;
        ConstraintLayout constraintLayout = viewGroupFloatingBinding2 == null ? null : viewGroupFloatingBinding2.vgGroupDestinationInfo;
        if (constraintLayout == null) {
            ViewGroupFloatingLandBinding viewGroupFloatingLandBinding2 = this.viewGroupFloatingLandBinding;
            constraintLayout = viewGroupFloatingLandBinding2 == null ? null : viewGroupFloatingLandBinding2.vgGroupDestinationInfo;
        }
        this.vgGroupDestinationInfo = constraintLayout;
        TextView textView = viewGroupFloatingBinding2 == null ? null : viewGroupFloatingBinding2.btnGroupDestinationGo;
        if (textView == null) {
            ViewGroupFloatingLandBinding viewGroupFloatingLandBinding3 = this.viewGroupFloatingLandBinding;
            textView = viewGroupFloatingLandBinding3 == null ? null : viewGroupFloatingLandBinding3.btnGroupDestinationGo;
        }
        this.btnGroupDestinationGo = textView;
        ConstraintLayout constraintLayout2 = viewGroupFloatingBinding2 == null ? null : viewGroupFloatingBinding2.vgGroupShortInfo;
        if (constraintLayout2 == null) {
            ViewGroupFloatingLandBinding viewGroupFloatingLandBinding4 = this.viewGroupFloatingLandBinding;
            constraintLayout2 = viewGroupFloatingLandBinding4 == null ? null : viewGroupFloatingLandBinding4.vgGroupShortInfo;
        }
        this.vgGroupShortInfo = constraintLayout2;
        ToolbarView toolbarView = viewGroupFloatingBinding2 == null ? null : viewGroupFloatingBinding2.toolbar;
        if (toolbarView == null) {
            ViewGroupFloatingLandBinding viewGroupFloatingLandBinding5 = this.viewGroupFloatingLandBinding;
            toolbarView = viewGroupFloatingLandBinding5 == null ? null : viewGroupFloatingLandBinding5.toolbar;
        }
        this.toolbarView = toolbarView;
        TextView textView2 = viewGroupFloatingBinding2 == null ? null : viewGroupFloatingBinding2.btnStop;
        if (textView2 == null) {
            ViewGroupFloatingLandBinding viewGroupFloatingLandBinding6 = this.viewGroupFloatingLandBinding;
            textView2 = viewGroupFloatingLandBinding6 == null ? null : viewGroupFloatingLandBinding6.btnStop;
        }
        this.btnStop = textView2;
        ViewGroupFloatingLandBinding viewGroupFloatingLandBinding7 = this.viewGroupFloatingLandBinding;
        if (viewGroupFloatingLandBinding7 != null) {
            viewGroupFloatingLandBinding7.setIsOffline(Boolean.valueOf(this.isOffline));
        }
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(findViewById(R.id.vg_group_short_info), 0);
            TranslucentStatusUtil.applyStatusBarMargin(this.toolbarView, 0);
        }
        setGroupObserver(new GroupObserver() { // from class: com.carbit.map.sdk.ui.view.group.GroupFloatingView.initView.1
            @Override // com.carbit.map.sdk.business.GroupObserver
            public void onGroupInfoChanged() {
                Style style;
                GroupDestination destination;
                GroupCoordinate coordinate;
                Style style2;
                ViewGroupFloatingBinding viewGroupFloatingBinding3 = GroupFloatingView.this.viewGroupFloatingBinding;
                Unit unit = null;
                if (viewGroupFloatingBinding3 != null) {
                    Group joinedGroup = GroupUtil.INSTANCE.getJoinedGroup();
                    viewGroupFloatingBinding3.setGroupName(joinedGroup == null ? null : joinedGroup.getName());
                }
                ViewGroupFloatingLandBinding viewGroupFloatingLandBinding8 = GroupFloatingView.this.viewGroupFloatingLandBinding;
                if (viewGroupFloatingLandBinding8 != null) {
                    Group joinedGroup2 = GroupUtil.INSTANCE.getJoinedGroup();
                    viewGroupFloatingLandBinding8.setGroupName(joinedGroup2 == null ? null : joinedGroup2.getName());
                }
                ViewGroupFloatingBinding viewGroupFloatingBinding4 = GroupFloatingView.this.viewGroupFloatingBinding;
                if (viewGroupFloatingBinding4 != null) {
                    Group joinedGroup3 = GroupUtil.INSTANCE.getJoinedGroup();
                    viewGroupFloatingBinding4.setGroupNum(String.valueOf(joinedGroup3 == null ? null : Long.valueOf(joinedGroup3.getRoomId())));
                }
                ViewGroupFloatingLandBinding viewGroupFloatingLandBinding9 = GroupFloatingView.this.viewGroupFloatingLandBinding;
                if (viewGroupFloatingLandBinding9 != null) {
                    Group joinedGroup4 = GroupUtil.INSTANCE.getJoinedGroup();
                    viewGroupFloatingLandBinding9.setGroupNum(String.valueOf(joinedGroup4 == null ? null : Long.valueOf(joinedGroup4.getRoomId())));
                }
                GroupFloatingView.this.showRadioInfo();
                ViewGroupFloatingBinding viewGroupFloatingBinding5 = GroupFloatingView.this.viewGroupFloatingBinding;
                if (viewGroupFloatingBinding5 != null) {
                    Group joinedGroup5 = GroupUtil.INSTANCE.getJoinedGroup();
                    viewGroupFloatingBinding5.setShowGroupDestinationInfo(Boolean.valueOf((joinedGroup5 == null ? null : joinedGroup5.getDestination()) != null));
                }
                ViewGroupFloatingLandBinding viewGroupFloatingLandBinding10 = GroupFloatingView.this.viewGroupFloatingLandBinding;
                if (viewGroupFloatingLandBinding10 != null) {
                    Group joinedGroup6 = GroupUtil.INSTANCE.getJoinedGroup();
                    viewGroupFloatingLandBinding10.setShowGroupDestinationInfo(Boolean.valueOf((joinedGroup6 == null ? null : joinedGroup6.getDestination()) != null));
                }
                ViewGroupFloatingBinding viewGroupFloatingBinding6 = GroupFloatingView.this.viewGroupFloatingBinding;
                if (viewGroupFloatingBinding6 != null) {
                    Group joinedGroup7 = GroupUtil.INSTANCE.getJoinedGroup();
                    viewGroupFloatingBinding6.setDestination(joinedGroup7 == null ? null : joinedGroup7.getDestination());
                }
                ViewGroupFloatingLandBinding viewGroupFloatingLandBinding11 = GroupFloatingView.this.viewGroupFloatingLandBinding;
                if (viewGroupFloatingLandBinding11 != null) {
                    Group joinedGroup8 = GroupUtil.INSTANCE.getJoinedGroup();
                    viewGroupFloatingLandBinding11.setDestination(joinedGroup8 == null ? null : joinedGroup8.getDestination());
                }
                Group joinedGroup9 = GroupUtil.INSTANCE.getJoinedGroup();
                if (joinedGroup9 != null && (destination = joinedGroup9.getDestination()) != null && (coordinate = destination.getCoordinate()) != null && (style2 = GroupFloatingView.this.mapboxMap.getStyle()) != null) {
                    MapExtensionsKt.showDestination$default(style2, GroupUtilKt.toPoint(coordinate), false, 2, null);
                    unit = Unit.f48771a;
                }
                if (unit != null || (style = GroupFloatingView.this.mapboxMap.getStyle()) == null) {
                    return;
                }
                MapExtensionsKt.removeDestination(style);
            }

            @Override // com.carbit.map.sdk.business.GroupObserver
            public void onGroupParamsChanged() {
                GroupFloatingView.this.showRadioInfo();
            }

            @Override // com.carbit.map.sdk.business.GroupObserver
            public void onMembersChanged(@Nullable Long id, boolean onlyMap) {
                kotlinx.coroutines.l.d(s1.f53158b, d1.c(), null, new GroupFloatingView$initView$1$onMembersChanged$1(GroupFloatingView.this, onlyMap, null), 2, null);
            }

            @Override // com.carbit.map.sdk.business.GroupObserver
            public void onSelectedMemberChanged(@Nullable GroupMember member) {
                L.d(GroupFloatingView.TAG, Intrinsics.s("onSelectedMemberChanged >>> ", member == null ? "空" : Long.valueOf(member.getUserId())));
                Style style = GroupFloatingView.this.mapboxMap.getStyle();
                if (style != null) {
                    MapExtensionsKt.removeFollowMemberRoute(style);
                }
                if (member == null) {
                    GroupFloatingView.this.setFollow(false);
                } else if (GroupFloatingView.this.getIsFollow()) {
                    CarbitMapView carbitMapView = GroupFloatingView.this.getCarbitMapView();
                    if ((carbitMapView == null ? null : carbitMapView.getTrackingMode()) == TrackingMode.NO_TRACKING) {
                        GroupFloatingView.this.cameraForFollowing(member.getPoint());
                    }
                }
            }

            @Override // com.carbit.map.sdk.business.GroupObserver
            public void onSelectedMemberLocationChanged(@Nullable GroupMember member) {
                if (GroupFloatingView.this.getIsFollow()) {
                    CarbitMapView carbitMapView = GroupFloatingView.this.getCarbitMapView();
                    if ((carbitMapView == null ? null : carbitMapView.getTrackingMode()) == TrackingMode.NO_TRACKING) {
                        GroupFloatingView.this.cameraForFollowing(member != null ? member.getPoint() : null);
                    }
                }
                try {
                    Style style = GroupFloatingView.this.mapboxMap.getStyle();
                    if (style == null) {
                        return;
                    }
                    MapExtensionsKt.showFollowMemberRoute(style, GroupUtil.INSTANCE.getSelectedMemberRoute());
                } catch (Exception e7) {
                    L.e(GroupFloatingView.TAG, e7);
                }
            }
        });
        GroupUtil groupUtil = GroupUtil.INSTANCE;
        if (groupUtil.getJoinedGroup() != null) {
            getGroupObserver().onGroupInfoChanged();
        }
        groupUtil.getGroupObservers().add(getGroupObserver());
        ConstraintLayout constraintLayout3 = this.vgGroupDestinationInfo;
        if (constraintLayout3 != null) {
            constraintLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GroupFloatingView.m1561initView$lambda2(this.f2042b, view);
                }
            });
        }
        TextView textView3 = this.btnGroupDestinationGo;
        if (textView3 != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GroupFloatingView.m1562initView$lambda4(view);
                }
            });
        }
        ConstraintLayout constraintLayout4 = this.vgGroupShortInfo;
        if (constraintLayout4 != null) {
            constraintLayout4.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GroupFloatingView.m1563initView$lambda5(this.f2045b, view);
                }
            });
        }
        ToolbarView toolbarView2 = this.toolbarView;
        if (toolbarView2 != null) {
            toolbarView2.setOnBackClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GroupFloatingView.m1564initView$lambda6(this.f2047b, view);
                }
            });
        }
        setOnTouchListener(new View.OnTouchListener() { // from class: com.carbit.map.sdk.ui.view.group.p
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return GroupFloatingView.m1565initView$lambda7(this.f2049b, view, motionEvent);
            }
        });
        ToolbarView toolbarView3 = this.toolbarView;
        if (toolbarView3 != null) {
            toolbarView3.setOnBtnImageRightClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GroupFloatingView.m1566initView$lambda8(this.f2051b, view);
                }
            });
        }
        TextView textView4 = this.btnStop;
        if (textView4 != null) {
            textView4.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GroupFloatingView.m1567initView$lambda9(this.f2053b, view);
                }
            });
        }
        GroupManager.INSTANCE.getOnlineMembers(this.groupId, new ResponseUiCallback<OnlineMembersResponse>() { // from class: com.carbit.map.sdk.ui.view.group.GroupFloatingView.initView.10
            @Override // com.carbit.group.callback.ResponseCallback
            public void onFailure(@NotNull ErrorResponse error) {
                Intrinsics.j(error, "error");
            }

            @Override // com.carbit.group.callback.ResponseCallback
            public void onResponse(@Nullable OnlineMembersResponse response) {
                List<GroupUser> onlineList;
                if (response == null || (onlineList = response.getOnlineList()) == null) {
                    return;
                }
                GroupUtil groupUtil2 = GroupUtil.INSTANCE;
                List<GroupUser> list = onlineList;
                ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new GroupMember((GroupUser) it.next()));
                }
                groupUtil2.setGroupMembers(CollectionsKt___CollectionsKt.U0(arrayList));
                Function1<List<GroupMember>, Unit> groupMemberCallback = CarbitMapSDK.INSTANCE.getGroupMemberCallback();
                if (groupMemberCallback != null) {
                    groupMemberCallback.invoke(GroupUtil.INSTANCE.getGroupMembers());
                }
                kotlinx.coroutines.l.d(s1.f53158b, d1.c(), null, new GroupFloatingView$initView$10$onResponse$1$2(null), 2, null);
            }
        });
        GroupMemberAdapter groupMemberAdapter2 = new GroupMemberAdapter();
        this.mAdapter = groupMemberAdapter2;
        groupMemberAdapter2.setOnItemClickListener(new OnItemClickListener() { // from class: com.carbit.map.sdk.ui.view.group.s
            @Override // com.carbit.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                GroupFloatingView.m1560initView$lambda11(this.f2055a, baseQuickAdapter, view, i7);
            }
        });
        ViewGroupFloatingBinding viewGroupFloatingBinding3 = this.viewGroupFloatingBinding;
        if (viewGroupFloatingBinding3 != null) {
            GroupMemberAdapter groupMemberAdapter3 = this.mAdapter;
            if (groupMemberAdapter3 == null) {
                Intrinsics.B("mAdapter");
                groupMemberAdapter3 = null;
            }
            viewGroupFloatingBinding3.setAdapter(groupMemberAdapter3);
        }
        ViewGroupFloatingLandBinding viewGroupFloatingLandBinding8 = this.viewGroupFloatingLandBinding;
        if (viewGroupFloatingLandBinding8 == null) {
            return;
        }
        GroupMemberAdapter groupMemberAdapter4 = this.mAdapter;
        if (groupMemberAdapter4 == null) {
            Intrinsics.B("mAdapter");
        } else {
            groupMemberAdapter = groupMemberAdapter4;
        }
        viewGroupFloatingLandBinding8.setAdapter(groupMemberAdapter);
    }

    /* JADX INFO: renamed from: isFollow, reason: from getter */
    public final boolean getIsFollow() {
        return this.isFollow;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public boolean onBackPressed() {
        TextView textView = this.btnStop;
        if (textView == null) {
            return false;
        }
        textView.performClick();
        return false;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onDestroy() {
        super.onDestroy();
        Style style = this.mapboxMap.getStyle();
        if (style != null) {
            MapExtensionsKt.removeMembers(style);
        }
        GroupUtil groupUtil = GroupUtil.INSTANCE;
        groupUtil.setSelectedMember(null);
        Style style2 = this.mapboxMap.getStyle();
        if (style2 != null) {
            MapExtensionsKt.removeDestination(style2);
        }
        groupUtil.getGroupObservers().remove(getGroupObserver());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent event) {
        Point locationPoint;
        GroupDestination destination;
        GroupCoordinate coordinate;
        GroupDestination destination2;
        GroupCoordinate coordinate2;
        Style style;
        Intrinsics.j(event, "event");
        if (!this.inoperable || MessageTypeKt.isInoperableSupport(event.getType())) {
            int i7 = WhenMappings.$EnumSwitchMapping$0[event.getType().ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    Style style2 = this.mapboxMap.getStyle();
                    if (style2 != null) {
                        MapExtensionsKt.removeDestination(style2);
                    }
                    setVisibility(8);
                    return;
                }
                if (i7 == 3) {
                    changeMemberFollowState$default(this, false, null, 2, null);
                    setVisibility(8);
                    return;
                }
                if (i7 == 4 || i7 == 5) {
                    GroupUtil groupUtil = GroupUtil.INSTANCE;
                    Group joinedGroup = groupUtil.getJoinedGroup();
                    if (joinedGroup != null && (destination2 = joinedGroup.getDestination()) != null && (coordinate2 = destination2.getCoordinate()) != null && (style = this.mapboxMap.getStyle()) != null) {
                        MapExtensionsKt.showDestination$default(style, GroupUtilKt.toPoint(coordinate2), false, 2, null);
                    }
                    Iterator<T> it = groupUtil.getGroupObservers().iterator();
                    while (it.hasNext()) {
                        ((GroupObserver) it.next()).onGroupInfoChanged();
                    }
                    setVisibility(0);
                    return;
                }
                return;
            }
            showGroupInfo(false);
            List<GroupMember> groupMembers = GroupUtil.INSTANCE.getGroupMembers();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = groupMembers.iterator();
            while (it2.hasNext()) {
                Point point = ((GroupMember) it2.next()).getPoint();
                if (point != null) {
                    arrayList.add(point);
                }
            }
            List<Point> listU0 = CollectionsKt___CollectionsKt.U0(arrayList);
            Group joinedGroup2 = GroupUtil.INSTANCE.getJoinedGroup();
            if (joinedGroup2 != null && (destination = joinedGroup2.getDestination()) != null && (coordinate = destination.getCoordinate()) != null) {
                listU0.add(GroupUtilKt.toPoint(coordinate));
            }
            CarbitMapView carbitMapView = getCarbitMapView();
            if (carbitMapView != null && (locationPoint = carbitMapView.getLocationPoint()) != null) {
                listU0.add(locationPoint);
            }
            int size = listU0.size();
            if (size != 0) {
                if (size != 1) {
                    CarbitMapView carbitMapView2 = getCarbitMapView();
                    if (carbitMapView2 != null) {
                        carbitMapView2.setTrackingMode(TrackingMode.NO_TRACKING);
                    }
                    cameraForGroup(listU0);
                    this.isFollow = false;
                    return;
                }
                CarbitMapView carbitMapView3 = getCarbitMapView();
                if (carbitMapView3 != null) {
                    carbitMapView3.setTrackingMode(TrackingMode.NO_TRACKING);
                }
                MapboxMap mapboxMap = this.mapboxMap;
                CameraOptions cameraOptionsBuild = new CameraOptions.Builder().center((Point) CollectionsKt___CollectionsKt.g0(listU0)).zoom(Double.valueOf(14.0d)).build();
                Intrinsics.i(cameraOptionsBuild, "Builder().center(coordin…rst()).zoom(14.0).build()");
                CameraAnimationsUtils.easeTo$default(mapboxMap, cameraOptionsBuild, null, 2, null);
                this.isFollow = false;
            }
        }
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onStart() {
        super.onStart();
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onStop() {
        super.onStop();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    public final void onStyleLoaded(@NotNull final Style style) {
        GroupDestination destination;
        GroupCoordinate coordinate;
        Style style2;
        Intrinsics.j(style, "style");
        Context context = getContext();
        Intrinsics.i(context, "context");
        MapExtensionsKt.loadAvatarDefaultImages(style, context);
        GroupUtil groupUtil = GroupUtil.INSTANCE;
        groupUtil.getMapLoadedAvatar().clear();
        List<GroupMember> groupMembers = groupUtil.getGroupMembers();
        ArrayList<GroupMember> arrayList = new ArrayList();
        for (Object obj : groupMembers) {
            if (((GroupMember) obj).getAvatar() != null) {
                arrayList.add(obj);
            }
        }
        for (GroupMember groupMember : arrayList) {
            GroupAvatarUtil.Companion companion = GroupAvatarUtil.INSTANCE;
            Context context2 = getContext();
            Intrinsics.i(context2, "context");
            String avatar = groupMember.getAvatar();
            Intrinsics.g(avatar);
            companion.getBitmap(context2, avatar, new Function2<String, Bitmap, Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupFloatingView$onStyleLoaded$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((String) obj2, (Bitmap) obj3);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull String avatar2, @Nullable Bitmap bitmap) {
                    Intrinsics.j(avatar2, "avatar");
                    if (bitmap == null) {
                        return;
                    }
                    GroupFloatingView groupFloatingView = this.this$0;
                    Style style3 = style;
                    Style style4 = groupFloatingView.mapboxMap.getStyle();
                    if (style4 != null) {
                        Context context3 = groupFloatingView.getContext();
                        Intrinsics.i(context3, "context");
                        MapExtensionsKt.loadAvatarImages(style4, context3, avatar2, bitmap);
                    }
                    GroupUtil groupUtil2 = GroupUtil.INSTANCE;
                    groupUtil2.getMapLoadedAvatar().add(avatar2);
                    Context context4 = groupFloatingView.getContext();
                    Intrinsics.i(context4, "context");
                    MapExtensionsKt.showMembers(style3, context4, groupUtil2.getMemberFeatures());
                }
            });
        }
        L.d(TAG, "显示成员");
        Context context3 = getContext();
        Intrinsics.i(context3, "context");
        GroupUtil groupUtil2 = GroupUtil.INSTANCE;
        MapExtensionsKt.showMembers(style, context3, groupUtil2.getMemberFeatures());
        Group joinedGroup = groupUtil2.getJoinedGroup();
        if (joinedGroup == null || (destination = joinedGroup.getDestination()) == null || (coordinate = destination.getCoordinate()) == null || (style2 = this.mapboxMap.getStyle()) == null) {
            return;
        }
        MapExtensionsKt.showDestination$default(style2, GroupUtilKt.toPoint(coordinate), false, 2, null);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onThemeUpdate() {
        super.onThemeUpdate();
        ToolbarView toolbarView = this.toolbarView;
        if (toolbarView == null) {
            return;
        }
        toolbarView.onThemeUpdate();
    }

    public final void refreshUI(boolean onlyMap) {
        if (!onlyMap) {
            GroupMemberAdapter groupMemberAdapter = this.mAdapter;
            GroupMemberAdapter groupMemberAdapter2 = null;
            if (groupMemberAdapter == null) {
                Intrinsics.B("mAdapter");
                groupMemberAdapter = null;
            }
            groupMemberAdapter.setData$com_carbit_library(GroupUtil.INSTANCE.getGroupMembers());
            GroupMemberAdapter groupMemberAdapter3 = this.mAdapter;
            if (groupMemberAdapter3 == null) {
                Intrinsics.B("mAdapter");
            } else {
                groupMemberAdapter2 = groupMemberAdapter3;
            }
            groupMemberAdapter2.notifyDataSetChanged();
        }
        List<GroupMember> groupMembers = GroupUtil.INSTANCE.getGroupMembers();
        ArrayList<GroupMember> arrayList = new ArrayList();
        for (Object obj : groupMembers) {
            GroupMember groupMember = (GroupMember) obj;
            if (groupMember.getAvatar() != null && !CollectionsKt___CollectionsKt.Y(GroupUtil.INSTANCE.getMapLoadedAvatar(), groupMember.getAvatar())) {
                arrayList.add(obj);
            }
        }
        for (GroupMember groupMember2 : arrayList) {
            GroupAvatarUtil.Companion companion = GroupAvatarUtil.INSTANCE;
            Context context = getContext();
            Intrinsics.i(context, "context");
            String avatar = groupMember2.getAvatar();
            Intrinsics.g(avatar);
            companion.getBitmap(context, avatar, new Function2<String, Bitmap, Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupFloatingView$refreshUI$2$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((String) obj2, (Bitmap) obj3);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull String avatar2, @Nullable Bitmap bitmap) {
                    Intrinsics.j(avatar2, "avatar");
                    if (bitmap == null) {
                        return;
                    }
                    GroupFloatingView groupFloatingView = this.this$0;
                    L.e("GroupFloatingView", Intrinsics.s("addImage ", avatar2));
                    Style style = groupFloatingView.mapboxMap.getStyle();
                    if (style != null) {
                        Context context2 = groupFloatingView.getContext();
                        Intrinsics.i(context2, "context");
                        MapExtensionsKt.loadAvatarImages(style, context2, avatar2, bitmap);
                    }
                    GroupUtil groupUtil = GroupUtil.INSTANCE;
                    groupUtil.getMapLoadedAvatar().add(avatar2);
                    Style style2 = groupFloatingView.mapboxMap.getStyle();
                    if (style2 == null) {
                        return;
                    }
                    Context context3 = groupFloatingView.getContext();
                    Intrinsics.i(context3, "context");
                    MapExtensionsKt.showMembers(style2, context3, groupUtil.getMemberFeatures());
                }
            });
        }
        Style style = this.mapboxMap.getStyle();
        if (style == null) {
            return;
        }
        Context context2 = getContext();
        Intrinsics.i(context2, "context");
        MapExtensionsKt.showMembers(style, context2, GroupUtil.INSTANCE.getMemberFeatures());
    }

    public final void setFollow(boolean z6) {
        this.isFollow = z6;
    }

    public final void setGroupObserver(@NotNull GroupObserver groupObserver) {
        Intrinsics.j(groupObserver, "<set-?>");
        this.groupObserver = groupObserver;
    }

    public final void setLocationBearing(double d7) {
        this.locationBearing = d7;
    }

    public final void setLocationChangeTime(long j7) {
        this.locationChangeTime = j7;
    }

    public final void setLocationPoint(@Nullable Point point) {
        GroupUtil groupUtil = GroupUtil.INSTANCE;
        if (groupUtil.getSelectedMember() != null && this.isFollow && new Date().getTime() - this.locationChangeTime > 1000) {
            GroupMember selectedMember = groupUtil.getSelectedMember();
            Point point2 = selectedMember == null ? null : selectedMember.getPoint();
            if (point != null && point2 != null) {
                cameraForGroup(kotlin.collections.f.g(point, point2));
            }
        }
        this.locationPoint = point;
    }

    public final void setOnMapClickCallback(@NotNull Function3<? super String, ? super Feature, ? super String, Boolean> function3) {
        Intrinsics.j(function3, "<set-?>");
        this.onMapClickCallback = function3;
    }

    public final void setShowGroupInfo(boolean z6) {
        this.showGroupInfo = z6;
    }

    public final void showGroupInfo(boolean show) {
        this.showGroupInfo = show;
        ViewGroupFloatingBinding viewGroupFloatingBinding = this.viewGroupFloatingBinding;
        if (viewGroupFloatingBinding != null) {
            viewGroupFloatingBinding.setShowGroupInfo(Boolean.valueOf(show));
        }
        ViewGroupFloatingLandBinding viewGroupFloatingLandBinding = this.viewGroupFloatingLandBinding;
        if (viewGroupFloatingLandBinding != null) {
            viewGroupFloatingLandBinding.setShowGroupInfo(Boolean.valueOf(show));
        }
        Function1<Boolean, Unit> function1 = this.showGroupInfoCallback;
        if (function1 == null) {
            return;
        }
        function1.invoke(Boolean.valueOf(show));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    public final void showRadioInfo() {
        GroupRadioInfo groupRadioInfo;
        boolean z6;
        ViewGroupFloatingLandBinding viewGroupFloatingLandBinding = this.viewGroupFloatingLandBinding;
        if (viewGroupFloatingLandBinding != null) {
            if (CarbitMapSDK.INSTANCE.getGroupRadioEnable()) {
                Group joinedGroup = GroupUtil.INSTANCE.getJoinedGroup();
                if ((joinedGroup == null ? null : joinedGroup.getGroupRadioInfo()) != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            } else {
                z6 = false;
            }
            viewGroupFloatingLandBinding.setShowRadioInfo(Boolean.valueOf(z6));
        }
        Group joinedGroup2 = GroupUtil.INSTANCE.getJoinedGroup();
        if (joinedGroup2 == null || (groupRadioInfo = joinedGroup2.getGroupRadioInfo()) == null) {
            return;
        }
        ViewGroupFloatingLandBinding viewGroupFloatingLandBinding2 = this.viewGroupFloatingLandBinding;
        if (viewGroupFloatingLandBinding2 != null) {
            viewGroupFloatingLandBinding2.setRadioFrequency(getContext().getResources().getString(R.string.radio_frequency) + ':' + groupRadioInfo.getRadioFrequency() + "Mhz");
        }
        ViewGroupFloatingLandBinding viewGroupFloatingLandBinding3 = this.viewGroupFloatingLandBinding;
        if (viewGroupFloatingLandBinding3 == null) {
            return;
        }
        viewGroupFloatingLandBinding3.setColorCode(getContext().getResources().getString(R.string.radio_color_code) + ':' + groupRadioInfo.getColorCode());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GroupFloatingView(@NotNull Context context, @NotNull MapView mapView, long j7, boolean z6, boolean z7, boolean z8, @Nullable Function1<? super Boolean, Unit> function1) {
        super(context, null, null, 6, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(mapView, "mapView");
        this.mapView = mapView;
        this.groupId = j7;
        this.land = z6;
        this.inoperable = z7;
        this.isOffline = z8;
        this.showGroupInfoCallback = function1;
        inflate(z6 ? R.layout.view_group_floating_land : R.layout.view_group_floating);
        if (z6) {
            this.viewGroupFloatingLandBinding = (ViewGroupFloatingLandBinding) getMBinding();
        } else {
            this.viewGroupFloatingBinding = (ViewGroupFloatingBinding) getMBinding();
        }
        this.mapboxMap = mapView.getMapboxMap();
        initView();
        this.onMapClickCallback = new Function3<String, Feature, String, Boolean>() { // from class: com.carbit.map.sdk.ui.view.group.GroupFloatingView$onMapClickCallback$1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            @NotNull
            public final Boolean invoke(@NotNull String source, @NotNull Feature feature, @Nullable String str) {
                Intrinsics.j(source, "source");
                Intrinsics.j(feature, "feature");
                if (Intrinsics.e(source, MapExtensionsKt.MEMBER_SOURCE)) {
                    if (str != null) {
                        this.this$0.selectMemberDialog(Long.parseLong(str), feature.getStringProperty("nickName"));
                    }
                } else if (Intrinsics.e(source, MapExtensionsKt.DESTINATION_SOURCE)) {
                    this.this$0.selectGroupDestination();
                }
                return Boolean.TRUE;
            }
        };
    }
}
