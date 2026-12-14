package com.mapbox.search.record;

import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.CompletionCallback;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00032\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/mapbox/search/record/FavoritesDataProvider;", "Lcom/mapbox/search/record/LocalDataProvider;", "Lcom/mapbox/search/record/FavoriteRecord;", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface FavoritesDataProvider extends LocalDataProvider<FavoriteRecord> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String PROVIDER_NAME = "com.mapbox.search.localProvider.favorite";
    public static final int PROVIDER_PRIORITY = 101;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/record/FavoritesDataProvider$Companion;", "", "()V", "PROVIDER_NAME", "", "PROVIDER_PRIORITY", "", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String PROVIDER_NAME = "com.mapbox.search.localProvider.favorite";
        public static final int PROVIDER_PRIORITY = 101;

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static void addOnDataChangedListener(@NotNull FavoritesDataProvider favoritesDataProvider, @NotNull LocalDataProvider.OnDataChangedListener<FavoriteRecord> listener) {
            Intrinsics.j(favoritesDataProvider, "this");
            Intrinsics.j(listener, "listener");
            LocalDataProvider.DefaultImpls.addOnDataChangedListener(favoritesDataProvider, listener);
        }

        public static void addOnDataProviderEngineRegisterListener(@NotNull FavoritesDataProvider favoritesDataProvider, @NotNull LocalDataProvider.OnDataProviderEngineRegisterListener listener) {
            Intrinsics.j(favoritesDataProvider, "this");
            Intrinsics.j(listener, "listener");
            LocalDataProvider.DefaultImpls.addOnDataProviderEngineRegisterListener(favoritesDataProvider, listener);
        }

        @NotNull
        public static AsyncOperationTask clear(@NotNull FavoritesDataProvider favoritesDataProvider, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(favoritesDataProvider, "this");
            Intrinsics.j(callback, "callback");
            return LocalDataProvider.DefaultImpls.clear(favoritesDataProvider, callback);
        }

        @NotNull
        public static AsyncOperationTask contains(@NotNull FavoritesDataProvider favoritesDataProvider, @NotNull String id, @NotNull CompletionCallback<Boolean> callback) {
            Intrinsics.j(favoritesDataProvider, "this");
            Intrinsics.j(id, "id");
            Intrinsics.j(callback, "callback");
            return LocalDataProvider.DefaultImpls.contains(favoritesDataProvider, id, callback);
        }

        @NotNull
        public static AsyncOperationTask get(@NotNull FavoritesDataProvider favoritesDataProvider, @NotNull String id, @NotNull CompletionCallback<? super FavoriteRecord> callback) {
            Intrinsics.j(favoritesDataProvider, "this");
            Intrinsics.j(id, "id");
            Intrinsics.j(callback, "callback");
            return LocalDataProvider.DefaultImpls.get(favoritesDataProvider, id, callback);
        }

        @NotNull
        public static AsyncOperationTask getAll(@NotNull FavoritesDataProvider favoritesDataProvider, @NotNull CompletionCallback<List<FavoriteRecord>> callback) {
            Intrinsics.j(favoritesDataProvider, "this");
            Intrinsics.j(callback, "callback");
            return LocalDataProvider.DefaultImpls.getAll(favoritesDataProvider, callback);
        }

        @NotNull
        public static AsyncOperationTask registerIndexableDataProviderEngine(@NotNull FavoritesDataProvider favoritesDataProvider, @NotNull IndexableDataProviderEngine dataProviderEngine, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(favoritesDataProvider, "this");
            Intrinsics.j(dataProviderEngine, "dataProviderEngine");
            Intrinsics.j(callback, "callback");
            return LocalDataProvider.DefaultImpls.registerIndexableDataProviderEngine(favoritesDataProvider, dataProviderEngine, callback);
        }

        @NotNull
        public static AsyncOperationTask remove(@NotNull FavoritesDataProvider favoritesDataProvider, @NotNull String id, @NotNull CompletionCallback<Boolean> callback) {
            Intrinsics.j(favoritesDataProvider, "this");
            Intrinsics.j(id, "id");
            Intrinsics.j(callback, "callback");
            return LocalDataProvider.DefaultImpls.remove(favoritesDataProvider, id, callback);
        }

        @NotNull
        public static AsyncOperationTask unregisterIndexableDataProviderEngine(@NotNull FavoritesDataProvider favoritesDataProvider, @NotNull IndexableDataProviderEngine dataProviderEngine, @NotNull CompletionCallback<Boolean> callback) {
            Intrinsics.j(favoritesDataProvider, "this");
            Intrinsics.j(dataProviderEngine, "dataProviderEngine");
            Intrinsics.j(callback, "callback");
            return LocalDataProvider.DefaultImpls.unregisterIndexableDataProviderEngine(favoritesDataProvider, dataProviderEngine, callback);
        }

        @NotNull
        public static AsyncOperationTask upsert(@NotNull FavoritesDataProvider favoritesDataProvider, @NotNull FavoriteRecord record, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(favoritesDataProvider, "this");
            Intrinsics.j(record, "record");
            Intrinsics.j(callback, "callback");
            return LocalDataProvider.DefaultImpls.upsert(favoritesDataProvider, record, callback);
        }

        @NotNull
        public static AsyncOperationTask upsertAll(@NotNull FavoritesDataProvider favoritesDataProvider, @NotNull List<FavoriteRecord> records, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(favoritesDataProvider, "this");
            Intrinsics.j(records, "records");
            Intrinsics.j(callback, "callback");
            return LocalDataProvider.DefaultImpls.upsertAll(favoritesDataProvider, records, callback);
        }
    }
}
