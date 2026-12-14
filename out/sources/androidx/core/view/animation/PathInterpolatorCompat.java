package androidx.core.view.animation;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class PathInterpolatorCompat {

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        @DoNotInline
        static Interpolator createPathInterpolator(Path path) {
            return new PathInterpolator(path);
        }

        @DoNotInline
        static Interpolator createPathInterpolator(float f7, float f8) {
            return new PathInterpolator(f7, f8);
        }

        @DoNotInline
        static Interpolator createPathInterpolator(float f7, float f8, float f9, float f10) {
            return new PathInterpolator(f7, f8, f9, f10);
        }
    }

    private PathInterpolatorCompat() {
    }

    @NonNull
    public static Interpolator create(@NonNull Path path) {
        return Api21Impl.createPathInterpolator(path);
    }

    @NonNull
    public static Interpolator create(float f7, float f8) {
        return Api21Impl.createPathInterpolator(f7, f8);
    }

    @NonNull
    public static Interpolator create(float f7, float f8, float f9, float f10) {
        return Api21Impl.createPathInterpolator(f7, f8, f9, f10);
    }
}
