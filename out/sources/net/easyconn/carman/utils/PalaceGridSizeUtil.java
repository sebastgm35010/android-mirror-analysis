package net.easyconn.carman.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public class PalaceGridSizeUtil {

    public static class PalaceItemSize {
        public final int palaceItemHeight;
        public final int palaceItemWidth;
        public final int palaceMinColSpace;
        public final int palaceMinRowSpace;

        public PalaceItemSize(int i7, int i8, int i9, int i10) {
            this.palaceItemWidth = i7;
            this.palaceItemHeight = i8;
            this.palaceMinColSpace = i9;
            this.palaceMinRowSpace = i10;
        }
    }

    @NonNull
    public static PalaceItemSize getHomePalaceGridSize(Context context) {
        int iDp2PixelSize;
        int phoneItemWidth;
        if (context instanceof Activity) {
            phoneItemWidth = getPhoneItemWidth((Activity) context);
            iDp2PixelSize = DimenUtil.dp2PixelSize(context, 120.0f);
        } else {
            int iDp2PixelSize2 = DimenUtil.dp2PixelSize(context, 132.0f);
            iDp2PixelSize = DimenUtil.dp2PixelSize(context, 132.0f);
            phoneItemWidth = iDp2PixelSize2;
        }
        return new PalaceItemSize(phoneItemWidth, iDp2PixelSize, 0, 0);
    }

    @NonNull
    public static Rect getPalaceGridSize(Context context) {
        int iDp2PixelSize;
        int iDp2PixelSize2;
        if (context instanceof Activity) {
            iDp2PixelSize = getPhoneItemWidth((Activity) context);
            iDp2PixelSize2 = DimenUtil.dp2PixelSize(context, 120.0f);
        } else {
            iDp2PixelSize = DimenUtil.dp2PixelSize(context, 132.0f);
            iDp2PixelSize2 = DimenUtil.dp2PixelSize(context, 118.0f);
        }
        return new Rect(0, 0, iDp2PixelSize, iDp2PixelSize2);
    }

    private static int getPhoneItemWidth(@NonNull Activity activity) {
        return Math.min((int) ((((int) (((double) activity.getResources().getDisplayMetrics().widthPixels) * 0.96d)) * 1.0f) / 3.0f), DimenUtil.dp2PixelSize(activity, 110.0f));
    }
}
