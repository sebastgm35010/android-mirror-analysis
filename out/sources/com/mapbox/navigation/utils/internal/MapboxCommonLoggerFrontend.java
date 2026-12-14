package com.mapbox.navigation.utils.internal;

import androidx.core.app.NotificationCompat;
import com.mapbox.common.LoggingLevel;
import com.mapbox.common.NativeLoggerWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\u000e"}, d2 = {"Lcom/mapbox/navigation/utils/internal/MapboxCommonLoggerFrontend;", "Lcom/mapbox/navigation/utils/internal/LoggerFrontend;", "()V", "getLogLevel", "Lcom/mapbox/common/LoggingLevel;", "logD", "", NotificationCompat.CATEGORY_MESSAGE, "", "category", "logE", "logI", "logV", "logW", "libnavigation-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxCommonLoggerFrontend implements LoggerFrontend {
    @Override // com.mapbox.navigation.utils.internal.LoggerFrontend
    @Nullable
    public LoggingLevel getLogLevel() {
        return NativeLoggerWrapper.INSTANCE.getLogLevel("nav-sdk");
    }

    @Override // com.mapbox.navigation.utils.internal.LoggerFrontend
    public void logD(@NotNull String msg, @Nullable String category) {
        Intrinsics.j(msg, "msg");
        NativeLoggerWrapper.INSTANCE.debug(LoggerFrontendKt.createMessage(msg, category), "nav-sdk");
    }

    @Override // com.mapbox.navigation.utils.internal.LoggerFrontend
    public void logE(@NotNull String msg, @Nullable String category) {
        Intrinsics.j(msg, "msg");
        NativeLoggerWrapper.INSTANCE.error(LoggerFrontendKt.createMessage(msg, category), "nav-sdk");
    }

    @Override // com.mapbox.navigation.utils.internal.LoggerFrontend
    public void logI(@NotNull String msg, @Nullable String category) {
        Intrinsics.j(msg, "msg");
        NativeLoggerWrapper.INSTANCE.info(LoggerFrontendKt.createMessage(msg, category), "nav-sdk");
    }

    @Override // com.mapbox.navigation.utils.internal.LoggerFrontend
    public void logV(@NotNull String msg, @Nullable String category) {
        Intrinsics.j(msg, "msg");
        NativeLoggerWrapper.INSTANCE.debug(LoggerFrontendKt.createMessage(msg, category), "nav-sdk");
    }

    @Override // com.mapbox.navigation.utils.internal.LoggerFrontend
    public void logW(@NotNull String msg, @Nullable String category) {
        Intrinsics.j(msg, "msg");
        NativeLoggerWrapper.INSTANCE.warning(LoggerFrontendKt.createMessage(msg, category), "nav-sdk");
    }
}
