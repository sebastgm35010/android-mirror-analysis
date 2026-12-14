package com.mapbox.navigation.core.internal.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/core/internal/utils/InternalUtils;", "", "()V", "UNCONDITIONAL_POLLING_INTERVAL_MILLISECONDS", "", "getUNCONDITIONAL_POLLING_INTERVAL_MILLISECONDS$libnavigation_core_release", "()J", "setUNCONDITIONAL_POLLING_INTERVAL_MILLISECONDS$libnavigation_core_release", "(J)V", "UNCONDITIONAL_POLLING_PATIENCE_MILLISECONDS", "getUNCONDITIONAL_POLLING_PATIENCE_MILLISECONDS$libnavigation_core_release", "setUNCONDITIONAL_POLLING_PATIENCE_MILLISECONDS$libnavigation_core_release", "setUnconditionalPollingInterval", "", "intervalInMillis", "(Ljava/lang/Long;)V", "setUnconditionalPollingPatience", "patienceInMillis", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class InternalUtils {

    @NotNull
    public static final InternalUtils INSTANCE = new InternalUtils();
    private static long UNCONDITIONAL_POLLING_PATIENCE_MILLISECONDS = 2000;
    private static long UNCONDITIONAL_POLLING_INTERVAL_MILLISECONDS = 1000;

    private InternalUtils() {
    }

    public final long getUNCONDITIONAL_POLLING_INTERVAL_MILLISECONDS$libnavigation_core_release() {
        return UNCONDITIONAL_POLLING_INTERVAL_MILLISECONDS;
    }

    public final long getUNCONDITIONAL_POLLING_PATIENCE_MILLISECONDS$libnavigation_core_release() {
        return UNCONDITIONAL_POLLING_PATIENCE_MILLISECONDS;
    }

    public final void setUNCONDITIONAL_POLLING_INTERVAL_MILLISECONDS$libnavigation_core_release(long j7) {
        UNCONDITIONAL_POLLING_INTERVAL_MILLISECONDS = j7;
    }

    public final void setUNCONDITIONAL_POLLING_PATIENCE_MILLISECONDS$libnavigation_core_release(long j7) {
        UNCONDITIONAL_POLLING_PATIENCE_MILLISECONDS = j7;
    }

    public final void setUnconditionalPollingInterval(@Nullable Long intervalInMillis) {
        UNCONDITIONAL_POLLING_INTERVAL_MILLISECONDS = intervalInMillis == null ? 1000L : intervalInMillis.longValue();
    }

    public final void setUnconditionalPollingPatience(@Nullable Long patienceInMillis) {
        UNCONDITIONAL_POLLING_PATIENCE_MILLISECONDS = patienceInMillis == null ? 2000L : patienceInMillis.longValue();
    }
}
