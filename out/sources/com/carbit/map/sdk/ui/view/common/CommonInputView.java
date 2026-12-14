package com.carbit.map.sdk.ui.view.common;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.mediarouter.media.MediaRouterJellybean;
import com.blankj.utilcode.util.KeyboardUtils;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewCommonInputBinding;
import com.carbit.map.sdk.enums.InputType;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import com.carbit.map.sdk.utils.ViewExtensionsKt;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u001d\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BÂ\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012<\b\u0002\u0010\u0010\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0011\u0012'\b\u0002\u0010\u0019\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a¢\u0006\u0002\u0010\u001cJ\b\u00106\u001a\u00020\u0018H\u0016J\b\u00107\u001a\u00020\u0018H\u0002RN\u0010\u0010\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\n\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\"\"\u0004\b&\u0010$R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R9\u0010\u0019\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\"\"\u0004\b4\u0010$R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\"¨\u00068"}, d2 = {"Lcom/carbit/map/sdk/ui/view/common/CommonInputView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewCommonInputBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", H5PersonalNormalWebCover.KEY_TITLE, "", "text", "hint", "btnText", "inputType", "Lcom/carbit/map/sdk/enums/InputType;", "minLen", "", "afterTextChanged", "Lkotlin/Function2;", "Landroid/text/Editable;", "Lkotlin/ParameterName;", "name", bc.aH, "Landroid/widget/TextView;", "btn", "", "onSaveCallback", "Lkotlin/Function1;", "", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/carbit/map/sdk/enums/InputType;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "getAfterTextChanged", "()Lkotlin/jvm/functions/Function2;", "setAfterTextChanged", "(Lkotlin/jvm/functions/Function2;)V", "getBtnText", "()Ljava/lang/String;", "setBtnText", "(Ljava/lang/String;)V", "getHint", "setHint", "getInputType", "()Lcom/carbit/map/sdk/enums/InputType;", "setInputType", "(Lcom/carbit/map/sdk/enums/InputType;)V", "getMinLen", "()I", "setMinLen", "(I)V", "getOnSaveCallback", "()Lkotlin/jvm/functions/Function1;", "setOnSaveCallback", "(Lkotlin/jvm/functions/Function1;)V", "getText", "setText", "getTitle", "finish", "initView", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CommonInputView extends CustomView<ViewCommonInputBinding> {

    @Nullable
    private Function2<? super Editable, ? super TextView, Unit> afterTextChanged;

    @Nullable
    private String btnText;

    @Nullable
    private String hint;

    @NotNull
    private InputType inputType;
    private int minLen;

    @Nullable
    private Function1<? super String, Boolean> onSaveCallback;

    @Nullable
    private String text;

    @NotNull
    private final String title;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InputType.values().length];
            iArr[InputType.TEXT.ordinal()] = 1;
            iArr[InputType.NUMBER.ordinal()] = 2;
            iArr[InputType.COORDINATE.ordinal()] = 3;
            iArr[InputType.PASSCODE.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonInputView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull String title) {
        this(context, attributeSet, title, null, null, null, null, 0, null, null, 1016, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(title, "title");
    }

    private final void initView() {
        Unit unit;
        getMBinding().setTitle(this.title);
        getMBinding().edtInput.setText(this.text);
        getMBinding().edtInput.setHint(this.hint);
        getMBinding().edtInput.setAfterTextChanged(new TextViewBindingAdapter.AfterTextChanged() { // from class: com.carbit.map.sdk.ui.view.common.o
            @Override // androidx.databinding.adapters.TextViewBindingAdapter.AfterTextChanged
            public final void afterTextChanged(Editable editable) {
                CommonInputView.m1511initView$lambda0(this.f1988a, editable);
            }
        });
        getMBinding().btnSave.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.common.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommonInputView.m1512initView$lambda1(this.f1989b, view);
            }
        });
        String str = this.btnText;
        if (str == null) {
            unit = null;
        } else {
            getMBinding().btnSave.setText(str);
            unit = Unit.f48771a;
        }
        if (unit == null) {
            getMBinding().btnSave.setText(R.string.save);
        }
        setOnTouchListener(new View.OnTouchListener() { // from class: com.carbit.map.sdk.ui.view.common.q
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return CommonInputView.m1513initView$lambda4(this.f1990b, view, motionEvent);
            }
        });
        int i7 = WhenMappings.$EnumSwitchMapping$0[this.inputType.ordinal()];
        if (i7 == 1) {
            getMBinding().edtInput.asTextType();
        } else if (i7 == 2) {
            getMBinding().edtInput.asNumberType();
        } else if (i7 == 3) {
            getMBinding().edtInput.asCoordinateType();
        } else if (i7 == 4) {
            getMBinding().edtInput.asPasscodeType();
        }
        getMBinding().edtInput.getEditText().post(new Runnable() { // from class: com.carbit.map.sdk.ui.view.common.r
            @Override // java.lang.Runnable
            public final void run() {
                CommonInputView.m1514initView$lambda7(this.f1991b);
            }
        });
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(getMBinding().toolbar, 0);
        }
        post(new Runnable() { // from class: com.carbit.map.sdk.ui.view.common.s
            @Override // java.lang.Runnable
            public final void run() {
                CommonInputView.m1517initView$lambda8(this.f1992b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-0, reason: not valid java name */
    public static final void m1511initView$lambda0(CommonInputView this$0, Editable editable) {
        CharSequence charSequenceY0;
        Intrinsics.j(this$0, "this$0");
        if (this$0.getAfterTextChanged() == null) {
            this$0.getMBinding().btnSave.setEnabled((editable == null || (charSequenceY0 = StringsKt__StringsKt.Y0(editable)) == null || charSequenceY0.length() <= 0) ? false : true);
            return;
        }
        Function2<Editable, TextView, Unit> afterTextChanged = this$0.getAfterTextChanged();
        if (afterTextChanged == null) {
            return;
        }
        TextView textView = this$0.getMBinding().btnSave;
        Intrinsics.i(textView, "mBinding.btnSave");
        afterTextChanged.invoke(editable, textView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-1, reason: not valid java name */
    public static final void m1512initView$lambda1(CommonInputView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        Function1<String, Boolean> onSaveCallback = this$0.getOnSaveCallback();
        if (onSaveCallback != null) {
            String text = this$0.getMBinding().edtInput.getText();
            if (((Boolean) onSaveCallback.invoke(text == null ? null : StringsKt__StringsKt.Y0(text).toString())).booleanValue()) {
                this$0.finish();
                return;
            }
        }
        this$0.hideSoftInput(this$0.getMBinding().edtInput.getEditText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-4, reason: not valid java name */
    public static final boolean m1513initView$lambda4(CommonInputView this$0, View view, MotionEvent motionEvent) {
        Intrinsics.j(this$0, "this$0");
        this$0.hideSoftInput(this$0.getMBinding().edtInput.getEditText());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-7, reason: not valid java name */
    public static final void m1514initView$lambda7(final CommonInputView this$0) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        if ((carbitMapView == null ? null : carbitMapView.getEditTextAttachCallback()) == null) {
            CarbitMapView carbitMapView2 = this$0.getCarbitMapView();
            if ((carbitMapView2 != null ? carbitMapView2.getEditTextDetachCallback() : null) == null) {
                if (CarbitMapSDK.INSTANCE.getAutoShowKeyboard()) {
                    KeyboardUtils.showSoftInput(this$0.getMBinding().edtInput.getEditText());
                    return;
                }
                return;
            }
        }
        this$0.getMBinding().edtInput.setShowClear(false);
        this$0.getMBinding().edtInput.getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.carbit.map.sdk.ui.view.common.m
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z6) {
                CommonInputView.m1515initView$lambda7$lambda5(this.f1986a, view, z6);
            }
        });
        this$0.getMBinding().edtInput.getEditText().setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.common.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommonInputView.m1516initView$lambda7$lambda6(this.f1987b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-7$lambda-5, reason: not valid java name */
    public static final void m1515initView$lambda7$lambda5(final CommonInputView this$0, View view, boolean z6) {
        Function1<EditText, Unit> editTextDetachCallback;
        Function4<EditText, String, Integer, Function0<Unit>, Unit> editTextAttachCallback;
        Intrinsics.j(this$0, "this$0");
        if (z6) {
            CarbitMapView carbitMapView = this$0.getCarbitMapView();
            if (carbitMapView == null || (editTextAttachCallback = carbitMapView.getEditTextAttachCallback()) == null) {
                return;
            }
            editTextAttachCallback.invoke(this$0.getMBinding().edtInput.getEditText(), this$0.getMBinding().btnSave.getText().toString(), Integer.valueOf(this$0.getMinLen()), new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.common.CommonInputView$initView$6$1$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1518invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1518invoke() {
                    this.this$0.getMBinding().btnSave.performClick();
                }
            });
            return;
        }
        CarbitMapView carbitMapView2 = this$0.getCarbitMapView();
        if (carbitMapView2 == null || (editTextDetachCallback = carbitMapView2.getEditTextDetachCallback()) == null) {
            return;
        }
        editTextDetachCallback.invoke(this$0.getMBinding().edtInput.getEditText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-7$lambda-6, reason: not valid java name */
    public static final void m1516initView$lambda7$lambda6(final CommonInputView this$0, View view) {
        Function4<EditText, String, Integer, Function0<Unit>, Unit> editTextAttachCallback;
        Intrinsics.j(this$0, "this$0");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        if (carbitMapView == null || (editTextAttachCallback = carbitMapView.getEditTextAttachCallback()) == null) {
            return;
        }
        editTextAttachCallback.invoke(this$0.getMBinding().edtInput.getEditText(), this$0.getMBinding().btnSave.getText().toString(), Integer.valueOf(this$0.getMinLen()), new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.common.CommonInputView$initView$6$2$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1519invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1519invoke() {
                this.this$0.getMBinding().btnSave.performClick();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-8, reason: not valid java name */
    public static final void m1517initView$lambda8(CommonInputView this$0) {
        Intrinsics.j(this$0, "this$0");
        ClearEditTextView clearEditTextView = this$0.getMBinding().edtInput;
        Intrinsics.i(clearEditTextView, "mBinding.edtInput");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        ViewExtensionsKt.constrainPercentWidth(clearEditTextView, (carbitMapView == null || carbitMapView.getLand()) ? 0.8f : 0.9f);
        TextView textView = this$0.getMBinding().btnSave;
        Intrinsics.i(textView, "mBinding.btnSave");
        CarbitMapView carbitMapView2 = this$0.getCarbitMapView();
        ViewExtensionsKt.constrainPercentWidth(textView, (carbitMapView2 == null || carbitMapView2.getLand()) ? 0.4f : 0.8f);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void finish() {
        hideSoftInput(getMBinding().edtInput.getEditText());
        super.finish();
    }

    @Nullable
    public final Function2<Editable, TextView, Unit> getAfterTextChanged() {
        return this.afterTextChanged;
    }

    @Nullable
    public final String getBtnText() {
        return this.btnText;
    }

    @Nullable
    public final String getHint() {
        return this.hint;
    }

    @NotNull
    public final InputType getInputType() {
        return this.inputType;
    }

    public final int getMinLen() {
        return this.minLen;
    }

    @Nullable
    public final Function1<String, Boolean> getOnSaveCallback() {
        return this.onSaveCallback;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setAfterTextChanged(@Nullable Function2<? super Editable, ? super TextView, Unit> function2) {
        this.afterTextChanged = function2;
    }

    public final void setBtnText(@Nullable String str) {
        this.btnText = str;
    }

    public final void setHint(@Nullable String str) {
        this.hint = str;
    }

    public final void setInputType(@NotNull InputType inputType) {
        Intrinsics.j(inputType, "<set-?>");
        this.inputType = inputType;
    }

    public final void setMinLen(int i7) {
        this.minLen = i7;
    }

    public final void setOnSaveCallback(@Nullable Function1<? super String, Boolean> function1) {
        this.onSaveCallback = function1;
    }

    public final void setText(@Nullable String str) {
        this.text = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonInputView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull String title, @Nullable String str) {
        this(context, attributeSet, title, str, null, null, null, 0, null, null, 1008, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(title, "title");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonInputView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull String title, @Nullable String str, @Nullable String str2) {
        this(context, attributeSet, title, str, str2, null, null, 0, null, null, 992, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(title, "title");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonInputView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull String title, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this(context, attributeSet, title, str, str2, str3, null, 0, null, null, 960, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(title, "title");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonInputView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull String title, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull InputType inputType) {
        this(context, attributeSet, title, str, str2, str3, inputType, 0, null, null, MediaRouterJellybean.DEVICE_OUT_BLUETOOTH, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(title, "title");
        Intrinsics.j(inputType, "inputType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonInputView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull String title, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull InputType inputType, int i7) {
        this(context, attributeSet, title, str, str2, str3, inputType, i7, null, null, 768, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(title, "title");
        Intrinsics.j(inputType, "inputType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonInputView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull String title, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull InputType inputType, int i7, @Nullable Function2<? super Editable, ? super TextView, Unit> function2) {
        this(context, attributeSet, title, str, str2, str3, inputType, i7, function2, null, 512, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(title, "title");
        Intrinsics.j(inputType, "inputType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonInputView(@NotNull Context context, @NotNull String title) {
        this(context, null, title, null, null, null, null, 0, null, null, 1018, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(title, "title");
    }

    public /* synthetic */ CommonInputView(Context context, AttributeSet attributeSet, String str, String str2, String str3, String str4, InputType inputType, int i7, Function2 function2, Function1 function1, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i8 & 2) != 0 ? null : attributeSet, str, (i8 & 8) != 0 ? null : str2, (i8 & 16) != 0 ? null : str3, (i8 & 32) != 0 ? null : str4, (i8 & 64) != 0 ? InputType.TEXT : inputType, (i8 & 128) != 0 ? 0 : i7, (i8 & 256) != 0 ? null : function2, (i8 & 512) != 0 ? null : function1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonInputView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull String title, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull InputType inputType, int i7, @Nullable Function2<? super Editable, ? super TextView, Unit> function2, @Nullable Function1<? super String, Boolean> function1) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(title, "title");
        Intrinsics.j(inputType, "inputType");
        this.title = title;
        this.text = str;
        this.hint = str2;
        this.btnText = str3;
        this.inputType = inputType;
        this.minLen = i7;
        this.afterTextChanged = function2;
        this.onSaveCallback = function1;
        inflate(R.layout.view_common_input);
        initView();
    }
}
