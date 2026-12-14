package com.carbit.base.ui.view;

import android.content.Context;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.carbit.base.R;
import com.lxj.xpopup.core.PositionPopupView;
import com.lxj.xpopup.util.XPopupUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\fH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/carbit/base/ui/view/ToastPopupView;", "Lcom/lxj/xpopup/core/PositionPopupView;", "context", "Landroid/content/Context;", NotificationCompat.CATEGORY_MESSAGE, "", "delayDismiss", "", "(Landroid/content/Context;Ljava/lang/String;J)V", "getImplLayoutId", "", BaseCoverLayout.ADD_COVER_FROM_ON_CREATE, "", "mapbase_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ToastPopupView extends PositionPopupView {
    private final long delayDismiss;

    @NotNull
    private final String msg;

    public /* synthetic */ ToastPopupView(Context context, String str, long j7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i7 & 4) != 0 ? 2000L : j7);
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getImplLayoutId() {
        return R.layout.popup_toast;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected void onCreate() {
        super.onCreate();
        TextView textView = (TextView) findViewById(R.id.tv_msg);
        textView.setText(this.msg);
        delayDismiss(this.delayDismiss);
        textView.setBackground(XPopupUtils.createDrawable(getResources().getColor(this.popupInfo.isDarkTheme ? R.color._xpopup_dark_color : R.color._xpopup_light_color), this.popupInfo.borderRadius));
        textView.setTextColor(getResources().getColor(this.popupInfo.isDarkTheme ? R.color._xpopup_white_color : R.color._xpopup_dark_color));
        L.d("ToastPopupView", textView.getParent().getParent().toString());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToastPopupView(@NotNull Context context, @NotNull String msg, long j7) {
        super(context);
        Intrinsics.j(context, "context");
        Intrinsics.j(msg, "msg");
        this.msg = msg;
        this.delayDismiss = j7;
    }
}
