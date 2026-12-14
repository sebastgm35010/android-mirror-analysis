package com.mapbox.search.record;

import com.mapbox.search.record.IndexableRecord;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b`\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H&¨\u0006\t"}, d2 = {"Lcom/mapbox/search/record/RecordsStorage;", "R", "Lcom/mapbox/search/record/IndexableRecord;", "", "load", "", "save", "", "records", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface RecordsStorage<R extends IndexableRecord> {
    @NotNull
    List<R> load();

    void save(@NotNull List<? extends R> records);
}
