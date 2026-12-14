package com.carbit.map.sdk.ui.view.common;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import com.blankj.utilcode.util.KeyboardUtils;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewCodeInputBinding;
import com.carbit.map.sdk.ui.view.CustomView;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.umeng.analytics.pro.bc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00011B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010+\u001a\u00020\u0015H\u0002J\b\u0010,\u001a\u00020\u0015H\u0002J\u0006\u0010-\u001a\u00020\u0015J\b\u0010.\u001a\u00020\u0015H\u0002J\b\u0010/\u001a\u00020\u0015H\u0002J\b\u00100\u001a\u00020\u0015H\u0014R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR7\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00060\u001bj\u0002`\u001cX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 RL\u0010!\u001a4\u0012\u0013\u0012\u00110#¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b($\u0012\u0013\u0012\u00110%¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u0015\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u00062"}, d2 = {"Lcom/carbit/map/sdk/ui/view/common/CodeInputView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewCodeInputBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "edts", "", "Landroid/widget/EditText;", "focusEditText", "getFocusEditText", "()Landroid/widget/EditText;", "setFocusEditText", "(Landroid/widget/EditText;)V", "focusEditTextChangeListener", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "editText", "", "getFocusEditTextChangeListener", "()Lkotlin/jvm/functions/Function1;", "setFocusEditTextChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "mCode", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "getMCode", "()Ljava/lang/StringBuilder;", "setMCode", "(Ljava/lang/StringBuilder;)V", "onInputCallback", "Lkotlin/Function2;", "", bc.aH, "", DirectionsCriteria.OVERVIEW_FULL, "getOnInputCallback", "()Lkotlin/jvm/functions/Function2;", "setOnInputCallback", "(Lkotlin/jvm/functions/Function2;)V", "backFocusAndDelete", "checkAndCommit", "clear", "focus", "initView", "onDetachedFromWindow", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CodeInputView extends CustomView<ViewCodeInputBinding> {

    @NotNull
    private static final String TAG = "CodeInputView";
    private List<? extends EditText> edts;

    @Nullable
    private EditText focusEditText;

    @Nullable
    private Function1<? super EditText, Unit> focusEditTextChangeListener;
    public StringBuilder mCode;

    @Nullable
    private Function2<? super String, ? super Boolean, Unit> onInputCallback;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public CodeInputView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.j(context, "context");
    }

    private final void backFocusAndDelete() {
        int i7 = 3;
        while (true) {
            int i8 = i7 - 1;
            List<? extends EditText> list = this.edts;
            List<? extends EditText> list2 = null;
            if (list == null) {
                Intrinsics.B("edts");
                list = null;
            }
            if (list.get(i7).getText().length() == 1) {
                List<? extends EditText> list3 = this.edts;
                if (list3 == null) {
                    Intrinsics.B("edts");
                    list3 = null;
                }
                list3.get(i7).requestFocus();
                List<? extends EditText> list4 = this.edts;
                if (list4 == null) {
                    Intrinsics.B("edts");
                    list4 = null;
                }
                list4.get(i7).setSelection(1);
                List<? extends EditText> list5 = this.edts;
                if (list5 == null) {
                    Intrinsics.B("edts");
                } else {
                    list2 = list5;
                }
                this.focusEditText = list2.get(i7);
                Function2<? super String, ? super Boolean, Unit> function2 = this.onInputCallback;
                if (function2 == null) {
                    return;
                }
                String string = getMCode().toString();
                Intrinsics.i(string, "mCode.toString()");
                function2.invoke(string, Boolean.FALSE);
                return;
            }
            if (i8 < 0) {
                return;
            } else {
                i7 = i8;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkAndCommit() {
        EditText editText;
        setMCode(new StringBuilder());
        List<? extends EditText> list = this.edts;
        if (list == null) {
            Intrinsics.B("edts");
            list = null;
        }
        Iterator<T> it = list.iterator();
        boolean z6 = true;
        while (it.hasNext()) {
            String string = ((EditText) it.next()).getText().toString();
            if (string.length() == 0) {
                z6 = false;
            } else {
                getMCode().append(string);
            }
        }
        if (z6 && (editText = this.focusEditText) != null) {
            KeyboardUtils.hideSoftInput(editText);
        }
        Function2<? super String, ? super Boolean, Unit> function2 = this.onInputCallback;
        if (function2 == null) {
            return;
        }
        String string2 = getMCode().toString();
        Intrinsics.i(string2, "mCode.toString()");
        function2.invoke(string2, Boolean.valueOf(z6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void focus() {
        List<? extends EditText> list = this.edts;
        if (list == null) {
            Intrinsics.B("edts");
            list = null;
        }
        for (EditText editText : list) {
            Editable text = editText.getText();
            Intrinsics.i(text, "it.text");
            if (text.length() == 0) {
                editText.requestFocus();
                setFocusEditText(editText);
                return;
            }
        }
    }

    private final void initView() {
        EditText editText = getMBinding().edtInput1;
        Intrinsics.i(editText, "mBinding.edtInput1");
        EditText editText2 = getMBinding().edtInput2;
        Intrinsics.i(editText2, "mBinding.edtInput2");
        EditText editText3 = getMBinding().edtInput3;
        Intrinsics.i(editText3, "mBinding.edtInput3");
        EditText editText4 = getMBinding().edtInput4;
        Intrinsics.i(editText4, "mBinding.edtInput4");
        ArrayList arrayListG = kotlin.collections.f.g(editText, editText2, editText3, editText4);
        this.edts = arrayListG;
        if (arrayListG == null) {
            Intrinsics.B("edts");
            arrayListG = null;
        }
        int i7 = 0;
        for (Object obj : arrayListG) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            final EditText editText5 = (EditText) obj;
            editText5.setInputType(2);
            editText5.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(1)});
            editText5.setEms(1);
            editText5.setOnKeyListener(new View.OnKeyListener() { // from class: com.carbit.map.sdk.ui.view.common.c
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i9, KeyEvent keyEvent) {
                    return CodeInputView.m1501initView$lambda2$lambda0(this.f1962b, view, i9, keyEvent);
                }
            });
            editText5.addTextChangedListener(new TextWatcher() { // from class: com.carbit.map.sdk.ui.view.common.CodeInputView$initView$1$2
                @Override // android.text.TextWatcher
                public void afterTextChanged(@Nullable Editable s6) {
                    if (s6 == null || s6.length() == 0) {
                        return;
                    }
                    this.this$0.focus();
                    this.this$0.checkAndCommit();
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(@Nullable CharSequence s6, int start, int count, int after) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(start);
                    sb.append(' ');
                    sb.append(after);
                    L.d("CodeInputView", sb.toString());
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(@Nullable CharSequence s6, int start, int before, int count) {
                }
            });
            editText5.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.carbit.map.sdk.ui.view.common.d
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z6) {
                    CodeInputView.m1502initView$lambda2$lambda1(this.f1965a, editText5, view, z6);
                }
            });
            i7 = i8;
        }
        postDelayed(new Runnable() { // from class: com.carbit.map.sdk.ui.view.common.e
            @Override // java.lang.Runnable
            public final void run() {
                CodeInputView.m1503initView$lambda4(this.f1968b);
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-2$lambda-0, reason: not valid java name */
    public static final boolean m1501initView$lambda2$lambda0(CodeInputView this$0, View view, int i7, KeyEvent keyEvent) {
        Intrinsics.j(this$0, "this$0");
        if (i7 != 67) {
            return false;
        }
        this$0.backFocusAndDelete();
        this$0.checkAndCommit();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-2$lambda-1, reason: not valid java name */
    public static final void m1502initView$lambda2$lambda1(CodeInputView this$0, EditText edt, View view, boolean z6) {
        Function1<EditText, Unit> focusEditTextChangeListener;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(edt, "$edt");
        if (!z6 || (focusEditTextChangeListener = this$0.getFocusEditTextChangeListener()) == null) {
            return;
        }
        focusEditTextChangeListener.invoke(edt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-4, reason: not valid java name */
    public static final void m1503initView$lambda4(CodeInputView this$0) {
        Intrinsics.j(this$0, "this$0");
        this$0.focus();
        EditText focusEditText = this$0.getFocusEditText();
        if (focusEditText == null) {
            return;
        }
        Function1<EditText, Unit> focusEditTextChangeListener = this$0.getFocusEditTextChangeListener();
        if (focusEditTextChangeListener != null) {
            focusEditTextChangeListener.invoke(focusEditText);
        }
        KeyboardUtils.showSoftInput(focusEditText);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    public final void clear() {
        List<? extends EditText> list = this.edts;
        List<? extends EditText> list2 = null;
        if (list == null) {
            Intrinsics.B("edts");
            list = null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((EditText) it.next()).setText((CharSequence) null);
        }
        List<? extends EditText> list3 = this.edts;
        if (list3 == null) {
            Intrinsics.B("edts");
            list3 = null;
        }
        list3.get(0).requestFocus();
        List<? extends EditText> list4 = this.edts;
        if (list4 == null) {
            Intrinsics.B("edts");
        } else {
            list2 = list4;
        }
        this.focusEditText = list2.get(0);
    }

    @Nullable
    public final EditText getFocusEditText() {
        return this.focusEditText;
    }

    @Nullable
    public final Function1<EditText, Unit> getFocusEditTextChangeListener() {
        return this.focusEditTextChangeListener;
    }

    @NotNull
    public final StringBuilder getMCode() {
        StringBuilder sb = this.mCode;
        if (sb != null) {
            return sb;
        }
        Intrinsics.B("mCode");
        return null;
    }

    @Nullable
    public final Function2<String, Boolean, Unit> getOnInputCallback() {
        return this.onInputCallback;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        EditText editText = this.focusEditText;
        if (editText != null) {
            KeyboardUtils.hideSoftInput(editText);
        }
        super.onDetachedFromWindow();
    }

    public final void setFocusEditText(@Nullable EditText editText) {
        this.focusEditText = editText;
    }

    public final void setFocusEditTextChangeListener(@Nullable Function1<? super EditText, Unit> function1) {
        this.focusEditTextChangeListener = function1;
    }

    public final void setMCode(@NotNull StringBuilder sb) {
        Intrinsics.j(sb, "<set-?>");
        this.mCode = sb;
    }

    public final void setOnInputCallback(@Nullable Function2<? super String, ? super Boolean, Unit> function2) {
        this.onInputCallback = function2;
    }

    public /* synthetic */ CodeInputView(Context context, AttributeSet attributeSet, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CodeInputView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        inflate(R.layout.view_code_input);
        initView();
    }
}
