package com.mapbox.search.record;

import androidx.annotation.WorkerThread;
import com.mapbox.search.record.IndexableRecord;
import com.mapbox.search.utils.loader.DataLoader;
import com.mapbox.search.utils.serialization.RecordsSerializer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \u0012*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0003\u0012\u0013\u0014B;\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0016J\u0016\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0016R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u0003\u0012\u0002\b\u00030\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0001\u0002\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/mapbox/search/record/RecordsFileStorage;", "R", "Lcom/mapbox/search/record/IndexableRecord;", "Lcom/mapbox/search/record/RecordsStorage;", "dirName", "", "fileName", "serializer", "Lcom/mapbox/search/utils/serialization/RecordsSerializer;", "dataLoader", "Lcom/mapbox/search/utils/loader/DataLoader;", "", "(Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/search/utils/serialization/RecordsSerializer;Lcom/mapbox/search/utils/loader/DataLoader;)V", "load", "", "save", "", "records", "Companion", "Favorite", "History", "Lcom/mapbox/search/record/RecordsFileStorage$Favorite;", "Lcom/mapbox/search/record/RecordsFileStorage$History;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@WorkerThread
public abstract class RecordsFileStorage<R extends IndexableRecord> implements RecordsStorage<R> {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    public static final String DIR_NAME = "mapbox_search_sdk";

    @Deprecated
    @NotNull
    public static final String FAVORITES_FILE_NAME = "favorites.bin";

    @Deprecated
    @NotNull
    public static final String HISTORY_FILE_NAME = "search_history.bin";

    @NotNull
    private final DataLoader<byte[]> dataLoader;

    @NotNull
    private final String dirName;

    @NotNull
    private final String fileName;

    @NotNull
    private final RecordsSerializer<R, ?, ?> serializer;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/record/RecordsFileStorage$Companion;", "", "()V", "DIR_NAME", "", "FAVORITES_FILE_NAME", "HISTORY_FILE_NAME", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/record/RecordsFileStorage$Favorite;", "Lcom/mapbox/search/record/RecordsFileStorage;", "Lcom/mapbox/search/record/FavoriteRecord;", "dataLoader", "Lcom/mapbox/search/utils/loader/DataLoader;", "", "(Lcom/mapbox/search/utils/loader/DataLoader;)V", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Favorite extends RecordsFileStorage<FavoriteRecord> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Favorite(@NotNull DataLoader<byte[]> dataLoader) {
            super(RecordsFileStorage.DIR_NAME, RecordsFileStorage.FAVORITES_FILE_NAME, new FavoriteRecordsSerializer(), dataLoader, null);
            Intrinsics.j(dataLoader, "dataLoader");
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/record/RecordsFileStorage$History;", "Lcom/mapbox/search/record/RecordsFileStorage;", "Lcom/mapbox/search/record/HistoryRecord;", "dataLoader", "Lcom/mapbox/search/utils/loader/DataLoader;", "", "(Lcom/mapbox/search/utils/loader/DataLoader;)V", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class History extends RecordsFileStorage<HistoryRecord> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public History(@NotNull DataLoader<byte[]> dataLoader) {
            super(RecordsFileStorage.DIR_NAME, RecordsFileStorage.HISTORY_FILE_NAME, new HistoryRecordsSerializer(), dataLoader, null);
            Intrinsics.j(dataLoader, "dataLoader");
        }
    }

    public /* synthetic */ RecordsFileStorage(String str, String str2, RecordsSerializer recordsSerializer, DataLoader dataLoader, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, recordsSerializer, dataLoader);
    }

    @Override // com.mapbox.search.record.RecordsStorage
    @NotNull
    public List<R> load() {
        return RecordsSerializer.deserialize$default(this.serializer, this.dataLoader.load(this.dirName, this.fileName), false, 2, null);
    }

    @Override // com.mapbox.search.record.RecordsStorage
    public void save(@NotNull List<? extends R> records) {
        Intrinsics.j(records, "records");
        this.dataLoader.save(this.dirName, this.fileName, this.serializer.serialize(records));
    }

    private RecordsFileStorage(String str, String str2, RecordsSerializer<R, ?, ?> recordsSerializer, DataLoader<byte[]> dataLoader) {
        this.dirName = str;
        this.fileName = str2;
        this.serializer = recordsSerializer;
        this.dataLoader = dataLoader;
    }
}
