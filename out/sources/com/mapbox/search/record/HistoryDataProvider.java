package com.mapbox.search.record;

import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.CompletionCallback;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00032\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/mapbox/search/record/HistoryDataProvider;", "Lcom/mapbox/search/record/LocalDataProvider;", "Lcom/mapbox/search/record/HistoryRecord;", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface HistoryDataProvider extends LocalDataProvider<HistoryRecord> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String PROVIDER_NAME = "com.mapbox.search.localProvider.history";
    public static final int PROVIDER_PRIORITY = 100;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/record/HistoryDataProvider$Companion;", "", "()V", "PROVIDER_NAME", "", "PROVIDER_PRIORITY", "", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String PROVIDER_NAME = "com.mapbox.search.localProvider.history";
        public static final int PROVIDER_PRIORITY = 100;

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static void addOnDataChangedListener(@NotNull HistoryDataProvider historyDataProvider, @NotNull LocalDataProvider.OnDataChangedListener<HistoryRecord> listener) {
            Intrinsics.j(historyDataProvider, "this");
            Intrinsics.j(listener, "listener");
            LocalDataProvider.DefaultImpls.addOnDataChangedListener(historyDataProvider, listener);
        }

        public static void addOnDataProviderEngineRegisterListener(@NotNull HistoryDataProvider historyDataProvider, @NotNull LocalDataProvider.OnDataProviderEngineRegisterListener listener) {
            Intrinsics.j(historyDataProvider, "this");
            Intrinsics.j(listener, "listener");
            LocalDataProvider.DefaultImpls.addOnDataProviderEngineRegisterListener(historyDataProvider, listener);
        }

        @NotNull
        public static AsyncOperationTask clear(@NotNull HistoryDataProvider historyDataProvider, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(historyDataProvider, "this");
            Intrinsics.j(callback, "callback");
            return LocalDataProvider.DefaultImpls.clear(historyDataProvider, callback);
        }

        @NotNull
        public static AsyncOperationTask contains(@NotNull HistoryDataProvider historyDataProvider, @NotNull String id, @NotNull CompletionCallback<Boolean> callback) {
            Intrinsics.j(historyDataProvider, "this");
            Intrinsics.j(id, "id");
            Intrinsics.j(callback, "callback");
            return LocalDataProvider.DefaultImpls.contains(historyDataProvider, id, callback);
        }

        @NotNull
        public static AsyncOperationTask get(@NotNull HistoryDataProvider historyDataProvider, @NotNull String id, @NotNull CompletionCallback<? super HistoryRecord> callback) {
            Intrinsics.j(historyDataProvider, "this");
            Intrinsics.j(id, "id");
            Intrinsics.j(callback, "callback");
            return LocalDataProvider.DefaultImpls.get(historyDataProvider, id, callback);
        }

        @NotNull
        public static AsyncOperationTask getAll(@NotNull HistoryDataProvider historyDataProvider, @NotNull CompletionCallback<List<HistoryRecord>> callback) {
            Intrinsics.j(historyDataProvider, "this");
            Intrinsics.j(callback, "callback");
            return LocalDataProvider.DefaultImpls.getAll(historyDataProvider, callback);
        }

        @NotNull
        public static AsyncOperationTask registerIndexableDataProviderEngine(@NotNull HistoryDataProvider historyDataProvider, @NotNull IndexableDataProviderEngine dataProviderEngine, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(historyDataProvider, "this");
            Intrinsics.j(dataProviderEngine, "dataProviderEngine");
            Intrinsics.j(callback, "callback");
            return LocalDataProvider.DefaultImpls.registerIndexableDataProviderEngine(historyDataProvider, dataProviderEngine, callback);
        }

        @NotNull
        public static AsyncOperationTask remove(@NotNull HistoryDataProvider historyDataProvider, @NotNull String id, @NotNull CompletionCallback<Boolean> callback) {
            Intrinsics.j(historyDataProvider, "this");
            Intrinsics.j(id, "id");
            Intrinsics.j(callback, "callback");
            return LocalDataProvider.DefaultImpls.remove(historyDataProvider, id, callback);
        }

        @NotNull
        public static AsyncOperationTask unregisterIndexableDataProviderEngine(@NotNull HistoryDataProvider historyDataProvider, @NotNull IndexableDataProviderEngine dataProviderEngine, @NotNull CompletionCallback<Boolean> callback) {
            Intrinsics.j(historyDataProvider, "this");
            Intrinsics.j(dataProviderEngine, "dataProviderEngine");
            Intrinsics.j(callback, "callback");
            return LocalDataProvider.DefaultImpls.unregisterIndexableDataProviderEngine(historyDataProvider, dataProviderEngine, callback);
        }

        @NotNull
        public static AsyncOperationTask upsert(@NotNull HistoryDataProvider historyDataProvider, @NotNull HistoryRecord record, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(historyDataProvider, "this");
            Intrinsics.j(record, "record");
            Intrinsics.j(callback, "callback");
            return LocalDataProvider.DefaultImpls.upsert(historyDataProvider, record, callback);
        }

        @NotNull
        public static AsyncOperationTask upsertAll(@NotNull HistoryDataProvider historyDataProvider, @NotNull List<HistoryRecord> records, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(historyDataProvider, "this");
            Intrinsics.j(records, "records");
            Intrinsics.j(callback, "callback");
            return LocalDataProvider.DefaultImpls.upsertAll(historyDataProvider, records, callback);
        }
    }
}
