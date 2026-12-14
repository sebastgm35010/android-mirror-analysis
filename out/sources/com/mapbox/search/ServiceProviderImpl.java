package com.mapbox.search;

import com.mapbox.search.base.record.SearchHistoryService;
import com.mapbox.search.record.FavoritesDataProvider;
import com.mapbox.search.record.HistoryDataProvider;
import com.mapbox.search.record.HistoryDataProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0003\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mapbox/search/ServiceProviderImpl;", "Lcom/mapbox/search/ServiceProvider;", "Lcom/mapbox/search/InternalServiceProvider;", "historyDataProvider", "Lcom/mapbox/search/record/HistoryDataProviderImpl;", "favoritesDataProvider", "Lcom/mapbox/search/record/FavoritesDataProvider;", "(Lcom/mapbox/search/record/HistoryDataProviderImpl;Lcom/mapbox/search/record/FavoritesDataProvider;)V", "Lcom/mapbox/search/record/HistoryDataProvider;", "historyService", "Lcom/mapbox/search/base/record/SearchHistoryService;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ServiceProviderImpl implements ServiceProvider, InternalServiceProvider {

    @NotNull
    private final FavoritesDataProvider favoritesDataProvider;

    @NotNull
    private final HistoryDataProviderImpl historyDataProvider;

    public ServiceProviderImpl(@NotNull HistoryDataProviderImpl historyDataProvider, @NotNull FavoritesDataProvider favoritesDataProvider) {
        Intrinsics.j(historyDataProvider, "historyDataProvider");
        Intrinsics.j(favoritesDataProvider, "favoritesDataProvider");
        this.historyDataProvider = historyDataProvider;
        this.favoritesDataProvider = favoritesDataProvider;
    }

    @Override // com.mapbox.search.ServiceProvider
    @NotNull
    /* JADX INFO: renamed from: favoritesDataProvider, reason: from getter */
    public FavoritesDataProvider getFavoritesDataProvider() {
        return this.favoritesDataProvider;
    }

    @Override // com.mapbox.search.ServiceProvider
    @NotNull
    public HistoryDataProvider historyDataProvider() {
        return this.historyDataProvider;
    }

    @Override // com.mapbox.search.InternalServiceProvider
    @NotNull
    public SearchHistoryService historyService() {
        return this.historyDataProvider;
    }
}
