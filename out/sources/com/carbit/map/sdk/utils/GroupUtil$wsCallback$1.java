package com.carbit.map.sdk.utils;

import android.location.Location;
import com.blankj.utilcode.util.NetworkUtils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.group.GroupManager;
import com.carbit.group.bean.ErrorResponse;
import com.carbit.group.bean.Group;
import com.carbit.group.bean.GroupRadioInfo;
import com.carbit.group.bean.http.GroupJoinResponse;
import com.carbit.group.bean.socket.bcst.GroupDestinationChangedBcst;
import com.carbit.group.bean.socket.bcst.GroupNameChangedBcst;
import com.carbit.group.bean.socket.bcst.GroupParamsChangedBcst;
import com.carbit.group.bean.socket.bcst.GroupPasswordChangedBcst;
import com.carbit.group.bean.socket.bcst.MemberSettingChangedBcst;
import com.carbit.group.bean.socket.bcst.MemberStatusBcst;
import com.carbit.group.bean.socket.bcst.ReportLocationBcst;
import com.carbit.group.bean.socket.ntf.DisconnectNtf;
import com.carbit.group.callback.ListenerUiCallback;
import com.carbit.group.callback.ResponseUiCallback;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.business.GroupObserver;
import com.carbit.map.sdk.db.controller.GroupHistoryController;
import com.carbit.map.sdk.entity.GroupMember;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.mapbox.geojson.Point;
import com.mapbox.maps.plugin.locationcomponent.LocationProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000_\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001dH\u0016J\u0010\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020%H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006&"}, d2 = {"com/carbit/map/sdk/utils/GroupUtil$wsCallback$1", "Lcom/carbit/group/callback/ListenerUiCallback;", "group", "Lcom/carbit/group/bean/Group;", "getGroup", "()Lcom/carbit/group/bean/Group;", "setGroup", "(Lcom/carbit/group/bean/Group;)V", "onDisconnectNtf", "", "disconnectNtf", "Lcom/carbit/group/bean/socket/ntf/DisconnectNtf;", "onGroupDestinationChangedBcst", "groupDestinationChanged", "Lcom/carbit/group/bean/socket/bcst/GroupDestinationChangedBcst;", "onGroupDisconnect", "reason", "", "onGroupNameChangedBcst", "groupNameChanged", "Lcom/carbit/group/bean/socket/bcst/GroupNameChangedBcst;", "onGroupParamsChangedBcst", "groupParamsChangedBcst", "Lcom/carbit/group/bean/socket/bcst/GroupParamsChangedBcst;", "onGroupPasswordChangedBcst", "groupPasswordChangedBcst", "Lcom/carbit/group/bean/socket/bcst/GroupPasswordChangedBcst;", "onMemberJoinedBcst", "memberJoined", "Lcom/carbit/group/bean/socket/bcst/MemberStatusBcst;", "onMemberLeftBcst", "memberLeft", "onMemberReportLocationBcst", "memberReportLocation", "Lcom/carbit/group/bean/socket/bcst/MemberReportLocationBcst;", "onMemberSettingChangedBcst", "memberSettingChanged", "Lcom/carbit/group/bean/socket/bcst/MemberSettingChangedBcst;", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupUtil$wsCallback$1 extends ListenerUiCallback {
    public Group group;

    GroupUtil$wsCallback$1() {
    }

    @NotNull
    public final Group getGroup() {
        Group group = this.group;
        if (group != null) {
            return group;
        }
        Intrinsics.B("group");
        return null;
    }

    @Override // com.carbit.group.callback.ListenCallback
    public void onDisconnectNtf(@NotNull DisconnectNtf disconnectNtf) {
        Intrinsics.j(disconnectNtf, "disconnectNtf");
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        LocationProvider locationProvider = carbitMapSDK.getLocationProvider();
        if (locationProvider != null) {
            locationProvider.unRegisterLocationConsumer(GroupUtil.groupLocationConsumer);
        }
        GroupUtil groupUtil = GroupUtil.INSTANCE;
        groupUtil.getGroupMembers().clear();
        Function1<List<GroupMember>, Unit> groupMemberCallback = carbitMapSDK.getGroupMemberCallback();
        if (groupMemberCallback != null) {
            groupMemberCallback.invoke(groupUtil.getGroupMembers());
        }
        groupUtil.setSelectedMember(null);
        EventBus.getDefault().post(new MessageEvent(MessageType.GROUP_TOKEN_INVALID));
        GroupManager.INSTANCE.setLoginResponse(null);
        carbitMapSDK.setLoginUserInfo(null);
    }

    @Override // com.carbit.group.callback.ListenCallback
    public void onGroupDestinationChangedBcst(@NotNull GroupDestinationChangedBcst groupDestinationChanged) {
        Intrinsics.j(groupDestinationChanged, "groupDestinationChanged");
        L.d("GroupUtil", Intrinsics.s("onGroupDestinationChangedBcst:", groupDestinationChanged));
        getGroup().setDestination(groupDestinationChanged.getDest());
        GroupUtil groupUtil = GroupUtil.INSTANCE;
        Group joinedGroup = groupUtil.getJoinedGroup();
        if (joinedGroup != null) {
            joinedGroup.setDestination(groupDestinationChanged.getDest());
        }
        Iterator<T> it = groupUtil.getGroupObservers().iterator();
        while (it.hasNext()) {
            ((GroupObserver) it.next()).onGroupInfoChanged();
        }
    }

    @Override // com.carbit.group.callback.ListenCallback
    public void onGroupDisconnect(@Nullable String reason) {
        L.d("GroupUtil", Intrinsics.s("onGroupDisconnect:", reason));
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        LocationProvider locationProvider = carbitMapSDK.getLocationProvider();
        if (locationProvider != null) {
            locationProvider.unRegisterLocationConsumer(GroupUtil.groupLocationConsumer);
        }
        GroupUtil groupUtil = GroupUtil.INSTANCE;
        groupUtil.getGroupMembers().clear();
        Function1<List<GroupMember>, Unit> groupMemberCallback = carbitMapSDK.getGroupMemberCallback();
        if (groupMemberCallback != null) {
            groupMemberCallback.invoke(null);
        }
        groupUtil.setSelectedMember(null);
        EventBus.getDefault().post(new MessageEvent(MessageType.HIDE_GROUP_MEMBER).put(false));
        if (groupUtil.getJoinedGroup() == null || !NetworkUtils.isConnected()) {
            groupUtil.exitGroup();
            return;
        }
        GroupManager groupManager = GroupManager.INSTANCE;
        Group joinedGroup = groupUtil.getJoinedGroup();
        Intrinsics.g(joinedGroup);
        long roomId = joinedGroup.getRoomId();
        Group joinedGroup2 = groupUtil.getJoinedGroup();
        Intrinsics.g(joinedGroup2);
        groupManager.groupJoin(roomId, joinedGroup2.getJoinPasswd(), new ResponseUiCallback<GroupJoinResponse>() { // from class: com.carbit.map.sdk.utils.GroupUtil$wsCallback$1$onGroupDisconnect$1
            @Override // com.carbit.group.callback.ResponseCallback
            public void onFailure(@NotNull ErrorResponse error) {
                Intrinsics.j(error, "error");
                String message = error.getMessage();
                if (message != null) {
                    XPopupUtil.showToast$default(XPopupUtil.INSTANCE, message, 0L, 2, null);
                }
                GroupUtil.INSTANCE.exitGroup();
            }

            @Override // com.carbit.group.callback.ResponseCallback
            public void onResponse(@Nullable GroupJoinResponse response) {
                if (response == null) {
                    return;
                }
                Group room = response.getRoom();
                GroupUtil groupUtil2 = GroupUtil.INSTANCE;
                Group joinedGroup3 = groupUtil2.getJoinedGroup();
                Intrinsics.g(joinedGroup3);
                room.setJoinType(joinedGroup3.getJoinType());
                Group room2 = response.getRoom();
                Group joinedGroup4 = groupUtil2.getJoinedGroup();
                Intrinsics.g(joinedGroup4);
                room2.setJoinPasswd(joinedGroup4.getJoinPasswd());
                GroupUtil.groupConnect$default(groupUtil2, response.getRoom(), response.getWsConnParams(), null, null, 12, null);
            }
        });
    }

    @Override // com.carbit.group.callback.ListenCallback
    public void onGroupNameChangedBcst(@NotNull GroupNameChangedBcst groupNameChanged) {
        Intrinsics.j(groupNameChanged, "groupNameChanged");
        L.d("GroupUtil", Intrinsics.s("onGroupNameChangedBcst:", groupNameChanged));
        GroupHistoryController.INSTANCE.updateName(groupNameChanged.getRoomId(), groupNameChanged.getName());
        getGroup().setName(groupNameChanged.getName());
        GroupUtil groupUtil = GroupUtil.INSTANCE;
        Group joinedGroup = groupUtil.getJoinedGroup();
        if (joinedGroup != null) {
            joinedGroup.setName(groupNameChanged.getName());
        }
        Iterator<T> it = groupUtil.getGroupObservers().iterator();
        while (it.hasNext()) {
            ((GroupObserver) it.next()).onGroupInfoChanged();
        }
    }

    @Override // com.carbit.group.callback.ListenCallback
    public void onGroupParamsChangedBcst(@NotNull GroupParamsChangedBcst groupParamsChangedBcst) {
        Function2<Double, Integer, Unit> radioSettingCallback;
        Intrinsics.j(groupParamsChangedBcst, "groupParamsChangedBcst");
        L.d("GroupUtil", Intrinsics.s("onGroupParamsChangedBcst:", groupParamsChangedBcst));
        GroupUtil groupUtil = GroupUtil.INSTANCE;
        Group joinedGroup = groupUtil.getJoinedGroup();
        if (joinedGroup != null) {
            joinedGroup.setParams(groupParamsChangedBcst.getParams());
            GroupRadioInfo groupRadioInfo = joinedGroup.getGroupRadioInfo();
            if (groupRadioInfo != null && (radioSettingCallback = CarbitMapSDK.INSTANCE.getRadioSettingCallback()) != null) {
                radioSettingCallback.invoke(Double.valueOf(groupRadioInfo.getRadioFrequency()), Integer.valueOf(groupRadioInfo.getColorCode()));
            }
        }
        Iterator<T> it = groupUtil.getGroupObservers().iterator();
        while (it.hasNext()) {
            ((GroupObserver) it.next()).onGroupParamsChanged();
        }
    }

    @Override // com.carbit.group.callback.ListenCallback
    public void onGroupPasswordChangedBcst(@NotNull GroupPasswordChangedBcst groupPasswordChangedBcst) {
        Intrinsics.j(groupPasswordChangedBcst, "groupPasswordChangedBcst");
        L.d("GroupUtil", Intrinsics.s("onGroupPasswordChangedBcst:", groupPasswordChangedBcst));
        GroupHistoryController.INSTANCE.updatePassword(groupPasswordChangedBcst.getRoomId(), groupPasswordChangedBcst.getJoinType(), groupPasswordChangedBcst.getJoinPasswd());
        getGroup().setJoinType(groupPasswordChangedBcst.getJoinType());
        getGroup().setJoinPasswd(groupPasswordChangedBcst.getJoinPasswd());
        Group joinedGroup = GroupUtil.INSTANCE.getJoinedGroup();
        if (joinedGroup == null) {
            return;
        }
        joinedGroup.setJoinType(groupPasswordChangedBcst.getJoinType());
        joinedGroup.setJoinPasswd(groupPasswordChangedBcst.getJoinPasswd());
    }

    @Override // com.carbit.group.callback.ListenCallback
    public void onMemberJoinedBcst(@NotNull MemberStatusBcst memberJoined) {
        Intrinsics.j(memberJoined, "memberJoined");
        L.d("GroupUtil", Intrinsics.s("onMemberJoinedBcst:", memberJoined));
        List<GroupMember> groupMembers = GroupUtil.INSTANCE.getGroupMembers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : groupMembers) {
            if (((GroupMember) obj).getUserId() == memberJoined.getGroupUser().getUserId()) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            return;
        }
        GroupUtil groupUtil = GroupUtil.INSTANCE;
        groupUtil.getGroupMembers().add(new GroupMember(memberJoined.getGroupUser()));
        Function1<List<GroupMember>, Unit> groupMemberCallback = CarbitMapSDK.INSTANCE.getGroupMemberCallback();
        if (groupMemberCallback != null) {
            groupMemberCallback.invoke(groupUtil.getGroupMembers());
        }
        Iterator<T> it = groupUtil.getGroupObservers().iterator();
        while (it.hasNext()) {
            ((GroupObserver) it.next()).onMembersChanged(null, false);
        }
    }

    @Override // com.carbit.group.callback.ListenCallback
    public void onMemberLeftBcst(@NotNull MemberStatusBcst memberLeft) {
        Intrinsics.j(memberLeft, "memberLeft");
        L.d("GroupUtil", Intrinsics.s("onMemberLeftBcst:", memberLeft));
        long userId = memberLeft.getGroupUser().getUserId();
        GroupUtil groupUtil = GroupUtil.INSTANCE;
        GroupMember selectedMember = groupUtil.getSelectedMember();
        if (selectedMember != null && userId == selectedMember.getUserId()) {
            groupUtil.setSelectedMember(null);
        }
        int i7 = -1;
        int i8 = 0;
        for (Object obj : groupUtil.getGroupMembers()) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                kotlin.collections.f.u();
            }
            if (userId == ((GroupMember) obj).getUserId()) {
                i7 = i8;
            }
            i8 = i9;
        }
        if (i7 >= 0) {
            GroupUtil groupUtil2 = GroupUtil.INSTANCE;
            groupUtil2.getGroupMembers().remove(i7);
            Function1<List<GroupMember>, Unit> groupMemberCallback = CarbitMapSDK.INSTANCE.getGroupMemberCallback();
            if (groupMemberCallback != null) {
                groupMemberCallback.invoke(groupUtil2.getGroupMembers());
            }
            Iterator<T> it = groupUtil2.getGroupObservers().iterator();
            while (it.hasNext()) {
                ((GroupObserver) it.next()).onMembersChanged(null, false);
            }
        }
    }

    @Override // com.carbit.group.callback.ListenCallback
    public void onMemberReportLocationBcst(@NotNull ReportLocationBcst memberReportLocation) {
        Intrinsics.j(memberReportLocation, "memberReportLocation");
        L.d("GroupUtil", Intrinsics.s("onMemberReportLocationBcst:", memberReportLocation));
        List<GroupMember> groupMembers = GroupUtil.INSTANCE.getGroupMembers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : groupMembers) {
            if (((GroupMember) obj).getUserId() == memberReportLocation.getUserId()) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            GroupMember groupMember = (GroupMember) CollectionsKt___CollectionsKt.g0(arrayList);
            boolean z6 = groupMember.getPoint() != null;
            Location location = memberReportLocation.getLocation();
            if (location == null) {
                return;
            }
            groupMember.setLocation(location);
            if (groupMember.getSelect()) {
                GroupUtil groupUtil = GroupUtil.INSTANCE;
                List<Point> selectedMemberRoute = groupUtil.getSelectedMemberRoute();
                Point point = groupMember.getPoint();
                Intrinsics.g(point);
                selectedMemberRoute.add(point);
                Iterator<T> it = groupUtil.getGroupObservers().iterator();
                while (it.hasNext()) {
                    ((GroupObserver) it.next()).onSelectedMemberLocationChanged(groupMember);
                }
            }
            Iterator<T> it2 = GroupUtil.INSTANCE.getGroupObservers().iterator();
            while (it2.hasNext()) {
                ((GroupObserver) it2.next()).onMembersChanged(Long.valueOf(((GroupMember) CollectionsKt___CollectionsKt.g0(arrayList)).getUserId()), z6);
            }
        }
    }

    @Override // com.carbit.group.callback.ListenCallback
    public void onMemberSettingChangedBcst(@NotNull MemberSettingChangedBcst memberSettingChanged) {
        Intrinsics.j(memberSettingChanged, "memberSettingChanged");
        L.d("GroupUtil", Intrinsics.s("onMemberSettingChangedBcst:", memberSettingChanged));
        for (GroupMember groupMember : GroupUtil.INSTANCE.getGroupMembers()) {
            if (groupMember.getUserId() == memberSettingChanged.getUserId()) {
                groupMember.setNickName(memberSettingChanged.getNickName());
                groupMember.setAvatar(memberSettingChanged.getAvatar());
                Iterator<T> it = GroupUtil.INSTANCE.getGroupObservers().iterator();
                while (it.hasNext()) {
                    ((GroupObserver) it.next()).onMembersChanged(Long.valueOf(groupMember.getUserId()), false);
                }
            }
        }
    }

    public final void setGroup(@NotNull Group group) {
        Intrinsics.j(group, "<set-?>");
        this.group = group;
    }
}
