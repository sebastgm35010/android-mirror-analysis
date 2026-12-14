package com.carbit.base.utils;

import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.Utils;
import com.carbit.base.ui.view.ToastPopupView;
import com.lxj.xpopup.R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.impl.ConfirmPopupView;
import com.lxj.xpopup.impl.InputConfirmPopupView;
import com.lxj.xpopup.impl.LoadingPopupView;
import com.lxj.xpopup.interfaces.OnCancelListener;
import com.lxj.xpopup.interfaces.OnConfirmListener;
import com.lxj.xpopup.interfaces.OnInputConfirmListener;
import com.lxj.xpopup.interfaces.OnSelectListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.l;
import kotlinx.coroutines.s1;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010P\u001a\u00020$2\b\u0010Q\u001a\u0004\u0018\u00010RJ\u0006\u0010S\u001a\u00020*J\u000e\u0010T\u001a\u00020$2\u0006\u0010U\u001a\u00020VJ3\u0010W\u001a\u00020$2\b\b\u0002\u0010.\u001a\u00020\u00042\f\u0010X\u001a\b\u0012\u0004\u0012\u00020D0Y2\u0006\u0010Z\u001a\u00020V2\u0006\u0010[\u001a\u00020\\¢\u0006\u0002\u0010]Jd\u0010^\u001a\u00020$2\n\b\u0002\u00108\u001a\u0004\u0018\u0001052\n\b\u0002\u00109\u001a\u0004\u0018\u0001052\n\b\u0002\u0010:\u001a\u0004\u0018\u0001052\n\b\u0002\u0010;\u001a\u0004\u0018\u0001052\b\b\u0002\u0010_\u001a\u00020*2\u0010\b\u0002\u0010=\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#2\u0010\b\u0002\u0010<\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#Jp\u0010`\u001a\u00020$2\n\b\u0002\u00108\u001a\u0004\u0018\u0001052\n\b\u0002\u00109\u001a\u0004\u0018\u0001052\n\b\u0002\u0010a\u001a\u0004\u0018\u0001052\n\b\u0002\u0010b\u001a\u0004\u0018\u0001052\b\b\u0002\u0010c\u001a\u00020\u00042\u0016\b\u0002\u0010d\u001a\u0010\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020$\u0018\u00010C2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010f2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010gJ\u0014\u0010h\u001a\u0004\u0018\u00010R2\n\b\u0002\u00108\u001a\u0004\u0018\u00010DJ\u0010\u0010i\u001a\u00020$2\b\b\u0001\u0010j\u001a\u00020\u0004J\u0018\u0010i\u001a\u00020$2\u0006\u0010E\u001a\u00020D2\b\b\u0002\u0010k\u001a\u00020\u001dR\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\u001e\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\bR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\"\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R¹\u0001\u00103\u001a \u0001\u0012\u0015\u0012\u0013\u0018\u000105¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0015\u0012\u0013\u0018\u000105¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(9\u0012\u0015\u0012\u0013\u0018\u000105¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(:\u0012\u0015\u0012\u0013\u0018\u000105¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(;\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020$\u0018\u00010#¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(<\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020$\u0018\u00010#¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(=\u0012\u0004\u0012\u00020$\u0018\u000104X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR9\u0010B\u001a!\u0012\u0015\u0012\u0013\u0018\u00010D¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(E\u0012\u0004\u0012\u00020$\u0018\u00010CX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR7\u0010J\u001a\u001f\u0012\u0013\u0012\u00110D¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(E\u0012\u0004\u0012\u00020$\u0018\u00010CX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010G\"\u0004\bL\u0010IR\u001a\u0010M\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u00100\"\u0004\bO\u00102¨\u0006l"}, d2 = {"Lcom/carbit/base/utils/XPopupUtil;", "", "()V", "btnMaxTextSize", "", "getBtnMaxTextSize", "()Ljava/lang/Integer;", "setBtnMaxTextSize", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "btnMinTextSize", "getBtnMinTextSize", "setBtnMinTextSize", "cancelColor", "getCancelColor", "setCancelColor", "confirmColor", "getConfirmColor", "setConfirmColor", "confirmPopupView", "Lcom/lxj/xpopup/impl/ConfirmPopupView;", "getConfirmPopupView", "()Lcom/lxj/xpopup/impl/ConfirmPopupView;", "setConfirmPopupView", "(Lcom/lxj/xpopup/impl/ConfirmPopupView;)V", "contentTextSize", "getContentTextSize", "setContentTextSize", "dialogStartTime", "", "getDialogStartTime", "()J", "setDialogStartTime", "(J)V", "dismissLoadingCallback", "Lkotlin/Function0;", "", "getDismissLoadingCallback", "()Lkotlin/jvm/functions/Function0;", "setDismissLoadingCallback", "(Lkotlin/jvm/functions/Function0;)V", "isDarkMode", "", "()Z", "setDarkMode", "(Z)V", "popupWidth", "getPopupWidth", "()I", "setPopupWidth", "(I)V", "showConfirmDialog", "Lkotlin/Function6;", "", "Lkotlin/ParameterName;", "name", H5PersonalNormalWebCover.KEY_TITLE, "content", "confirmBtnText", "cancelBtnText", "confirmListener", "cancelListener", "getShowConfirmDialog", "()Lkotlin/jvm/functions/Function6;", "setShowConfirmDialog", "(Lkotlin/jvm/functions/Function6;)V", "showLoadingCallback", "Lkotlin/Function1;", "", NotificationCompat.CATEGORY_MESSAGE, "getShowLoadingCallback", "()Lkotlin/jvm/functions/Function1;", "setShowLoadingCallback", "(Lkotlin/jvm/functions/Function1;)V", "showToastCallback", "getShowToastCallback", "setShowToastCallback", "toastWidth", "getToastWidth", "setToastWidth", "dismissLoadingDialog", "loadingView", "Lcom/lxj/xpopup/impl/LoadingPopupView;", "isConfirmDismiss", "setWrapContentHeight", "view", "Landroid/view/View;", "showAttachListView", "array", "", "atView", "onSelectListener", "Lcom/lxj/xpopup/interfaces/OnSelectListener;", "(I[Ljava/lang/String;Landroid/view/View;Lcom/lxj/xpopup/interfaces/OnSelectListener;)V", "showConfirm", "isHideCancel", "showInputConfirm", "inputContent", "hint", "bindLayoutId", "initEditView", "Landroid/widget/EditText;", "Lcom/lxj/xpopup/interfaces/OnCancelListener;", "Lcom/lxj/xpopup/interfaces/OnInputConfirmListener;", "showLoadingDialog", "showToast", "resId", "delayDismiss", "mapbase_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class XPopupUtil {

    @Nullable
    private static Integer btnMaxTextSize;

    @Nullable
    private static Integer btnMinTextSize;

    @Nullable
    private static Integer cancelColor;

    @Nullable
    private static Integer confirmColor;

    @Nullable
    private static ConfirmPopupView confirmPopupView;

    @Nullable
    private static Integer contentTextSize;
    private static long dialogStartTime;

    @Nullable
    private static Function0<Unit> dismissLoadingCallback;
    private static boolean isDarkMode;

    @Nullable
    private static Function6<? super CharSequence, ? super CharSequence, ? super CharSequence, ? super CharSequence, ? super Function0<Unit>, ? super Function0<Unit>, Unit> showConfirmDialog;

    @Nullable
    private static Function1<? super String, Unit> showLoadingCallback;

    @Nullable
    private static Function1<? super String, Unit> showToastCallback;
    private static int toastWidth;

    @NotNull
    public static final XPopupUtil INSTANCE = new XPopupUtil();
    private static int popupWidth = SizeUtilsExtsKt.dp2px(400);

    private XPopupUtil() {
    }

    public static /* synthetic */ void showAttachListView$default(XPopupUtil xPopupUtil, int i7, String[] strArr, View view, OnSelectListener onSelectListener, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = SizeUtilsExtsKt.dp2px(100);
        }
        xPopupUtil.showAttachListView(i7, strArr, view, onSelectListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showConfirm$default(XPopupUtil xPopupUtil, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z6, Function0 function0, Function0 function1, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            charSequence = null;
        }
        if ((i7 & 2) != 0) {
            charSequence2 = null;
        }
        if ((i7 & 4) != 0) {
            charSequence3 = null;
        }
        if ((i7 & 8) != 0) {
            charSequence4 = null;
        }
        if ((i7 & 16) != 0) {
            z6 = false;
        }
        if ((i7 & 32) != 0) {
            function0 = null;
        }
        if ((i7 & 64) != 0) {
            function1 = null;
        }
        xPopupUtil.showConfirm(charSequence, charSequence2, charSequence3, charSequence4, z6, function0, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showConfirm$lambda-3, reason: not valid java name */
    public static final void m30showConfirm$lambda3() {
        XPopupUtil xPopupUtil = INSTANCE;
        ConfirmPopupView confirmPopupView2 = xPopupUtil.getConfirmPopupView();
        Intrinsics.g(confirmPopupView2);
        TextView textView = (TextView) confirmPopupView2.findViewById(R.id.tv_content);
        if (xPopupUtil.getContentTextSize() != null) {
            Integer contentTextSize2 = xPopupUtil.getContentTextSize();
            Intrinsics.g(contentTextSize2);
            textView.setTextSize(0, contentTextSize2.intValue());
        }
        ConfirmPopupView confirmPopupView3 = xPopupUtil.getConfirmPopupView();
        Intrinsics.g(confirmPopupView3);
        TextView tvCancel = (TextView) confirmPopupView3.findViewById(R.id.tv_cancel);
        Integer cancelColor2 = xPopupUtil.getCancelColor();
        if (cancelColor2 != null) {
            tvCancel.setTextColor(cancelColor2.intValue());
        }
        tvCancel.setLines(2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        tvCancel.setEllipsize(truncateAt);
        ConfirmPopupView confirmPopupView4 = xPopupUtil.getConfirmPopupView();
        Intrinsics.g(confirmPopupView4);
        TextView tvConfirm = (TextView) confirmPopupView4.findViewById(R.id.tv_confirm);
        Integer confirmColor2 = xPopupUtil.getConfirmColor();
        if (confirmColor2 != null) {
            tvConfirm.setTextColor(confirmColor2.intValue());
        }
        tvConfirm.setLines(2);
        tvConfirm.setEllipsize(truncateAt);
        ViewParent parent = tvCancel.getParent();
        if (parent == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout");
        }
        tvCancel.setPadding(SizeUtilsExtsKt.dp2px(10), SizeUtilsExtsKt.dp2px(10), SizeUtilsExtsKt.dp2px(10), SizeUtilsExtsKt.dp2px(10));
        tvConfirm.setPadding(SizeUtilsExtsKt.dp2px(10), SizeUtilsExtsKt.dp2px(10), SizeUtilsExtsKt.dp2px(10), SizeUtilsExtsKt.dp2px(10));
        Intrinsics.i(tvCancel, "tvCancel");
        xPopupUtil.setWrapContentHeight(tvCancel);
        Intrinsics.i(tvConfirm, "tvConfirm");
        xPopupUtil.setWrapContentHeight(tvConfirm);
        xPopupUtil.setWrapContentHeight((LinearLayout) parent);
        if (Build.VERSION.SDK_INT < 26 || xPopupUtil.getBtnMinTextSize() == null || xPopupUtil.getBtnMaxTextSize() == null) {
            return;
        }
        tvCancel.setAutoSizeTextTypeWithDefaults(1);
        Integer btnMinTextSize2 = xPopupUtil.getBtnMinTextSize();
        Intrinsics.g(btnMinTextSize2);
        int iIntValue = btnMinTextSize2.intValue();
        Integer btnMaxTextSize2 = xPopupUtil.getBtnMaxTextSize();
        Intrinsics.g(btnMaxTextSize2);
        tvCancel.setAutoSizeTextTypeUniformWithConfiguration(iIntValue, btnMaxTextSize2.intValue(), 1, 0);
        tvConfirm.setAutoSizeTextTypeWithDefaults(1);
        Integer btnMinTextSize3 = xPopupUtil.getBtnMinTextSize();
        Intrinsics.g(btnMinTextSize3);
        int iIntValue2 = btnMinTextSize3.intValue();
        Integer btnMaxTextSize3 = xPopupUtil.getBtnMaxTextSize();
        Intrinsics.g(btnMaxTextSize3);
        tvConfirm.setAutoSizeTextTypeUniformWithConfiguration(iIntValue2, btnMaxTextSize3.intValue(), 1, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showConfirm$lambda-4, reason: not valid java name */
    public static final void m31showConfirm$lambda4(Function0 function0) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        XPopupUtil xPopupUtil = INSTANCE;
        if (jCurrentTimeMillis - xPopupUtil.getDialogStartTime() < 1000) {
            L.d("XPopupUtil", "ignore quick click");
            return;
        }
        xPopupUtil.setDialogStartTime(System.currentTimeMillis());
        if (function0 != null) {
            function0.invoke();
        }
        ConfirmPopupView confirmPopupView2 = xPopupUtil.getConfirmPopupView();
        Intrinsics.g(confirmPopupView2);
        confirmPopupView2.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showConfirm$lambda-5, reason: not valid java name */
    public static final void m32showConfirm$lambda5(Function0 function0) {
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showInputConfirm$default(XPopupUtil xPopupUtil, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, int i7, Function1 function1, OnCancelListener onCancelListener, OnInputConfirmListener onInputConfirmListener, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            charSequence = null;
        }
        if ((i8 & 2) != 0) {
            charSequence2 = null;
        }
        if ((i8 & 4) != 0) {
            charSequence3 = null;
        }
        if ((i8 & 8) != 0) {
            charSequence4 = null;
        }
        if ((i8 & 16) != 0) {
            i7 = 0;
        }
        if ((i8 & 32) != 0) {
            function1 = null;
        }
        if ((i8 & 64) != 0) {
            onCancelListener = null;
        }
        if ((i8 & 128) != 0) {
            onInputConfirmListener = null;
        }
        xPopupUtil.showInputConfirm(charSequence, charSequence2, charSequence3, charSequence4, i7, function1, onCancelListener, onInputConfirmListener);
    }

    public static /* synthetic */ LoadingPopupView showLoadingDialog$default(XPopupUtil xPopupUtil, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = null;
        }
        return xPopupUtil.showLoadingDialog(str);
    }

    public static /* synthetic */ void showToast$default(XPopupUtil xPopupUtil, String str, long j7, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            j7 = 2000;
        }
        xPopupUtil.showToast(str, j7);
    }

    public final void dismissLoadingDialog(@Nullable LoadingPopupView loadingView) {
        if (loadingView != null) {
            loadingView.dismiss();
        }
        Function0<Unit> function0 = dismissLoadingCallback;
        if (function0 == null) {
            return;
        }
        l.d(s1.f53158b, d1.c(), null, new XPopupUtil$dismissLoadingDialog$1$1(function0, null), 2, null);
    }

    @Nullable
    public final Integer getBtnMaxTextSize() {
        return btnMaxTextSize;
    }

    @Nullable
    public final Integer getBtnMinTextSize() {
        return btnMinTextSize;
    }

    @Nullable
    public final Integer getCancelColor() {
        return cancelColor;
    }

    @Nullable
    public final Integer getConfirmColor() {
        return confirmColor;
    }

    @Nullable
    public final ConfirmPopupView getConfirmPopupView() {
        return confirmPopupView;
    }

    @Nullable
    public final Integer getContentTextSize() {
        return contentTextSize;
    }

    public final long getDialogStartTime() {
        return dialogStartTime;
    }

    @Nullable
    public final Function0<Unit> getDismissLoadingCallback() {
        return dismissLoadingCallback;
    }

    public final int getPopupWidth() {
        return popupWidth;
    }

    @Nullable
    public final Function6<CharSequence, CharSequence, CharSequence, CharSequence, Function0<Unit>, Function0<Unit>, Unit> getShowConfirmDialog() {
        return showConfirmDialog;
    }

    @Nullable
    public final Function1<String, Unit> getShowLoadingCallback() {
        return showLoadingCallback;
    }

    @Nullable
    public final Function1<String, Unit> getShowToastCallback() {
        return showToastCallback;
    }

    public final int getToastWidth() {
        return toastWidth;
    }

    public final boolean isConfirmDismiss() {
        ConfirmPopupView confirmPopupView2 = confirmPopupView;
        if (confirmPopupView2 == null) {
            return true;
        }
        Intrinsics.g(confirmPopupView2);
        return confirmPopupView2.isDismiss();
    }

    public final boolean isDarkMode() {
        return isDarkMode;
    }

    public final void setBtnMaxTextSize(@Nullable Integer num) {
        btnMaxTextSize = num;
    }

    public final void setBtnMinTextSize(@Nullable Integer num) {
        btnMinTextSize = num;
    }

    public final void setCancelColor(@Nullable Integer num) {
        cancelColor = num;
    }

    public final void setConfirmColor(@Nullable Integer num) {
        confirmColor = num;
    }

    public final void setConfirmPopupView(@Nullable ConfirmPopupView confirmPopupView2) {
        confirmPopupView = confirmPopupView2;
    }

    public final void setContentTextSize(@Nullable Integer num) {
        contentTextSize = num;
    }

    public final void setDarkMode(boolean z6) {
        isDarkMode = z6;
    }

    public final void setDialogStartTime(long j7) {
        dialogStartTime = j7;
    }

    public final void setDismissLoadingCallback(@Nullable Function0<Unit> function0) {
        dismissLoadingCallback = function0;
    }

    public final void setPopupWidth(int i7) {
        popupWidth = i7;
    }

    public final void setShowConfirmDialog(@Nullable Function6<? super CharSequence, ? super CharSequence, ? super CharSequence, ? super CharSequence, ? super Function0<Unit>, ? super Function0<Unit>, Unit> function6) {
        showConfirmDialog = function6;
    }

    public final void setShowLoadingCallback(@Nullable Function1<? super String, Unit> function1) {
        showLoadingCallback = function1;
    }

    public final void setShowToastCallback(@Nullable Function1<? super String, Unit> function1) {
        showToastCallback = function1;
    }

    public final void setToastWidth(int i7) {
        toastWidth = i7;
    }

    public final void setWrapContentHeight(@NotNull View view) {
        Intrinsics.j(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.height = -2;
        view.setLayoutParams(layoutParams2);
    }

    public final void showAttachListView(int popupWidth2, @NotNull String[] array, @NotNull View atView, @NotNull OnSelectListener onSelectListener) {
        Intrinsics.j(array, "array");
        Intrinsics.j(atView, "atView");
        Intrinsics.j(onSelectListener, "onSelectListener");
        new XPopup.Builder(ActivityUtils.getTopActivity()).popupWidth(popupWidth2).hasShadowBg(Boolean.FALSE).isDarkTheme(isDarkMode).dismissOnBackPressed(Boolean.TRUE).atView(atView).asAttachList(array, null, onSelectListener).show();
    }

    public final void showConfirm(@Nullable CharSequence title, @Nullable CharSequence content, @Nullable CharSequence confirmBtnText, @Nullable CharSequence cancelBtnText, boolean isHideCancel, @Nullable final Function0<Unit> cancelListener, @Nullable final Function0<Unit> confirmListener) {
        Function6<? super CharSequence, ? super CharSequence, ? super CharSequence, ? super CharSequence, ? super Function0<Unit>, ? super Function0<Unit>, Unit> function6 = showConfirmDialog;
        if (function6 != null) {
            function6.m(title, content, confirmBtnText, cancelBtnText, confirmListener, cancelListener);
            return;
        }
        L.d("XPopupUtil", Intrinsics.s("isDarkMode=", Boolean.valueOf(isDarkMode)));
        XPopup.Builder builderDismissOnBackPressed = new XPopup.Builder(ActivityUtils.getTopActivity()).popupWidth(popupWidth).isDarkTheme(isDarkMode).dismissOnBackPressed(Boolean.TRUE);
        Boolean bool = Boolean.FALSE;
        ConfirmPopupView confirmPopupViewAsConfirm = builderDismissOnBackPressed.dismissOnTouchOutside(bool).autoDismiss(bool).asConfirm(title, content, cancelBtnText, confirmBtnText, null, null, isHideCancel);
        confirmPopupView = confirmPopupViewAsConfirm;
        Intrinsics.g(confirmPopupViewAsConfirm);
        confirmPopupViewAsConfirm.post(new Runnable() { // from class: com.carbit.base.utils.d
            @Override // java.lang.Runnable
            public final void run() {
                XPopupUtil.m30showConfirm$lambda3();
            }
        });
        ConfirmPopupView confirmPopupView2 = confirmPopupView;
        Intrinsics.g(confirmPopupView2);
        confirmPopupView2.setListener(new OnConfirmListener() { // from class: com.carbit.base.utils.e
            @Override // com.lxj.xpopup.interfaces.OnConfirmListener
            public final void onConfirm() {
                XPopupUtil.m31showConfirm$lambda4(confirmListener);
            }
        }, new OnCancelListener() { // from class: com.carbit.base.utils.f
            @Override // com.lxj.xpopup.interfaces.OnCancelListener
            public final void onCancel() {
                XPopupUtil.m32showConfirm$lambda5(cancelListener);
            }
        });
        ConfirmPopupView confirmPopupView3 = confirmPopupView;
        Intrinsics.g(confirmPopupView3);
        confirmPopupView3.show();
    }

    public final void showInputConfirm(@Nullable CharSequence title, @Nullable CharSequence content, @Nullable CharSequence inputContent, @Nullable CharSequence hint, int bindLayoutId, @Nullable final Function1<? super EditText, Unit> initEditView, @Nullable OnCancelListener cancelListener, @Nullable OnInputConfirmListener confirmListener) {
        XPopup.Builder builderIsDarkTheme = new XPopup.Builder(ActivityUtils.getTopActivity()).popupWidth(popupWidth).isDarkTheme(isDarkMode);
        Boolean bool = Boolean.TRUE;
        final InputConfirmPopupView inputConfirmPopupViewAsInputConfirm = builderIsDarkTheme.dismissOnBackPressed(bool).dismissOnTouchOutside(Boolean.FALSE).autoOpenSoftInput(bool).asInputConfirm(title, content, inputContent, hint, confirmListener, cancelListener, bindLayoutId);
        Integer num = cancelColor;
        if (num != null) {
            ((TextView) inputConfirmPopupViewAsInputConfirm.findViewById(R.id.tv_cancel)).setTextColor(num.intValue());
        }
        Integer num2 = confirmColor;
        if (num2 != null) {
            ((TextView) inputConfirmPopupViewAsInputConfirm.findViewById(R.id.tv_confirm)).setTextColor(num2.intValue());
        }
        inputConfirmPopupViewAsInputConfirm.show();
        inputConfirmPopupViewAsInputConfirm.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.carbit.base.utils.XPopupUtil.showInputConfirm.3
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(@Nullable View view) {
                Function1<EditText, Unit> function1 = initEditView;
                if (function1 == null) {
                    return;
                }
                EditText editText = inputConfirmPopupViewAsInputConfirm.getEditText();
                Intrinsics.i(editText, "popup.editText");
                function1.invoke(editText);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(@Nullable View view) {
            }
        });
    }

    @Nullable
    public final LoadingPopupView showLoadingDialog(@Nullable String title) {
        Function1<? super String, Unit> function1 = showLoadingCallback;
        if (function1 != null) {
            function1.invoke(title);
            return null;
        }
        LoadingPopupView loadingPopupViewAsLoading = new XPopup.Builder(ActivityUtils.getTopActivity()).dismissOnTouchOutside(Boolean.TRUE).asLoading(title);
        loadingPopupViewAsLoading.show();
        return loadingPopupViewAsLoading;
    }

    public final void showToast(@StringRes int resId) {
        String string = Utils.getApp().getString(resId);
        Intrinsics.i(string, "getApp().getString(resId)");
        showToast$default(this, string, 0L, 2, null);
    }

    public final void showToast(@NotNull String msg, long delayDismiss) {
        Intrinsics.j(msg, "msg");
        Function1<? super String, Unit> function1 = showToastCallback;
        if (function1 != null) {
            function1.invoke(msg);
            return;
        }
        XPopup.Builder builderPopupAnimation = new XPopup.Builder(ActivityUtils.getTopActivity()).isDarkTheme(isDarkMode).offsetY(300).popupAnimation(PopupAnimation.ScaleAlphaFromCenter);
        int i7 = toastWidth;
        if (i7 > 0) {
            builderPopupAnimation.popupWidth(i7);
        } else {
            builderPopupAnimation.isCenterHorizontal(true);
        }
        Activity topActivity = ActivityUtils.getTopActivity();
        Intrinsics.i(topActivity, "getTopActivity()");
        builderPopupAnimation.asCustom(new ToastPopupView(topActivity, msg, delayDismiss)).show();
    }
}
