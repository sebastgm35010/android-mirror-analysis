package com.mapbox.navigation.utils.internal;

import androidx.annotation.VisibleForTesting;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\u0004H\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u001e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/utils/internal/LoggerProvider;", "", "()V", "<set-?>", "Lcom/mapbox/navigation/utils/internal/LoggerFrontend;", "frontend", "getFrontend$libnavigation_util_release", "()Lcom/mapbox/navigation/utils/internal/LoggerFrontend;", "getLoggerFrontend", "setLoggerFrontend", "", "libnavigation-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LoggerProvider {

    @NotNull
    public static final LoggerProvider INSTANCE = new LoggerProvider();

    @NotNull
    private static LoggerFrontend frontend = new MapboxCommonLoggerFrontend();

    private LoggerProvider() {
    }

    @NotNull
    public final LoggerFrontend getFrontend$libnavigation_util_release() {
        return frontend;
    }

    @VisibleForTesting
    @NotNull
    public final LoggerFrontend getLoggerFrontend() {
        return frontend;
    }

    @VisibleForTesting
    public final void setLoggerFrontend(@NotNull LoggerFrontend frontend2) {
        Intrinsics.j(frontend2, "frontend");
        frontend = frontend2;
    }
}
