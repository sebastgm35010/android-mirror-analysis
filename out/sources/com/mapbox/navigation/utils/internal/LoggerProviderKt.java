package com.mapbox.navigation.utils.internal;

import androidx.core.app.NotificationCompat;
import com.mapbox.common.LoggingLevel;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u001a&\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0086\bø\u0001\u0000\u001a\u001a\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u001a&\u0010\u0007\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0086\bø\u0001\u0000\u001a\u001a\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u001a&\u0010\b\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0086\bø\u0001\u0000\u001a\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0001\u001a\u001a\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u001a\u001a\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u001a&\u0010\f\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"logD", "", NotificationCompat.CATEGORY_MESSAGE, "", "category", "lazyMsg", "Lkotlin/Function0;", "logE", "logI", "logLevel", "Lcom/mapbox/common/LoggingLevel;", "logV", "logW", "libnavigation-util_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class LoggerProviderKt {
    public static final void logD(@NotNull String msg, @Nullable String str) {
        Intrinsics.j(msg, "msg");
        LoggerProvider.INSTANCE.getFrontend$libnavigation_util_release().logD(msg, str);
    }

    public static /* synthetic */ void logD$default(String str, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        logD(str, str2);
    }

    public static final void logE(@NotNull String msg, @Nullable String str) {
        Intrinsics.j(msg, "msg");
        LoggerProvider.INSTANCE.getFrontend$libnavigation_util_release().logE(msg, str);
    }

    public static /* synthetic */ void logE$default(String str, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        logE(str, str2);
    }

    public static final void logI(@NotNull String msg, @Nullable String str) {
        Intrinsics.j(msg, "msg");
        LoggerProvider.INSTANCE.getFrontend$libnavigation_util_release().logI(msg, str);
    }

    public static /* synthetic */ void logI$default(String str, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        logI(str, str2);
    }

    @PublishedApi
    @Nullable
    public static final LoggingLevel logLevel() {
        return LoggerProvider.INSTANCE.getFrontend$libnavigation_util_release().getLogLevel();
    }

    public static final void logV(@NotNull String msg, @Nullable String str) {
        Intrinsics.j(msg, "msg");
        LoggerProvider.INSTANCE.getFrontend$libnavigation_util_release().logD(msg, str);
    }

    public static /* synthetic */ void logV$default(String str, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        logV(str, str2);
    }

    public static final void logW(@NotNull String msg, @Nullable String str) {
        Intrinsics.j(msg, "msg");
        LoggerProvider.INSTANCE.getFrontend$libnavigation_util_release().logW(msg, str);
    }

    public static /* synthetic */ void logW$default(String str, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        logW(str, str2);
    }

    public static final void logD(@Nullable String str, @NotNull Function0<String> lazyMsg) {
        Intrinsics.j(lazyMsg, "lazyMsg");
        if (LoggingLevelUtilKt.accepts(logLevel(), LoggingLevel.DEBUG)) {
            logD((String) lazyMsg.invoke(), str);
        }
    }

    public static /* synthetic */ void logD$default(String str, Function0 lazyMsg, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = null;
        }
        Intrinsics.j(lazyMsg, "lazyMsg");
        if (LoggingLevelUtilKt.accepts(logLevel(), LoggingLevel.DEBUG)) {
            logD((String) lazyMsg.invoke(), str);
        }
    }

    public static final void logE(@Nullable String str, @NotNull Function0<String> lazyMsg) {
        Intrinsics.j(lazyMsg, "lazyMsg");
        if (LoggingLevelUtilKt.accepts(logLevel(), LoggingLevel.ERROR)) {
            logE((String) lazyMsg.invoke(), str);
        }
    }

    public static /* synthetic */ void logE$default(String str, Function0 lazyMsg, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = null;
        }
        Intrinsics.j(lazyMsg, "lazyMsg");
        if (LoggingLevelUtilKt.accepts(logLevel(), LoggingLevel.ERROR)) {
            logE((String) lazyMsg.invoke(), str);
        }
    }

    public static final void logI(@Nullable String str, @NotNull Function0<String> lazyMsg) {
        Intrinsics.j(lazyMsg, "lazyMsg");
        if (LoggingLevelUtilKt.accepts(logLevel(), LoggingLevel.INFO)) {
            logI((String) lazyMsg.invoke(), str);
        }
    }

    public static /* synthetic */ void logI$default(String str, Function0 lazyMsg, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = null;
        }
        Intrinsics.j(lazyMsg, "lazyMsg");
        if (LoggingLevelUtilKt.accepts(logLevel(), LoggingLevel.INFO)) {
            logI((String) lazyMsg.invoke(), str);
        }
    }

    public static final void logW(@Nullable String str, @NotNull Function0<String> lazyMsg) {
        Intrinsics.j(lazyMsg, "lazyMsg");
        if (LoggingLevelUtilKt.accepts(logLevel(), LoggingLevel.WARNING)) {
            logW((String) lazyMsg.invoke(), str);
        }
    }

    public static /* synthetic */ void logW$default(String str, Function0 lazyMsg, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = null;
        }
        Intrinsics.j(lazyMsg, "lazyMsg");
        if (LoggingLevelUtilKt.accepts(logLevel(), LoggingLevel.WARNING)) {
            logW((String) lazyMsg.invoke(), str);
        }
    }
}
