package net.easyconn.carman.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.inter.CoverInputView;
import net.easyconn.carman.common.l;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;

/* JADX INFO: loaded from: classes8.dex */
public class KeyboardStatus {
    private static final String TAG = "KeyboardStatus";
    private static boolean isKeyboardShow = false;

    @NonNull
    private static final Rect mDecorRect = new Rect();
    private static double mKeyboardHeight;
    private View mDecorView;
    private final ViewTreeObserver.OnGlobalLayoutListener mGlobalLayoutListener;
    private net.easyconn.carman.sdk_communication.b0 mPxcForCar;
    private net.easyconn.carman.sdk_communication.f0 mPxcForRV;
    private final WeakReference<BaseActivity> mWeakActivity;

    public KeyboardStatus(final BaseActivity baseActivity) {
        this.mWeakActivity = new WeakReference<>(baseActivity);
        if (this.mPxcForCar == null && baseActivity != null) {
            this.mPxcForCar = net.easyconn.carman.sdk_communication.h0.k(baseActivity.getApplicationContext()).m();
            this.mPxcForRV = net.easyconn.carman.sdk_communication.h0.k(baseActivity.getApplicationContext()).o();
        }
        this.mGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: net.easyconn.carman.utils.b0
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f57707b.lambda$new$0(baseActivity);
            }
        };
    }

    public static double getKeyboardHeight() {
        if (isKeyboardShow) {
            return mKeyboardHeight;
        }
        return 0.0d;
    }

    public static void hideKeyboard(Context context) {
        View currentFocus;
        IBinder windowToken;
        InputMethodManager inputMethodManager;
        if (!(context instanceof Activity) || (currentFocus = ((Activity) context).getCurrentFocus()) == null || (windowToken = currentFocus.getWindowToken()) == null || (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        L.d(TAG, "hideSoftInputFromWindow!");
        isKeyboardShow = false;
    }

    public static boolean isKeyboardShow() {
        return isKeyboardShow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(BaseActivity baseActivity) {
        BaseActivity baseActivity2;
        if (this.mDecorView == null || (baseActivity2 = this.mWeakActivity.get()) == null || !baseActivity2.x()) {
            return;
        }
        double height = this.mDecorView.getHeight();
        View view = this.mDecorView;
        Rect rect = mDecorRect;
        view.getWindowVisibleDisplayFrame(rect);
        if (height == rect.width()) {
            return;
        }
        double d7 = rect.bottom - rect.top;
        boolean z6 = d7 / height < 0.8d;
        isKeyboardShow = z6;
        if (z6) {
            mKeyboardHeight = (height - d7) - ((double) l.f55050c);
        } else {
            mKeyboardHeight = 0.0d;
        }
        if (shouldShowSafeDriveCover() && baseActivity2.t().getTopPageType() == BaseCoverLayout.a.PAGE_INPUT && (baseActivity2.t().getTopView() instanceof CoverInputView)) {
            CoverInputView coverInputView = (CoverInputView) baseActivity2.t().getTopView();
            if (!isKeyboardShow) {
                coverInputView.setShadeState(false);
            } else if (TextUtils.isEmpty(coverInputView.getInputContent())) {
                coverInputView.setShadeState(true);
            }
        }
        if (baseActivity == null || !net.easyconn.carman.common.base.o0.z().O()) {
            return;
        }
        baseActivity.D(isKeyboardShow);
    }

    private boolean shouldShowSafeDriveCover() {
        if (this.mPxcForCar == null) {
            return false;
        }
        boolean zI = net.easyconn.carman.common.base.o0.I();
        ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = this.mPxcForCar.M();
        if (!zI || ecp_c2p_client_infoM == null) {
            return false;
        }
        return ecp_c2p_client_infoM.H() == 1 || ecp_c2p_client_infoM.H() == 2 || ecp_c2p_client_infoM.H() == 6 || (!this.mPxcForRV.n() && ecp_c2p_client_infoM.H() == 0);
    }

    public void destroy() {
        View view = this.mDecorView;
        if (view == null || this.mGlobalLayoutListener == null) {
            return;
        }
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this.mGlobalLayoutListener);
    }

    public void init() {
        BaseActivity baseActivity = this.mWeakActivity.get();
        if (baseActivity != null) {
            View decorView = baseActivity.getWindow().getDecorView();
            this.mDecorView = decorView;
            decorView.getViewTreeObserver().addOnGlobalLayoutListener(this.mGlobalLayoutListener);
        }
    }
}
