package com.mapbox.navigation.route.internal.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0003\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\u001a\u0014\u0010\u0003\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"ACCESS_TOKEN_QUERY_PARAM", "", "REDACTED", "redactQueryParam", "queryParameterName", "Lokhttp3/HttpUrl;", "libnavigation-router_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class HttpUrlExKt {

    @NotNull
    public static final String ACCESS_TOKEN_QUERY_PARAM = "access_token";

    @NotNull
    public static final String REDACTED = "redacted";

    @NotNull
    public static final String redactQueryParam(@NotNull String str, @NotNull String queryParameterName) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(queryParameterName, "queryParameterName");
        return redactQueryParam(HttpUrl.INSTANCE.get(str), queryParameterName).getUrl();
    }

    @NotNull
    public static final HttpUrl redactQueryParam(@NotNull HttpUrl httpUrl, @NotNull String queryParameterName) {
        Intrinsics.j(httpUrl, "<this>");
        Intrinsics.j(queryParameterName, "queryParameterName");
        return httpUrl.queryParameter(queryParameterName) != null ? httpUrl.newBuilder().removeAllQueryParameters(queryParameterName).addQueryParameter(queryParameterName, REDACTED).build() : httpUrl;
    }
}
