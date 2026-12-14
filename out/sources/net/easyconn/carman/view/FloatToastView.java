package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.ScreenUtils;

/* JADX INFO: loaded from: classes8.dex */
public class FloatToastView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextView f57868b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final ViewGroup f57869f0;

    public FloatToastView(Context context) {
        this(context, null);
    }

    public void o(String str) {
        this.f57868b.setText(str);
    }

    public FloatToastView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FloatToastView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.mirrot_toast_common_car, this);
        TextView textView = (TextView) findViewById(net.easyconn.carman.common.R.id.tv_toast);
        this.f57868b = textView;
        ViewGroup viewGroup = (ViewGroup) findViewById(net.easyconn.carman.common.R.id.cl_root);
        this.f57869f0 = viewGroup;
        if (viewGroup != null) {
            OutlineProvider.clipRoundRect((View) viewGroup, net.easyconn.carman.theme.dark.R.dimen.r_2);
        }
        int screenWidth = ScreenUtils.getScreenWidth(getContext());
        if (screenWidth > 0) {
            textView.setMaxWidth((int) (screenWidth * 0.8f));
        }
    }
}
