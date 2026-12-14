package net.easyconn.carman.utils;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lnet/easyconn/carman/utils/DisplayMetricsAdapter;", "", "()V", "Companion", "module_common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DisplayMetricsAdapter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String TAG = "DisplayMetricsAdapter";

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lnet/easyconn/carman/utils/DisplayMetricsAdapter$Companion;", "", "()V", "TAG", "", "onActivityCreate", "", EasyDriveProp.ACTIVITY, "Landroid/app/Activity;", "onApplicationCreate", "applicationContext", "Landroid/content/Context;", "module_common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void onActivityCreate(@NotNull Activity activity) {
            float f7;
            float f8;
            float f9;
            Intrinsics.j(activity, "activity");
            DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
            L.d(DisplayMetricsAdapter.TAG, "activityMetrics: " + displayMetrics + ", densityDpi:" + displayMetrics.densityDpi);
            int i7 = displayMetrics.densityDpi;
            if (i7 <= 480) {
                if (i7 > 320) {
                    f8 = i7;
                    f9 = 0.75f;
                } else {
                    f7 = i7;
                }
                float f10 = f7 / 160.0f;
                displayMetrics.density = f10;
                displayMetrics.scaledDensity = f10;
                displayMetrics.densityDpi = (int) f7;
                L.d(DisplayMetricsAdapter.TAG, "activityMetrics:    " + displayMetrics + ", densityDpi:" + displayMetrics.densityDpi);
            }
            f8 = i7;
            f9 = 0.8f;
            f7 = f8 * f9;
            float f11 = f7 / 160.0f;
            displayMetrics.density = f11;
            displayMetrics.scaledDensity = f11;
            displayMetrics.densityDpi = (int) f7;
            L.d(DisplayMetricsAdapter.TAG, "activityMetrics:    " + displayMetrics + ", densityDpi:" + displayMetrics.densityDpi);
        }

        public final void onApplicationCreate(@NotNull Context applicationContext) {
            Intrinsics.j(applicationContext, "applicationContext");
            DisplayMetrics displayMetrics = applicationContext.getApplicationContext().getResources().getDisplayMetrics();
            L.d(DisplayMetricsAdapter.TAG, "applicationMetrics: " + displayMetrics + ", densityDpi:" + displayMetrics.densityDpi);
            displayMetrics.density = 3.0f;
            displayMetrics.scaledDensity = 3.0f;
            displayMetrics.densityDpi = (int) 480.0f;
            L.d(DisplayMetricsAdapter.TAG, "applicationMetrics: " + displayMetrics + ", densityDpi:" + displayMetrics.densityDpi);
        }

        private Companion() {
        }
    }
}
