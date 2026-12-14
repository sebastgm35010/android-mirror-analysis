package net.easyconn.carman.common.dialog;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;

/* JADX INFO: loaded from: classes7.dex */
public class VirtualToast extends VirtualBaseToast {
    private TextView vToast;

    public VirtualToast(@NonNull VirtualToastLayer virtualToastLayer) {
        super(virtualToastLayer);
    }

    @Nullable
    public static VirtualToast makeText(String str, int i7) {
        VirtualToast virtualToast = (VirtualToast) e.a(VirtualToast.class);
        if (virtualToast != null) {
            virtualToast.setText(str);
            virtualToast.setDuration(i7);
        }
        return virtualToast;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseToast
    protected View getToastView() {
        TextView textView = new TextView(getContext());
        this.vToast = textView;
        textView.setTextSize(2, 14.0f);
        this.vToast.setTextColor(-1);
        this.vToast.setGravity(17);
        return this.vToast;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseToast
    protected void initView() {
    }

    public void setText(@StringRes int i7) {
        setText(getResources().getString(i7));
    }

    public void setText(String str) {
        this.vToast.setText(str);
    }
}
