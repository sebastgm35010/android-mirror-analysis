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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010#\u001a\u00020\"\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b)\u0010*J+\u0010\u0007\u001a\u00020\u00052\u0012\b\u0001\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\nJ)\u0010\u0015\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010%\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lnet/easyconn/carman/utils/TextViewBackMirror;", "Li2/a;", "", "Landroid/text/InputFilter;", "filters", "", "defaultLen", "getMaxInput", "([Landroid/text/InputFilter;I)I", "getViewId", "()I", "getFilters", "()[Landroid/text/InputFilter;", "getInputType", "getMaxLen", "getMinLen", "", "editContent", "selectStart", "selectEnd", "", "onEditContentChange", "(Ljava/lang/String;II)V", "Lnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;", "getCallBack", "()Lnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;", "getText", "()Ljava/lang/String;", "getHint", "getBtnText", "", "isVisible", "setFocus", "(Z)V", "Ll2/l;", "inputObject", "Ll2/l;", "btnText", "Ljava/lang/String;", "callBack", "Lnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;", "<init>", "(Ll2/l;Ljava/lang/String;Lnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;)V", "module_common_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTextViewBackMirror.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextViewBackMirror.kt\nnet/easyconn/carman/utils/TextViewBackMirror\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,67:1\n13309#2,2:68\n*S KotlinDebug\n*F\n+ 1 TextViewBackMirror.kt\nnet/easyconn/carman/utils/TextViewBackMirror\n*L\n34#1:68,2\n*E\n"})
public final class TextViewBackMirror implements i2.a {

    @Nullable
    private String btnText;

    @Nullable
    private BacKMirrorTools.EditFinishCallBack callBack;

    @NotNull
    private l inputObject;

    public TextViewBackMirror(@NotNull l inputObject, @Nullable String str, @Nullable BacKMirrorTools.EditFinishCallBack editFinishCallBack) {
        Intrinsics.j(inputObject, "inputObject");
        this.inputObject = inputObject;
        this.btnText = str;
        this.callBack = editFinishCallBack;
    }

    private final int getMaxInput(@Nullable InputFilter[] filters, int defaultLen) {
        if (filters != null) {
            for (InputFilter inputFilter : filters) {
                if (inputFilter instanceof InputFilter.LengthFilter) {
                    return ((InputFilter.LengthFilter) inputFilter).getMax();
                }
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
    @Nullable
    public String getHint() {
        return null;
    }

    @Override // i2.a
    public int getInputType() {
        return this.inputObject.getInputType();
    }

    public int getMaxLen() {
        return 0;
    }

    @Override // i2.a
    public int getMinLen() {
        return 0;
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
    public void onEditContentChange(@Nullable String editContent, int selectStart, int selectEnd) {
        if (editContent != null) {
            this.inputObject.b(editContent);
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
