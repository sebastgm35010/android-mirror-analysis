package com.carbit.map.sdk.utils;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.location.Location;
import com.blankj.utilcode.util.SPUtils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.group.GroupManager;
import com.carbit.group.bean.ErrorResponse;
import com.carbit.group.bean.Group;
import com.carbit.group.bean.GroupRadioInfo;
import com.carbit.group.bean.GroupUser;
import com.carbit.group.bean.WsConnParams;
import com.carbit.group.bean.http.LoginRequest;
import com.carbit.group.bean.http.LoginResponse;
import com.carbit.group.bean.http.LoginUser;
import com.carbit.group.bean.socket.GroupConnectResponse;
import com.carbit.group.callback.GlobalErrorCallback;
import com.carbit.group.callback.ResponseUiCallback;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.business.GroupObserver;
import com.carbit.map.sdk.db.controller.GroupHistoryController;
import com.carbit.map.sdk.entity.GroupMember;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.lxj.xpopup.impl.LoadingPopupView;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Point;
import com.mapbox.maps.plugin.locationcomponent.LocationConsumer;
import com.mapbox.maps.plugin.locationcomponent.LocationProvider;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0002\u00070\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u00102\u001a\u000203J\f\u00104\u001a\b\u0012\u0004\u0012\u00020605J-\u00107\u001a\u0002032%\b\u0002\u00108\u001a\u001f\u0012\u0013\u0012\u00110:¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(=\u0012\u0004\u0012\u000203\u0018\u000109Jf\u0010>\u001a\u0002032\u0006\u0010?\u001a\u00020\u00142\u0006\u0010@\u001a\u00020A2'\b\u0002\u0010B\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(C\u0012\u0004\u0012\u000203\u0018\u0001092%\b\u0002\u0010D\u001a\u001f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(?\u0012\u0004\u0012\u000203\u0018\u000109J\u0006\u0010E\u001a\u000203J\u0006\u0010F\u001a\u00020GJ:\u0010H\u001a\u0002032\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u00042\b\u0010L\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010MJ\u0006\u0010N\u001a\u000203J\u0006\u0010O\u001a\u000203J\u000e\u0010P\u001a\u0002032\u0006\u0010Q\u001a\u00020RR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR0\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR(\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\t\u001a\u0004\u0018\u00010\u0014@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R(\u0010#\u001a\u0004\u0018\u00010\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R \u0010(\u001a\b\u0012\u0004\u0012\u00020)0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u000e\"\u0004\b+\u0010\u0010R\u001a\u0010,\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010 \"\u0004\b.\u0010\"R\u0010\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0004\n\u0002\u00101¨\u0006S"}, d2 = {"Lcom/carbit/map/sdk/utils/GroupUtil;", "", "()V", GroupUtil.LAST_ACCOUNT_ID, "", "TAG", "groupLocationConsumer", "com/carbit/map/sdk/utils/GroupUtil$groupLocationConsumer$1", "Lcom/carbit/map/sdk/utils/GroupUtil$groupLocationConsumer$1;", EasyDriveProp.VALUE, "", "Lcom/carbit/map/sdk/entity/GroupMember;", "groupMembers", "getGroupMembers", "()Ljava/util/List;", "setGroupMembers", "(Ljava/util/List;)V", "groupObservers", "Lcom/carbit/map/sdk/business/GroupObserver;", "getGroupObservers", "Lcom/carbit/group/bean/Group;", "joinedGroup", "getJoinedGroup", "()Lcom/carbit/group/bean/Group;", "setJoinedGroup", "(Lcom/carbit/group/bean/Group;)V", "mapLoadedAvatar", "getMapLoadedAvatar", "setMapLoadedAvatar", "reportLocationTime", "", "getReportLocationTime", "()J", "setReportLocationTime", "(J)V", "selectedMember", "getSelectedMember", "()Lcom/carbit/map/sdk/entity/GroupMember;", "setSelectedMember", "(Lcom/carbit/map/sdk/entity/GroupMember;)V", "selectedMemberRoute", "Lcom/mapbox/geojson/Point;", "getSelectedMemberRoute", "setSelectedMemberRoute", "userId", "getUserId", "setUserId", "wsCallback", "com/carbit/map/sdk/utils/GroupUtil$wsCallback$1", "Lcom/carbit/map/sdk/utils/GroupUtil$wsCallback$1;", "exitGroup", "", "getMemberFeatures", "", "Lcom/mapbox/geojson/Feature;", "getUserSetting", "doNext", "Lkotlin/Function1;", "Lcom/carbit/group/bean/GroupUser;", "Lkotlin/ParameterName;", "name", "groupUser", "groupConnect", "group", "wsConnParams", "Lcom/carbit/group/bean/WsConnParams;", "onFailure", CrashHianalyticsData.MESSAGE, "onSuccess", "init", "isConnected", "", HttpConstants.LOGIN, "context", "Landroid/content/Context;", "id", HttpConstants.AVATAR, "Lkotlin/Function0;", "memberSort", "onDestroy", "setLocation", EasyDriveProp.LOC, "Landroid/location/Location;", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupUtil {

    @NotNull
    public static final String LAST_ACCOUNT_ID = "LAST_ACCOUNT_ID";

    @NotNull
    private static final String TAG = "GroupUtil";

    @Nullable
    private static Group joinedGroup;
    private static long reportLocationTime;

    @Nullable
    private static GroupMember selectedMember;
    private static long userId;

    @NotNull
    public static final GroupUtil INSTANCE = new GroupUtil();

    @NotNull
    private static List<GroupMember> groupMembers = new ArrayList();

    @NotNull
    private static List<String> mapLoadedAvatar = new ArrayList();

    @NotNull
    private static List<Point> selectedMemberRoute = new ArrayList();

    @NotNull
    private static final List<GroupObserver> groupObservers = new ArrayList();

    @NotNull
    private static final GroupUtil$groupLocationConsumer$1 groupLocationConsumer = new LocationConsumer() { // from class: com.carbit.map.sdk.utils.GroupUtil$groupLocationConsumer$1
        @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
        public void onBearingUpdated(@NotNull double[] bearing, @Nullable Function1<? super ValueAnimator, Unit> options) {
            Intrinsics.j(bearing, "bearing");
        }

        @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
        public void onLocationUpdated(@NotNull Point[] location, @Nullable Function1<? super ValueAnimator, Unit> options) {
            Location location2;
            Intrinsics.j(location, "location");
            CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
            carbitMapSDK.setLocationPoint((Point) ArraysKt___ArraysKt.c0(location));
            if (carbitMapSDK.getGroupEnable()) {
                GroupUtil groupUtil = GroupUtil.INSTANCE;
                if (!groupUtil.isConnected() || (location2 = carbitMapSDK.getLocation()) == null) {
                    return;
                }
                groupUtil.setLocation(location2);
            }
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

    @NotNull
    private static final GroupUtil$wsCallback$1 wsCallback = new GroupUtil$wsCallback$1();

    private GroupUtil() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void getUserSetting$default(GroupUtil groupUtil, Function1 function1, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            function1 = null;
        }
        groupUtil.getUserSetting(function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void groupConnect$default(GroupUtil groupUtil, Group group, WsConnParams wsConnParams, Function1 function1, Function1 function2, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            function1 = null;
        }
        if ((i7 & 8) != 0) {
            function2 = null;
        }
        groupUtil.groupConnect(group, wsConnParams, function1, function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void login$default(GroupUtil groupUtil, Context context, String str, String str2, String str3, Function0 function0, int i7, Object obj) {
        if ((i7 & 16) != 0) {
            function0 = null;
        }
        groupUtil.login(context, str, str2, str3, function0);
    }

    public final void exitGroup() {
        GroupManager.INSTANCE.groupDisconnect();
        setJoinedGroup(null);
        groupMembers.clear();
        Function1<List<GroupMember>, Unit> groupMemberCallback = CarbitMapSDK.INSTANCE.getGroupMemberCallback();
        if (groupMemberCallback != null) {
            groupMemberCallback.invoke(null);
        }
        setSelectedMember(null);
        EventBus.getDefault().post(new MessageEvent(MessageType.HIDE_GROUP_MEMBER).put(true));
    }

    @NotNull
    public final List<GroupMember> getGroupMembers() {
        return groupMembers;
    }

    @NotNull
    public final List<GroupObserver> getGroupObservers() {
        return groupObservers;
    }

    @Nullable
    public final Group getJoinedGroup() {
        return joinedGroup;
    }

    @NotNull
    public final List<String> getMapLoadedAvatar() {
        return mapLoadedAvatar;
    }

    @NotNull
    public final List<Feature> getMemberFeatures() {
        List<GroupMember> list = groupMembers;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((GroupMember) obj).getUserId() != INSTANCE.getUserId()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Feature feature = ((GroupMember) it.next()).getFeature();
            if (feature != null) {
                arrayList2.add(feature);
            }
        }
        return arrayList2;
    }

    public final long getReportLocationTime() {
        return reportLocationTime;
    }

    @Nullable
    public final GroupMember getSelectedMember() {
        return selectedMember;
    }

    @NotNull
    public final List<Point> getSelectedMemberRoute() {
        return selectedMemberRoute;
    }

    public final long getUserId() {
        return userId;
    }

    public final void getUserSetting(@Nullable final Function1<? super GroupUser, Unit> doNext) {
        GroupManager.INSTANCE.getUserSetting(new ResponseUiCallback<GroupUser>() { // from class: com.carbit.map.sdk.utils.GroupUtil.getUserSetting.1
            @Override // com.carbit.group.callback.ResponseCallback
            public void onFailure(@NotNull ErrorResponse error) {
                Intrinsics.j(error, "error");
            }

            @Override // com.carbit.group.callback.ResponseCallback
            public void onResponse(@Nullable GroupUser response) {
                Function1<GroupUser, Unit> function1;
                if (response == null || (function1 = doNext) == null) {
                    return;
                }
                function1.invoke(response);
            }
        });
    }

    public final void groupConnect(@NotNull final Group group, @NotNull WsConnParams wsConnParams, @Nullable final Function1<? super String, Unit> onFailure, @Nullable final Function1<? super Group, Unit> onSuccess) {
        Intrinsics.j(group, "group");
        Intrinsics.j(wsConnParams, "wsConnParams");
        wsCallback.setGroup(group);
        GroupManager.INSTANCE.groupConnect(group.getRoomId(), wsConnParams, new ResponseUiCallback<GroupConnectResponse>() { // from class: com.carbit.map.sdk.utils.GroupUtil.groupConnect.1
            @Override // com.carbit.group.callback.ResponseCallback
            public void onFailure(@NotNull ErrorResponse error) {
                Intrinsics.j(error, "error");
                L.d(GroupUtil.TAG, Intrinsics.s("groupConnect() -> onFailure:", error));
                Function1<String, Unit> function1 = onFailure;
                if (function1 == null) {
                    return;
                }
                function1.invoke(error.getMessage());
            }

            @Override // com.carbit.group.callback.ResponseCallback
            public void onResponse(@Nullable GroupConnectResponse response) {
                Function2<Double, Integer, Unit> radioSettingCallback;
                Function1<Group, Unit> function1 = onSuccess;
                if (function1 != null) {
                    function1.invoke(group);
                }
                L.d(GroupUtil.TAG, Intrinsics.s("groupConnect() -> onResponse:", response));
                GroupUtil groupUtil = GroupUtil.INSTANCE;
                groupUtil.setJoinedGroup(group);
                GroupHistoryController.INSTANCE.add(group);
                EventBus.getDefault().post(new MessageEvent(MessageType.SHOW_GROUP_MEMBER).put(group.getRoomId()));
                CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
                Location location = carbitMapSDK.getLocation();
                if (location != null) {
                    GroupManager.INSTANCE.reportLocation(location);
                }
                LocationProvider locationProvider = carbitMapSDK.getLocationProvider();
                if (locationProvider != null) {
                    locationProvider.registerLocationConsumer(GroupUtil.groupLocationConsumer);
                }
                GroupRadioInfo groupRadioInfo = group.getGroupRadioInfo();
                if (groupRadioInfo != null && (radioSettingCallback = carbitMapSDK.getRadioSettingCallback()) != null) {
                    radioSettingCallback.invoke(Double.valueOf(groupRadioInfo.getRadioFrequency()), Integer.valueOf(groupRadioInfo.getColorCode()));
                }
                Iterator<T> it = groupUtil.getGroupObservers().iterator();
                while (it.hasNext()) {
                    ((GroupObserver) it.next()).onGroupInfoChanged();
                }
            }
        });
    }

    public final void init() {
        GroupManager groupManager = GroupManager.INSTANCE;
        groupManager.setGlobalErrorCallback(new GlobalErrorCallback() { // from class: com.carbit.map.sdk.utils.GroupUtil.init.1
            @Override // com.carbit.group.callback.GlobalErrorCallback
            public void onGlobalError(@NotNull ErrorResponse error) {
                Intrinsics.j(error, "error");
                if (error.getCode() == 1015) {
                    GroupUtil groupUtil = GroupUtil.INSTANCE;
                    groupUtil.setUserId(0L);
                    groupUtil.setJoinedGroup(null);
                    groupUtil.getGroupMembers().clear();
                    Function1<List<GroupMember>, Unit> groupMemberCallback = CarbitMapSDK.INSTANCE.getGroupMemberCallback();
                    if (groupMemberCallback != null) {
                        groupMemberCallback.invoke(null);
                    }
                    GroupManager groupManager2 = GroupManager.INSTANCE;
                    groupManager2.setLoginResponse(null);
                    groupManager2.groupDisconnect();
                    EventBus.getDefault().post(new MessageEvent(MessageType.GROUP_TOKEN_INVALID));
                }
            }
        });
        groupManager.setListenCallback(wsCallback);
    }

    public final boolean isConnected() {
        return GroupManager.INSTANCE.isGroupConnected();
    }

    public final void login(@NotNull final Context context, @NotNull final String id, @NotNull String name, @Nullable String avatar, @Nullable final Function0<Unit> doNext) {
        Intrinsics.j(context, "context");
        Intrinsics.j(id, "id");
        Intrinsics.j(name, "name");
        final LoadingPopupView loadingPopupViewShowLoadingDialog$default = XPopupUtil.showLoadingDialog$default(XPopupUtil.INSTANCE, null, 1, null);
        GroupManager groupManager = GroupManager.INSTANCE;
        if (avatar == null) {
            avatar = "";
        }
        groupManager.login(new LoginRequest(new LoginUser(id, name, avatar), name), new ResponseUiCallback<LoginResponse>() { // from class: com.carbit.map.sdk.utils.GroupUtil.login.1
            @Override // com.carbit.group.callback.ResponseCallback
            public void onFailure(@NotNull ErrorResponse error) {
                Intrinsics.j(error, "error");
                XPopupUtil.INSTANCE.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
            }

            @Override // com.carbit.group.callback.ResponseCallback
            public void onResponse(@Nullable LoginResponse response) {
                if (response == null) {
                    return;
                }
                LoadingPopupView loadingPopupView = loadingPopupViewShowLoadingDialog$default;
                String str = id;
                Context context2 = context;
                Function0<Unit> function0 = doNext;
                XPopupUtil.INSTANCE.dismissLoadingDialog(loadingPopupView);
                SPUtils.getInstance().put(GroupUtil.LAST_ACCOUNT_ID, str);
                GroupUtil.INSTANCE.setUserId(response.getUser().getUserId());
                GroupAvatarUtil.INSTANCE.getBitmap(context2, response.getUser().getAvatar(), new Function2<String, Bitmap, Unit>() { // from class: com.carbit.map.sdk.utils.GroupUtil$login$1$onResponse$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((String) obj, (Bitmap) obj2);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull String avatar2, @Nullable Bitmap bitmap) {
                        Intrinsics.j(avatar2, "avatar");
                        L.d("GroupUtil", Intrinsics.s("bitmap: ", bitmap));
                    }
                });
                GroupManager.INSTANCE.setLoginResponse(response);
                if (function0 == null) {
                    return;
                }
                function0.invoke();
            }
        });
    }

    public final void memberSort() {
        List<GroupMember> list = groupMembers;
        if (list.size() > 1) {
            j.z(list, new Comparator() { // from class: com.carbit.map.sdk.utils.GroupUtil$memberSort$$inlined$sortByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t6, T t7) {
                    long userId2 = ((GroupMember) t7).getUserId();
                    GroupUtil groupUtil = GroupUtil.INSTANCE;
                    return kotlin.comparisons.b.d(Boolean.valueOf(userId2 == groupUtil.getUserId()), Boolean.valueOf(((GroupMember) t6).getUserId() == groupUtil.getUserId()));
                }
            });
        }
    }

    public final void onDestroy() {
        GroupManager.INSTANCE.groupDisconnect();
        setJoinedGroup(null);
    }

    public final void setGroupMembers(@NotNull List<GroupMember> value) {
        Intrinsics.j(value, "value");
        if (value.size() > 1) {
            j.z(value, new Comparator() { // from class: com.carbit.map.sdk.utils.GroupUtil$special$$inlined$sortByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t6, T t7) {
                    long userId2 = ((GroupMember) t7).getUserId();
                    GroupUtil groupUtil = GroupUtil.INSTANCE;
                    return kotlin.comparisons.b.d(Boolean.valueOf(userId2 == groupUtil.getUserId()), Boolean.valueOf(((GroupMember) t6).getUserId() == groupUtil.getUserId()));
                }
            });
        }
        groupMembers = value;
    }

    public final void setJoinedGroup(@Nullable Group group) {
        Function1<String, Unit> groupInfoCallback = CarbitMapSDK.INSTANCE.getGroupInfoCallback();
        if (groupInfoCallback != null) {
            groupInfoCallback.invoke(group == null ? null : Long.valueOf(group.getRoomId()).toString());
        }
        joinedGroup = group;
    }

    public final void setLocation(@NotNull Location location) {
        Intrinsics.j(location, "location");
        if (new Date().getTime() - reportLocationTime < 1000) {
            return;
        }
        reportLocationTime = new Date().getTime();
        GroupManager.INSTANCE.reportLocation(location);
    }

    public final void setMapLoadedAvatar(@NotNull List<String> list) {
        Intrinsics.j(list, "<set-?>");
        mapLoadedAvatar = list;
    }

    public final void setReportLocationTime(long j7) {
        reportLocationTime = j7;
    }

    public final void setSelectedMember(@Nullable GroupMember groupMember) {
        if (groupMember == null) {
            selectedMemberRoute.clear();
        }
        Long lValueOf = groupMember == null ? null : Long.valueOf(groupMember.getUserId());
        GroupMember groupMember2 = selectedMember;
        if (!Intrinsics.e(lValueOf, groupMember2 != null ? Long.valueOf(groupMember2.getUserId()) : null)) {
            selectedMemberRoute.clear();
        }
        Iterator<T> it = groupObservers.iterator();
        while (it.hasNext()) {
            ((GroupObserver) it.next()).onSelectedMemberChanged(groupMember);
        }
        selectedMember = groupMember;
    }

    public final void setSelectedMemberRoute(@NotNull List<Point> list) {
        Intrinsics.j(list, "<set-?>");
        selectedMemberRoute = list;
    }

    public final void setUserId(long j7) {
        userId = j7;
    }
}
