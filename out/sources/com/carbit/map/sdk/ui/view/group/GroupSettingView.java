package com.carbit.map.sdk.ui.view.group;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.group.GroupManager;
import com.carbit.group.bean.ErrorResponse;
import com.carbit.group.bean.Group;
import com.carbit.group.bean.GroupDestination;
import com.carbit.group.bean.GroupRadioInfo;
import com.carbit.group.bean.JoinType;
import com.carbit.group.bean.http.GroupSetDestinationResponse;
import com.carbit.group.bean.http.GroupSetNameResponse;
import com.carbit.group.bean.http.GroupSetPasswordRequest;
import com.carbit.group.bean.http.GroupSetPasswordResponse;
import com.carbit.group.callback.ResponseUiCallback;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.CarbitMapSDKKt;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewGroupSettingBinding;
import com.carbit.map.sdk.db.controller.GroupHistoryController;
import com.carbit.map.sdk.entity.SearchResultItem;
import com.carbit.map.sdk.enums.InputType;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.ui.view.common.CommonInputView;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import com.carbit.map.sdk.utils.GroupUtil;
import com.carbit.map.sdk.utils.GroupUtilKt;
import com.carbit.map.sdk.utils.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.apache.ftpserver.ftplet.FtpReply;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\u0010\fJ\b\u0010\u0013\u001a\u00020\u000bH\u0002J\b\u0010\u0014\u001a\u00020\u000bH\u0016J\b\u0010\u0015\u001a\u00020\u000bH\u0002J\b\u0010\u0016\u001a\u00020\u000bH\u0014J\b\u0010\u0017\u001a\u00020\u000bH\u0014J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\b\u0010\u001b\u001a\u00020\u000bH\u0002J\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0012\u0010\u001f\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010!H\u0002J\u0012\u0010\"\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010!H\u0002R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006$"}, d2 = {"Lcom/carbit/map/sdk/ui/view/group/GroupSettingView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewGroupSettingBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "group", "Lcom/carbit/group/bean/Group;", "onExitCallback", "Lkotlin/Function0;", "", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/carbit/group/bean/Group;Lkotlin/jvm/functions/Function0;)V", "getGroup", "()Lcom/carbit/group/bean/Group;", "getOnExitCallback", "()Lkotlin/jvm/functions/Function0;", "setOnExitCallback", "(Lkotlin/jvm/functions/Function0;)V", "deleteDestination", "finish", "initView", "onAttachedToWindow", "onDetachedFromWindow", "onMessageEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/carbit/map/sdk/eventbus/MessageEvent;", "refreshGroupInfo", "setDestination", "item", "Lcom/carbit/map/sdk/entity/SearchResultItem;", "updateName", "name", "", "updatePassword", "password", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupSettingView extends CustomView<ViewGroupSettingBinding> {

    @NotNull
    private final Group group;

    @Nullable
    private Function0<Unit> onExitCallback;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MessageType.values().length];
            iArr[MessageType.SETTING_GROUP_DESTINATION_CANCEL.ordinal()] = 1;
            iArr[MessageType.SETTING_GROUP_DESTINATION_SCCUESS.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupSettingView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull Group group) {
        this(context, attributeSet, group, null, 8, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(group, "group");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteDestination() {
        GroupManager.INSTANCE.groupDeleteDestination(this.group.getRoomId(), new ResponseUiCallback<GroupSetDestinationResponse>() { // from class: com.carbit.map.sdk.ui.view.group.GroupSettingView.deleteDestination.1
            @Override // com.carbit.group.callback.ResponseCallback
            public void onFailure(@NotNull ErrorResponse error) {
                Intrinsics.j(error, "error");
                String message = error.getMessage();
                if (message == null) {
                    return;
                }
                XPopupUtil.showToast$default(XPopupUtil.INSTANCE, message, 0L, 2, null);
            }

            @Override // com.carbit.group.callback.ResponseCallback
            public void onResponse(@Nullable GroupSetDestinationResponse response) {
                GroupSettingView.this.getGroup().setDestination(null);
                GroupSettingView.this.refreshGroupInfo();
            }
        });
    }

    private final void initView() {
        getMBinding().setShowRadioInfo(Boolean.valueOf(CarbitMapSDK.INSTANCE.getGroupRadioEnable()));
        getMBinding().vGroupName.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupSettingView.m1609initView$lambda0(this.f2048b, view);
            }
        });
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(getMBinding().toolbar, 0);
        }
        getMBinding().vGroupPasscode.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupSettingView.m1610initView$lambda1(this.f2050b, view);
            }
        });
        getMBinding().vGroupDest.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupSettingView.m1611initView$lambda3(this.f2052b, view);
            }
        });
        getMBinding().ivDeleteDest.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupSettingView.m1612initView$lambda4(this.f2054b, view);
            }
        });
        getMBinding().vGroupRadioInfo.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupSettingView.m1613initView$lambda6(this.f2056b, view);
            }
        });
        getMBinding().btnDel.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupSettingView.m1614initView$lambda7(this.f2058b, view);
            }
        });
        post(new Runnable() { // from class: com.carbit.map.sdk.ui.view.group.u0
            @Override // java.lang.Runnable
            public final void run() {
                GroupSettingView.m1615initView$lambda8(this.f2060b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-0, reason: not valid java name */
    public static final void m1609initView$lambda0(final GroupSettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        if (carbitMapView == null) {
            return;
        }
        Context context = this$0.getContext();
        Intrinsics.i(context, "context");
        String string = this$0.getResources().getString(R.string.group_name);
        Intrinsics.i(string, "resources.getString(R.string.group_name)");
        CarbitMapView.startView$default(carbitMapView, new CommonInputView(context, null, string, null, this$0.getMBinding().getGroupName(), null, InputType.TEXT, 0, null, new Function1<String, Boolean>() { // from class: com.carbit.map.sdk.ui.view.group.GroupSettingView$initView$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable final String str) {
                final GroupSettingView groupSettingView = this.this$0;
                CarbitMapSDKKt.verifyNetWork$default(null, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupSettingView$initView$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1616invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1616invoke() {
                        groupSettingView.updateName(str);
                    }
                }, 3, null);
                return Boolean.TRUE;
            }
        }, FtpReply.REPLY_426_CONNECTION_CLOSED_TRANSFER_ABORTED, null), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-1, reason: not valid java name */
    public static final void m1610initView$lambda1(final GroupSettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        if (carbitMapView == null) {
            return;
        }
        Context context = this$0.getContext();
        Intrinsics.i(context, "context");
        String string = this$0.getResources().getString(R.string.group_passcode);
        Intrinsics.i(string, "resources.getString(R.string.group_passcode)");
        CarbitMapView.startView$default(carbitMapView, new GroupPassInputView(context, null, string, false, null, new Function1<String, Boolean>() { // from class: com.carbit.map.sdk.ui.view.group.GroupSettingView$initView$2$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable final String str) {
                final GroupSettingView groupSettingView = this.this$0;
                CarbitMapSDKKt.verifyNetWork$default(null, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupSettingView$initView$2$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1617invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1617invoke() {
                        groupSettingView.updatePassword(str);
                    }
                }, 3, null);
                return Boolean.TRUE;
            }
        }, 18, null), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-3, reason: not valid java name */
    public static final void m1611initView$lambda3(final GroupSettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        if (carbitMapView != null && carbitMapView.getIsNavigation()) {
            XPopupUtil.INSTANCE.showToast(R.string.group_destination_error);
        } else {
            CarbitMapSDKKt.verifyNavigationPermission(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupSettingView$initView$3$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1618invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1618invoke() {
                    this.this$0.setVisibility(8);
                    EventBus.getDefault().post(new MessageEvent(MessageType.SETTING_GROUP_DESTINATION_START));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-4, reason: not valid java name */
    public static final void m1612initView$lambda4(final GroupSettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        XPopupUtil.showConfirm$default(XPopupUtil.INSTANCE, null, this$0.getContext().getString(R.string.group_dest_delete_confirm), this$0.getContext().getString(R.string.delete), this$0.getContext().getString(R.string.mapbox_cancel), false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupSettingView$initView$4$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1619invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1619invoke() {
                final GroupSettingView groupSettingView = this.this$0;
                CarbitMapSDKKt.verifyNetWork$default(null, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupSettingView$initView$4$1.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1620invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1620invoke() {
                        groupSettingView.deleteDestination();
                    }
                }, 3, null);
            }
        }, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-6, reason: not valid java name */
    public static final void m1613initView$lambda6(GroupSettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        if (carbitMapView == null) {
            return;
        }
        Context context = this$0.getContext();
        Intrinsics.i(context, "context");
        CarbitMapView.startView$default(carbitMapView, new GroupRadioSettingView(context, null, this$0.getGroup(), 2, null), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-7, reason: not valid java name */
    public static final void m1614initView$lambda7(final GroupSettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        XPopupUtil.showConfirm$default(XPopupUtil.INSTANCE, null, this$0.getContext().getString(R.string.group_delete_confirm), this$0.getContext().getString(R.string.delete), this$0.getContext().getString(R.string.mapbox_cancel), false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupSettingView$initView$6$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1621invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1621invoke() {
                GroupHistoryController.INSTANCE.remove(this.this$0.getGroup());
                GroupUtil groupUtil = GroupUtil.INSTANCE;
                Group joinedGroup = groupUtil.getJoinedGroup();
                if (joinedGroup != null && Intrinsics.e(joinedGroup, this.this$0.getGroup())) {
                    groupUtil.exitGroup();
                }
                Function0<Unit> onExitCallback = this.this$0.getOnExitCallback();
                if (onExitCallback != null) {
                    onExitCallback.invoke();
                }
                this.this$0.finish();
            }
        }, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-8, reason: not valid java name */
    public static final void m1615initView$lambda8(GroupSettingView this$0) {
        Intrinsics.j(this$0, "this$0");
        TextView textView = this$0.getMBinding().btnDel;
        Intrinsics.i(textView, "mBinding.btnDel");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        ViewExtensionsKt.constrainPercentWidth(textView, (carbitMapView == null || carbitMapView.getLand()) ? 0.4f : 0.8f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshGroupInfo() {
        getMBinding().setGroupNum(String.valueOf(this.group.getRoomId()));
        getMBinding().setGroupName(this.group.getName());
        getMBinding().setPasscode(this.group.getJoinPasswd());
        getMBinding().setShowDelete(Boolean.valueOf(this.group.getDestination() != null));
        ViewGroupSettingBinding mBinding = getMBinding();
        GroupDestination destination = this.group.getDestination();
        mBinding.setGroupDestination(destination == null ? null : destination.getName());
        GroupRadioInfo groupRadioInfo = this.group.getGroupRadioInfo();
        if (groupRadioInfo == null) {
            return;
        }
        getMBinding().setRadioInfo(getContext().getResources().getString(R.string.radio_frequency) + ':' + groupRadioInfo.getRadioFrequency() + "Mhz," + getContext().getResources().getString(R.string.radio_color_code) + ':' + groupRadioInfo.getColorCode());
    }

    private final void setDestination(SearchResultItem item) {
        if (item.getCoordinate() == null) {
            return;
        }
        final GroupDestination groupDestination = GroupUtilKt.toGroupDestination(item);
        GroupManager.INSTANCE.groupEditDestination(this.group.getRoomId(), groupDestination, new ResponseUiCallback<GroupSetDestinationResponse>() { // from class: com.carbit.map.sdk.ui.view.group.GroupSettingView.setDestination.1
            @Override // com.carbit.group.callback.ResponseCallback
            public void onFailure(@NotNull ErrorResponse error) {
                Intrinsics.j(error, "error");
                String message = error.getMessage();
                if (message == null) {
                    return;
                }
                XPopupUtil.showToast$default(XPopupUtil.INSTANCE, message, 0L, 2, null);
            }

            @Override // com.carbit.group.callback.ResponseCallback
            public void onResponse(@Nullable GroupSetDestinationResponse response) {
                GroupSettingView.this.getGroup().setDestination(groupDestination);
                GroupSettingView.this.refreshGroupInfo();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateName(final String name) {
        if (name == null || name.length() == 0) {
            return;
        }
        GroupManager.INSTANCE.groupSetName(this.group.getRoomId(), name, new ResponseUiCallback<GroupSetNameResponse>() { // from class: com.carbit.map.sdk.ui.view.group.GroupSettingView.updateName.1
            @Override // com.carbit.group.callback.ResponseCallback
            public void onFailure(@NotNull ErrorResponse error) {
                Intrinsics.j(error, "error");
                String message = error.getMessage();
                if (message == null) {
                    return;
                }
                XPopupUtil.showToast$default(XPopupUtil.INSTANCE, message, 0L, 2, null);
            }

            @Override // com.carbit.group.callback.ResponseCallback
            public void onResponse(@Nullable GroupSetNameResponse response) {
                GroupSettingView.this.getGroup().setName(name);
                GroupSettingView.this.refreshGroupInfo();
                GroupHistoryController.INSTANCE.updateName(GroupSettingView.this.getGroup().getRoomId(), GroupSettingView.this.getGroup().getName());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePassword(String password) {
        final GroupSetPasswordRequest groupSetPasswordRequest = (password == null || password.length() == 0) ? new GroupSetPasswordRequest(JoinType.ALLIN, "") : new GroupSetPasswordRequest(JoinType.NEEDPASSWD, password);
        GroupManager.INSTANCE.groupSetPassword(this.group.getRoomId(), groupSetPasswordRequest, new ResponseUiCallback<GroupSetPasswordResponse>() { // from class: com.carbit.map.sdk.ui.view.group.GroupSettingView.updatePassword.1
            @Override // com.carbit.group.callback.ResponseCallback
            public void onFailure(@NotNull ErrorResponse error) {
                Intrinsics.j(error, "error");
                String message = error.getMessage();
                if (message == null) {
                    return;
                }
                XPopupUtil.showToast$default(XPopupUtil.INSTANCE, message, 0L, 2, null);
            }

            @Override // com.carbit.group.callback.ResponseCallback
            public void onResponse(@Nullable GroupSetPasswordResponse response) {
                GroupSettingView.this.getGroup().setJoinType(groupSetPasswordRequest.getJoinType());
                GroupSettingView.this.getGroup().setJoinPasswd(groupSetPasswordRequest.getJoinPasswd());
                GroupSettingView.this.refreshGroupInfo();
                GroupHistoryController.INSTANCE.updatePassword(GroupSettingView.this.getGroup().getRoomId(), GroupSettingView.this.getGroup().getJoinType(), GroupSettingView.this.getGroup().getJoinPasswd());
            }
        });
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void finish() {
        Function0<Unit> function0 = this.onExitCallback;
        if (function0 != null) {
            function0.invoke();
        }
        super.finish();
    }

    @NotNull
    public final Group getGroup() {
        return this.group;
    }

    @Nullable
    public final Function0<Unit> getOnExitCallback() {
        return this.onExitCallback;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBus.getDefault().register(this);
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
        if (i7 == 1) {
            setVisibility(0);
        } else {
            if (i7 != 2) {
                return;
            }
            setVisibility(0);
            setDestination((SearchResultItem) event.getSerializable());
        }
    }

    public final void setOnExitCallback(@Nullable Function0<Unit> function0) {
        this.onExitCallback = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupSettingView(@NotNull Context context, @NotNull Group group) {
        this(context, null, group, null, 10, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(group, "group");
    }

    public /* synthetic */ GroupSettingView(Context context, AttributeSet attributeSet, Group group, Function0 function0, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, group, (i7 & 8) != 0 ? null : function0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupSettingView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull Group group, @Nullable Function0<Unit> function0) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(group, "group");
        this.group = group;
        this.onExitCallback = function0;
        inflate(R.layout.view_group_setting);
        initView();
        refreshGroupInfo();
    }
}
