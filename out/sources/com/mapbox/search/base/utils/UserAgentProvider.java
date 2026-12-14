package com.mapbox.search.base.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mapbox/search/base/utils/UserAgentProvider;", "", "()V", "sdkName", "", "sdkPackageName", "sdkVersionName", "userAgent", "getUserAgent", "()Ljava/lang/String;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class UserAgentProvider {

    @NotNull
    public static final String sdkName = "search-sdk-android";

    @NotNull
    public static final String sdkPackageName = "com.mapbox.search";

    @NotNull
    public static final String sdkVersionName = "1.5.0";

    @NotNull
    public static final UserAgentProvider INSTANCE = new UserAgentProvider();

    @NotNull
    private static final String userAgent = "search-sdk-android/1.5.0";

    private UserAgentProvider() {
    }

    @NotNull
    public final String getUserAgent() {
        return userAgent;
    }
}
