package net.easyconn.carman.common.base.mirror;

import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import net.easyconn.carman.common.R;
import net.easyconn.carman.utils.OrientationManager;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorStandardToast extends MirrorToast {
    private TextView vToast;

    public MirrorStandardToast(@NonNull ToastContainer toastContainer) {
        super(toastContainer);
    }

    @Nullable
    public static MirrorStandardToast makeText(@StringRes int i7, int i8) {
        MirrorStandardToast mirrorStandardToast = (MirrorStandardToast) d.i(MirrorStandardToast.class);
        if (mirrorStandardToast != null) {
            mirrorStandardToast.setText(i7);
            mirrorStandardToast.setDuration(i8);
        }
        return mirrorStandardToast;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorToast
    public int getToastHeight() {
        return -2;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorToast
    public int getToastLayoutId() {
        return R.layout.mirrot_toast;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorToast
    protected void initView() {
        TextView textView = (TextView) findViewById(R.id.tv_toast);
        this.vToast = textView;
        textView.setTextSize(0, getStandardTextSize());
        this.vToast.setTextColor(getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t3, getContext().getTheme()));
        this.vToast.setBackgroundResource(net.easyconn.carman.theme.dark.R.drawable.theme_bg_mirror_toast);
        int containerWidth = getContainerWidth();
        if (containerWidth > 0) {
            if (OrientationManager.get().isMirrorLand()) {
                this.vToast.setMaxWidth((int) (containerWidth * 0.5f));
            } else {
                this.vToast.setMaxWidth((int) (containerWidth * 0.8f));
            }
        }
    }

    public void setText(@StringRes int i7) {
        this.vToast.setText(i7);
    }

    public void setText(String str) {
        this.vToast.setText(str);
    }

    @Nullable
    public static MirrorStandardToast makeText(String str, int i7) {
        MirrorStandardToast mirrorStandardToast = (MirrorStandardToast) d.i(MirrorStandardToast.class);
        if (mirrorStandardToast != null) {
            mirrorStandardToast.setText(str);
            mirrorStandardToast.setDuration(i7);
        }
        return mirrorStandardToast;
    }
}
