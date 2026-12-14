package net.easyconn.carman.permission;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.carman.utils.AppInfoUtil;

/* JADX INFO: loaded from: classes7.dex */
public class PermissionEmptyView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextView f56424b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final ImageView f56425f0;

    public PermissionEmptyView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setEmptyType(int i7) {
        if (i7 == 1) {
            this.f56424b.setText(String.format(getContext().getString(net.easyconn.carman.common.R.string.please_open_app_on_phone_float_view), AppInfoUtil.getSelfAppName(getContext())));
            this.f56425f0.setImageResource(net.easyconn.carman.ec.R.drawable.theme_ivi_float_img_phone);
            return;
        }
        if (i7 == 2) {
            this.f56424b.setText(net.easyconn.carman.common.R.string.locked_tips_2);
            this.f56425f0.setImageResource(net.easyconn.carman.ec.R.drawable.theme_ivi_float_img_lock);
        }
    }

    public PermissionEmptyView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, net.easyconn.carman.ec.R.layout.view_permission_empty, this);
        TextView textView = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_empty_tittle);
        this.f56424b = textView;
        this.f56425f0 = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_empty_icon);
        setBackgroundColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_nav_mask_bg));
        textView.setTextColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
    }
}
