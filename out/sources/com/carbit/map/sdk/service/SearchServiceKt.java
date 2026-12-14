package com.carbit.map.sdk.service;

import com.carbit.http.data.ApiService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"createSearchSuggestService", "Lcom/carbit/map/sdk/service/SearchService;", "module_map_sdk_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class SearchServiceKt {
    @NotNull
    public static final SearchService createSearchSuggestService() {
        Object objCreate = ApiService.create(SearchService.INSTANCE.getMTrackBaseUrl(), SearchService.class);
        Intrinsics.i(objCreate, "create(SearchService.mTr…earchService::class.java)");
        return (SearchService) objCreate;
    }
}
