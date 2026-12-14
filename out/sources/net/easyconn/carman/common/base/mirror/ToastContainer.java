package net.easyconn.carman.common.base.mirror;

import android.content.Context;
import android.os.Message;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.WeakReferenceHandler;

/* JADX INFO: loaded from: classes7.dex */
public class ToastContainer extends FrameLayout {
    private static final int MSG_DISMISS = 1;
    private static final int MSG_SHOW = 0;
    private static final String TAG = "MirrorToastLayer";
    private a mMainHandler;
    private int mStandardTextSize;
    private MirrorToast mToast;

    private static class a extends WeakReferenceHandler {
        a(ToastContainer toastContainer) {
            super(toastContainer);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            ToastContainer toastContainer = (ToastContainer) this.mWeakReferenceInstance.get();
            if (toastContainer != null) {
                int i7 = message.what;
                if (i7 == 0) {
                    toastContainer.showOnMainUI((MirrorToast) message.obj);
                } else {
                    if (i7 != 1) {
                        return;
                    }
                    toastContainer.dismissOnMainUI();
                }
            }
        }
    }

    public ToastContainer(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissOnMainUI() {
        removeAllViews();
        if (this.mToast != null) {
            L.p(TAG, "dismiss() mToast:" + this.mToast);
            this.mToast.onDismiss();
            this.mToast = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOnMainUI(@NonNull MirrorToast mirrorToast) {
        this.mToast = mirrorToast;
        L.d(TAG, "show() mToast:" + this.mToast);
        addView(this.mToast);
        this.mToast.runShowAnimator();
        this.mToast.onShow();
    }

    public synchronized void dismiss() {
        this.mMainHandler.removeCallbacksAndMessages(null);
        this.mMainHandler.sendEmptyMessage(1);
    }

    int getStandardTextSize() {
        return this.mStandardTextSize;
    }

    public synchronized void show(@NonNull MirrorToast mirrorToast) {
        dismiss();
        this.mMainHandler.obtainMessage(0, mirrorToast).sendToTarget();
        this.mMainHandler.sendEmptyMessageDelayed(1, mirrorToast.getDuration());
    }

    public ToastContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ToastContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i7) {
        super(context, attributeSet, i7);
        L.d(TAG, "init context:" + context);
        this.mStandardTextSize = context.getResources().getDimensionPixelSize(R.dimen.t_3);
        setClickable(false);
        setFocusable(false);
        this.mMainHandler = new a(this);
    }
}
