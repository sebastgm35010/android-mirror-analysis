package net.easyconn.carman.utils;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.PlaybackException;
import net.easyconn.carman.view.FloatToastView;

/* JADX INFO: loaded from: classes8.dex */
public class FloatViewUtil {
    private static final int MSG_HIDE_TOAST = 1;
    private static final String TAG = "FloatViewUtil";
    private static final int TOAST_DURATION = 2000;
    private static volatile FloatViewUtil sInstance;
    private final Handler handler = new Handler(Looper.getMainLooper()) { // from class: net.easyconn.carman.utils.FloatViewUtil.1
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            if (message.what == 1) {
                Application applicationA = net.easyconn.carman.common.base.x.a();
                if (FloatViewUtil.this.toastView != null) {
                    FloatViewUtil.this.getWindowManager(applicationA).removeView(FloatViewUtil.this.toastView);
                    FloatViewUtil.this.toastView = null;
                }
            }
        }
    };
    private View mFloatView;
    private float mInViewX;
    private float mInViewY;
    private WindowManager mWindowManager;
    private FloatToastView toastView;

    private FloatViewUtil() {
    }

    public static FloatViewUtil get() {
        if (sInstance == null) {
            synchronized (FloatViewUtil.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new FloatViewUtil();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WindowManager getWindowManager(Context context) {
        if (this.mWindowManager == null) {
            this.mWindowManager = (WindowManager) context.getSystemService("window");
        }
        return this.mWindowManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$addFloatView$0(WindowManager.LayoutParams layoutParams, Context context, View view, View view2, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mInViewX = motionEvent.getRawX();
            this.mInViewY = motionEvent.getRawY();
            return false;
        }
        if (action != 2) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int i7 = (int) (rawX - this.mInViewX);
        int i8 = (int) (rawY - this.mInViewY);
        layoutParams.x = i7;
        layoutParams.y = i8;
        getWindowManager(context).updateViewLayout(view, layoutParams);
        return true;
    }

    public void addFloatToast(String str) {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        if (Build.VERSION.SDK_INT >= 26) {
            layoutParams.type = 2038;
        } else {
            layoutParams.type = PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT;
        }
        layoutParams.format = 1;
        layoutParams.flags = 168;
        layoutParams.gravity = 17;
        layoutParams.width = -2;
        layoutParams.height = -2;
        FloatToastView floatToastView = this.toastView;
        if (floatToastView != null) {
            floatToastView.o(str);
            L.d(TAG, "addFloatToast update: " + str);
        } else {
            FloatToastView floatToastView2 = new FloatToastView(applicationA);
            this.toastView = floatToastView2;
            floatToastView2.o(str);
            L.d(TAG, "addFloatToast new text: " + str);
            getWindowManager(applicationA).addView(this.toastView, layoutParams);
        }
        this.handler.removeMessages(1);
        this.handler.sendEmptyMessageDelayed(1, 2000L);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void addFloatView(Context context, final View view) {
        if (isFloatViewShowing() || view == null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        final WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        if (Build.VERSION.SDK_INT >= 26) {
            layoutParams.type = 2038;
        } else {
            layoutParams.type = PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT;
        }
        layoutParams.format = 1;
        layoutParams.flags = 1192;
        layoutParams.gravity = 17;
        layoutParams.width = DimenUtil.dp2PixelSize(context, 220.0f);
        layoutParams.height = DimenUtil.dp2PixelSize(context, 40.0f);
        view.setClickable(true);
        view.setOnTouchListener(new View.OnTouchListener() { // from class: net.easyconn.carman.utils.z
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f57797b.lambda$addFloatView$0(layoutParams, applicationContext, view, view2, motionEvent);
            }
        });
        getWindowManager(applicationContext).addView(view, layoutParams);
        this.mFloatView = view;
    }

    public boolean isFloatViewShowing() {
        return this.mFloatView != null;
    }

    public void removeFloatView(Context context) {
        if (this.mFloatView != null) {
            getWindowManager(context).removeView(this.mFloatView);
            this.mFloatView = null;
        }
    }
}
