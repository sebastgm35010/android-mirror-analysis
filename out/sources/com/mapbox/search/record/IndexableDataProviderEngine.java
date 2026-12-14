package com.mapbox.search.record;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0016\u0010\r\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\tH&¨\u0006\u000f"}, d2 = {"Lcom/mapbox/search/record/IndexableDataProviderEngine;", "", "clear", "", "remove", "id", "", "removeAll", "ids", "", "upsert", "record", "Lcom/mapbox/search/record/IndexableRecord;", "upsertAll", "records", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface IndexableDataProviderEngine {
    void clear();

    void remove(@NotNull String id);

    void removeAll(@NotNull Iterable<String> ids);

    void upsert(@NotNull IndexableRecord record);

    void upsertAll(@NotNull Iterable<? extends IndexableRecord> records);
}
