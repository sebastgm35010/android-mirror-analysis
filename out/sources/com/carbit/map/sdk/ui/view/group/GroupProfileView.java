package com.carbit.map.sdk.ui.view.group;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.carbit.group.GroupManager;
import com.carbit.group.bean.ErrorResponse;
import com.carbit.group.bean.GroupUser;
import com.carbit.group.bean.http.SetUserSettingRequest;
import com.carbit.group.bean.http.UserSettingResponse;
import com.carbit.group.callback.ResponseUiCallback;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.listener.OnItemClickListener;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewGroupProfileBinding;
import com.carbit.map.sdk.enums.InputType;
import com.carbit.map.sdk.enums.LayerColorType;
import com.carbit.map.sdk.enums.LayerColorTypeKt;
import com.carbit.map.sdk.ui.adapter.ColorPickerAdapter;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.ui.view.common.CommonInputView;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import com.carbit.map.sdk.utils.GroupUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.apache.ftpserver.ftplet.FtpReply;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BB\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012%\b\u0002\u0010\u0007\u001a\u001f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\b¢\u0006\u0002\u0010\u000eJ\b\u0010\u001a\u001a\u00020\rH\u0002R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0014\u0010\u0015R7\u0010\u0007\u001a\u001f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/carbit/map/sdk/ui/view/group/GroupProfileView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewGroupProfileBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "onSaveCallback", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "b", "", "(Landroid/content/Context;Landroid/util/AttributeSet;Lkotlin/jvm/functions/Function1;)V", "mColorAdapter", "Lcom/carbit/map/sdk/ui/adapter/ColorPickerAdapter;", EasyDriveProp.VALUE, "", "nickName", "setNickName", "(Ljava/lang/String;)V", "getOnSaveCallback", "()Lkotlin/jvm/functions/Function1;", "setOnSaveCallback", "(Lkotlin/jvm/functions/Function1;)V", "initView", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupProfileView extends CustomView<ViewGroupProfileBinding> {
    private ColorPickerAdapter mColorAdapter;

    @NotNull
    private String nickName;

    @Nullable
    private Function1<? super Boolean, Unit> onSaveCallback;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupProfileView(@NotNull Context context) {
        this(context, null, null, 6, null);
        Intrinsics.j(context, "context");
    }

    private final void initView() {
        ColorPickerAdapter colorPickerAdapter = new ColorPickerAdapter();
        this.mColorAdapter = colorPickerAdapter;
        colorPickerAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.carbit.map.sdk.ui.view.group.i0
            @Override // com.carbit.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                GroupProfileView.m1603initView$lambda0(this.f2037a, baseQuickAdapter, view, i7);
            }
        });
        ColorPickerAdapter colorPickerAdapter2 = this.mColorAdapter;
        ColorPickerAdapter colorPickerAdapter3 = null;
        if (colorPickerAdapter2 == null) {
            Intrinsics.B("mColorAdapter");
            colorPickerAdapter2 = null;
        }
        colorPickerAdapter2.setData$com_carbit_library(ArraysKt___ArraysKt.I0(LayerColorType.values()));
        ViewGroupProfileBinding mBinding = getMBinding();
        ColorPickerAdapter colorPickerAdapter4 = this.mColorAdapter;
        if (colorPickerAdapter4 == null) {
            Intrinsics.B("mColorAdapter");
        } else {
            colorPickerAdapter3 = colorPickerAdapter4;
        }
        mBinding.setColorAdapter(colorPickerAdapter3);
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(getMBinding().toolbar, 0);
        }
        getMBinding().tvGroupNickname.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupProfileView.m1604initView$lambda1(this.f2039b, view);
            }
        });
        GroupUtil.INSTANCE.getUserSetting(new Function1<GroupUser, Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupProfileView.initView.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GroupUser) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GroupUser it) {
                Intrinsics.j(it, "it");
                GroupProfileView.this.setNickName(it.getNickName());
                ColorPickerAdapter colorPickerAdapter5 = GroupProfileView.this.mColorAdapter;
                ColorPickerAdapter colorPickerAdapter6 = null;
                if (colorPickerAdapter5 == null) {
                    Intrinsics.B("mColorAdapter");
                    colorPickerAdapter5 = null;
                }
                colorPickerAdapter5.setSeleted(LayerColorTypeKt.parseColorType(it.getAvatar()));
                ColorPickerAdapter colorPickerAdapter7 = GroupProfileView.this.mColorAdapter;
                if (colorPickerAdapter7 == null) {
                    Intrinsics.B("mColorAdapter");
                } else {
                    colorPickerAdapter6 = colorPickerAdapter7;
                }
                colorPickerAdapter6.notifyDataSetChanged();
            }
        });
        getMBinding().btnSave.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupProfileView.m1605initView$lambda2(this.f2041b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-0, reason: not valid java name */
    public static final void m1603initView$lambda0(GroupProfileView this$0, BaseQuickAdapter noName_0, View noName_1, int i7) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(noName_0, "$noName_0");
        Intrinsics.j(noName_1, "$noName_1");
        ColorPickerAdapter colorPickerAdapter = this$0.mColorAdapter;
        ColorPickerAdapter colorPickerAdapter2 = null;
        if (colorPickerAdapter == null) {
            Intrinsics.B("mColorAdapter");
            colorPickerAdapter = null;
        }
        ColorPickerAdapter colorPickerAdapter3 = this$0.mColorAdapter;
        if (colorPickerAdapter3 == null) {
            Intrinsics.B("mColorAdapter");
            colorPickerAdapter3 = null;
        }
        colorPickerAdapter.setSeleted(colorPickerAdapter3.getItem(i7));
        ColorPickerAdapter colorPickerAdapter4 = this$0.mColorAdapter;
        if (colorPickerAdapter4 == null) {
            Intrinsics.B("mColorAdapter");
        } else {
            colorPickerAdapter2 = colorPickerAdapter4;
        }
        colorPickerAdapter2.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-1, reason: not valid java name */
    public static final void m1604initView$lambda1(final GroupProfileView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        if (carbitMapView == null) {
            return;
        }
        Context context = this$0.getContext();
        Intrinsics.i(context, "context");
        String string = this$0.getResources().getString(R.string.group_nickname);
        Intrinsics.i(string, "resources.getString(R.string.group_nickname)");
        CarbitMapView.startView$default(carbitMapView, new CommonInputView(context, null, string, null, this$0.nickName, null, InputType.TEXT, 0, null, new Function1<String, Boolean>() { // from class: com.carbit.map.sdk.ui.view.group.GroupProfileView$initView$2$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable String str) {
                if (str != null && str.length() != 0) {
                    this.this$0.setNickName(str);
                }
                return Boolean.TRUE;
            }
        }, FtpReply.REPLY_426_CONNECTION_CLOSED_TRANSFER_ABORTED, null), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-2, reason: not valid java name */
    public static final void m1605initView$lambda2(final GroupProfileView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        GroupManager groupManager = GroupManager.INSTANCE;
        String str = this$0.nickName;
        ColorPickerAdapter colorPickerAdapter = this$0.mColorAdapter;
        if (colorPickerAdapter == null) {
            Intrinsics.B("mColorAdapter");
            colorPickerAdapter = null;
        }
        groupManager.setUserSetting(new SetUserSettingRequest(0L, str, colorPickerAdapter.getSeleted().getValue(), 1, null), new ResponseUiCallback<UserSettingResponse>() { // from class: com.carbit.map.sdk.ui.view.group.GroupProfileView$initView$4$1
            @Override // com.carbit.group.callback.ResponseCallback
            public void onFailure(@NotNull ErrorResponse error) {
                Intrinsics.j(error, "error");
            }

            @Override // com.carbit.group.callback.ResponseCallback
            public void onResponse(@Nullable UserSettingResponse response) {
                this.this$0.finish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setNickName(String str) {
        getMBinding().setNickName(str);
        this.nickName = str;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnSaveCallback() {
        return this.onSaveCallback;
    }

    public final void setOnSaveCallback(@Nullable Function1<? super Boolean, Unit> function1) {
        this.onSaveCallback = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupProfileView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
    }

    public /* synthetic */ GroupProfileView(Context context, AttributeSet attributeSet, Function1 function1, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, (i7 & 4) != 0 ? null : function1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupProfileView(@NotNull Context context, @Nullable AttributeSet attributeSet, @Nullable Function1<? super Boolean, Unit> function1) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        this.onSaveCallback = function1;
        this.nickName = "";
        inflate(R.layout.view_group_profile);
        initView();
    }
}
