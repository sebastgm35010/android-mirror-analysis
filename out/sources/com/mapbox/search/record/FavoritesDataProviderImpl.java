package com.mapbox.search.record;

import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/mapbox/search/record/FavoritesDataProviderImpl;", "Lcom/mapbox/search/record/LocalDataProviderImpl;", "Lcom/mapbox/search/record/FavoriteRecord;", "Lcom/mapbox/search/record/FavoritesDataProvider;", "recordsStorage", "Lcom/mapbox/search/record/RecordsFileStorage;", "backgroundTaskExecutorService", "Ljava/util/concurrent/ExecutorService;", "(Lcom/mapbox/search/record/RecordsFileStorage;Ljava/util/concurrent/ExecutorService;)V", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FavoritesDataProviderImpl extends LocalDataProviderImpl<FavoriteRecord> implements FavoritesDataProvider {
    public /* synthetic */ FavoritesDataProviderImpl(RecordsFileStorage recordsFileStorage, ExecutorService executorService, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(recordsFileStorage, (i7 & 2) != 0 ? LocalDataProviderImpl.INSTANCE.defaultExecutor("com.mapbox.search.localProvider.favorite") : executorService);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoritesDataProviderImpl(@NotNull RecordsFileStorage<FavoriteRecord> recordsStorage, @NotNull ExecutorService backgroundTaskExecutorService) {
        super("com.mapbox.search.localProvider.favorite", 101, recordsStorage, null, backgroundTaskExecutorService, 0, 40, null);
        Intrinsics.j(recordsStorage, "recordsStorage");
        Intrinsics.j(backgroundTaskExecutorService, "backgroundTaskExecutorService");
    }
}
