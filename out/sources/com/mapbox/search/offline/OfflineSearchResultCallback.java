package com.mapbox.search.offline;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, d2 = {"Lcom/mapbox/search/offline/OfflineSearchResultCallback;", "", "onError", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onResult", "result", "Lcom/mapbox/search/offline/OfflineSearchResult;", "responseInfo", "Lcom/mapbox/search/offline/OfflineResponseInfo;", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface OfflineSearchResultCallback {
    void onError(@NotNull Exception e7);

    void onResult(@NotNull OfflineSearchResult result, @NotNull OfflineResponseInfo responseInfo);
}
