package com.mapbox.search.base.core;

import com.mapbox.search.internal.bindgen.ResultMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001b\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00060\u0002j\u0002`\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\"\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00060\u0002j\u0002`\u00038F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"countryIso1", "", "Lcom/mapbox/search/internal/bindgen/ResultMetadata;", "Lcom/mapbox/search/base/core/CoreResultMetadata;", "getCountryIso1", "(Lcom/mapbox/search/internal/bindgen/ResultMetadata;)Ljava/lang/String;", "countryIso2", "getCountryIso2", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ExtensionsKt {
    @Nullable
    public static final String getCountryIso1(@NotNull ResultMetadata resultMetadata) {
        Intrinsics.j(resultMetadata, "<this>");
        return resultMetadata.getData().get("iso_3166_1");
    }

    @Nullable
    public static final String getCountryIso2(@NotNull ResultMetadata resultMetadata) {
        Intrinsics.j(resultMetadata, "<this>");
        return resultMetadata.getData().get("iso_3166_2");
    }
}
