package net.easyconn.carman.utils;

import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.umeng.analytics.pro.bc;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public class Util {
    private static final String TAG = "Util";
    public static boolean isAnimated = false;

    public static String humanReadableBytes(long j7, boolean z6) {
        int i7 = z6 ? 1000 : 1024;
        if (j7 < i7) {
            return j7 + " B";
        }
        double d7 = j7;
        double d8 = i7;
        int iLog = (int) (Math.log(d7) / Math.log(d8));
        StringBuilder sb = new StringBuilder();
        sb.append((z6 ? "kMGTPE" : "KMGTPE").charAt(iLog - 1));
        sb.append(z6 ? "" : bc.aI);
        return String.format(Locale.ENGLISH, "%.1f %sB", Double.valueOf(d7 / Math.pow(d8, iLog)), sb.toString());
    }

    public static boolean isFromBundle() {
        Config.get();
        return "_FullApk".equalsIgnoreCase(Config.getBuildFlavor());
    }

    public static void playDrawableAnim(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).start();
        }
    }

    public static void setViewPosition(ConstraintLayout constraintLayout, int i7, float f7) {
        L.d(TAG, "setViewPosition  pos=" + f7);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        constraintSet.setHorizontalBias(i7, f7);
        constraintSet.applyTo(constraintLayout);
    }
}
