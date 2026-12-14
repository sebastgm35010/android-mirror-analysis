package com.mapbox.navigation.utils.internal;

import androidx.core.app.NotificationCompat;
import com.mapbox.common.LoggingLevel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H&J\u001c\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H&J\u001c\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H&J\u001c\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H&J\u001c\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H&¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/utils/internal/LoggerFrontend;", "", "getLogLevel", "Lcom/mapbox/common/LoggingLevel;", "logD", "", NotificationCompat.CATEGORY_MESSAGE, "", "category", "logE", "logI", "logV", "logW", "libnavigation-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface LoggerFrontend {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void logD$default(LoggerFrontend loggerFrontend, String str, String str2, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logD");
            }
            if ((i7 & 2) != 0) {
                str2 = null;
            }
            loggerFrontend.logD(str, str2);
        }

        public static /* synthetic */ void logE$default(LoggerFrontend loggerFrontend, String str, String str2, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logE");
            }
            if ((i7 & 2) != 0) {
                str2 = null;
            }
            loggerFrontend.logE(str, str2);
        }

        public static /* synthetic */ void logI$default(LoggerFrontend loggerFrontend, String str, String str2, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logI");
            }
            if ((i7 & 2) != 0) {
                str2 = null;
            }
            loggerFrontend.logI(str, str2);
        }

        public static /* synthetic */ void logV$default(LoggerFrontend loggerFrontend, String str, String str2, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logV");
            }
            if ((i7 & 2) != 0) {
                str2 = null;
            }
            loggerFrontend.logV(str, str2);
        }

        public static /* synthetic */ void logW$default(LoggerFrontend loggerFrontend, String str, String str2, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logW");
            }
            if ((i7 & 2) != 0) {
                str2 = null;
            }
            loggerFrontend.logW(str, str2);
        }
    }

    @Nullable
    LoggingLevel getLogLevel();

    void logD(@NotNull String msg, @Nullable String category);

    void logE(@NotNull String msg, @Nullable String category);

    void logI(@NotNull String msg, @Nullable String category);

    void logV(@NotNull String msg, @Nullable String category);

    void logW(@NotNull String msg, @Nullable String category);
}
