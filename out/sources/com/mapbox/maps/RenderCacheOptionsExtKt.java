package com.mapbox.maps;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0005\u001a\n\u0010\u0006\u001a\u00020\u0005*\u00020\u0005\u001a\n\u0010\u0007\u001a\u00020\u0005*\u00020\u0005\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"RENDER_CACHE_DISABLED", "", "RENDER_CACHE_SIZE_LARGE_MB", "RENDER_CACHE_SIZE_SMALL_MB", "setDisabled", "Lcom/mapbox/maps/RenderCacheOptions$Builder;", "setLargeSize", "setSmallSize", "sdk_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class RenderCacheOptionsExtKt {
    public static final int RENDER_CACHE_DISABLED = 0;
    public static final int RENDER_CACHE_SIZE_LARGE_MB = 128;
    public static final int RENDER_CACHE_SIZE_SMALL_MB = 64;

    @NotNull
    public static final RenderCacheOptions.Builder setDisabled(@NotNull RenderCacheOptions.Builder builder) {
        Intrinsics.j(builder, "<this>");
        builder.size(0);
        return builder;
    }

    @NotNull
    public static final RenderCacheOptions.Builder setLargeSize(@NotNull RenderCacheOptions.Builder builder) {
        Intrinsics.j(builder, "<this>");
        builder.size(128);
        return builder;
    }

    @NotNull
    public static final RenderCacheOptions.Builder setSmallSize(@NotNull RenderCacheOptions.Builder builder) {
        Intrinsics.j(builder, "<this>");
        builder.size(64);
        return builder;
    }
}
