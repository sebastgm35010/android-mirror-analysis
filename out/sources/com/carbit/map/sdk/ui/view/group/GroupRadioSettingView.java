package com.carbit.map.sdk.ui.view.group;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.blankj.utilcode.util.GsonUtils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.group.GroupManager;
import com.carbit.group.bean.ErrorResponse;
import com.carbit.group.bean.Group;
import com.carbit.group.bean.GroupRadioInfo;
import com.carbit.group.bean.http.GroupSetParamsResponse;
import com.carbit.group.callback.ResponseUiCallback;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewGroupRadioSettingBinding;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0002J\b\u0010\u001d\u001a\u00020\u001bH\u0014J\b\u0010\u001e\u001a\u00020\u001bH\u0014J\u0010\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!H\u0007J\b\u0010\"\u001a\u00020\u001bH\u0002J\b\u0010#\u001a\u00020\u001bH\u0002J\b\u0010$\u001a\u00020\u001bH\u0002R \u0010\n\u001a\u0004\u0018\u00010\u000b8FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0013\u001a\u0004\u0018\u00010\u00148FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/carbit/map/sdk/ui/view/group/GroupRadioSettingView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewGroupRadioSettingBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "group", "Lcom/carbit/group/bean/Group;", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/carbit/group/bean/Group;)V", "colorCode", "", "getColorCode", "()Ljava/lang/Integer;", "setColorCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getGroup", "()Lcom/carbit/group/bean/Group;", "radioFrequency", "", "getRadioFrequency", "()Ljava/lang/Double;", "setRadioFrequency", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "finish", "", "initView", "onAttachedToWindow", "onDetachedFromWindow", "onMessageEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/carbit/map/sdk/eventbus/MessageEvent;", "refreshGroupInfo", "saveEnable", "setGroupParams", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupRadioSettingView extends CustomView<ViewGroupRadioSettingBinding> {

    @Nullable
    private Integer colorCode;

    @NotNull
    private final Group group;

    @Nullable
    private Double radioFrequency;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupRadioSettingView(@NotNull Context context, @NotNull Group group) {
        this(context, null, group, 2, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(group, "group");
    }

    private final void initView() {
        getMBinding().edtRadioFrequency.setHint("400.0~470.0Mhz");
        getMBinding().edtColorCode.setHint("0~15");
        GroupRadioInfo groupRadioInfo = this.group.getGroupRadioInfo();
        if (groupRadioInfo != null) {
            getMBinding().edtRadioFrequency.setText(String.valueOf(groupRadioInfo.getRadioFrequency()));
            getMBinding().edtColorCode.setText(String.valueOf(groupRadioInfo.getColorCode()));
        }
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(getMBinding().toolbar, 0);
        }
        getMBinding().edtRadioFrequency.asCoordinateType();
        getMBinding().edtColorCode.asNumberType();
        getMBinding().edtRadioFrequency.setAfterTextChanged(new TextViewBindingAdapter.AfterTextChanged() { // from class: com.carbit.map.sdk.ui.view.group.l0
            @Override // androidx.databinding.adapters.TextViewBindingAdapter.AfterTextChanged
            public final void afterTextChanged(Editable editable) {
                GroupRadioSettingView.m1606initView$lambda1(this.f2043a, editable);
            }
        });
        getMBinding().edtColorCode.setAfterTextChanged(new TextViewBindingAdapter.AfterTextChanged() { // from class: com.carbit.map.sdk.ui.view.group.m0
            @Override // androidx.databinding.adapters.TextViewBindingAdapter.AfterTextChanged
            public final void afterTextChanged(Editable editable) {
                GroupRadioSettingView.m1607initView$lambda2(this.f2044a, editable);
            }
        });
        getMBinding().btnSave.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupRadioSettingView.m1608initView$lambda3(this.f2046b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-1, reason: not valid java name */
    public static final void m1606initView$lambda1(GroupRadioSettingView this$0, Editable editable) {
        Intrinsics.j(this$0, "this$0");
        this$0.saveEnable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-2, reason: not valid java name */
    public static final void m1607initView$lambda2(GroupRadioSettingView this$0, Editable editable) {
        Intrinsics.j(this$0, "this$0");
        this$0.saveEnable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-3, reason: not valid java name */
    public static final void m1608initView$lambda3(GroupRadioSettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.setGroupParams();
    }

    private final void refreshGroupInfo() {
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    private final void saveEnable() {
        boolean z6;
        TextView textView = getMBinding().btnSave;
        if (getRadioFrequency() == null || getColorCode() == null) {
            z6 = false;
        } else {
            Double radioFrequency = getRadioFrequency();
            Intrinsics.g(radioFrequency);
            double dDoubleValue = radioFrequency.doubleValue();
            if (400.0d > dDoubleValue || dDoubleValue > 470.0d) {
                z6 = false;
            } else {
                Integer colorCode = getColorCode();
                Intrinsics.g(colorCode);
                int iIntValue = colorCode.intValue();
                if (iIntValue < 0 || iIntValue > 15) {
                    z6 = false;
                } else {
                    z6 = true;
                }
            }
        }
        textView.setEnabled(z6);
    }

    private final void setGroupParams() {
        if (getRadioFrequency() == null || getColorCode() == null) {
            return;
        }
        Double radioFrequency = getRadioFrequency();
        Intrinsics.g(radioFrequency);
        double dDoubleValue = radioFrequency.doubleValue();
        if (400.0d > dDoubleValue || dDoubleValue > 470.0d) {
            return;
        }
        Integer colorCode = getColorCode();
        Intrinsics.g(colorCode);
        int iIntValue = colorCode.intValue();
        if (iIntValue < 0 || iIntValue > 15) {
            return;
        }
        Double radioFrequency2 = getRadioFrequency();
        Intrinsics.g(radioFrequency2);
        double dDoubleValue2 = radioFrequency2.doubleValue();
        Integer colorCode2 = getColorCode();
        Intrinsics.g(colorCode2);
        final String params = GsonUtils.toJson(new GroupRadioInfo(dDoubleValue2, colorCode2.intValue()));
        GroupManager groupManager = GroupManager.INSTANCE;
        long roomId = this.group.getRoomId();
        Intrinsics.i(params, "params");
        groupManager.groupParams(roomId, params, new ResponseUiCallback<GroupSetParamsResponse>() { // from class: com.carbit.map.sdk.ui.view.group.GroupRadioSettingView.setGroupParams.1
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
            public void onResponse(@Nullable GroupSetParamsResponse response) {
                GroupRadioSettingView.this.getGroup().setParams(params);
                GroupRadioSettingView.this.finish();
            }
        });
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void finish() {
        super.finish();
    }

    @Nullable
    public final Integer getColorCode() {
        String text = getMBinding().edtColorCode.getText();
        if (text == null || text.length() == 0) {
            return null;
        }
        return Integer.valueOf(Integer.parseInt(text));
    }

    @NotNull
    public final Group getGroup() {
        return this.group;
    }

    @Nullable
    public final Double getRadioFrequency() {
        String text = getMBinding().edtRadioFrequency.getText();
        if (text == null || text.length() == 0) {
            return null;
        }
        return Double.valueOf(Double.parseDouble(text));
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
        event.getType();
    }

    public final void setColorCode(@Nullable Integer num) {
        this.colorCode = num;
    }

    public final void setRadioFrequency(@Nullable Double d7) {
        this.radioFrequency = d7;
    }

    public /* synthetic */ GroupRadioSettingView(Context context, AttributeSet attributeSet, Group group, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, group);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupRadioSettingView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull Group group) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(group, "group");
        this.group = group;
        inflate(R.layout.view_group_radio_setting);
        initView();
        refreshGroupInfo();
    }
}
