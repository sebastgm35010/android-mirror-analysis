package com.mapbox.navigation.core.history;

import com.mapbox.navigation.core.history.model.HistoryEvent;
import com.mapbox.navigation.core.history.model.HistoryEventMapper;
import com.mapbox.navigator.HistoryReader;
import com.mapbox.navigator.HistoryRecord;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\b\u001a\u00020\tH\u0096\u0002J\b\u0010\u000f\u001a\u00020\tH\u0002J\t\u0010\u000e\u001a\u00020\u0002H\u0096\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/core/history/MapboxHistoryReader;", "", "Lcom/mapbox/navigation/core/history/model/HistoryEvent;", "filePath", "", "(Ljava/lang/String;)V", "getFilePath", "()Ljava/lang/String;", "hasNext", "", "historyEventMapper", "Lcom/mapbox/navigation/core/history/model/HistoryEventMapper;", "nativeHistoryReader", "Lcom/mapbox/navigator/HistoryReader;", "next", "loadNext", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxHistoryReader implements Iterator<HistoryEvent>, KMappedMarker {

    @NotNull
    private final String filePath;
    private boolean hasNext;

    @NotNull
    private final HistoryEventMapper historyEventMapper;

    @NotNull
    private final HistoryReader nativeHistoryReader;

    @Nullable
    private HistoryEvent next;

    public MapboxHistoryReader(@NotNull String filePath) {
        Intrinsics.j(filePath, "filePath");
        this.filePath = filePath;
        this.nativeHistoryReader = new HistoryReader(filePath);
        this.historyEventMapper = new HistoryEventMapper();
        this.hasNext = loadNext();
    }

    private final boolean loadNext() {
        HistoryRecord next = this.nativeHistoryReader.next();
        HistoryEvent map = next != null ? this.historyEventMapper.map(next) : null;
        this.next = map;
        return map != null;
    }

    @NotNull
    public final String getFilePath() {
        return this.filePath;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.hasNext;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    @NotNull
    public HistoryEvent next() {
        HistoryEvent historyEvent = this.next;
        Intrinsics.g(historyEvent);
        this.hasNext = loadNext();
        return historyEvent;
    }
}
