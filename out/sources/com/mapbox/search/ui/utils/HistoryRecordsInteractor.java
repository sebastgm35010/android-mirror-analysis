package com.mapbox.search.ui.utils;

import androidx.annotation.UiThread;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.search.ServiceProvider;
import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.CompletionCallback;
import com.mapbox.search.record.FavoriteRecord;
import com.mapbox.search.record.HistoryDataProvider;
import com.mapbox.search.record.HistoryRecord;
import com.mapbox.search.record.LocalDataProvider;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.g;
import kotlin.collections.s;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001\u001eB%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\u0010\bJ6\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00140\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012H\u0002J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u000bH\u0002J\u000e\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0006J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u000bJ\u000e\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u000bR \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/mapbox/search/ui/utils/HistoryRecordsInteractor;", "", "historyDataProvider", "Lcom/mapbox/search/record/HistoryDataProvider;", "historyFavoritesDataProvider", "Lcom/mapbox/search/ui/utils/CompoundIndexableDataProvider;", "Lcom/mapbox/search/record/HistoryRecord;", "Lcom/mapbox/search/record/FavoriteRecord;", "(Lcom/mapbox/search/record/HistoryDataProvider;Lcom/mapbox/search/ui/utils/CompoundIndexableDataProvider;)V", "changeListeners", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/mapbox/search/ui/utils/HistoryRecordsInteractor$HistoryListener;", "Lcom/mapbox/search/record/LocalDataProvider$OnDataChangedListener;", "locallyRemovedHistoryRecords", "", "retrieveTasks", "Lcom/mapbox/search/common/AsyncOperationTask;", "createHistoryItems", "", "Lkotlin/Pair;", "", "history", "favorites", "isSubscribed", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "remove", "historyRecord", "subscribeToChanges", "", "unsubscribe", "HistoryListener", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class HistoryRecordsInteractor {

    @NotNull
    private final ConcurrentHashMap<HistoryListener, LocalDataProvider.OnDataChangedListener<HistoryRecord>> changeListeners;

    @NotNull
    private final HistoryDataProvider historyDataProvider;

    @NotNull
    private final CompoundIndexableDataProvider<HistoryRecord, FavoriteRecord> historyFavoritesDataProvider;

    @NotNull
    private final Set<HistoryRecord> locallyRemovedHistoryRecords;

    @NotNull
    private final ConcurrentHashMap<HistoryListener, AsyncOperationTask> retrieveTasks;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&J\"\u0010\u0007\u001a\u00020\u00032\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\tH&¨\u0006\r"}, d2 = {"Lcom/mapbox/search/ui/utils/HistoryRecordsInteractor$HistoryListener;", "", "onError", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onHistoryItems", "items", "", "Lkotlin/Pair;", "Lcom/mapbox/search/record/HistoryRecord;", "", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface HistoryListener {
        void onError(@NotNull Exception e7);

        void onHistoryItems(@NotNull List<Pair<HistoryRecord, Boolean>> items);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HistoryRecordsInteractor() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Pair<HistoryRecord, Boolean>> createHistoryItems(List<HistoryRecord> history, List<FavoriteRecord> favorites) {
        List<FavoriteRecord> list = favorites;
        LinkedHashMap linkedHashMap = new LinkedHashMap(d.f(s.e(g.v(list, 10)), 16));
        for (Object obj : list) {
            FavoriteRecord favoriteRecord = (FavoriteRecord) obj;
            linkedHashMap.put(TuplesKt.a(favoriteRecord.getAddress(), favoriteRecord.getCoordinate()), obj);
        }
        ArrayList<HistoryRecord> arrayList = new ArrayList();
        for (Object obj2 : history) {
            if (!this.locallyRemovedHistoryRecords.contains((HistoryRecord) obj2)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(g.v(arrayList, 10));
        for (HistoryRecord historyRecord : arrayList) {
            arrayList2.add(new Pair(historyRecord, Boolean.valueOf(linkedHashMap.containsKey(TuplesKt.a(historyRecord.getAddress(), historyRecord.getCoordinate())))));
        }
        return arrayList2;
    }

    private final boolean isSubscribed(HistoryListener listener) {
        return this.retrieveTasks.containsKey(listener);
    }

    @NotNull
    public final AsyncOperationTask remove(@NotNull final HistoryRecord historyRecord) {
        Intrinsics.j(historyRecord, "historyRecord");
        this.locallyRemovedHistoryRecords.add(historyRecord);
        return this.historyDataProvider.remove(historyRecord.getId(), new CompletionCallback<Boolean>() { // from class: com.mapbox.search.ui.utils.HistoryRecordsInteractor.remove.1
            @Override // com.mapbox.search.common.CompletionCallback
            public /* bridge */ /* synthetic */ void onComplete(Boolean bool) {
                onComplete(bool.booleanValue());
            }

            @Override // com.mapbox.search.common.CompletionCallback
            public void onError(@NotNull Exception e7) {
                Intrinsics.j(e7, "e");
                HistoryRecordsInteractor.this.locallyRemovedHistoryRecords.remove(historyRecord);
            }

            public void onComplete(boolean result) {
                HistoryRecordsInteractor.this.locallyRemovedHistoryRecords.remove(historyRecord);
            }
        });
    }

    public final void subscribeToChanges(@NotNull final HistoryListener listener) {
        Intrinsics.j(listener, "listener");
        if (isSubscribed(listener)) {
            return;
        }
        this.retrieveTasks.put(listener, this.historyFavoritesDataProvider.getAll(new CompletionCallback<Pair<? extends List<? extends HistoryRecord>, ? extends List<? extends FavoriteRecord>>>() { // from class: com.mapbox.search.ui.utils.HistoryRecordsInteractor$subscribeToChanges$callback$1
            @Override // com.mapbox.search.common.CompletionCallback
            public /* bridge */ /* synthetic */ void onComplete(Pair<? extends List<? extends HistoryRecord>, ? extends List<? extends FavoriteRecord>> pair) {
                onComplete2((Pair<? extends List<HistoryRecord>, ? extends List<FavoriteRecord>>) pair);
            }

            @Override // com.mapbox.search.common.CompletionCallback
            public void onError(@NotNull Exception e7) {
                Intrinsics.j(e7, "e");
                listener.onError(e7);
                this.unsubscribe(listener);
            }

            /* JADX INFO: renamed from: onComplete, reason: avoid collision after fix types in other method */
            public void onComplete2(@NotNull Pair<? extends List<HistoryRecord>, ? extends List<FavoriteRecord>> result) {
                Intrinsics.j(result, "result");
                listener.onHistoryItems(this.createHistoryItems((List) result.h(), (List) result.i()));
                final HistoryRecordsInteractor historyRecordsInteractor = this;
                final HistoryRecordsInteractor.HistoryListener historyListener = listener;
                LocalDataProvider.OnDataChangedListener<HistoryRecord> onDataChangedListener = new LocalDataProvider.OnDataChangedListener<HistoryRecord>() { // from class: com.mapbox.search.ui.utils.HistoryRecordsInteractor$subscribeToChanges$callback$1$onComplete$dataChangeListener$1
                    @Override // com.mapbox.search.record.LocalDataProvider.OnDataChangedListener
                    public void onDataChanged(@NotNull List<HistoryRecord> newData) {
                        Intrinsics.j(newData, "newData");
                        AsyncOperationTask asyncOperationTask = (AsyncOperationTask) historyRecordsInteractor.retrieveTasks.get(historyListener);
                        if (asyncOperationTask != null) {
                            asyncOperationTask.cancel();
                        }
                        final HistoryRecordsInteractor.HistoryListener historyListener2 = historyListener;
                        final HistoryRecordsInteractor historyRecordsInteractor2 = historyRecordsInteractor;
                        historyRecordsInteractor.retrieveTasks.put(historyListener, historyRecordsInteractor.historyFavoritesDataProvider.getAll(new CompletionCallback<Pair<? extends List<? extends HistoryRecord>, ? extends List<? extends FavoriteRecord>>>() { // from class: com.mapbox.search.ui.utils.HistoryRecordsInteractor$subscribeToChanges$callback$1$onComplete$dataChangeListener$1$onDataChanged$innerCallback$1
                            @Override // com.mapbox.search.common.CompletionCallback
                            public /* bridge */ /* synthetic */ void onComplete(Pair<? extends List<? extends HistoryRecord>, ? extends List<? extends FavoriteRecord>> pair) {
                                onComplete2((Pair<? extends List<HistoryRecord>, ? extends List<FavoriteRecord>>) pair);
                            }

                            @Override // com.mapbox.search.common.CompletionCallback
                            public void onError(@NotNull Exception e7) {
                                Intrinsics.j(e7, "e");
                                historyListener2.onError(e7);
                                historyRecordsInteractor2.unsubscribe(historyListener2);
                            }

                            /* JADX INFO: renamed from: onComplete, reason: avoid collision after fix types in other method */
                            public void onComplete2(@NotNull Pair<? extends List<HistoryRecord>, ? extends List<FavoriteRecord>> result2) {
                                Intrinsics.j(result2, "result");
                                historyListener2.onHistoryItems(historyRecordsInteractor2.createHistoryItems((List) result2.h(), (List) result2.i()));
                            }
                        }));
                    }
                };
                this.changeListeners.put(listener, onDataChangedListener);
                this.historyDataProvider.addOnDataChangedListener(onDataChangedListener);
            }
        }));
    }

    public final void unsubscribe(@NotNull HistoryListener listener) {
        Intrinsics.j(listener, "listener");
        AsyncOperationTask asyncOperationTask = this.retrieveTasks.get(listener);
        if (asyncOperationTask != null) {
            asyncOperationTask.cancel();
            this.retrieveTasks.remove(listener);
        }
        LocalDataProvider.OnDataChangedListener<HistoryRecord> onDataChangedListener = this.changeListeners.get(listener);
        if (onDataChangedListener == null) {
            return;
        }
        this.historyDataProvider.removeOnDataChangedListener(onDataChangedListener);
        this.changeListeners.remove(listener);
    }

    public HistoryRecordsInteractor(@NotNull HistoryDataProvider historyDataProvider, @NotNull CompoundIndexableDataProvider<HistoryRecord, FavoriteRecord> historyFavoritesDataProvider) {
        Intrinsics.j(historyDataProvider, "historyDataProvider");
        Intrinsics.j(historyFavoritesDataProvider, "historyFavoritesDataProvider");
        this.historyDataProvider = historyDataProvider;
        this.historyFavoritesDataProvider = historyFavoritesDataProvider;
        this.retrieveTasks = new ConcurrentHashMap<>();
        this.changeListeners = new ConcurrentHashMap<>();
        this.locallyRemovedHistoryRecords = new LinkedHashSet();
    }

    public /* synthetic */ HistoryRecordsInteractor(HistoryDataProvider historyDataProvider, CompoundIndexableDataProvider compoundIndexableDataProvider, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        historyDataProvider = (i7 & 1) != 0 ? ServiceProvider.INSTANCE.getInstance().historyDataProvider() : historyDataProvider;
        if ((i7 & 2) != 0) {
            ServiceProvider.Companion companion = ServiceProvider.INSTANCE;
            compoundIndexableDataProvider = new CompoundIndexableDataProvider(companion.getInstance().historyDataProvider(), companion.getInstance().getFavoritesDataProvider());
        }
        this(historyDataProvider, compoundIndexableDataProvider);
    }
}
