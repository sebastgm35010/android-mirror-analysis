package com.carbit.map.sdk.ui.view.group;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.blankj.utilcode.util.KeyboardUtils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.group.GroupManager;
import com.carbit.group.bean.ErrorResponse;
import com.carbit.group.bean.Group;
import com.carbit.group.bean.JoinType;
import com.carbit.group.bean.http.GroupJoinResponse;
import com.carbit.group.callback.ResponseUiCallback;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.CarbitMapSDKKt;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewGroupPassInputBinding;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import com.carbit.map.sdk.utils.GroupUtil;
import com.carbit.map.sdk.utils.ViewExtensionsKt;
import com.lxj.xpopup.impl.LoadingPopupView;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bb\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012'\b\u0002\u0010\r\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e¢\u0006\u0002\u0010\u0012J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\u0018\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\bH\u0002J\b\u0010#\u001a\u00020\u001eH\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0013R9\u0010\r\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\n\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006$"}, d2 = {"Lcom/carbit/map/sdk/ui/view/group/GroupPassInputView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewGroupPassInputBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", H5PersonalNormalWebCover.KEY_TITLE, "", "isJoin", "", "roomId", "", "onSaveCallback", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", bc.aH, "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/String;ZLjava/lang/Long;Lkotlin/jvm/functions/Function1;)V", "()Z", "getOnSaveCallback", "()Lkotlin/jvm/functions/Function1;", "setOnSaveCallback", "(Lkotlin/jvm/functions/Function1;)V", "getRoomId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTitle", "()Ljava/lang/String;", "finish", "", "initView", "join", "id", "joinPasswd", "onAttachedToWindow", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupPassInputView extends CustomView<ViewGroupPassInputBinding> {
    private final boolean isJoin;

    @Nullable
    private Function1<? super String, Boolean> onSaveCallback;

    @Nullable
    private final Long roomId;

    @NotNull
    private final String title;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupPassInputView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull String title) {
        this(context, attributeSet, title, false, null, null, 56, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(title, "title");
    }

    private final void initView() {
        getMBinding().setTitle(this.title);
        getMBinding().setIsJoin(Boolean.valueOf(this.isJoin));
        if (!this.isJoin) {
            getMBinding().btnSave.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.d0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GroupPassInputView.m1593initView$lambda0(this.f2026b, view);
                }
            });
        }
        setOnTouchListener(new View.OnTouchListener() { // from class: com.carbit.map.sdk.ui.view.group.e0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return GroupPassInputView.m1594initView$lambda1(this.f2028b, view, motionEvent);
            }
        });
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(getMBinding().toolbar, 0);
        }
        getMBinding().setAfterTextChanged(new TextViewBindingAdapter.AfterTextChanged() { // from class: com.carbit.map.sdk.ui.view.group.f0
            @Override // androidx.databinding.adapters.TextViewBindingAdapter.AfterTextChanged
            public final void afterTextChanged(Editable editable) {
                GroupPassInputView.m1595initView$lambda2(this.f2030a, editable);
            }
        });
        final EditText editText = getMBinding().edtInput;
        editText.post(new Runnable() { // from class: com.carbit.map.sdk.ui.view.group.g0
            @Override // java.lang.Runnable
            public final void run() {
                GroupPassInputView.m1596initView$lambda6$lambda5(this.f2032b, editText);
            }
        });
        post(new Runnable() { // from class: com.carbit.map.sdk.ui.view.group.h0
            @Override // java.lang.Runnable
            public final void run() {
                GroupPassInputView.m1599initView$lambda7(this.f2034b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-0, reason: not valid java name */
    public static final void m1593initView$lambda0(GroupPassInputView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        Function1<String, Boolean> onSaveCallback = this$0.getOnSaveCallback();
        if (onSaveCallback != null && ((Boolean) onSaveCallback.invoke(this$0.getMBinding().edtInput.getText().toString())).booleanValue()) {
            this$0.finish();
            return;
        }
        EditText editText = this$0.getMBinding().edtInput;
        Intrinsics.i(editText, "mBinding.edtInput");
        this$0.hideSoftInput(editText);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-1, reason: not valid java name */
    public static final boolean m1594initView$lambda1(GroupPassInputView this$0, View view, MotionEvent motionEvent) {
        Intrinsics.j(this$0, "this$0");
        EditText editText = this$0.getMBinding().edtInput;
        Intrinsics.i(editText, "mBinding.edtInput");
        this$0.hideSoftInput(editText);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-2, reason: not valid java name */
    public static final void m1595initView$lambda2(final GroupPassInputView this$0, final Editable editable) {
        Intrinsics.j(this$0, "this$0");
        if (editable.length() < 4) {
            this$0.getMBinding().setSaveEnable(Boolean.FALSE);
            return;
        }
        EditText editText = this$0.getMBinding().edtInput;
        Intrinsics.i(editText, "mBinding.edtInput");
        this$0.hideSoftInput(editText);
        this$0.getMBinding().edtInput.clearFocus();
        if (this$0.getIsJoin()) {
            CarbitMapSDKKt.verifyNetWork$default(null, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupPassInputView$initView$3$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1600invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1600invoke() {
                    GroupPassInputView groupPassInputView = this.this$0;
                    Long roomId = groupPassInputView.getRoomId();
                    Intrinsics.g(roomId);
                    groupPassInputView.join(roomId.longValue(), editable.toString());
                }
            }, 3, null);
        } else {
            this$0.getMBinding().setSaveEnable(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-6$lambda-5, reason: not valid java name */
    public static final void m1596initView$lambda6$lambda5(final GroupPassInputView this$0, final EditText edt) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(edt, "$edt");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        if ((carbitMapView == null ? null : carbitMapView.getEditTextAttachCallback()) != null) {
            CarbitMapView carbitMapView2 = this$0.getCarbitMapView();
            if ((carbitMapView2 != null ? carbitMapView2.getEditTextDetachCallback() : null) != null) {
                edt.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.carbit.map.sdk.ui.view.group.b0
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z6) {
                        GroupPassInputView.m1597initView$lambda6$lambda5$lambda3(this.f2020a, edt, view, z6);
                    }
                });
                edt.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.group.c0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GroupPassInputView.m1598initView$lambda6$lambda5$lambda4(this.f2023b, edt, view);
                    }
                });
                return;
            }
        }
        if (CarbitMapSDK.INSTANCE.getAutoShowKeyboard()) {
            KeyboardUtils.showSoftInput(this$0.getMBinding().edtInput);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-6$lambda-5$lambda-3, reason: not valid java name */
    public static final void m1597initView$lambda6$lambda5$lambda3(final GroupPassInputView this$0, EditText edt, View view, boolean z6) {
        Function1<EditText, Unit> editTextDetachCallback;
        Function4<EditText, String, Integer, Function0<Unit>, Unit> editTextAttachCallback;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(edt, "$edt");
        if (z6) {
            CarbitMapView carbitMapView = this$0.getCarbitMapView();
            if (carbitMapView == null || (editTextAttachCallback = carbitMapView.getEditTextAttachCallback()) == null) {
                return;
            }
            editTextAttachCallback.invoke(edt, this$0.getMBinding().btnSave.getText().toString(), 0, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupPassInputView$initView$4$1$1$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1601invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1601invoke() {
                    this.this$0.getMBinding().btnSave.performClick();
                }
            });
            return;
        }
        CarbitMapView carbitMapView2 = this$0.getCarbitMapView();
        if (carbitMapView2 == null || (editTextDetachCallback = carbitMapView2.getEditTextDetachCallback()) == null) {
            return;
        }
        editTextDetachCallback.invoke(edt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-6$lambda-5$lambda-4, reason: not valid java name */
    public static final void m1598initView$lambda6$lambda5$lambda4(final GroupPassInputView this$0, EditText edt, View view) {
        Function4<EditText, String, Integer, Function0<Unit>, Unit> editTextAttachCallback;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(edt, "$edt");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        if (carbitMapView == null || (editTextAttachCallback = carbitMapView.getEditTextAttachCallback()) == null) {
            return;
        }
        editTextAttachCallback.invoke(edt, this$0.getMBinding().btnSave.getText().toString(), 0, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupPassInputView$initView$4$1$2$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1602invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1602invoke() {
                this.this$0.getMBinding().btnSave.performClick();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-7, reason: not valid java name */
    public static final void m1599initView$lambda7(GroupPassInputView this$0) {
        Intrinsics.j(this$0, "this$0");
        EditText editText = this$0.getMBinding().edtInput;
        Intrinsics.i(editText, "mBinding.edtInput");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        float f7 = 0.4f;
        ViewExtensionsKt.constrainPercentWidth(editText, (carbitMapView == null || carbitMapView.getLand()) ? 0.4f : 0.8f);
        TextView textView = this$0.getMBinding().btnSave;
        Intrinsics.i(textView, "mBinding.btnSave");
        CarbitMapView carbitMapView2 = this$0.getCarbitMapView();
        if (carbitMapView2 != null && !carbitMapView2.getLand()) {
            f7 = 0.8f;
        }
        ViewExtensionsKt.constrainPercentWidth(textView, f7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void join(long id, final String joinPasswd) {
        final LoadingPopupView loadingPopupViewShowLoadingDialog$default = XPopupUtil.showLoadingDialog$default(XPopupUtil.INSTANCE, null, 1, null);
        GroupUtil groupUtil = GroupUtil.INSTANCE;
        if (groupUtil.isConnected()) {
            groupUtil.exitGroup();
        }
        GroupManager.INSTANCE.groupJoin(id, joinPasswd, new ResponseUiCallback<GroupJoinResponse>() { // from class: com.carbit.map.sdk.ui.view.group.GroupPassInputView.join.1
            @Override // com.carbit.group.callback.ResponseCallback
            public void onFailure(@NotNull ErrorResponse error) {
                Intrinsics.j(error, "error");
                XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                xPopupUtil.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
                String message = error.getMessage();
                if (message != null) {
                    XPopupUtil.showToast$default(xPopupUtil, message, 0L, 2, null);
                }
                this.getMBinding().edtInput.setText((CharSequence) null);
            }

            @Override // com.carbit.group.callback.ResponseCallback
            public void onResponse(@Nullable GroupJoinResponse response) {
                if (response == null) {
                    return;
                }
                final String str = joinPasswd;
                final GroupPassInputView groupPassInputView = this;
                final LoadingPopupView loadingPopupView = loadingPopupViewShowLoadingDialog$default;
                response.getRoom().setJoinType(JoinType.NEEDPASSWD);
                response.getRoom().setJoinPasswd(str);
                GroupUtil.INSTANCE.groupConnect(response.getRoom(), response.getWsConnParams(), new Function1<String, Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupPassInputView$join$1$onResponse$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@Nullable String str2) {
                        XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                        xPopupUtil.dismissLoadingDialog(loadingPopupView);
                        if (str2 == null) {
                            return;
                        }
                        XPopupUtil.showToast$default(xPopupUtil, str2, 0L, 2, null);
                    }
                }, new Function1<Group, Unit>() { // from class: com.carbit.map.sdk.ui.view.group.GroupPassInputView$join$1$onResponse$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Group) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Group it) {
                        Intrinsics.j(it, "it");
                        XPopupUtil.INSTANCE.dismissLoadingDialog(loadingPopupView);
                        Function1<String, Boolean> onSaveCallback = groupPassInputView.getOnSaveCallback();
                        if (onSaveCallback == null) {
                            return;
                        }
                    }
                });
                groupPassInputView.finish();
            }
        });
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void finish() {
        EditText editText = getMBinding().edtInput;
        Intrinsics.i(editText, "mBinding.edtInput");
        hideSoftInput(editText);
        super.finish();
    }

    @Nullable
    public final Function1<String, Boolean> getOnSaveCallback() {
        return this.onSaveCallback;
    }

    @Nullable
    public final Long getRoomId() {
        return this.roomId;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: isJoin, reason: from getter */
    public final boolean getIsJoin() {
        return this.isJoin;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public final void setOnSaveCallback(@Nullable Function1<? super String, Boolean> function1) {
        this.onSaveCallback = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupPassInputView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull String title, boolean z6) {
        this(context, attributeSet, title, z6, null, null, 48, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(title, "title");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupPassInputView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull String title, boolean z6, @Nullable Long l6) {
        this(context, attributeSet, title, z6, l6, null, 32, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(title, "title");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupPassInputView(@NotNull Context context, @NotNull String title) {
        this(context, null, title, false, null, null, 58, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(title, "title");
    }

    public /* synthetic */ GroupPassInputView(Context context, AttributeSet attributeSet, String str, boolean z6, Long l6, Function1 function1, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, str, (i7 & 8) != 0 ? false : z6, (i7 & 16) != 0 ? null : l6, (i7 & 32) != 0 ? null : function1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupPassInputView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull String title, boolean z6, @Nullable Long l6, @Nullable Function1<? super String, Boolean> function1) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(title, "title");
        this.title = title;
        this.isJoin = z6;
        this.roomId = l6;
        this.onSaveCallback = function1;
        inflate(R.layout.view_group_pass_input);
        initView();
    }
}
