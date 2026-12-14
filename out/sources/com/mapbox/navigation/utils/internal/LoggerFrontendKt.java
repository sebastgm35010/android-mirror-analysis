package com.mapbox.navigation.utils.internal;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001a\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"NAV_SDK_CATEGORY", "", "createMessage", CrashHianalyticsData.MESSAGE, "category", "libnavigation-util_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class LoggerFrontendKt {

    @NotNull
    private static final String NAV_SDK_CATEGORY = "nav-sdk";

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createMessage(String str, String str2) {
        String str3;
        if (str2 != null) {
            str3 = '[' + ((Object) str2) + "] ";
        } else {
            str3 = "";
        }
        return Intrinsics.s(str3, str);
    }
}
