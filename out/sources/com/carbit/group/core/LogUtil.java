package com.carbit.group.core;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.carbit.group.callback.LogCallback;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/carbit/group/core/LogUtil;", "", "()V", "Companion", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LogUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static boolean print;

    @Nullable
    private static LogCallback sLogCallback;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eJ\u0016\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010\u0011\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\nJ\u0016\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eJ\u0016\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eJ\u0016\u0010\u0017\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/carbit/group/core/LogUtil$Companion;", "", "()V", "print", "", "getPrint", "()Z", "setPrint", "(Z)V", "sLogCallback", "Lcom/carbit/group/callback/LogCallback;", "d", "", "tag", "", NotificationCompat.CATEGORY_MESSAGE, "e", "setLogCallback", "callback", "stack", "throwable", "", bc.aK, "w", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void d(@NotNull String tag, @NotNull String msg) {
            Intrinsics.j(tag, "tag");
            Intrinsics.j(msg, "msg");
            if (getPrint()) {
                if (LogUtil.sLogCallback == null) {
                    Log.d(tag, msg);
                    return;
                }
                LogCallback logCallback = LogUtil.sLogCallback;
                Intrinsics.g(logCallback);
                logCallback.log(3, tag, msg);
            }
        }

        public final void e(@NotNull String tag, @NotNull String msg) {
            Intrinsics.j(tag, "tag");
            Intrinsics.j(msg, "msg");
            if (getPrint()) {
                if (LogUtil.sLogCallback == null) {
                    Log.e(tag, msg);
                    return;
                }
                LogCallback logCallback = LogUtil.sLogCallback;
                Intrinsics.g(logCallback);
                logCallback.log(6, tag, msg);
            }
        }

        public final boolean getPrint() {
            return LogUtil.print;
        }

        public final void setLogCallback(@Nullable LogCallback callback) {
            LogUtil.sLogCallback = callback;
        }

        public final void setPrint(boolean z6) {
            LogUtil.print = z6;
        }

        public final void stack(@NotNull String tag, @NotNull String msg) {
            Intrinsics.j(tag, "tag");
            Intrinsics.j(msg, "msg");
            if (getPrint()) {
                Log.w(tag, msg);
                StackTraceElement[] stackTrace = new Error().getStackTrace();
                StringBuilder sb = new StringBuilder();
                int length = stackTrace.length - 1;
                if (length >= 0) {
                    int i7 = 0;
                    while (true) {
                        int i8 = i7 + 1;
                        sb.append(stackTrace[i7].toString());
                        sb.append("\n");
                        if (i8 > length) {
                            break;
                        } else {
                            i7 = i8;
                        }
                    }
                }
                Log.w(tag, sb.toString());
            }
        }

        public final void v(@NotNull String tag, @NotNull String msg) {
            Intrinsics.j(tag, "tag");
            Intrinsics.j(msg, "msg");
            if (getPrint()) {
                if (LogUtil.sLogCallback == null) {
                    Log.v(tag, msg);
                    return;
                }
                LogCallback logCallback = LogUtil.sLogCallback;
                Intrinsics.g(logCallback);
                logCallback.log(2, tag, msg);
            }
        }

        public final void w(@NotNull String tag, @NotNull String msg) {
            Intrinsics.j(tag, "tag");
            Intrinsics.j(msg, "msg");
            if (getPrint()) {
                if (LogUtil.sLogCallback == null) {
                    Log.w(tag, msg);
                    return;
                }
                LogCallback logCallback = LogUtil.sLogCallback;
                Intrinsics.g(logCallback);
                logCallback.log(5, tag, msg);
            }
        }

        private Companion() {
        }

        public final void stack(@NotNull String tag, @NotNull Throwable throwable) {
            Intrinsics.j(tag, "tag");
            Intrinsics.j(throwable, "throwable");
            if (getPrint()) {
                if (LogUtil.sLogCallback != null) {
                    LogCallback logCallback = LogUtil.sLogCallback;
                    Intrinsics.g(logCallback);
                    logCallback.log(tag, throwable);
                    return;
                }
                StackTraceElement[] stackTrace = throwable.getStackTrace();
                StringBuilder sb = new StringBuilder();
                int length = stackTrace.length - 1;
                if (length >= 0) {
                    int i7 = 0;
                    while (true) {
                        int i8 = i7 + 1;
                        sb.append(stackTrace[i7].toString());
                        sb.append("\n");
                        if (i8 > length) {
                            break;
                        } else {
                            i7 = i8;
                        }
                    }
                }
                Log.w(tag, sb.toString());
            }
        }
    }
}
