package com.mapbox.search.ui.adapter.engines;

import com.mapbox.search.offline.OfflineResponseInfo;
import com.mapbox.search.offline.OfflineSearchCallback;
import com.mapbox.search.offline.OfflineSearchResult;
import com.mapbox.search.offline.OfflineSearchResultCallback;
import com.mapbox.search.ui.view.UiError;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0014\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001e\u0010\r\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\u0010"}, d2 = {"com/mapbox/search/ui/adapter/engines/SearchEngineUiAdapter$offlineSearchCallback$1", "Lcom/mapbox/search/offline/OfflineSearchCallback;", "Lcom/mapbox/search/offline/OfflineSearchResultCallback;", "onError", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onResult", "result", "Lcom/mapbox/search/offline/OfflineSearchResult;", "responseInfo", "Lcom/mapbox/search/offline/OfflineResponseInfo;", "onResults", "results", "", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchEngineUiAdapter$offlineSearchCallback$1 implements OfflineSearchCallback, OfflineSearchResultCallback {
    final /* synthetic */ SearchEngineUiAdapter this$0;

    SearchEngineUiAdapter$offlineSearchCallback$1(SearchEngineUiAdapter searchEngineUiAdapter) {
        this.this$0 = searchEngineUiAdapter;
    }

    @Override // com.mapbox.search.offline.OfflineSearchCallback, com.mapbox.search.offline.OfflineSearchResultCallback
    public void onError(@NotNull Exception e7) {
        Intrinsics.j(e7, "e");
        if (this.this$0.searchQuery.length() > 0) {
            this.this$0.showError(UiError.INSTANCE.createFromException(e7));
            Iterator it = this.this$0.searchListeners.iterator();
            while (it.hasNext()) {
                ((SearchEngineUiAdapter.SearchListener) it.next()).onError(e7);
            }
        }
    }

    @Override // com.mapbox.search.offline.OfflineSearchResultCallback
    public void onResult(@NotNull OfflineSearchResult result, @NotNull OfflineResponseInfo responseInfo) {
        Intrinsics.j(result, "result");
        Intrinsics.j(responseInfo, "responseInfo");
        Iterator it = this.this$0.searchListeners.iterator();
        while (it.hasNext()) {
            ((SearchEngineUiAdapter.SearchListener) it.next()).onOfflineSearchResultSelected(result, responseInfo);
        }
    }

    @Override // com.mapbox.search.offline.OfflineSearchCallback
    public void onResults(@NotNull List<OfflineSearchResult> results, @NotNull OfflineResponseInfo responseInfo) {
        Intrinsics.j(results, "results");
        Intrinsics.j(responseInfo, "responseInfo");
        if (this.this$0.searchQuery.length() > 0) {
            this.this$0.showResults((List<OfflineSearchResult>) results, responseInfo);
            Iterator it = this.this$0.searchListeners.iterator();
            while (it.hasNext()) {
                ((SearchEngineUiAdapter.SearchListener) it.next()).onOfflineSearchResultsShown(results, responseInfo);
            }
        }
    }
}
