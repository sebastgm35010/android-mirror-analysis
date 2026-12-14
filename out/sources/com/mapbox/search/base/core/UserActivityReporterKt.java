package com.mapbox.search.base.core;

import com.mapbox.search.base.utils.UserAgentProvider;
import com.mapbox.search.internal.bindgen.UserActivityReporter;
import com.mapbox.search.internal.bindgen.UserActivityReporterOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a$\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¨\u0006\u0006"}, d2 = {"getUserActivityReporter", "Lcom/mapbox/search/internal/bindgen/UserActivityReporter;", "accessToken", "", "userAgent", "eventsUrl", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class UserActivityReporterKt {
    @NotNull
    public static final UserActivityReporter getUserActivityReporter(@NotNull String accessToken, @NotNull String userAgent, @Nullable String str) {
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(userAgent, "userAgent");
        UserActivityReporter orCreate = UserActivityReporter.getOrCreate(new UserActivityReporterOptions(accessToken, userAgent, str));
        Intrinsics.i(orCreate, "getOrCreate(options)");
        return orCreate;
    }

    public static /* synthetic */ UserActivityReporter getUserActivityReporter$default(String str, String str2, String str3, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = UserAgentProvider.INSTANCE.getUserAgent();
        }
        if ((i7 & 4) != 0) {
            str3 = null;
        }
        return getUserActivityReporter(str, str2, str3);
    }
}
