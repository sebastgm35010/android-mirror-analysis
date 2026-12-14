package net.easyconn.carman.utils;

import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public class DisplayMetricsUtil {

    @NonNull
    private static final Point mDisplayRealSize = new Point();

    public static Point getPhoneDisplaySize(@NonNull Context context) {
        WindowManager windowManager;
        Display defaultDisplay;
        Point point = mDisplayRealSize;
        if (point.x <= 0 && point.y <= 0 && (windowManager = (WindowManager) context.getApplicationContext().getSystemService("window")) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            Point point2 = new Point();
            defaultDisplay.getRealSize(point2);
            int i7 = point2.x;
            int i8 = point2.y;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            int i9 = displayMetrics.widthPixels;
            if (i9 > i7 || displayMetrics.heightPixels > i8) {
                i8 = displayMetrics.heightPixels;
                i7 = i9;
            }
            point.x = Math.max(i7, i8);
            point.y = Math.min(i7, i8);
        }
        return point;
    }
}
