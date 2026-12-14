package net.easyconn.carman.utils;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes8.dex */
public class AutoChangeWidthHelper {
    private static final String TAG = "AutoChangeWidthHelper";
    public static int parentWidth;
    private View[] childViews;
    float dp1000;
    float dp256;
    float dp280;
    float dp600;
    private boolean isLand;
    private boolean isWiderMode = false;

    public AutoChangeWidthHelper(Context context) {
        this.dp600 = DimenUtil.dp2Pixel(context, 600.0f);
        this.dp1000 = DimenUtil.dp2Pixel(context, 1000.0f);
        this.dp256 = DimenUtil.dp2Pixel(context, 256.0f);
        this.dp280 = DimenUtil.dp2Pixel(context, 280.0f);
    }

    private void updateDisplays() {
        View[] viewArr = this.childViews;
        if (viewArr != null) {
            for (View view : viewArr) {
                if (view != null) {
                    updateDisplay(view);
                }
            }
        }
    }

    public void initDisplay(boolean z6, View... viewArr) {
        this.childViews = viewArr;
        this.isLand = z6;
        updateDisplays();
    }

    public void setWiderMode(boolean z6) {
        L.d(TAG, "setWiderMode = " + z6);
        if (this.isWiderMode != z6) {
            this.isWiderMode = z6;
            updateDisplays();
        }
    }

    public void updateDisplay(View view) {
        float f7;
        int i7 = parentWidth;
        if (i7 <= 0 || !this.isLand) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        float f8 = i7;
        float f9 = this.dp600;
        if (f8 <= f9) {
            f7 = this.dp256;
        } else {
            float f10 = this.dp1000;
            if (f8 >= f10) {
                f7 = this.dp280;
            } else {
                float f11 = this.dp256;
                f7 = (((f8 - f9) / (f10 - f9)) * (this.dp280 - f11)) + f11;
            }
        }
        if (layoutParams.width != f7) {
            layoutParams.width = (int) f7;
            L.d(TAG, "clPlanWidth = " + f7);
            view.setLayoutParams(layoutParams);
        }
    }
}
