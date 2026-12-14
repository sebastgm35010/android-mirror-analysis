package net.easyconn.carman.common;

import android.app.Activity;
import android.util.DisplayMetrics;
import net.easyconn.carman.utils.ScreenUtils;

/* JADX INFO: loaded from: classes7.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f55048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f55049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f55050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f55051d;

    public static int a() {
        return b() + f55051d;
    }

    public static int b() {
        return Math.max(f55049b, f55048a);
    }

    public static int c() {
        return Math.min(f55049b, f55048a);
    }

    public static void d(Activity activity) {
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        f55049b = displayMetrics.heightPixels;
        f55048a = displayMetrics.widthPixels;
        f55050c = ScreenUtils.getStatusHeight(activity);
        f55051d = ScreenUtils.getNavigationBarHeight(activity);
    }
}
