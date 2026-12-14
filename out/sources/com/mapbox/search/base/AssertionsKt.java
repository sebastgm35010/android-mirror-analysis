package com.mapbox.search.base;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.mapbox.search.base.logger.LogKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086\bø\u0001\u0000\u001a&\u0010\u0007\u001a\u00020\u00012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086\bø\u0001\u0000\u001a(\u0010\n\u001a\u00020\u00012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\f"}, d2 = {"assertDebug", "", EasyDriveProp.VALUE, "", CrashHianalyticsData.MESSAGE, "Lkotlin/Function0;", "", "failDebug", "cause", "", "throwDebug", "e", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class AssertionsKt {
    public static final void assertDebug(boolean z6, @NotNull Function0<? extends Object> message) {
        Intrinsics.j(message, "message");
        if (z6) {
            return;
        }
        LogKt.logw$default(message.invoke().toString(), null, 2, null);
    }

    public static final void failDebug(@Nullable Throwable th, @NotNull Function0<? extends Object> message) {
        Intrinsics.j(message, "message");
        new IllegalStateException(message.invoke().toString(), th);
        LogKt.logw$default(message.invoke().toString(), null, 2, null);
    }

    public static /* synthetic */ void failDebug$default(Throwable th, Function0 message, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            th = null;
        }
        Intrinsics.j(message, "message");
        new IllegalStateException(message.invoke().toString(), th);
        LogKt.logw$default(message.invoke().toString(), null, 2, null);
    }

    public static final void throwDebug(@Nullable Throwable th, @NotNull Function0<? extends Object> message) {
        Intrinsics.j(message, "message");
        new IllegalStateException(message.invoke().toString(), th);
        LogKt.loge$default(message.invoke().toString(), null, 2, null);
    }

    public static /* synthetic */ void throwDebug$default(Throwable th, Function0 message, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            th = null;
        }
        if ((i7 & 2) != 0) {
            message = new Function0<String>() { // from class: com.mapbox.search.base.AssertionsKt.throwDebug.1
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Error!";
                }
            };
        }
        Intrinsics.j(message, "message");
        new IllegalStateException(message.invoke().toString(), th);
        LogKt.loge$default(message.invoke().toString(), null, 2, null);
    }
}
