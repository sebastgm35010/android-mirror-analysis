package com.mapbox.navigation.utils.internal;

import com.mapbox.common.LoggingLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0002\u001a\u0014\u0010\u0004\u001a\u00020\u0005*\u0004\u0018\u00010\u00032\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0006"}, d2 = {"toPriority", "", "loggingLevel", "Lcom/mapbox/common/LoggingLevel;", "accepts", "", "libnavigation-util_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class LoggingLevelUtilKt {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoggingLevel.values().length];
            iArr[LoggingLevel.DEBUG.ordinal()] = 1;
            iArr[LoggingLevel.INFO.ordinal()] = 2;
            iArr[LoggingLevel.WARNING.ordinal()] = 3;
            iArr[LoggingLevel.ERROR.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean accepts(@Nullable LoggingLevel loggingLevel, @NotNull LoggingLevel loggingLevel2) {
        Intrinsics.j(loggingLevel2, "loggingLevel");
        return toPriority(loggingLevel2) >= toPriority(loggingLevel);
    }

    private static final int toPriority(LoggingLevel loggingLevel) {
        int i7 = loggingLevel == null ? -1 : WhenMappings.$EnumSwitchMapping$0[loggingLevel.ordinal()];
        if (i7 == -1) {
            return 0;
        }
        if (i7 == 1) {
            return 1;
        }
        if (i7 == 2) {
            return 2;
        }
        if (i7 == 3) {
            return 3;
        }
        if (i7 == 4) {
            return 4;
        }
        throw new NoWhenBranchMatchedException();
    }
}
