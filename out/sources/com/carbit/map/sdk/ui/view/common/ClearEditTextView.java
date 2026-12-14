package com.carbit.map.sdk.ui.view.common;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.KeyboardUtils;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewClearEditTextBinding;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.utils.FilterUtil;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020#J\u0006\u0010%\u001a\u00020#J\u0006\u0010&\u001a\u00020#J\u0006\u0010'\u001a\u00020#J\u0006\u0010(\u001a\u00020#J3\u0010)\u001a\u00020#2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u0010/\u001a\u0004\u0018\u00010-¢\u0006\u0002\u00100J\b\u00101\u001a\u00020#H\u0002J\u0006\u00102\u001a\u00020\u001aJ\b\u00103\u001a\u00020#H\u0014J\b\u00104\u001a\u00020\u001aH\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R(\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010\u001f\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u00138F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018¨\u00065"}, d2 = {"Lcom/carbit/map/sdk/ui/view/common/ClearEditTextView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewClearEditTextBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "afterTextChanged", "Landroidx/databinding/adapters/TextViewBindingAdapter$AfterTextChanged;", "getAfterTextChanged", "()Landroidx/databinding/adapters/TextViewBindingAdapter$AfterTextChanged;", "setAfterTextChanged", "(Landroidx/databinding/adapters/TextViewBindingAdapter$AfterTextChanged;)V", "editText", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", EasyDriveProp.VALUE, "", "hint", "getHint", "()Ljava/lang/String;", "setHint", "(Ljava/lang/String;)V", "showClear", "", "getShowClear", "()Z", "setShowClear", "(Z)V", "text", "getText", "setText", "asCoordinateType", "", "asEmailType", "asNumberType", "asPasscodeType", "asTextType", "clear", "editTextDrawableLeft", "drawableLeft", "Landroid/graphics/drawable/Drawable;", "drawableLeftWidth", "", "drawableLeftHeight", "drawableLeftPadding", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V", "initView", "isNotEmpty", "onAttachedToWindow", "onBackPressed", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ClearEditTextView extends CustomView<ViewClearEditTextBinding> {

    @Nullable
    private TextViewBindingAdapter.AfterTextChanged afterTextChanged;

    @NotNull
    private final EditText editText;

    @Nullable
    private String hint;
    private boolean showClear;

    @Nullable
    private String text;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ClearEditTextView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.j(context, "context");
    }

    private final void initView() {
        getMBinding().setAfterTextChanged(new TextViewBindingAdapter.AfterTextChanged() { // from class: com.carbit.map.sdk.ui.view.common.a
            @Override // androidx.databinding.adapters.TextViewBindingAdapter.AfterTextChanged
            public final void afterTextChanged(Editable editable) {
                ClearEditTextView.m1499initView$lambda0(this.f1954a, editable);
            }
        });
        getMBinding().ivClear.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.common.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ClearEditTextView.m1500initView$lambda1(this.f1957b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-0, reason: not valid java name */
    public static final void m1499initView$lambda0(ClearEditTextView this$0, Editable editable) {
        Intrinsics.j(this$0, "this$0");
        this$0.getMBinding().setShowClear(Boolean.valueOf((!this$0.getShowClear() || editable == null || editable.length() == 0) ? false : true));
        TextViewBindingAdapter.AfterTextChanged afterTextChanged = this$0.getAfterTextChanged();
        if (afterTextChanged == null) {
            return;
        }
        afterTextChanged.afterTextChanged(editable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-1, reason: not valid java name */
    public static final void m1500initView$lambda1(ClearEditTextView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.clear();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    public final void asCoordinateType() {
        getMBinding().edtInput.setInputType(12290);
        getMBinding().edtInput.setFilters(FilterUtil.INSTANCE.getFilter(10));
    }

    public final void asEmailType() {
        getMBinding().edtInput.setInputType(32);
    }

    public final void asNumberType() {
        getMBinding().edtInput.setInputType(2);
        getMBinding().edtInput.setFilters(FilterUtil.INSTANCE.getFilter(10));
    }

    public final void asPasscodeType() {
        getMBinding().edtInput.setInputType(2);
        getMBinding().edtInput.setFilters(FilterUtil.INSTANCE.getFilter(4));
    }

    public final void asTextType() {
        getMBinding().edtInput.setFilters(FilterUtil.INSTANCE.getFilter(40));
    }

    public final void clear() {
        getMBinding().setText(null);
    }

    public final void editTextDrawableLeft(@Nullable Drawable drawableLeft, @Nullable Float drawableLeftWidth, @Nullable Float drawableLeftHeight, @Nullable Float drawableLeftPadding) {
        EditText editText = getMBinding().edtInput;
        Intrinsics.i(editText, "mBinding.edtInput");
        com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.drawableLeft(editText, drawableLeft, null, null, null, null, null, null, drawableLeftWidth, drawableLeftHeight, drawableLeftPadding);
    }

    @Nullable
    public final TextViewBindingAdapter.AfterTextChanged getAfterTextChanged() {
        return this.afterTextChanged;
    }

    @NotNull
    public final EditText getEditText() {
        return this.editText;
    }

    @Nullable
    public final String getHint() {
        return this.hint;
    }

    public final boolean getShowClear() {
        return this.showClear;
    }

    @Nullable
    public final String getText() {
        return getMBinding().edtInput.getText().toString();
    }

    public final boolean isNotEmpty() {
        Editable text = getMBinding().edtInput.getText();
        return !(text == null || text.length() == 0);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String text = getText();
        if (text == null) {
            return;
        }
        getMBinding().edtInput.setSelection(text.length());
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public boolean onBackPressed() {
        if (KeyboardUtils.isSoftInputVisible(ActivityUtils.getTopActivity())) {
            hideSoftInput(this.editText);
            return false;
        }
        if (!isNotEmpty()) {
            return true;
        }
        clear();
        return false;
    }

    public final void setAfterTextChanged(@Nullable TextViewBindingAdapter.AfterTextChanged afterTextChanged) {
        this.afterTextChanged = afterTextChanged;
    }

    public final void setHint(@Nullable String str) {
        getMBinding().setHint(str);
        this.hint = str;
    }

    public final void setShowClear(boolean z6) {
        this.showClear = z6;
    }

    public final void setText(@Nullable String str) {
        getMBinding().setText(str);
        getMBinding().setShowClear(Boolean.valueOf((!this.showClear || str == null || str.length() == 0) ? false : true));
        this.text = str;
    }

    public /* synthetic */ ClearEditTextView(Context context, AttributeSet attributeSet, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ClearEditTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        inflate(R.layout.view_clear_edit_text);
        initView();
        EditText editText = getMBinding().edtInput;
        Intrinsics.i(editText, "mBinding.edtInput");
        this.editText = editText;
        this.showClear = true;
    }
}
