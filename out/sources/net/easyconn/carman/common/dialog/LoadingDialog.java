package net.easyconn.carman.common.dialog;

import android.graphics.drawable.AnimationDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import net.easyconn.carman.common.R;

/* JADX INFO: loaded from: classes7.dex */
public class LoadingDialog extends VirtualBaseDialog {
    private a mListener;
    private View vLoading;
    private TextView vMessage;

    public interface a {
    }

    public LoadingDialog(@NonNull VirtualDialogLayer virtualDialogLayer) {
        super(virtualDialogLayer);
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public boolean canceledOnTouchOutside() {
        return false;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public int getDialogHeight() {
        return -2;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public int getDialogLayoutId() {
        return R.layout.dialog_loading;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public int getDialogWidth() {
        return -2;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public void initView() {
        this.vLoading = findViewById(R.id.iv_loading);
        this.vMessage = (TextView) findViewById(R.id.tv_message);
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public void onDismiss() {
        super.onDismiss();
        View view = this.vLoading;
        if (view == null || !(view instanceof ImageView)) {
            return;
        }
        ((AnimationDrawable) view.getBackground()).stop();
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public void onShow() {
        super.onShow();
        View view = this.vLoading;
        if (view == null || !(view instanceof ImageView)) {
            return;
        }
        ((AnimationDrawable) view.getBackground()).start();
    }

    public void setMessage(String str) {
        this.vMessage.setText(str);
        this.vMessage.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
    }

    public void setOnDismissListener(a aVar) {
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public void onDismiss(int i7) {
        super.onDismiss(i7);
    }
}
