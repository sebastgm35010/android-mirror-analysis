package com.carbit.map.sdk.ui.view.common;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.blankj.utilcode.util.ActivityUtils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.interfaces.OnCancelListener;
import com.lxj.xpopup.interfaces.OnConfirmListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001au\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f2!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00010\u000e¨\u0006\u0013"}, d2 = {"showRatingBarConfirm", "", "Lcom/carbit/base/utils/XPopupUtil;", "context", "Landroid/content/Context;", H5PersonalNormalWebCover.KEY_TITLE, "", "confirmBtnText", "cancelBtnText", "bindLayoutId", "", "cancelListener", "Lkotlin/Function0;", "confirmListener", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "rating", "module_map_sdk_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class RatingBarConfirmPopupViewKt {
    public static final void showRatingBarConfirm(@NotNull XPopupUtil xPopupUtil, @NotNull Context context, @Nullable CharSequence charSequence, @Nullable final CharSequence charSequence2, @Nullable final CharSequence charSequence3, int i7, @Nullable final Function0<Unit> function0, @NotNull final Function1<? super Float, Unit> confirmListener) {
        Intrinsics.j(xPopupUtil, "<this>");
        Intrinsics.j(context, "context");
        Intrinsics.j(confirmListener, "confirmListener");
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        Function5<CharSequence, CharSequence, CharSequence, Function1<? super Float, Unit>, Function0<Unit>, Unit> showRatingBarConfirmDialog = carbitMapSDK.getShowRatingBarConfirmDialog();
        if (showRatingBarConfirmDialog != null) {
            showRatingBarConfirmDialog.k(charSequence, charSequence2, charSequence3, confirmListener, function0);
            return;
        }
        Activity topActivity = ActivityUtils.getTopActivity();
        Intrinsics.i(topActivity, "getTopActivity()");
        final RatingBarConfirmPopupView ratingBarConfirmPopupView = new RatingBarConfirmPopupView(topActivity, i7);
        ratingBarConfirmPopupView.setTitleContent(charSequence, null, null);
        ratingBarConfirmPopupView.setListener(new OnConfirmListener() { // from class: com.carbit.map.sdk.ui.view.common.e0
            @Override // com.lxj.xpopup.interfaces.OnConfirmListener
            public final void onConfirm() {
                RatingBarConfirmPopupViewKt.m1539showRatingBarConfirm$lambda1(confirmListener, ratingBarConfirmPopupView);
            }
        }, new OnCancelListener() { // from class: com.carbit.map.sdk.ui.view.common.f0
            @Override // com.lxj.xpopup.interfaces.OnCancelListener
            public final void onCancel() {
                RatingBarConfirmPopupViewKt.m1540showRatingBarConfirm$lambda2(function0);
            }
        });
        final BasePopupView basePopupViewAsCustom = new XPopup.Builder(ActivityUtils.getTopActivity()).popupWidth(context.getResources().getDimensionPixelSize(R.dimen.dp_240)).isDarkTheme(carbitMapSDK.isDarkMode()).dismissOnBackPressed(Boolean.TRUE).dismissOnTouchOutside(Boolean.FALSE).asCustom(ratingBarConfirmPopupView);
        basePopupViewAsCustom.post(new Runnable() { // from class: com.carbit.map.sdk.ui.view.common.g0
            @Override // java.lang.Runnable
            public final void run() {
                RatingBarConfirmPopupViewKt.m1541showRatingBarConfirm$lambda5(basePopupViewAsCustom, charSequence3, charSequence2);
            }
        });
        basePopupViewAsCustom.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showRatingBarConfirm$lambda-1, reason: not valid java name */
    public static final void m1539showRatingBarConfirm$lambda1(Function1 confirmListener, RatingBarConfirmPopupView popupView) {
        Intrinsics.j(confirmListener, "$confirmListener");
        Intrinsics.j(popupView, "$popupView");
        confirmListener.invoke(Float.valueOf(popupView.getRating()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showRatingBarConfirm$lambda-2, reason: not valid java name */
    public static final void m1540showRatingBarConfirm$lambda2(Function0 function0) {
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showRatingBarConfirm$lambda-5, reason: not valid java name */
    public static final void m1541showRatingBarConfirm$lambda5(BasePopupView basePopupView, CharSequence charSequence, CharSequence charSequence2) {
        TextView textView = (TextView) basePopupView.findViewById(com.lxj.xpopup.R.id.tv_cancel);
        textView.setLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        if (charSequence != null) {
            textView.setText(charSequence);
        }
        TextView textView2 = (TextView) basePopupView.findViewById(com.lxj.xpopup.R.id.tv_confirm);
        textView2.setLines(1);
        textView2.setEllipsize(truncateAt);
        if (charSequence2 == null) {
            return;
        }
        textView2.setText(charSequence2);
    }
}
