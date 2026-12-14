package com.mapbox.search.record;

import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.CompletionCallback;
import com.mapbox.search.common.concurrent.SearchSdkMainThreadWorker;
import com.mapbox.search.record.IndexableRecord;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0016\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&J\u001e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00150\u000fH\u0016J&\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00150\u000fH&J\"\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00052\u0010\u0010\u000e\u001a\f\u0012\b\b\u0000\u0012\u0004\u0018\u00018\u00000\u000fH\u0016J*\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0010\u0010\u000e\u001a\f\u0012\b\b\u0000\u0012\u0004\u0018\u00018\u00000\u000fH&J\u001c\u0010\u0017\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00180\u000fH\u0016J$\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00180\u000fH&J\u001e\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J&\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&J\u001e\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00150\u000fH\u0016J&\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00150\u000fH&J\u001e\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00150\u000fH\u0016J&\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00150\u000fH&J#\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00028\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0002\u0010 J+\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&¢\u0006\u0002\u0010!J$\u0010\"\u001a\u00020\r2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J,\u0010\"\u001a\u00020\r2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006$"}, d2 = {"Lcom/mapbox/search/record/IndexableDataProvider;", "R", "Lcom/mapbox/search/record/IndexableRecord;", "", "dataProviderName", "", "getDataProviderName", "()Ljava/lang/String;", "priority", "", "getPriority", "()I", "clear", "Lcom/mapbox/search/common/AsyncOperationTask;", "callback", "Lcom/mapbox/search/common/CompletionCallback;", "", "executor", "Ljava/util/concurrent/Executor;", "contains", "id", "", "get", "getAll", "", "registerIndexableDataProviderEngine", "dataProviderEngine", "Lcom/mapbox/search/record/IndexableDataProviderEngine;", "remove", "unregisterIndexableDataProviderEngine", "upsert", "record", "(Lcom/mapbox/search/record/IndexableRecord;Lcom/mapbox/search/common/CompletionCallback;)Lcom/mapbox/search/common/AsyncOperationTask;", "(Lcom/mapbox/search/record/IndexableRecord;Ljava/util/concurrent/Executor;Lcom/mapbox/search/common/CompletionCallback;)Lcom/mapbox/search/common/AsyncOperationTask;", "upsertAll", "records", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface IndexableDataProvider<R extends IndexableRecord> {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask clear(@NotNull IndexableDataProvider<R> indexableDataProvider, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(indexableDataProvider, "this");
            Intrinsics.j(callback, "callback");
            return indexableDataProvider.clear(SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask contains(@NotNull IndexableDataProvider<R> indexableDataProvider, @NotNull String id, @NotNull CompletionCallback<Boolean> callback) {
            Intrinsics.j(indexableDataProvider, "this");
            Intrinsics.j(id, "id");
            Intrinsics.j(callback, "callback");
            return indexableDataProvider.contains(id, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask get(@NotNull IndexableDataProvider<R> indexableDataProvider, @NotNull String id, @NotNull CompletionCallback<? super R> callback) {
            Intrinsics.j(indexableDataProvider, "this");
            Intrinsics.j(id, "id");
            Intrinsics.j(callback, "callback");
            return indexableDataProvider.get(id, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask getAll(@NotNull IndexableDataProvider<R> indexableDataProvider, @NotNull CompletionCallback<List<R>> callback) {
            Intrinsics.j(indexableDataProvider, "this");
            Intrinsics.j(callback, "callback");
            return indexableDataProvider.getAll(SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask registerIndexableDataProviderEngine(@NotNull IndexableDataProvider<R> indexableDataProvider, @NotNull IndexableDataProviderEngine dataProviderEngine, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(indexableDataProvider, "this");
            Intrinsics.j(dataProviderEngine, "dataProviderEngine");
            Intrinsics.j(callback, "callback");
            return indexableDataProvider.registerIndexableDataProviderEngine(dataProviderEngine, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask remove(@NotNull IndexableDataProvider<R> indexableDataProvider, @NotNull String id, @NotNull CompletionCallback<Boolean> callback) {
            Intrinsics.j(indexableDataProvider, "this");
            Intrinsics.j(id, "id");
            Intrinsics.j(callback, "callback");
            return indexableDataProvider.remove(id, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask unregisterIndexableDataProviderEngine(@NotNull IndexableDataProvider<R> indexableDataProvider, @NotNull IndexableDataProviderEngine dataProviderEngine, @NotNull CompletionCallback<Boolean> callback) {
            Intrinsics.j(indexableDataProvider, "this");
            Intrinsics.j(dataProviderEngine, "dataProviderEngine");
            Intrinsics.j(callback, "callback");
            return indexableDataProvider.unregisterIndexableDataProviderEngine(dataProviderEngine, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask upsert(@NotNull IndexableDataProvider<R> indexableDataProvider, @NotNull R record, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(indexableDataProvider, "this");
            Intrinsics.j(record, "record");
            Intrinsics.j(callback, "callback");
            return indexableDataProvider.upsert(record, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask upsertAll(@NotNull IndexableDataProvider<R> indexableDataProvider, @NotNull List<? extends R> records, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(indexableDataProvider, "this");
            Intrinsics.j(records, "records");
            Intrinsics.j(callback, "callback");
            return indexableDataProvider.upsertAll(records, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }
    }

    @NotNull
    AsyncOperationTask clear(@NotNull CompletionCallback<Unit> callback);

    @NotNull
    AsyncOperationTask clear(@NotNull Executor executor, @NotNull CompletionCallback<Unit> callback);

    @NotNull
    AsyncOperationTask contains(@NotNull String id, @NotNull CompletionCallback<Boolean> callback);

    @NotNull
    AsyncOperationTask contains(@NotNull String id, @NotNull Executor executor, @NotNull CompletionCallback<Boolean> callback);

    @NotNull
    AsyncOperationTask get(@NotNull String id, @NotNull CompletionCallback<? super R> callback);

    @NotNull
    AsyncOperationTask get(@NotNull String id, @NotNull Executor executor, @NotNull CompletionCallback<? super R> callback);

    @NotNull
    AsyncOperationTask getAll(@NotNull CompletionCallback<List<R>> callback);

    @NotNull
    AsyncOperationTask getAll(@NotNull Executor executor, @NotNull CompletionCallback<List<R>> callback);

    @NotNull
    String getDataProviderName();

    int getPriority();

    @NotNull
    AsyncOperationTask registerIndexableDataProviderEngine(@NotNull IndexableDataProviderEngine dataProviderEngine, @NotNull CompletionCallback<Unit> callback);

    @NotNull
    AsyncOperationTask registerIndexableDataProviderEngine(@NotNull IndexableDataProviderEngine dataProviderEngine, @NotNull Executor executor, @NotNull CompletionCallback<Unit> callback);

    @NotNull
    AsyncOperationTask remove(@NotNull String id, @NotNull CompletionCallback<Boolean> callback);

    @NotNull
    AsyncOperationTask remove(@NotNull String id, @NotNull Executor executor, @NotNull CompletionCallback<Boolean> callback);

    @NotNull
    AsyncOperationTask unregisterIndexableDataProviderEngine(@NotNull IndexableDataProviderEngine dataProviderEngine, @NotNull CompletionCallback<Boolean> callback);

    @NotNull
    AsyncOperationTask unregisterIndexableDataProviderEngine(@NotNull IndexableDataProviderEngine dataProviderEngine, @NotNull Executor executor, @NotNull CompletionCallback<Boolean> callback);

    @NotNull
    AsyncOperationTask upsert(@NotNull R record, @NotNull CompletionCallback<Unit> callback);

    @NotNull
    AsyncOperationTask upsert(@NotNull R record, @NotNull Executor executor, @NotNull CompletionCallback<Unit> callback);

    @NotNull
    AsyncOperationTask upsertAll(@NotNull List<? extends R> records, @NotNull CompletionCallback<Unit> callback);

    @NotNull
    AsyncOperationTask upsertAll(@NotNull List<? extends R> records, @NotNull Executor executor, @NotNull CompletionCallback<Unit> callback);
}
