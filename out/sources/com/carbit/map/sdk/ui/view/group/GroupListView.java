package com.carbit.map.sdk.ui.view.group;

import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.Utils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.group.GroupManager;
import com.carbit.group.bean.ErrorResponse;
import com.carbit.group.bean.Group;
import com.carbit.group.bean.JoinType;
import com.carbit.group.bean.http.GroupCreateRequest;
import com.carbit.group.bean.http.GroupCreateResponse;
import com.carbit.group.bean.http.GroupInfoResponse;
import com.carbit.group.bean.http.GroupJoinResponse;
import com.carbit.group.callback.ResponseUiCallback;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.listener.OnItemChildClickListener;
import com.carbit.map.sdk.CarbitMapSDKKt;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ItemGroupHeadViewBinding;
import com.carbit.map.sdk.databinding.ItemGroupListBinding;
import com.carbit.map.sdk.databinding.ViewGroupListBinding;
import com.carbit.map.sdk.db.controller.GroupHistoryController;
import com.carbit.map.sdk.enums.InputType;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.ui.adapter.group.GroupListAdapter;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.ui.view.common.CommonInputView;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import com.carbit.map.sdk.utils.GroupUtil;
import com.lxj.xpopup.impl.LoadingPopupView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001b\u001a\u00020\u0015H\u0014J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0015H\u0014J\u0018\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$H\u0007J\b\u0010%\u001a\u00020\u0015H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/carbit/map/sdk/ui/view/group/GroupListView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewGroupListBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "headViewBinding", "Lcom/carbit/map/sdk/databinding/ItemGroupHeadViewBinding;", "itemJoinedGroup", "Lcom/carbit/map/sdk/databinding/ItemGroupListBinding;", "mAdapter", "Lcom/carbit/map/sdk/ui/adapter/group/GroupListAdapter;", "mLoadingDialog", "Lcom/lxj/xpopup/impl/LoadingPopupView;", "getMLoadingDialog", "()Lcom/lxj/xpopup/impl/LoadingPopupView;", "setMLoadingDialog", "(Lcom/lxj/xpopup/impl/LoadingPopupView;)V", "getList", "", "initView", "join", "group", "Lcom/carbit/group/bean/Group;", "joinByInputPassword", "onAttachedToWindow", "onBackPressed", "", "onDetachedFromWindow", "onGroupSettingClick", "view", "Landroid/view/View;", "onMessageEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/carbit/map/sdk/eventbus/MessageEvent;", "onThemeUpdate", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupListView extends CustomView<ViewGroupListBinding> {
    private ItemGroupHeadViewBinding headViewBinding;
    private ItemGroupListBinding itemJoinedGroup;
    private GroupListAdapter mAdapter;

    @Nullable
    private LoadingPopupView mLoadingDialog;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MessageType.values().length];
            iArr[MessageType.SHOW_GROUP_MEMBER.ordinal()] = 1;
            iArr[MessageType.HIDE_GROUP_MEMBER.ordinal()] = 2;
            iArr[MessageType.SETTING_GROUP_DESTINATION_START.ordinal()] = 3;
            iArr[MessageType.SETTING_GROUP_DESTINATION_CANCEL.ordinal()] = 4;
            iArr[MessageType.SETTING_GROUP_DESTINATION_SCCUESS.ordinal()] = 5;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public GroupListView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.j(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getList() {
        Resources resources;
        int i7;
        List<Group> all = GroupHistoryController.INSTANCE.getAll();
        GroupListAdapter groupListAdapter = null;
        if (!all.isEmpty()) {
            getMBinding().recycler.setVisibility(0);
            ItemGroupHeadViewBinding itemGroupHeadViewBinding = this.headViewBinding;
            if (itemGroupHeadViewBinding == null) {
                Intrinsics.B("headViewBinding");
                itemGroupHeadViewBinding = null;
            }
            itemGroupHeadViewBinding.setJoined(Boolean.FALSE);
            Group joinedGroup = GroupUtil.INSTANCE.getJoinedGroup();
            if (joinedGroup != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : all) {
                    if (((Group) obj).getRoomId() != joinedGroup.getRoomId()) {
                        arrayList.add(obj);
                    }
                }
                all = CollectionsKt___CollectionsKt.U0(arrayList);
                ItemGroupHeadViewBinding itemGroupHeadViewBinding2 = this.headViewBinding;
                if (itemGroupHeadViewBinding2 == null) {
                    Intrinsics.B("headViewBinding");
                    itemGroupHeadViewBinding2 = null;
                }
                itemGroupHeadViewBinding2.setJoined(Boolean.TRUE);
                ItemGroupListBinding itemGroupListBinding = this.itemJoinedGroup;
                if (itemGroupListBinding == null) {
                    Intrinsics.B("itemJoinedGroup");
                    itemGroupListBinding = null;
                }
                itemGroupListBinding.setItem(joinedGroup);
            }
            ItemGroupHeadViewBinding itemGroupHeadViewBinding3 = this.headViewBinding;
            if (itemGroupHeadViewBinding3 == null) {
                Intrinsics.B("headViewBinding");
                itemGroupHeadViewBinding3 = null;
            }
            List<Group> list = all;
            itemGroupHeadViewBinding3.setShowTitle(Boolean.valueOf(!list.isEmpty()));
            getMBinding().setShowEmpty(Boolean.FALSE);
            ItemGroupHeadViewBinding itemGroupHeadViewBinding4 = this.headViewBinding;
            if (itemGroupHeadViewBinding4 == null) {
                Intrinsics.B("headViewBinding");
                itemGroupHeadViewBinding4 = null;
            }
            ViewGroup.LayoutParams layoutParams = itemGroupHeadViewBinding4.vLine2.getLayoutParams();
            if (!list.isEmpty()) {
                resources = getResources();
                i7 = R.dimen.dp_7;
            } else {
                resources = getResources();
                i7 = R.dimen.dp_0_5;
            }
            layoutParams.height = resources.getDimensionPixelSize(i7);
        } else {
            getMBinding().recycler.setVisibility(8);
            ItemGroupHeadViewBinding itemGroupHeadViewBinding5 = this.headViewBinding;
            if (itemGroupHeadViewBinding5 == null) {
                Intrinsics.B("headViewBinding");
                itemGroupHeadViewBinding5 = null;
            }
            itemGroupHeadViewBinding5.setShowTitle(Boolean.FALSE);
            getMBinding().setShowEmpty(Boolean.TRUE);
        }
        GroupListAdapter groupListAdapter2 = this.mAdapter;
        if (groupListAdapter2 == null) {
            Intrinsics.B("mAdapter");
            groupListAdapter2 = null;
        }
        groupListAdapter2.setData$com_carbit_library(all);
        GroupListAdapter groupListAdapter3 = this.mAdapter;
        if (groupListAdapter3 == null) {
            Intrinsics.B("mAdapter");
        } else {
            groupListAdapter = groupListAdapter3;
        }
        groupListAdapter.notifyDataSetChanged();
    }

    private final void initView() {
        GroupListAdapter groupListAdapter;
        this.mAdapter = new GroupListAdapter();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        ItemGroupHeadViewBinding itemGroupHeadViewBindingInflate = ItemGroupHeadViewBinding.inflate(layoutInflaterFrom);
        Intrinsics.i(itemGroupHeadViewBindingInflate, "inflate(inflater)");
        this.headViewBinding = itemGroupHeadViewBindingInflate;
        GroupListAdapter groupListAdapter2 = null;
        if (itemGroupHeadViewBindingInflate == null) {
            Intrinsics.B("headViewBinding");
            itemGroupHeadViewBindingInflate = null;
        }
        itemGroupHeadViewBindingInflate.btnStop.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupListView.m1573initView$lambda0(this.f2057b, view);
            }
        });
        ItemGroupListBinding itemGroupListBindingInflate = ItemGroupListBinding.inflate(layoutInflaterFrom);
        Intrinsics.i(itemGroupListBindingInflate, "inflate(inflater)");
        this.itemJoinedGroup = itemGroupListBindingInflate;
        ItemGroupHeadViewBinding itemGroupHeadViewBinding = this.headViewBinding;
        if (itemGroupHeadViewBinding == null) {
            Intrinsics.B("headViewBinding");
            itemGroupHeadViewBinding = null;
        }
        FrameLayout frameLayout = itemGroupHeadViewBinding.vgGroup;
        ItemGroupListBinding itemGroupListBinding = this.itemJoinedGroup;
        if (itemGroupListBinding == null) {
            Intrinsics.B("itemJoinedGroup");
            itemGroupListBinding = null;
        }
        frameLayout.addView(itemGroupListBinding.getRoot());
        ItemGroupListBinding itemGroupListBinding2 = this.itemJoinedGroup;
        if (itemGroupListBinding2 == null) {
            Intrinsics.B("itemJoinedGroup");
            itemGroupListBinding2 = null;
        }
        itemGroupListBinding2.vgGroupInfo.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupListView.m1574initView$lambda2(this.f2059b, view);
            }
        });
        ItemGroupListBinding itemGroupListBinding3 = this.itemJoinedGroup;
        if (itemGroupListBinding3 == null) {
            Intrinsics.B("itemJoinedGroup");
            itemGroupListBinding3 = null;
        }
        itemGroupListBinding3.btnSetting.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupListView.m1575initView$lambda4(this.f2061b, view);
            }
        });
        GroupListAdapter groupListAdapter3 = this.mAdapter;
        if (groupListAdapter3 == null) {
            Intrinsics.B("mAdapter");
            groupListAdapter = null;
        } else {
            groupListAdapter = groupListAdapter3;
        }
        ItemGroupHeadViewBinding itemGroupHeadViewBinding2 = this.headViewBinding;
        if (itemGroupHeadViewBinding2 == null) {
            Intrinsics.B("headViewBinding");
            itemGroupHeadViewBinding2 = null;
        }
        View root = itemGroupHeadViewBinding2.getRoot();
        Intrinsics.i(root, "headViewBinding.root");
        BaseQuickAdapter.addHeaderView$default(groupListAdapter, root, 0, 0, 6, null);
        GroupListAdapter groupListAdapter4 = this.mAdapter;
        if (groupListAdapter4 == null) {
            Intrinsics.B("mAdapter");
            groupListAdapter4 = null;
        }
        groupListAdapter4.setOnItemChildClickListener(new OnItemChildClickListener() { // from class: com.carbit.map.sdk.ui.view.group.w
            @Override // com.carbit.library.adapter.base.listener.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                GroupListView.m1576initView$lambda5(this.f2062a, baseQuickAdapter, view, i7);
            }
        });
        ViewGroupListBinding mBinding = getMBinding();
        GroupListAdapter groupListAdapter5 = this.mAdapter;
        if (groupListAdapter5 == null) {
            Intrinsics.B("mAdapter");
        } else {
            groupListAdapter2 = groupListAdapter5;
        }
        mBinding.setAdapter(groupListAdapter2);
        getMBinding().toolbar.setOnBtnImageRightClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupListView.m1577initView$lambda6(this.f2063b, view);
            }
        });
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(getMBinding().toolbar, 0);
        }
        getMBinding().btnCreate.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupListView.m1578initView$lambda7(this.f2064b, view);
            }
        });
        getMBinding().btnSearch.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupListView.m1579initView$lambda8(this.f2065b, view);
            }
        });
        getList();
        EventBus.getDefault().post(new MessageEvent(MessageType.HIDE_TRACK_INTER));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-0, reason: not valid java name */
    public static final void m1573initView$lambda0(GroupListView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        XPopupUtil.showConfirm$default(XPopupUtil.INSTANCE, null, this$0.getContext().getString(R.string.group_exit_confirm), this$0.getContext().getString(R.string.mapbox_ok), this$0.getContext().getString(R.string.mapbox_cancel), false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView$initView$1$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1580invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1580invoke() {
                GroupUtil.INSTANCE.exitGroup();
            }
        }, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-2, reason: not valid java name */
    public static final void m1574initView$lambda2(GroupListView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        ItemGroupListBinding itemGroupListBinding = this$0.itemJoinedGroup;
        if (itemGroupListBinding == null) {
            Intrinsics.B("itemJoinedGroup");
            itemGroupListBinding = null;
        }
        if (itemGroupListBinding.getItem() == null) {
            return;
        }
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-4, reason: not valid java name */
    public static final void m1575initView$lambda4(final GroupListView this$0, final View view) {
        Intrinsics.j(this$0, "this$0");
        ItemGroupListBinding itemGroupListBinding = this$0.itemJoinedGroup;
        if (itemGroupListBinding == null) {
            Intrinsics.B("itemJoinedGroup");
            itemGroupListBinding = null;
        }
        final Group item = itemGroupListBinding.getItem();
        if (item == null) {
            return;
        }
        CarbitMapSDKKt.verifyNetWork$default(null, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView$initView$3$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1581invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1581invoke() {
                GroupListView groupListView = this.this$0;
                Group it = item;
                Intrinsics.i(it, "it");
                View view2 = view;
                Intrinsics.i(view2, "view");
                groupListView.onGroupSettingClick(it, view2);
            }
        }, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-5, reason: not valid java name */
    public static final void m1576initView$lambda5(final GroupListView this$0, BaseQuickAdapter noName_0, final View view, int i7) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(noName_0, "$noName_0");
        Intrinsics.j(view, "view");
        GroupListAdapter groupListAdapter = this$0.mAdapter;
        if (groupListAdapter == null) {
            Intrinsics.B("mAdapter");
            groupListAdapter = null;
        }
        final Group item = groupListAdapter.getItem(i7);
        int id = view.getId();
        if (id == R.id.vg_group_info) {
            this$0.join(item);
        } else if (id == R.id.btn_setting) {
            CarbitMapSDKKt.verifyNetWork$default(null, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView$initView$4$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1582invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1582invoke() {
                    view.setEnabled(false);
                    GroupListView groupListView = this$0;
                    Group group = item;
                    View view2 = view;
                    Intrinsics.i(view2, "view");
                    groupListView.onGroupSettingClick(group, view2);
                }
            }, 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-6, reason: not valid java name */
    public static final void m1577initView$lambda6(GroupListView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        if (carbitMapView == null) {
            return;
        }
        Context context = this$0.getContext();
        Intrinsics.i(context, "context");
        CarbitMapView.startView$default(carbitMapView, new GroupProfileView(context, null, null, 6, null), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-7, reason: not valid java name */
    public static final void m1578initView$lambda7(final GroupListView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapSDKKt.verifyNetWork$default(null, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView$initView$6$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1583invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1583invoke() {
                final GroupListView groupListView = this.this$0;
                CarbitMapSDKKt.verifyOnlineRights(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView$initView$6$1.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1584invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1584invoke() {
                        if (GroupHistoryController.INSTANCE.getHistoryCount() >= 50) {
                            XPopupUtil.INSTANCE.showToast(R.string.group_create_error);
                            return;
                        }
                        GroupUtil groupUtil = GroupUtil.INSTANCE;
                        if (groupUtil.isConnected()) {
                            groupUtil.exitGroup();
                        }
                        groupListView.setMLoadingDialog(XPopupUtil.showLoadingDialog$default(XPopupUtil.INSTANCE, null, 1, null));
                        GroupManager groupManager = GroupManager.INSTANCE;
                        GroupCreateRequest groupCreateRequest = new GroupCreateRequest(null, null, null, 7, null);
                        final GroupListView groupListView2 = groupListView;
                        groupManager.groupCreate(groupCreateRequest, new ResponseUiCallback<GroupCreateResponse>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView.initView.6.1.1.1
                            @Override // com.carbit.group.callback.ResponseCallback
                            public void onFailure(@NotNull ErrorResponse error) {
                                Intrinsics.j(error, "error");
                                XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                                xPopupUtil.dismissLoadingDialog(groupListView2.getMLoadingDialog());
                                String message = error.getMessage();
                                if (message == null) {
                                    return;
                                }
                                XPopupUtil.showToast$default(xPopupUtil, message, 0L, 2, null);
                            }

                            @Override // com.carbit.group.callback.ResponseCallback
                            public void onResponse(@Nullable GroupCreateResponse response) {
                                if (response == null) {
                                    return;
                                }
                                final GroupListView groupListView3 = groupListView2;
                                GroupUtil.INSTANCE.groupConnect(response.getRoom(), response.getWsConnParams(), new Function1<String, Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView$initView$6$1$1$1$onResponse$1$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((String) obj);
                                        return Unit.f48771a;
                                    }

                                    public final void invoke(@Nullable String str) {
                                        XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                                        xPopupUtil.dismissLoadingDialog(groupListView3.getMLoadingDialog());
                                        if (str == null) {
                                            return;
                                        }
                                        XPopupUtil.showToast$default(xPopupUtil, str, 0L, 2, null);
                                    }
                                }, new Function1<Group, Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView$initView$6$1$1$1$onResponse$1$2
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((Group) obj);
                                        return Unit.f48771a;
                                    }

                                    public final void invoke(@NotNull Group group) {
                                        Intrinsics.j(group, "group");
                                        XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                                        xPopupUtil.dismissLoadingDialog(groupListView3.getMLoadingDialog());
                                        String string = Utils.getApp().getResources().getString(R.string.group_create_success, String.valueOf(group.getRoomId()));
                                        Intrinsics.i(string, "getApp().resources.getSt…                        )");
                                        XPopupUtil.showToast$default(xPopupUtil, string, 0L, 2, null);
                                    }
                                });
                            }
                        });
                    }
                });
            }
        }, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-8, reason: not valid java name */
    public static final void m1579initView$lambda8(final GroupListView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapSDKKt.verifyNetWork$default(null, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView$initView$7$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1585invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1585invoke() {
                final GroupListView groupListView = this.this$0;
                CarbitMapSDKKt.verifyOnlineRights(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView$initView$7$1.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1586invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1586invoke() {
                        if (GroupHistoryController.INSTANCE.getHistoryCount() >= 50) {
                            XPopupUtil.INSTANCE.showToast(R.string.group_create_error);
                            return;
                        }
                        CarbitMapView carbitMapView = groupListView.getCarbitMapView();
                        if (carbitMapView == null) {
                            return;
                        }
                        Context context = groupListView.getContext();
                        Intrinsics.i(context, "context");
                        String string = groupListView.getResources().getString(R.string.group_number);
                        Intrinsics.i(string, "resources.getString(R.string.group_number)");
                        String string2 = groupListView.getResources().getString(R.string.group_join_in);
                        InputType inputType = InputType.NUMBER;
                        C00671 c00671 = new Function2<Editable, TextView, Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView.initView.7.1.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Editable) obj, (TextView) obj2);
                                return Unit.f48771a;
                            }

                            public final void invoke(@Nullable Editable editable, @NotNull TextView btn) {
                                Intrinsics.j(btn, "btn");
                                if (editable == null || editable.length() == 0) {
                                    btn.setEnabled(false);
                                } else {
                                    btn.setEnabled(StringsKt__StringsKt.Y0(editable).length() >= 6);
                                }
                            }
                        };
                        final GroupListView groupListView2 = groupListView;
                        CarbitMapView.startView$default(carbitMapView, new CommonInputView(context, null, string, null, null, string2, inputType, 6, c00671, new Function1<String, Boolean>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView.initView.7.1.1.2
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final Boolean invoke(@Nullable final String str) {
                                if (str == null || str.length() == 0) {
                                    return Boolean.FALSE;
                                }
                                final GroupListView groupListView3 = groupListView2;
                                CarbitMapSDKKt.verifyNetWork$default(null, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView.initView.7.1.1.2.1

                                    /* JADX INFO: renamed from: com.carbit.map.sdk.ui.view.group.GroupListView$initView$7$1$1$2$1$1, reason: invalid class name and collision with other inner class name */
                                    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/carbit/map/sdk/ui/view/group/GroupListView$initView$7$1$1$2$1$1", "Lcom/carbit/group/callback/ResponseUiCallback;", "Lcom/carbit/group/bean/http/GroupInfoResponse;", "onFailure", "", "error", "Lcom/carbit/group/bean/ErrorResponse;", "onResponse", "response", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
                                    public static final class C00691 extends ResponseUiCallback<GroupInfoResponse> {
                                        final /* synthetic */ GroupListView this$0;

                                        C00691(GroupListView groupListView) {
                                            this.this$0 = groupListView;
                                        }

                                        /* JADX INFO: Access modifiers changed from: private */
                                        /* JADX INFO: renamed from: onResponse$lambda-1$lambda-0, reason: not valid java name */
                                        public static final void m1588onResponse$lambda1$lambda0(GroupListView this$0, GroupInfoResponse resp) {
                                            Intrinsics.j(this$0, "this$0");
                                            Intrinsics.j(resp, "$resp");
                                            this$0.joinByInputPassword(resp.getRoom());
                                        }

                                        @Override // com.carbit.group.callback.ResponseCallback
                                        public void onFailure(@NotNull ErrorResponse error) {
                                            Intrinsics.j(error, "error");
                                            XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                                            xPopupUtil.dismissLoadingDialog(this.this$0.getMLoadingDialog());
                                            String message = error.getMessage();
                                            if (message == null) {
                                                return;
                                            }
                                            XPopupUtil.showToast$default(xPopupUtil, message, 0L, 2, null);
                                        }

                                        @Override // com.carbit.group.callback.ResponseCallback
                                        public void onResponse(@Nullable final GroupInfoResponse response) {
                                            if (response == null) {
                                                return;
                                            }
                                            final GroupListView groupListView = this.this$0;
                                            if (response.getRoom().getJoinType() != JoinType.NEEDPASSWD) {
                                                groupListView.join(response.getRoom());
                                            } else {
                                                XPopupUtil.INSTANCE.dismissLoadingDialog(groupListView.getMLoadingDialog());
                                                groupListView.postDelayed(
                                                /*  JADX ERROR: Method code generation error
                                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0021: INVOKE 
                                                      (r0v0 'groupListView' com.carbit.map.sdk.ui.view.group.GroupListView)
                                                      (wrap java.lang.Runnable:0x001c: CONSTRUCTOR 
                                                      (r0v0 'groupListView' com.carbit.map.sdk.ui.view.group.GroupListView A[DONT_INLINE])
                                                      (r5v0 'response' com.carbit.group.bean.http.GroupInfoResponse A[DONT_INLINE])
                                                     A[MD:(com.carbit.map.sdk.ui.view.group.GroupListView, com.carbit.group.bean.http.GroupInfoResponse):void (m), WRAPPED] (LINE:7) call: com.carbit.map.sdk.ui.view.group.a0.<init>(com.carbit.map.sdk.ui.view.group.GroupListView, com.carbit.group.bean.http.GroupInfoResponse):void type: CONSTRUCTOR)
                                                      (200 long)
                                                     VIRTUAL call: android.view.View.postDelayed(java.lang.Runnable, long):boolean A[MD:(java.lang.Runnable, long):boolean (c)] (LINE:7) in method: com.carbit.map.sdk.ui.view.group.GroupListView.initView.7.1.1.2.1.1.onResponse(com.carbit.group.bean.http.GroupInfoResponse):void, file: classes3.dex
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.carbit.map.sdk.ui.view.group.a0, state: NOT_LOADED
                                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                    	... 25 more
                                                    */
                                                /*
                                                    this = this;
                                                    if (r5 != 0) goto L3
                                                    goto L2c
                                                L3:
                                                    com.carbit.map.sdk.ui.view.group.GroupListView r0 = r4.this$0
                                                    com.carbit.group.bean.Group r1 = r5.getRoom()
                                                    com.carbit.group.bean.JoinType r1 = r1.getJoinType()
                                                    com.carbit.group.bean.JoinType r2 = com.carbit.group.bean.JoinType.NEEDPASSWD
                                                    if (r1 != r2) goto L25
                                                    com.carbit.base.utils.XPopupUtil r1 = com.carbit.base.utils.XPopupUtil.INSTANCE
                                                    com.lxj.xpopup.impl.LoadingPopupView r2 = r0.getMLoadingDialog()
                                                    r1.dismissLoadingDialog(r2)
                                                    com.carbit.map.sdk.ui.view.group.a0 r1 = new com.carbit.map.sdk.ui.view.group.a0
                                                    r1.<init>(r0, r5)
                                                    r2 = 200(0xc8, double:9.9E-322)
                                                    r0.postDelayed(r1, r2)
                                                    goto L2c
                                                L25:
                                                    com.carbit.group.bean.Group r5 = r5.getRoom()
                                                    com.carbit.map.sdk.ui.view.group.GroupListView.access$join(r0, r5)
                                                L2c:
                                                    return
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: com.carbit.map.sdk.ui.view.group.GroupListView$initView$7$1.AnonymousClass1.AnonymousClass2.C00681.C00691.onResponse(com.carbit.group.bean.http.GroupInfoResponse):void");
                                            }
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m1587invoke();
                                            return Unit.f48771a;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m1587invoke() {
                                            long j7 = Long.parseLong(str);
                                            groupListView3.setMLoadingDialog(XPopupUtil.showLoadingDialog$default(XPopupUtil.INSTANCE, null, 1, null));
                                            GroupManager.INSTANCE.groupInfo(j7, new C00691(groupListView3));
                                        }
                                    }, 3, null);
                                    return Boolean.TRUE;
                                }
                            }, 26, null), null, 2, null);
                        }
                    });
                }
            }, 3, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void join(final Group group) {
            CarbitMapSDKKt.verifyOnlineRights(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView.join.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1589invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1589invoke() {
                    final GroupListView groupListView = GroupListView.this;
                    final Group group2 = group;
                    CarbitMapSDKKt.verifyNetWork$default(null, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView.join.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m1590invoke();
                            return Unit.f48771a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m1590invoke() {
                            if (groupListView.getMLoadingDialog() == null) {
                                groupListView.setMLoadingDialog(XPopupUtil.showLoadingDialog$default(XPopupUtil.INSTANCE, null, 1, null));
                            }
                            GroupUtil groupUtil = GroupUtil.INSTANCE;
                            if (groupUtil.isConnected()) {
                                groupUtil.exitGroup();
                            }
                            GroupManager groupManager = GroupManager.INSTANCE;
                            long roomId = group2.getRoomId();
                            String joinPasswd = group2.getJoinPasswd();
                            final Group group3 = group2;
                            final GroupListView groupListView2 = groupListView;
                            groupManager.groupJoin(roomId, joinPasswd, new ResponseUiCallback<GroupJoinResponse>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView.join.1.1.1
                                @Override // com.carbit.group.callback.ResponseCallback
                                public void onFailure(@NotNull ErrorResponse error) {
                                    Intrinsics.j(error, "error");
                                    XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                                    xPopupUtil.dismissLoadingDialog(groupListView2.getMLoadingDialog());
                                    if (error.getCode() == -106 || error.getCode() == -109) {
                                        groupListView2.joinByInputPassword(group3);
                                        return;
                                    }
                                    String message = error.getMessage();
                                    if (message == null) {
                                        return;
                                    }
                                    XPopupUtil.showToast$default(xPopupUtil, message, 0L, 2, null);
                                }

                                @Override // com.carbit.group.callback.ResponseCallback
                                public void onResponse(@Nullable GroupJoinResponse response) {
                                    if (response == null) {
                                        return;
                                    }
                                    Group group4 = group3;
                                    final GroupListView groupListView3 = groupListView2;
                                    response.getRoom().setJoinPasswd(group4.getJoinPasswd());
                                    GroupUtil.INSTANCE.groupConnect(response.getRoom(), response.getWsConnParams(), new Function1<String, Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView$join$1$1$1$onResponse$1$1
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((String) obj);
                                            return Unit.f48771a;
                                        }

                                        public final void invoke(@Nullable String str) {
                                            XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                                            xPopupUtil.dismissLoadingDialog(groupListView3.getMLoadingDialog());
                                            if (str == null) {
                                                return;
                                            }
                                            XPopupUtil.showToast$default(xPopupUtil, str, 0L, 2, null);
                                        }
                                    }, new Function1<Group, Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView$join$1$1$1$onResponse$1$2
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((Group) obj);
                                            return Unit.f48771a;
                                        }

                                        public final void invoke(@NotNull Group group5) {
                                            Intrinsics.j(group5, "group");
                                            XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                                            xPopupUtil.dismissLoadingDialog(groupListView3.getMLoadingDialog());
                                            String string = Utils.getApp().getResources().getString(R.string.group_join_success, String.valueOf(group5.getRoomId()));
                                            Intrinsics.i(string, "getApp().resources.getSt…                        )");
                                            XPopupUtil.showToast$default(xPopupUtil, string, 0L, 2, null);
                                        }
                                    });
                                }
                            });
                        }
                    }, 3, null);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void joinByInputPassword(final Group group) {
            CarbitMapView carbitMapView = getCarbitMapView();
            if (carbitMapView == null) {
                return;
            }
            Context context = getContext();
            Intrinsics.i(context, "context");
            String string = getResources().getString(R.string.group_passcode);
            Intrinsics.i(string, "resources.getString(R.string.group_passcode)");
            CarbitMapView.startView$default(carbitMapView, new GroupPassInputView(context, null, string, true, Long.valueOf(group.getRoomId()), new Function1<String, Boolean>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView.joinByInputPassword.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@Nullable String str) {
                    Group group2 = group;
                    if (str == null) {
                        str = "";
                    }
                    group2.setJoinPasswd(str);
                    XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                    String string2 = Utils.getApp().getResources().getString(R.string.group_join_success, String.valueOf(group.getRoomId()));
                    Intrinsics.i(string2, "getApp().resources.getSt…g()\n                    )");
                    XPopupUtil.showToast$default(xPopupUtil, string2, 0L, 2, null);
                    return Boolean.TRUE;
                }
            }, 2, null), null, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onGroupSettingClick(final Group group, final View view) {
            CarbitMapSDKKt.verifyOnlineRights(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView.onGroupSettingClick.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1591invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1591invoke() {
                    view.setEnabled(false);
                    this.setMLoadingDialog(XPopupUtil.showLoadingDialog$default(XPopupUtil.INSTANCE, null, 1, null));
                    GroupManager groupManager = GroupManager.INSTANCE;
                    long roomId = group.getRoomId();
                    final GroupListView groupListView = this;
                    final Group group2 = group;
                    final View view2 = view;
                    groupManager.groupInfo(roomId, new ResponseUiCallback<GroupInfoResponse>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView.onGroupSettingClick.1.1
                        @Override // com.carbit.group.callback.ResponseCallback
                        public void onFailure(@NotNull ErrorResponse error) {
                            Intrinsics.j(error, "error");
                            XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                            xPopupUtil.dismissLoadingDialog(groupListView.getMLoadingDialog());
                            String message = error.getMessage();
                            if (message != null) {
                                XPopupUtil.showToast$default(xPopupUtil, message, 0L, 2, null);
                            }
                            if (error.getCode() != -5) {
                                view2.setEnabled(true);
                                return;
                            }
                            GroupHistoryController.INSTANCE.remove(group2);
                            GroupListAdapter groupListAdapter = groupListView.mAdapter;
                            GroupListAdapter groupListAdapter2 = null;
                            if (groupListAdapter == null) {
                                Intrinsics.B("mAdapter");
                                groupListAdapter = null;
                            }
                            if (groupListAdapter.getData().remove(group2)) {
                                GroupListAdapter groupListAdapter3 = groupListView.mAdapter;
                                if (groupListAdapter3 == null) {
                                    Intrinsics.B("mAdapter");
                                } else {
                                    groupListAdapter2 = groupListAdapter3;
                                }
                                groupListAdapter2.notifyDataSetChanged();
                            }
                        }

                        @Override // com.carbit.group.callback.ResponseCallback
                        public void onResponse(@Nullable GroupInfoResponse response) {
                            XPopupUtil.INSTANCE.dismissLoadingDialog(groupListView.getMLoadingDialog());
                            if (response == null) {
                                return;
                            }
                            Group group3 = group2;
                            final GroupListView groupListView2 = groupListView;
                            final View view3 = view2;
                            group3.setJoinType(response.getRoom().getJoinType());
                            group3.setDestination(response.getRoom().getDestination());
                            group3.setParams(response.getRoom().getParams());
                            CarbitMapView carbitMapView = groupListView2.getCarbitMapView();
                            if (carbitMapView == null) {
                                return;
                            }
                            Context context = groupListView2.getContext();
                            Intrinsics.i(context, "context");
                            CarbitMapView.startView$default(carbitMapView, new GroupSettingView(context, null, group3, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupListView$onGroupSettingClick$1$1$onResponse$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m1592invoke();
                                    return Unit.f48771a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m1592invoke() {
                                    groupListView2.getList();
                                    view3.setEnabled(true);
                                }
                            }, 2, null), null, 2, null);
                        }
                    });
                }
            });
        }

        @Override // com.carbit.map.sdk.ui.view.CustomView
        public void _$_clearFindViewByIdCache() {
        }

        @Nullable
        public final LoadingPopupView getMLoadingDialog() {
            return this.mLoadingDialog;
        }

        @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            EventBus.getDefault().register(this);
            super.onAttachedToWindow();
        }

        @Override // com.carbit.map.sdk.ui.view.CustomView
        public boolean onBackPressed() {
            EventBus.getDefault().post(new MessageEvent(MessageType.SHOW_TRACK_INTER));
            return super.onBackPressed();
        }

        @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            EventBus.getDefault().unregister(this);
            super.onDetachedFromWindow();
        }

        @Subscribe(threadMode = ThreadMode.MAIN)
        public final void onMessageEvent(@NotNull MessageEvent event) {
            Intrinsics.j(event, "event");
            int i7 = WhenMappings.$EnumSwitchMapping$0[event.getType().ordinal()];
            if (i7 == 1) {
                finish();
                return;
            }
            if (i7 == 2) {
                getList();
                return;
            }
            if (i7 == 3) {
                setVisibility(8);
            } else if (i7 == 4 || i7 == 5) {
                setVisibility(0);
            }
        }

        @Override // com.carbit.map.sdk.ui.view.CustomView
        public void onThemeUpdate() {
            ItemGroupHeadViewBinding itemGroupHeadViewBinding = this.headViewBinding;
            ItemGroupListBinding itemGroupListBinding = null;
            if (itemGroupHeadViewBinding == null) {
                Intrinsics.B("headViewBinding");
                itemGroupHeadViewBinding = null;
            }
            itemGroupHeadViewBinding.invalidateAll();
            ItemGroupListBinding itemGroupListBinding2 = this.itemJoinedGroup;
            if (itemGroupListBinding2 == null) {
                Intrinsics.B("itemJoinedGroup");
            } else {
                itemGroupListBinding = itemGroupListBinding2;
            }
            itemGroupListBinding.invalidateAll();
            super.onThemeUpdate();
        }

        public final void setMLoadingDialog(@Nullable LoadingPopupView loadingPopupView) {
            this.mLoadingDialog = loadingPopupView;
        }

        public /* synthetic */ GroupListView(Context context, AttributeSet attributeSet, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, (i7 & 2) != 0 ? null : attributeSet);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public GroupListView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet, null, 4, null);
            Intrinsics.j(context, "context");
            inflate(R.layout.view_group_list);
            initView();
        }
    }
