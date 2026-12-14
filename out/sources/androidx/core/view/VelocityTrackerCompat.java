package androidx.core.view;

import android.os.Build;
import android.view.VelocityTracker;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class VelocityTrackerCompat {

    @RequiresApi(34)
    private static class Api34Impl {
        private Api34Impl() {
        }

        @DoNotInline
        static float getAxisVelocity(VelocityTracker velocityTracker, int i7, int i8) {
            return velocityTracker.getAxisVelocity(i7, i8);
        }

        @DoNotInline
        static boolean isAxisSupported(VelocityTracker velocityTracker, int i7) {
            return velocityTracker.isAxisSupported(i7);
        }

        @DoNotInline
        static float getAxisVelocity(VelocityTracker velocityTracker, int i7) {
            return velocityTracker.getAxisVelocity(i7);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface VelocityTrackableMotionEventAxis {
    }

    private VelocityTrackerCompat() {
    }

    public static float getAxisVelocity(@NonNull VelocityTracker velocityTracker, int i7) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api34Impl.getAxisVelocity(velocityTracker, i7);
        }
        if (i7 == 0) {
            return velocityTracker.getXVelocity();
        }
        if (i7 == 1) {
            return velocityTracker.getYVelocity();
        }
        return 0.0f;
    }

    @Deprecated
    public static float getXVelocity(VelocityTracker velocityTracker, int i7) {
        return velocityTracker.getXVelocity(i7);
    }

    @Deprecated
    public static float getYVelocity(VelocityTracker velocityTracker, int i7) {
        return velocityTracker.getYVelocity(i7);
    }

    public static boolean isAxisSupported(@NonNull VelocityTracker velocityTracker, int i7) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api34Impl.isAxisSupported(velocityTracker, i7);
        }
        return i7 == 0 || i7 == 1;
    }

    public static float getAxisVelocity(@NonNull VelocityTracker velocityTracker, int i7, int i8) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api34Impl.getAxisVelocity(velocityTracker, i7, i8);
        }
        if (i7 == 0) {
            return velocityTracker.getXVelocity(i8);
        }
        if (i7 == 1) {
            return velocityTracker.getYVelocity(i8);
        }
        return 0.0f;
    }
}
