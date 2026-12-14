package net.easyconn.carman.utils;

import android.text.InputFilter;
import android.widget.EditText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l2.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010%\u001a\u00020$\u0012\b\u0010'\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010)\u001a\u00020\u0005\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b-\u0010.J%\u0010\u0007\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\r\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\nJ\r\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\nJ\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\nJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\nJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\nJ\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010)\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010+\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lnet/easyconn/carman/utils/EditTextBackMirror;", "Li2/a;", "", "Landroid/text/InputFilter;", "filters", "", "defaultLen", "getMaxInput", "([Landroid/text/InputFilter;I)I", "getViewId", "()I", "", "editContent", "selectStart", "selectEnd", "", "onEditContentChange", "(Ljava/lang/String;II)V", "Lnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;", "getCallBack", "()Lnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;", "getText", "()Ljava/lang/String;", "getHint", "getBtnText", "getSelectionStart", "getSelectionEnd", "getFilters", "()[Landroid/text/InputFilter;", "getInputType", "getMaxLen", "getMinLen", "", "isVisible", "setFocus", "(Z)V", "Ll2/l;", "inputObject", "Ll2/l;", "btnText", "Ljava/lang/String;", "minLen", "I", "callBack", "Lnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;", "<init>", "(Ll2/l;Ljava/lang/String;ILnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;)V", "module_common_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditTextBackMirror.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditTextBackMirror.kt\nnet/easyconn/carman/utils/EditTextBackMirror\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,98:1\n1#2:99\n13309#3,2:100\n*S KotlinDebug\n*F\n+ 1 EditTextBackMirror.kt\nnet/easyconn/carman/utils/EditTextBackMirror\n*L\n39#1:100,2\n*E\n"})
public final class EditTextBackMirror implements i2.a {

    @Nullable
    private String btnText;

    @Nullable
    private BacKMirrorTools.EditFinishCallBack callBack;

    @NotNull
    private l inputObject;
    private int minLen;

    public EditTextBackMirror(@NotNull l inputObject, @Nullable String str, int i7, @Nullable BacKMirrorTools.EditFinishCallBack editFinishCallBack) {
        Intrinsics.j(inputObject, "inputObject");
        this.inputObject = inputObject;
        this.btnText = str;
        this.minLen = i7;
        this.callBack = editFinishCallBack;
    }

    private final int getMaxInput(InputFilter[] filters, int defaultLen) {
        for (InputFilter inputFilter : filters) {
            if (inputFilter instanceof InputFilter.LengthFilter) {
                return ((InputFilter.LengthFilter) inputFilter).getMax();
            }
        }
        return defaultLen;
    }

    @Override // i2.a
    @Nullable
    public String getBtnText() {
        return this.btnText;
    }

    @Override // i2.a
    @Nullable
    public BacKMirrorTools.EditFinishCallBack getCallBack() {
        return this.callBack;
    }

    @Override // i2.a
    @NotNull
    public InputFilter[] getFilters() {
        return this.inputObject.getFilters();
    }

    @Override // i2.a
    @NotNull
    public String getHint() {
        CharSequence hint = this.inputObject.getHint();
        return hint != null ? hint.toString() : "";
    }

    @Override // i2.a
    public int getInputType() {
        return this.inputObject.getInputType();
    }

    public int getMaxLen() {
        return getMaxInput(this.inputObject.getFilters(), -1);
    }

    @Override // i2.a
    public int getMinLen() {
        return this.minLen;
    }

    public final int getSelectionEnd() {
        return this.inputObject.c();
    }

    public final int getSelectionStart() {
        return this.inputObject.d();
    }

    @Override // i2.a
    @NotNull
    public String getText() {
        return this.inputObject.getText().toString();
    }

    @Override // i2.a
    public int getViewId() {
        return this.inputObject.getId();
    }

    @Override // i2.a
    public void onEditContentChange(@NotNull String editContent, int selectStart, int selectEnd) {
        Intrinsics.j(editContent, "editContent");
        int maxInput = getMaxInput(this.inputObject.getFilters(), editContent.length());
        if (maxInput >= editContent.length()) {
            maxInput = editContent.length();
        }
        this.inputObject.b(editContent.subSequence(0, maxInput));
        int iMin = Math.min(this.inputObject.getText().length(), maxInput);
        if (selectStart < 0 || selectStart > iMin || selectEnd < 0 || selectEnd > iMin) {
            l lVar = this.inputObject;
            lVar.e(lVar.getText().toString().length());
        } else {
            this.inputObject.setSelection(selectStart, selectEnd);
        }
        BacKMirrorTools.EditFinishCallBack editFinishCallBack = this.callBack;
        if (editFinishCallBack != null) {
            editFinishCallBack.onTextChanged(editContent);
        }
    }

    @Override // i2.a
    public void setFocus(boolean isVisible) {
        this.inputObject.h(isVisible);
    }

    @Override // i2.a
    public /* bridge */ /* synthetic */ void syncView(EditText editText) {
        super.syncView(editText);
    }
}
