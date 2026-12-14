package com.mapbox.search.record;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.navigation.core.routeoptions.RouteOptionsExKt;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0002\u000e\u000fJ\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H&J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000bH\u0016J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u000bH&J\u0016\u0010\f\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H&J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000bH&¨\u0006\u0010"}, d2 = {"Lcom/mapbox/search/record/LocalDataProvider;", "R", "Lcom/mapbox/search/record/IndexableRecord;", "Lcom/mapbox/search/record/IndexableDataProvider;", "addOnDataChangedListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/search/record/LocalDataProvider$OnDataChangedListener;", "executor", "Ljava/util/concurrent/Executor;", "addOnDataProviderEngineRegisterListener", "Lcom/mapbox/search/record/LocalDataProvider$OnDataProviderEngineRegisterListener;", "removeOnDataChangedListener", "removeOnDataProviderEngineRegisterListener", "OnDataChangedListener", "OnDataProviderEngineRegisterListener", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface LocalDataProvider<R extends IndexableRecord> extends IndexableDataProvider<R> {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static <R extends IndexableRecord> void addOnDataChangedListener(@NotNull LocalDataProvider<R> localDataProvider, @NotNull OnDataChangedListener<R> listener) {
            Intrinsics.j(localDataProvider, "this");
            Intrinsics.j(listener, "listener");
            localDataProvider.addOnDataChangedListener(SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), listener);
        }

        public static <R extends IndexableRecord> void addOnDataProviderEngineRegisterListener(@NotNull LocalDataProvider<R> localDataProvider, @NotNull OnDataProviderEngineRegisterListener listener) {
            Intrinsics.j(localDataProvider, "this");
            Intrinsics.j(listener, "listener");
            localDataProvider.addOnDataProviderEngineRegisterListener(SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), listener);
        }

        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask clear(@NotNull LocalDataProvider<R> localDataProvider, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(localDataProvider, "this");
            Intrinsics.j(callback, "callback");
            return IndexableDataProvider.DefaultImpls.clear(localDataProvider, callback);
        }

        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask contains(@NotNull LocalDataProvider<R> localDataProvider, @NotNull String id, @NotNull CompletionCallback<Boolean> callback) {
            Intrinsics.j(localDataProvider, "this");
            Intrinsics.j(id, "id");
            Intrinsics.j(callback, "callback");
            return IndexableDataProvider.DefaultImpls.contains(localDataProvider, id, callback);
        }

        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask get(@NotNull LocalDataProvider<R> localDataProvider, @NotNull String id, @NotNull CompletionCallback<? super R> callback) {
            Intrinsics.j(localDataProvider, "this");
            Intrinsics.j(id, "id");
            Intrinsics.j(callback, "callback");
            return IndexableDataProvider.DefaultImpls.get(localDataProvider, id, callback);
        }

        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask getAll(@NotNull LocalDataProvider<R> localDataProvider, @NotNull CompletionCallback<List<R>> callback) {
            Intrinsics.j(localDataProvider, "this");
            Intrinsics.j(callback, "callback");
            return IndexableDataProvider.DefaultImpls.getAll(localDataProvider, callback);
        }

        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask registerIndexableDataProviderEngine(@NotNull LocalDataProvider<R> localDataProvider, @NotNull IndexableDataProviderEngine dataProviderEngine, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(localDataProvider, "this");
            Intrinsics.j(dataProviderEngine, "dataProviderEngine");
            Intrinsics.j(callback, "callback");
            return IndexableDataProvider.DefaultImpls.registerIndexableDataProviderEngine(localDataProvider, dataProviderEngine, callback);
        }

        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask remove(@NotNull LocalDataProvider<R> localDataProvider, @NotNull String id, @NotNull CompletionCallback<Boolean> callback) {
            Intrinsics.j(localDataProvider, "this");
            Intrinsics.j(id, "id");
            Intrinsics.j(callback, "callback");
            return IndexableDataProvider.DefaultImpls.remove(localDataProvider, id, callback);
        }

        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask unregisterIndexableDataProviderEngine(@NotNull LocalDataProvider<R> localDataProvider, @NotNull IndexableDataProviderEngine dataProviderEngine, @NotNull CompletionCallback<Boolean> callback) {
            Intrinsics.j(localDataProvider, "this");
            Intrinsics.j(dataProviderEngine, "dataProviderEngine");
            Intrinsics.j(callback, "callback");
            return IndexableDataProvider.DefaultImpls.unregisterIndexableDataProviderEngine(localDataProvider, dataProviderEngine, callback);
        }

        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask upsert(@NotNull LocalDataProvider<R> localDataProvider, @NotNull R record, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(localDataProvider, "this");
            Intrinsics.j(record, "record");
            Intrinsics.j(callback, "callback");
            return IndexableDataProvider.DefaultImpls.upsert(localDataProvider, record, callback);
        }

        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask upsertAll(@NotNull LocalDataProvider<R> localDataProvider, @NotNull List<? extends R> records, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(localDataProvider, "this");
            Intrinsics.j(records, "records");
            Intrinsics.j(callback, "callback");
            return IndexableDataProvider.DefaultImpls.upsertAll(localDataProvider, records, callback);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\bf\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\u00020\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007H&¨\u0006\b"}, d2 = {"Lcom/mapbox/search/record/LocalDataProvider$OnDataChangedListener;", "R", "Lcom/mapbox/search/record/IndexableRecord;", "", "onDataChanged", "", "newData", "", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface OnDataChangedListener<R extends IndexableRecord> {
        void onDataChanged(@NotNull List<? extends R> newData);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0014\u0010\u0006\u001a\u00020\u00032\n\u0010\u0007\u001a\u00060\bj\u0002`\tH&¨\u0006\n"}, d2 = {"Lcom/mapbox/search/record/LocalDataProvider$OnDataProviderEngineRegisterListener;", "", "onEngineRegistered", "", RouteOptionsExKt.ROUTE_OPTIONS_KEY_ENGINE, "Lcom/mapbox/search/record/IndexableDataProviderEngine;", "onEngineRegistrationError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface OnDataProviderEngineRegisterListener {
        void onEngineRegistered(@NotNull IndexableDataProviderEngine engine);

        void onEngineRegistrationError(@NotNull Exception e7);
    }

    void addOnDataChangedListener(@NotNull OnDataChangedListener<R> listener);

    void addOnDataChangedListener(@NotNull Executor executor, @NotNull OnDataChangedListener<R> listener);

    void addOnDataProviderEngineRegisterListener(@NotNull OnDataProviderEngineRegisterListener listener);

    void addOnDataProviderEngineRegisterListener(@NotNull Executor executor, @NotNull OnDataProviderEngineRegisterListener listener);

    void removeOnDataChangedListener(@NotNull OnDataChangedListener<R> listener);

    void removeOnDataProviderEngineRegisterListener(@NotNull OnDataProviderEngineRegisterListener listener);
}
