package com.mapbox.search.record;

import com.mapbox.geojson.Point;
import com.mapbox.search.SearchResultMetadata;
import com.mapbox.search.base.record.BaseIndexableRecord;
import com.mapbox.search.base.record.SearchHistoryService;
import com.mapbox.search.base.result.BaseSearchAddress;
import com.mapbox.search.base.result.BaseSearchResult;
import com.mapbox.search.base.result.BaseSearchResultType;
import com.mapbox.search.base.task.AsyncOperationTaskImpl;
import com.mapbox.search.base.utils.LocalTimeProvider;
import com.mapbox.search.base.utils.TimeProvider;
import com.mapbox.search.base.utils.extension.RoutablePointKt;
import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.CompletionCallback;
import com.mapbox.search.internal.bindgen.ResultMetadata;
import com.mapbox.search.internal.bindgen.RoutablePoint;
import com.mapbox.search.result.SearchAddress;
import com.mapbox.search.result.SearchAddressKt;
import com.mapbox.search.result.SearchResultType;
import com.mapbox.search.result.SearchResultTypeKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001\u001eB1\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ5\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0018\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0004\u0012\u00020\u00180\u0015H\u0016ø\u0001\u0000J,\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a*\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00020\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, d2 = {"Lcom/mapbox/search/record/HistoryDataProviderImpl;", "Lcom/mapbox/search/record/LocalDataProviderImpl;", "Lcom/mapbox/search/record/HistoryRecord;", "Lcom/mapbox/search/record/HistoryDataProvider;", "Lcom/mapbox/search/base/record/SearchHistoryService;", "recordsStorage", "Lcom/mapbox/search/record/RecordsFileStorage;", "backgroundTaskExecutorService", "Ljava/util/concurrent/ExecutorService;", "timeProvider", "Lcom/mapbox/search/base/utils/TimeProvider;", "maxRecordsAmount", "", "(Lcom/mapbox/search/record/RecordsFileStorage;Ljava/util/concurrent/ExecutorService;Lcom/mapbox/search/base/utils/TimeProvider;I)V", "addToHistoryIfNeeded", "Lcom/mapbox/search/common/AsyncOperationTask;", "searchResult", "Lcom/mapbox/search/base/result/BaseSearchResult;", "executor", "Ljava/util/concurrent/Executor;", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "", "", "addAndTrimRecords", "", "", "", "newRecords", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class HistoryDataProviderImpl extends LocalDataProviderImpl<HistoryRecord> implements HistoryDataProvider, SearchHistoryService {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int DEFAULT_MAX_HISTORY_RECORDS_AMOUNT = 100;

    @NotNull
    private final TimeProvider timeProvider;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\bR\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/search/record/HistoryDataProviderImpl$Companion;", "", "()V", "DEFAULT_MAX_HISTORY_RECORDS_AMOUNT", "", "isHistory", "", "Lcom/mapbox/search/base/record/BaseIndexableRecord;", "(Lcom/mapbox/search/base/record/BaseIndexableRecord;)Z", "Lcom/mapbox/search/base/result/BaseSearchResult;", "(Lcom/mapbox/search/base/result/BaseSearchResult;)Z", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isHistory(@NotNull BaseSearchResult baseSearchResult) {
            BaseIndexableRecord record;
            Intrinsics.j(baseSearchResult, "<this>");
            BaseSearchResult.Type baseType = baseSearchResult.getBaseType();
            BaseSearchResult.Type.IndexableRecordSearchResult indexableRecordSearchResult = baseType instanceof BaseSearchResult.Type.IndexableRecordSearchResult ? (BaseSearchResult.Type.IndexableRecordSearchResult) baseType : null;
            return (indexableRecordSearchResult == null || (record = indexableRecordSearchResult.getRecord()) == null || !isHistory(record)) ? false : true;
        }

        private Companion() {
        }

        public final boolean isHistory(@NotNull BaseIndexableRecord baseIndexableRecord) {
            Intrinsics.j(baseIndexableRecord, "<this>");
            return baseIndexableRecord.getSdkResolvedRecord() instanceof HistoryRecord;
        }
    }

    public /* synthetic */ HistoryDataProviderImpl(RecordsFileStorage recordsFileStorage, ExecutorService executorService, TimeProvider timeProvider, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(recordsFileStorage, (i8 & 2) != 0 ? LocalDataProviderImpl.INSTANCE.defaultExecutor("com.mapbox.search.localProvider.history") : executorService, (i8 & 4) != 0 ? new LocalTimeProvider() : timeProvider, (i8 & 8) != 0 ? 100 : i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addAndTrimRecords$lambda-1, reason: not valid java name */
    public static final int m2391addAndTrimRecords$lambda1(Map newRecordsMap, HistoryRecord historyRecord, HistoryRecord historyRecord2) {
        Intrinsics.j(newRecordsMap, "$newRecordsMap");
        int iM = Intrinsics.m(historyRecord2.getTimestamp(), historyRecord.getTimestamp());
        if (iM != 0) {
            return iM;
        }
        Integer num = (Integer) newRecordsMap.get(historyRecord);
        int iIntValue = num == null ? -1 : num.intValue();
        Integer num2 = (Integer) newRecordsMap.get(historyRecord2);
        return Intrinsics.l(num2 != null ? num2.intValue() : -1, iIntValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addToHistoryIfNeeded$lambda-6, reason: not valid java name */
    public static final void m2392addToHistoryIfNeeded$lambda6(Function1 callback) {
        Intrinsics.j(callback, "$callback");
        Result.Companion companion = Result.INSTANCE;
        callback.invoke(Result.a(Result.b(Boolean.FALSE)));
    }

    @Override // com.mapbox.search.record.LocalDataProviderImpl
    @NotNull
    protected List<HistoryRecord> addAndTrimRecords(@NotNull Map<String, HistoryRecord> map, @NotNull List<HistoryRecord> newRecords) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(newRecords, "newRecords");
        List<HistoryRecord> list = newRecords;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        for (HistoryRecord historyRecord : list) {
            arrayList.add(TuplesKt.a(historyRecord.getId(), historyRecord));
        }
        kotlin.collections.t.p(map, arrayList);
        if (map.size() <= getMaxRecordsAmount()) {
            return kotlin.collections.f.k();
        }
        final Map mapV = kotlin.collections.t.v(SequencesKt___SequencesKt.A(CollectionsKt___CollectionsKt.W(list), new Function2<Integer, HistoryRecord, Pair<? extends HistoryRecord, ? extends Integer>>() { // from class: com.mapbox.search.record.HistoryDataProviderImpl$addAndTrimRecords$newRecordsMap$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Number) obj).intValue(), (HistoryRecord) obj2);
            }

            @NotNull
            public final Pair<HistoryRecord, Integer> invoke(int i7, @NotNull HistoryRecord record) {
                Intrinsics.j(record, "record");
                return TuplesKt.a(record, Integer.valueOf(i7));
            }
        }));
        Comparator comparator = new Comparator() { // from class: com.mapbox.search.record.e
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return HistoryDataProviderImpl.m2391addAndTrimRecords$lambda1(mapV, (HistoryRecord) obj, (HistoryRecord) obj2);
            }
        };
        List listC0 = CollectionsKt___CollectionsKt.C0(map.values());
        int size = map.size() - getMaxRecordsAmount();
        PriorityQueue priorityQueue = new PriorityQueue(size, comparator);
        List list2 = listC0;
        priorityQueue.addAll(CollectionsKt___CollectionsKt.M0(list2, size));
        for (HistoryRecord historyRecord2 : SequencesKt___SequencesKt.n(CollectionsKt___CollectionsKt.W(list2), size)) {
            if (comparator.compare(historyRecord2, priorityQueue.element()) >= 0) {
                priorityQueue.poll();
                priorityQueue.add(historyRecord2);
            }
        }
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            map.remove(((HistoryRecord) it.next()).getId());
        }
        return CollectionsKt___CollectionsKt.S0(priorityQueue);
    }

    @Override // com.mapbox.search.base.record.SearchHistoryService
    @NotNull
    public AsyncOperationTask addToHistoryIfNeeded(@NotNull BaseSearchResult searchResult, @NotNull Executor executor, @NotNull final Function1<? super Result<Boolean>, Unit> callback) {
        ArrayList arrayList;
        Intrinsics.j(searchResult, "searchResult");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        if (Companion.isHistory(searchResult)) {
            executor.execute(new Runnable() { // from class: com.mapbox.search.record.f
                @Override // java.lang.Runnable
                public final void run() {
                    HistoryDataProviderImpl.m2392addToHistoryIfNeeded$lambda6(callback);
                }
            });
            return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
        }
        String id = searchResult.getId();
        String name = searchResult.getName();
        String descriptionText = searchResult.getDescriptionText();
        BaseSearchAddress address = searchResult.getAddress();
        SearchAddress searchAddressMapToPlatform = address == null ? null : SearchAddressKt.mapToPlatform(address);
        List<RoutablePoint> routablePoints = searchResult.getRoutablePoints();
        if (routablePoints == null) {
            arrayList = null;
        } else {
            List<RoutablePoint> list = routablePoints;
            arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(RoutablePointKt.mapToPlatform((RoutablePoint) it.next()));
            }
        }
        List<String> categories = searchResult.getCategories();
        String makiIcon = searchResult.getMakiIcon();
        Point coordinate = searchResult.getCoordinate();
        SearchResultType searchResultTypeMapToPlatform = SearchResultTypeKt.mapToPlatform((BaseSearchResultType) CollectionsKt___CollectionsKt.g0(searchResult.getTypes()));
        ResultMetadata metadata = searchResult.getMetadata();
        return upsert(new HistoryRecord(id, name, descriptionText, searchAddressMapToPlatform, arrayList, categories, makiIcon, coordinate, searchResultTypeMapToPlatform, metadata == null ? null : new SearchResultMetadata(metadata), this.timeProvider.currentTimeMillis()), executor, new CompletionCallback<Unit>() { // from class: com.mapbox.search.record.HistoryDataProviderImpl.addToHistoryIfNeeded.3
            @Override // com.mapbox.search.common.CompletionCallback
            public void onError(@NotNull Exception e7) {
                Intrinsics.j(e7, "e");
                Function1<Result<Boolean>, Unit> function1 = callback;
                Result.Companion companion = Result.INSTANCE;
                function1.invoke(Result.a(Result.b(ResultKt.a(e7))));
            }

            @Override // com.mapbox.search.common.CompletionCallback
            public void onComplete(@NotNull Unit result) {
                Intrinsics.j(result, "result");
                Function1<Result<Boolean>, Unit> function1 = callback;
                Result.Companion companion = Result.INSTANCE;
                function1.invoke(Result.a(Result.b(Boolean.TRUE)));
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryDataProviderImpl(@NotNull RecordsFileStorage<HistoryRecord> recordsStorage, @NotNull ExecutorService backgroundTaskExecutorService, @NotNull TimeProvider timeProvider, int i7) {
        super("com.mapbox.search.localProvider.history", 100, recordsStorage, null, backgroundTaskExecutorService, i7, 8, null);
        Intrinsics.j(recordsStorage, "recordsStorage");
        Intrinsics.j(backgroundTaskExecutorService, "backgroundTaskExecutorService");
        Intrinsics.j(timeProvider, "timeProvider");
        this.timeProvider = timeProvider;
    }
}
