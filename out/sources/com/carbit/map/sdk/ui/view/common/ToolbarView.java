package com.carbit.map.sdk.ui.view.common;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.blankj.utilcode.util.KeyboardUtils;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewToolbarBinding;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.skin.loader.SkinManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0013\u0018\u0000 S2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001SB\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010,\u001a\u00020-J\b\u0010.\u001a\u00020-H\u0014J\b\u0010/\u001a\u00020-H\u0014J\b\u00100\u001a\u00020-H\u0016J\u001a\u00101\u001a\u00020-2\b\u00102\u001a\u0004\u0018\u0001032\b\u00104\u001a\u0004\u0018\u000103J\u000e\u00105\u001a\u00020-2\u0006\u00102\u001a\u000203J\u0010\u00105\u001a\u00020-2\b\b\u0001\u00106\u001a\u00020\u000fJ\u000e\u00107\u001a\u00020-2\u0006\u00108\u001a\u000209J\u001a\u0010:\u001a\u00020-2\b\u0010;\u001a\u0004\u0018\u00010<2\b\u0010=\u001a\u0004\u0018\u00010<J3\u0010>\u001a\u00020-2\b\u0010?\u001a\u0004\u0018\u0001032\b\u0010@\u001a\u0004\u0018\u00010A2\b\u0010B\u001a\u0004\u0018\u00010A2\b\u0010C\u001a\u0004\u0018\u00010A¢\u0006\u0002\u0010DJ\u000e\u0010E\u001a\u00020-2\u0006\u0010F\u001a\u00020'J\u000e\u0010G\u001a\u00020-2\u0006\u0010F\u001a\u00020'J\u0010\u0010H\u001a\u00020-2\b\u0010I\u001a\u0004\u0018\u00010<J\u000e\u0010J\u001a\u00020-2\u0006\u0010K\u001a\u000209J\u0010\u0010L\u001a\u00020-2\b\u0010M\u001a\u0004\u0018\u00010<J\u0010\u0010N\u001a\u00020-2\b\b\u0001\u0010O\u001a\u00020\u000fJ\u0010\u0010N\u001a\u00020-2\b\u0010P\u001a\u0004\u0018\u00010<J\u000e\u0010Q\u001a\u00020-2\u0006\u0010Q\u001a\u000209J\u000e\u0010R\u001a\u00020-2\u0006\u0010K\u001a\u000209R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006T"}, d2 = {"Lcom/carbit/map/sdk/ui/view/common/ToolbarView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewToolbarBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "afterTextChanged", "Landroidx/databinding/adapters/TextViewBindingAdapter$AfterTextChanged;", "getAfterTextChanged", "()Landroidx/databinding/adapters/TextViewBindingAdapter$AfterTextChanged;", "setAfterTextChanged", "(Landroidx/databinding/adapters/TextViewBindingAdapter$AfterTextChanged;)V", "btnImageRightResId", "", "getBtnImageRightResId", "()I", "setBtnImageRightResId", "(I)V", "editTextView", "Lcom/carbit/map/sdk/ui/view/common/ClearEditTextView;", "getEditTextView", "()Lcom/carbit/map/sdk/ui/view/common/ClearEditTextView;", "setEditTextView", "(Lcom/carbit/map/sdk/ui/view/common/ClearEditTextView;)V", "rightImageButton", "Landroid/widget/ImageButton;", "getRightImageButton", "()Landroid/widget/ImageButton;", "setRightImageButton", "(Landroid/widget/ImageButton;)V", "rightTextButton", "Landroid/widget/TextView;", "getRightTextButton", "()Landroid/widget/TextView;", "setRightTextButton", "(Landroid/widget/TextView;)V", "toolbarBackClickListener", "Landroid/view/View$OnClickListener;", "getToolbarBackClickListener", "()Landroid/view/View$OnClickListener;", "setToolbarBackClickListener", "(Landroid/view/View$OnClickListener;)V", "clear", "", "onAttachedToWindow", "onDetachedFromWindow", "onThemeUpdate", "setBackImage", "drawable", "Landroid/graphics/drawable/Drawable;", "drawablePressed", "setBtnImageRight", "resid", "setBtnImageRightEnable", TypedValues.Custom.S_BOOLEAN, "", "setEditText", "text", "", "hint", "setEditTextDrawableLeft", "drawableLeft", "drawableLeftWidth", "", "drawableLeftHeight", "drawableLeftPadding", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V", "setOnBackClickListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnBtnImageRightClickListener", "setRightBtnText", "btnText", "setShowBtnImageRight", "show", "setSubTitle", "subTitle", "setTitle", "id", H5PersonalNormalWebCover.KEY_TITLE, "showEditText", "showUnderLine", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ToolbarView extends CustomView<ViewToolbarBinding> {

    @NotNull
    private static final String TAG = "ToolbarView";

    @Nullable
    private TextViewBindingAdapter.AfterTextChanged afterTextChanged;
    private int btnImageRightResId;

    @NotNull
    private ClearEditTextView editTextView;

    @NotNull
    private ImageButton rightImageButton;

    @NotNull
    private TextView rightTextButton;

    @Nullable
    private View.OnClickListener toolbarBackClickListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ToolbarView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.j(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showEditText$lambda-1, reason: not valid java name */
    public static final void m1542showEditText$lambda1(ToolbarView this$0, Editable it) {
        Intrinsics.j(this$0, "this$0");
        ViewToolbarBinding mBinding = this$0.getMBinding();
        Intrinsics.i(it, "it");
        mBinding.setBtnTextRightEnabled(Boolean.valueOf(!StringsKt__StringsKt.c0(it)));
        TextViewBindingAdapter.AfterTextChanged afterTextChanged = this$0.getAfterTextChanged();
        if (afterTextChanged == null) {
            return;
        }
        afterTextChanged.afterTextChanged(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showEditText$lambda-2, reason: not valid java name */
    public static final void m1543showEditText$lambda2(final ToolbarView this$0, View view, boolean z6) {
        Function1<EditText, Unit> editTextDetachCallback;
        Function4<EditText, String, Integer, Function0<Unit>, Unit> editTextAttachCallback;
        Intrinsics.j(this$0, "this$0");
        if (z6) {
            CarbitMapView carbitMapView = this$0.getCarbitMapView();
            if (carbitMapView == null || (editTextAttachCallback = carbitMapView.getEditTextAttachCallback()) == null) {
                return;
            }
            editTextAttachCallback.invoke(this$0.getEditTextView().getEditText(), this$0.getRightTextButton().getText().toString(), 0, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.common.ToolbarView$showEditText$2$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1546invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1546invoke() {
                    this.this$0.getRightTextButton().performClick();
                }
            });
            return;
        }
        CarbitMapView carbitMapView2 = this$0.getCarbitMapView();
        if (carbitMapView2 == null || (editTextDetachCallback = carbitMapView2.getEditTextDetachCallback()) == null) {
            return;
        }
        editTextDetachCallback.invoke(this$0.getEditTextView().getEditText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showEditText$lambda-3, reason: not valid java name */
    public static final void m1544showEditText$lambda3(final ToolbarView this$0, View view) {
        Function4<EditText, String, Integer, Function0<Unit>, Unit> editTextAttachCallback;
        Intrinsics.j(this$0, "this$0");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        if (carbitMapView == null || (editTextAttachCallback = carbitMapView.getEditTextAttachCallback()) == null) {
            return;
        }
        editTextAttachCallback.invoke(this$0.getEditTextView().getEditText(), this$0.getRightTextButton().getText().toString(), 0, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.common.ToolbarView$showEditText$3$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1547invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1547invoke() {
                this.this$0.getRightTextButton().performClick();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showEditText$lambda-4, reason: not valid java name */
    public static final void m1545showEditText$lambda4(ToolbarView this$0) {
        Intrinsics.j(this$0, "this$0");
        KeyboardUtils.showSoftInput(this$0.getMBinding().edtInput.getEditText());
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    public final void clear() {
        getMBinding().setTitle(null);
        getMBinding().setSubTitle(null);
        getMBinding().setBtnImageRightDrawable(null);
        getMBinding().setShowEditText(Boolean.FALSE);
        getMBinding().setBtnTextRightText(null);
    }

    @Nullable
    public final TextViewBindingAdapter.AfterTextChanged getAfterTextChanged() {
        return this.afterTextChanged;
    }

    public final int getBtnImageRightResId() {
        return this.btnImageRightResId;
    }

    @NotNull
    public final ClearEditTextView getEditTextView() {
        return this.editTextView;
    }

    @NotNull
    public final ImageButton getRightImageButton() {
        return this.rightImageButton;
    }

    @NotNull
    public final TextView getRightTextButton() {
        return this.rightTextButton;
    }

    @Nullable
    public final View.OnClickListener getToolbarBackClickListener() {
        return this.toolbarBackClickListener;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.toolbarBackClickListener == null && (getParent().getParent() instanceof CustomView)) {
            ViewParent parent = getParent().getParent();
            if (parent == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.ui.view.CustomView<*>");
            }
            this.toolbarBackClickListener = ((CustomView) parent).getBackClickListener();
        }
        if (this.toolbarBackClickListener == null) {
            return;
        }
        getMBinding().btnBack.setOnClickListener(getToolbarBackClickListener());
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onThemeUpdate() {
        super.onThemeUpdate();
        int i7 = this.btnImageRightResId;
        if (i7 > 0) {
            setBtnImageRight(i7);
        }
    }

    public final void setAfterTextChanged(@Nullable TextViewBindingAdapter.AfterTextChanged afterTextChanged) {
        this.afterTextChanged = afterTextChanged;
    }

    public final void setBackImage(@Nullable Drawable drawable, @Nullable Drawable drawablePressed) {
        getMBinding().setBackImageDrawable(drawable);
        getMBinding().setBackImagePressedDrawable(drawablePressed);
    }

    public final void setBtnImageRight(@NotNull Drawable drawable) {
        Intrinsics.j(drawable, "drawable");
        getMBinding().setBtnImageRightDrawable(drawable);
    }

    public final void setBtnImageRightEnable(boolean z6) {
        getMBinding().setBtnImageRightEnabled(Boolean.valueOf(z6));
    }

    public final void setBtnImageRightResId(int i7) {
        this.btnImageRightResId = i7;
    }

    public final void setEditText(@Nullable String text, @Nullable String hint) {
        getMBinding().edtInput.asTextType();
        getMBinding().edtInput.setText(text);
        getMBinding().edtInput.setHint(hint);
    }

    public final void setEditTextDrawableLeft(@Nullable Drawable drawableLeft, @Nullable Float drawableLeftWidth, @Nullable Float drawableLeftHeight, @Nullable Float drawableLeftPadding) {
        getMBinding().edtInput.editTextDrawableLeft(drawableLeft, drawableLeftWidth, drawableLeftHeight, drawableLeftPadding);
    }

    public final void setEditTextView(@NotNull ClearEditTextView clearEditTextView) {
        Intrinsics.j(clearEditTextView, "<set-?>");
        this.editTextView = clearEditTextView;
    }

    public final void setOnBackClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.j(listener, "listener");
        this.toolbarBackClickListener = listener;
        getMBinding().btnBack.setOnClickListener(this.toolbarBackClickListener);
    }

    public final void setOnBtnImageRightClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.j(listener, "listener");
        getMBinding().btnImageRight.setOnClickListener(listener);
    }

    public final void setRightBtnText(@Nullable String btnText) {
        getMBinding().setBtnTextRightText(btnText);
    }

    public final void setRightImageButton(@NotNull ImageButton imageButton) {
        Intrinsics.j(imageButton, "<set-?>");
        this.rightImageButton = imageButton;
    }

    public final void setRightTextButton(@NotNull TextView textView) {
        Intrinsics.j(textView, "<set-?>");
        this.rightTextButton = textView;
    }

    public final void setShowBtnImageRight(boolean show) {
        getMBinding().setShowBtnImageRight(Boolean.valueOf(show));
        getMBinding().setBtnImageRightEnabled(Boolean.valueOf(show));
    }

    public final void setSubTitle(@Nullable String subTitle) {
        getMBinding().setSubTitle(subTitle);
    }

    public final void setTitle(@StringRes int id) {
        getMBinding().setTitle(getResources().getString(id));
    }

    public final void setToolbarBackClickListener(@Nullable View.OnClickListener onClickListener) {
        this.toolbarBackClickListener = onClickListener;
    }

    public final void showEditText(boolean showEditText) {
        getMBinding().setShowEditText(Boolean.valueOf(showEditText));
        getMBinding().edtInput.setAfterTextChanged(showEditText ? new TextViewBindingAdapter.AfterTextChanged() { // from class: com.carbit.map.sdk.ui.view.common.h0
            @Override // androidx.databinding.adapters.TextViewBindingAdapter.AfterTextChanged
            public final void afterTextChanged(Editable editable) {
                ToolbarView.m1542showEditText$lambda1(this.f1978a, editable);
            }
        } : null);
        if (showEditText) {
            CarbitMapView carbitMapView = getCarbitMapView();
            if ((carbitMapView == null ? null : carbitMapView.getEditTextAttachCallback()) != null) {
                CarbitMapView carbitMapView2 = getCarbitMapView();
                if ((carbitMapView2 != null ? carbitMapView2.getEditTextDetachCallback() : null) != null) {
                    this.editTextView.setShowClear(false);
                    this.editTextView.getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.carbit.map.sdk.ui.view.common.i0
                        @Override // android.view.View.OnFocusChangeListener
                        public final void onFocusChange(View view, boolean z6) {
                            ToolbarView.m1543showEditText$lambda2(this.f1980a, view, z6);
                        }
                    });
                    this.editTextView.getEditText().setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.common.j0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ToolbarView.m1544showEditText$lambda3(this.f1982b, view);
                        }
                    });
                    return;
                }
            }
            if (CarbitMapSDK.INSTANCE.getAutoShowKeyboard()) {
                post(new Runnable() { // from class: com.carbit.map.sdk.ui.view.common.k0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ToolbarView.m1545showEditText$lambda4(this.f1984b);
                    }
                });
            }
        }
    }

    public final void showUnderLine(boolean show) {
        getMBinding().setShowUnderLine(Boolean.valueOf(show));
    }

    public /* synthetic */ ToolbarView(Context context, AttributeSet attributeSet, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet);
    }

    public final void setBtnImageRight(@DrawableRes int resid) {
        this.btnImageRightResId = resid;
        getMBinding().setBtnImageRightDrawable(SkinManager.getInstance().getDrawable(this.btnImageRightResId, null, getResources()));
    }

    public final void setTitle(@Nullable String title) {
        getMBinding().setTitle(title);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ToolbarView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        inflate(R.layout.view_toolbar);
        ClearEditTextView clearEditTextView = getMBinding().edtInput;
        Intrinsics.i(clearEditTextView, "mBinding.edtInput");
        this.editTextView = clearEditTextView;
        ImageButton imageButton = getMBinding().btnImageRight;
        Intrinsics.i(imageButton, "mBinding.btnImageRight");
        this.rightImageButton = imageButton;
        TextView textView = getMBinding().btnTextRight;
        Intrinsics.i(textView, "mBinding.btnTextRight");
        this.rightTextButton = textView;
        getMBinding().setShowUnderLine(Boolean.TRUE);
    }
}
