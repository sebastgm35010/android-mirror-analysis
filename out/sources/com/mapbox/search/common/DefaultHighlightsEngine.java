package com.mapbox.search.common;

import com.google.android.gms.actions.SearchIntents;
import com.mapbox.search.internal.bindgen.SearchEngine;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/mapbox/search/common/DefaultHighlightsEngine;", "Lcom/mapbox/search/common/HighlightsEngine;", "()V", "getHighlights", "", "", "name", "", SearchIntents.EXTRA_QUERY, "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DefaultHighlightsEngine implements HighlightsEngine {
    @Override // com.mapbox.search.common.HighlightsEngine
    @NotNull
    public List<Integer> getHighlights(@NotNull String name, @NotNull String query) {
        Intrinsics.j(name, "name");
        Intrinsics.j(query, "query");
        List<Integer> highlights = SearchEngine.getHighlights(name, query);
        Intrinsics.i(highlights, "getHighlights(name, query)");
        return highlights;
    }
}
