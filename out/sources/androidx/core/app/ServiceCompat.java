package androidx.core.app;

import android.app.Notification;
import android.app.Service;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class ServiceCompat {
    private static final int FOREGROUND_SERVICE_TYPE_ALLOWED_SINCE_Q = 255;
    private static final int FOREGROUND_SERVICE_TYPE_ALLOWED_SINCE_U = 1073745919;
    public static final int START_STICKY = 1;
    public static final int STOP_FOREGROUND_DETACH = 2;
    public static final int STOP_FOREGROUND_REMOVE = 1;

    @RequiresApi(24)
    static class Api24Impl {
        private Api24Impl() {
        }

        @DoNotInline
        static void stopForeground(Service service, int i7) {
            service.stopForeground(i7);
        }
    }

    @RequiresApi(29)
    static class Api29Impl {
        private Api29Impl() {
        }

        @DoNotInline
        static void startForeground(Service service, int i7, Notification notification, int i8) {
            if (i8 == 0 || i8 == -1) {
                service.startForeground(i7, notification, i8);
            } else {
                service.startForeground(i7, notification, i8 & 255);
            }
        }
    }

    @RequiresApi(34)
    static class Api34Impl {
        private Api34Impl() {
        }

        @DoNotInline
        static void startForeground(Service service, int i7, Notification notification, int i8) {
            if (i8 == 0 || i8 == -1) {
                service.startForeground(i7, notification, i8);
            } else {
                service.startForeground(i7, notification, i8 & ServiceCompat.FOREGROUND_SERVICE_TYPE_ALLOWED_SINCE_U);
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface StopForegroundFlags {
    }

    private ServiceCompat() {
    }

    public static void startForeground(@NonNull Service service, int i7, @NonNull Notification notification, int i8) {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 34) {
            Api34Impl.startForeground(service, i7, notification, i8);
        } else if (i9 >= 29) {
            Api29Impl.startForeground(service, i7, notification, i8);
        } else {
            service.startForeground(i7, notification);
        }
    }

    public static void stopForeground(@NonNull Service service, int i7) {
        Api24Impl.stopForeground(service, i7);
    }
}
