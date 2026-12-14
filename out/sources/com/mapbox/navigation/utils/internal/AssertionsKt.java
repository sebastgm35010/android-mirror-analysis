package com.mapbox.navigation.utils.internal;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.mapbox.common.LoggingLevel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0007"}, d2 = {"assertDebug", "", EasyDriveProp.VALUE, "", CrashHianalyticsData.MESSAGE, "Lkotlin/Function0;", "", "libnavigation-util_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class AssertionsKt {
    public static final void assertDebug(boolean z6, @NotNull Function0<? extends Object> message) {
        Intrinsics.j(message, "message");
        if (z6 || !LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.WARNING)) {
            return;
        }
        LoggerProviderKt.logW(message.invoke().toString(), (String) null);
    }
}
