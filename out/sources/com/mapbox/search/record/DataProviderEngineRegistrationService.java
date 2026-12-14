package com.mapbox.search.record;

import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.CompletionCallback;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u0003\"\b\b\u0000\u0010\u0004*\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¨\u0006\u000b"}, d2 = {"Lcom/mapbox/search/record/DataProviderEngineRegistrationService;", "", "register", "Lcom/mapbox/search/common/AsyncOperationTask;", "R", "Lcom/mapbox/search/record/IndexableRecord;", "dataProvider", "Lcom/mapbox/search/record/IndexableDataProvider;", "callback", "Lcom/mapbox/search/common/CompletionCallback;", "Lcom/mapbox/search/record/IndexableDataProviderEngineImpl;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface DataProviderEngineRegistrationService {
    @NotNull
    <R extends IndexableRecord> AsyncOperationTask register(@NotNull IndexableDataProvider<R> dataProvider, @NotNull CompletionCallback<IndexableDataProviderEngineImpl> callback);
}
