package net.easyconn.carman.common.dialog;

import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import net.easyconn.carman.common.R;

/* JADX INFO: loaded from: classes7.dex */
public abstract class VirtualBaseToast extends FrameLayout {
    public static final int LENGTH_LONG = 3000;
    public static final int LENGTH_SHORT = 1000;

    @NonNull
    private Runnable mDismissRunnable;
    private int mDuration;
    private Handler mHandler;
    private VirtualToastLayer mToastLayer;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Duration {
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VirtualBaseToast.this.dismiss();
        }
    }

    public VirtualBaseToast(@NonNull VirtualToastLayer virtualToastLayer) {
        super(virtualToastLayer.getContext());
        this.mDuration = 1000;
        this.mDismissRunnable = new a();
        this.mToastLayer = virtualToastLayer;
        virtualToastLayer.setToast(this);
        setClickable(false);
        setFocusable(false);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 8.0f, getResources().getDisplayMetrics());
        setPadding(iApplyDimension, iApplyDimension, iApplyDimension, iApplyDimension);
        setBackgroundResource(R.drawable.virtual_toast_bg);
        View toastView = getToastView();
        if (toastView != null) {
            addView(toastView, new FrameLayout.LayoutParams(getToastWidth(), getToastHeight()));
            initView();
        }
        this.mHandler = new Handler(Looper.getMainLooper());
    }

    public void dismiss() {
        this.mToastLayer.dismiss();
    }

    public int getToastHeight() {
        return -2;
    }

    protected abstract View getToastView();

    public int getToastWidth() {
        return (int) TypedValue.applyDimension(1, 280.0f, getResources().getDisplayMetrics());
    }

    protected abstract void initView();

    public void onDismiss() {
        this.mHandler.removeCallbacksAndMessages(null);
    }

    public void onShow() {
        this.mHandler.postDelayed(this.mDismissRunnable, this.mDuration);
    }

    public void setDuration(int i7) {
        this.mDuration = i7;
    }

    public void show() {
        this.mToastLayer.show();
    }
}
