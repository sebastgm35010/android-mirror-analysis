package com.mapbox.search;

import com.mapbox.search.base.record.SearchHistoryService;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/mapbox/search/InternalServiceProvider;", "Lcom/mapbox/search/ServiceProvider;", "historyService", "Lcom/mapbox/search/base/record/SearchHistoryService;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface InternalServiceProvider extends ServiceProvider {
    @NotNull
    SearchHistoryService historyService();
}
