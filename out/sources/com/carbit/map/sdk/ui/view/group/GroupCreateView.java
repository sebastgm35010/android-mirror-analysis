package com.carbit.map.sdk.ui.view.group;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.group.GroupManager;
import com.carbit.group.bean.ErrorResponse;
import com.carbit.group.bean.JoinType;
import com.carbit.group.bean.http.GroupCreateRequest;
import com.carbit.group.bean.http.GroupCreateResponse;
import com.carbit.group.callback.ResponseUiCallback;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewGroupCreateBinding;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.ui.view.common.CommonInputView;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BB\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012%\b\u0002\u0010\u0007\u001a\u001f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\b¢\u0006\u0002\u0010\u000eJ\b\u0010\u0014\u001a\u00020\rH\u0002R7\u0010\u0007\u001a\u001f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/carbit/map/sdk/ui/view/group/GroupCreateView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewGroupCreateBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "onCreateCallback", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "b", "", "(Landroid/content/Context;Landroid/util/AttributeSet;Lkotlin/jvm/functions/Function1;)V", "getOnCreateCallback", "()Lkotlin/jvm/functions/Function1;", "setOnCreateCallback", "(Lkotlin/jvm/functions/Function1;)V", "showPass", "initView", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupCreateView extends CustomView<ViewGroupCreateBinding> {

    @Nullable
    private Function1<? super Boolean, Unit> onCreateCallback;
    private boolean showPass;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupCreateView(@NotNull Context context) {
        this(context, null, null, 6, null);
        Intrinsics.j(context, "context");
    }

    private final void initView() {
        getMBinding().setShowPass(Boolean.valueOf(this.showPass));
        getMBinding().ivPasscodeSwitch.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupCreateView.m1548initView$lambda0(this.f2016b, view);
            }
        });
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(getMBinding().toolbar, 0);
        }
        getMBinding().tvGroupName.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupCreateView.m1549initView$lambda1(this.f2019b, view);
            }
        });
        getMBinding().tvPasscode.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupCreateView.m1550initView$lambda2(this.f2022b, view);
            }
        });
        getMBinding().btnCreate.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupCreateView.m1551initView$lambda3(this.f2025b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-0, reason: not valid java name */
    public static final void m1548initView$lambda0(GroupCreateView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.showPass = !this$0.showPass;
        this$0.getMBinding().setShowPass(Boolean.valueOf(this$0.showPass));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-1, reason: not valid java name */
    public static final void m1549initView$lambda1(final GroupCreateView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        if (carbitMapView == null) {
            return;
        }
        Context context = this$0.getContext();
        Intrinsics.i(context, "context");
        String string = this$0.getResources().getString(R.string.group_name);
        Intrinsics.i(string, "resources.getString(R.string.group_name)");
        CarbitMapView.startView$default(carbitMapView, new CommonInputView(context, null, string, null, this$0.getMBinding().getGroupName(), null, null, 0, null, new Function1<String, Boolean>() { // from class: com.carbit.map.sdk.ui.view.group.GroupCreateView$initView$2$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable String str) {
                this.this$0.getMBinding().setGroupName(str);
                return Boolean.TRUE;
            }
        }, 490, null), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-2, reason: not valid java name */
    public static final void m1550initView$lambda2(final GroupCreateView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        if (carbitMapView == null) {
            return;
        }
        Context context = this$0.getContext();
        Intrinsics.i(context, "context");
        String string = this$0.getResources().getString(R.string.group_passcode);
        Intrinsics.i(string, "resources.getString(R.string.group_passcode)");
        CarbitMapView.startView$default(carbitMapView, new GroupPassInputView(context, null, string, false, null, new Function1<String, Boolean>() { // from class: com.carbit.map.sdk.ui.view.group.GroupCreateView$initView$3$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable String str) {
                this.this$0.getMBinding().setPasscode(str);
                return Boolean.TRUE;
            }
        }, 26, null), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-3, reason: not valid java name */
    public static final void m1551initView$lambda3(final GroupCreateView this$0, View view) {
        GroupCreateRequest groupCreateRequest;
        Intrinsics.j(this$0, "this$0");
        String groupName = this$0.getMBinding().getGroupName();
        Intrinsics.g(groupName);
        Intrinsics.i(groupName, "mBinding.groupName!!");
        if (groupName.length() == 0) {
            return;
        }
        Boolean showPass = this$0.getMBinding().getShowPass();
        Intrinsics.g(showPass);
        Intrinsics.i(showPass, "mBinding.showPass!!");
        if (showPass.booleanValue()) {
            String passcode = this$0.getMBinding().getPasscode();
            Intrinsics.g(passcode);
            Intrinsics.i(passcode, "mBinding.passcode!!");
            if (passcode.length() == 0) {
                return;
            }
        }
        Boolean showPass2 = this$0.getMBinding().getShowPass();
        Intrinsics.g(showPass2);
        Intrinsics.i(showPass2, "mBinding.showPass!!");
        if (showPass2.booleanValue()) {
            String groupName2 = this$0.getMBinding().getGroupName();
            Intrinsics.g(groupName2);
            Intrinsics.i(groupName2, "mBinding.groupName!!");
            JoinType joinType = JoinType.NEEDPASSWD;
            String passcode2 = this$0.getMBinding().getPasscode();
            Intrinsics.g(passcode2);
            Intrinsics.i(passcode2, "mBinding.passcode!!");
            groupCreateRequest = new GroupCreateRequest(groupName2, joinType, passcode2);
        } else {
            String groupName3 = this$0.getMBinding().getGroupName();
            Intrinsics.g(groupName3);
            Intrinsics.i(groupName3, "mBinding.groupName!!");
            groupCreateRequest = new GroupCreateRequest(groupName3, JoinType.ALLIN, null, 4, null);
        }
        GroupManager.INSTANCE.groupCreate(groupCreateRequest, new ResponseUiCallback<GroupCreateResponse>() { // from class: com.carbit.map.sdk.ui.view.group.GroupCreateView$initView$4$1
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
            public void onResponse(@Nullable GroupCreateResponse response) {
                Function1<Boolean, Unit> onCreateCallback = this.this$0.getOnCreateCallback();
                if (onCreateCallback != null) {
                    onCreateCallback.invoke(Boolean.TRUE);
                }
                this.this$0.finish();
            }
        });
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnCreateCallback() {
        return this.onCreateCallback;
    }

    public final void setOnCreateCallback(@Nullable Function1<? super Boolean, Unit> function1) {
        this.onCreateCallback = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupCreateView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
    }

    public /* synthetic */ GroupCreateView(Context context, AttributeSet attributeSet, Function1 function1, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, (i7 & 4) != 0 ? null : function1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupCreateView(@NotNull Context context, @Nullable AttributeSet attributeSet, @Nullable Function1<? super Boolean, Unit> function1) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        this.onCreateCallback = function1;
        this.showPass = true;
        inflate(R.layout.view_group_create);
        initView();
    }
}
