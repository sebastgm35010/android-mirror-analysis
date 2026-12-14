package com.mapbox.search.base.result;

import com.mapbox.search.internal.bindgen.SuggestAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u0003\u001a\u000e\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003*\u00020\u0001¨\u0006\u0005"}, d2 = {"mapToBase", "Lcom/mapbox/search/base/result/BaseSuggestAction;", "Lcom/mapbox/search/internal/bindgen/SuggestAction;", "Lcom/mapbox/search/base/core/CoreSuggestAction;", "mapToCore", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class BaseSuggestActionKt {
    @NotNull
    public static final BaseSuggestAction mapToBase(@NotNull SuggestAction suggestAction) {
        Intrinsics.j(suggestAction, "<this>");
        String endpoint = suggestAction.getEndpoint();
        Intrinsics.i(endpoint, "endpoint");
        String path = suggestAction.getPath();
        Intrinsics.i(path, "path");
        return new BaseSuggestAction(endpoint, path, suggestAction.getQuery(), suggestAction.getBody(), suggestAction.getMultiRetrievable());
    }

    @NotNull
    public static final SuggestAction mapToCore(@NotNull BaseSuggestAction baseSuggestAction) {
        Intrinsics.j(baseSuggestAction, "<this>");
        return new SuggestAction(baseSuggestAction.getEndpoint(), baseSuggestAction.getPath(), baseSuggestAction.getQuery(), baseSuggestAction.getBody(), baseSuggestAction.getMultiRetrievable());
    }
}
