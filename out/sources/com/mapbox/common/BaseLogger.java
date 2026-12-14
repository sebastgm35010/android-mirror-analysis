package com.mapbox.common;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.mapbox.base.common.logger.model.Message;
import com.mapbox.base.common.logger.model.Tag;
import com.mapbox.common.core.module.CommonSingletonModuleProvider;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/common/BaseLogger;", "", "()V", "loggerInstance", "Lcom/mapbox/base/common/logger/Logger;", javax.jmdns.BuildConfig.BUILD_TYPE, "", "tag", "", CrashHianalyticsData.MESSAGE, "error", "info", "warning", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class BaseLogger {

    @NotNull
    public static final BaseLogger INSTANCE = new BaseLogger();

    @NotNull
    private static final com.mapbox.base.common.logger.Logger loggerInstance = CommonSingletonModuleProvider.INSTANCE.getLoggerInstance();

    private BaseLogger() {
    }

    @JvmStatic
    public static final void debug(@NotNull String tag, @NotNull String message) {
        Intrinsics.j(tag, "tag");
        Intrinsics.j(message, "message");
        com.mapbox.base.common.logger.Logger.DefaultImpls.d$default(loggerInstance, new Tag(tag), new Message(message), null, 4, null);
    }

    @JvmStatic
    public static final void error(@NotNull String tag, @NotNull String message) {
        Intrinsics.j(tag, "tag");
        Intrinsics.j(message, "message");
        com.mapbox.base.common.logger.Logger.DefaultImpls.e$default(loggerInstance, new Tag(tag), new Message(message), null, 4, null);
    }

    @JvmStatic
    public static final void info(@NotNull String tag, @NotNull String message) {
        Intrinsics.j(tag, "tag");
        Intrinsics.j(message, "message");
        com.mapbox.base.common.logger.Logger.DefaultImpls.i$default(loggerInstance, new Tag(tag), new Message(message), null, 4, null);
    }

    @JvmStatic
    public static final void warning(@NotNull String tag, @NotNull String message) {
        Intrinsics.j(tag, "tag");
        Intrinsics.j(message, "message");
        com.mapbox.base.common.logger.Logger.DefaultImpls.w$default(loggerInstance, new Tag(tag), new Message(message), null, 4, null);
    }
}
