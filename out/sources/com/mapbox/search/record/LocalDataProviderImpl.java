package com.mapbox.search.record;

import android.annotation.SuppressLint;
import androidx.annotation.CheckResult;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.search.base.task.AsyncOperationTaskImpl;
import com.mapbox.search.base.task.ExtendedAsyncOperationTask;
import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.CompletionCallback;
import com.mapbox.search.record.IndexableRecord;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b \u0018\u0000 N*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004:\u0002NOBG\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b¢\u0006\u0002\u0010\u0011J\u001e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00172\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0016J\u0018\u0010-\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020#H\u0016J\u001e\u0010.\u001a\u00020/2\u0006\u0010+\u001a\u00020\u00172\f\u00100\u001a\b\u0012\u0004\u0012\u00020*01H\u0016J&\u00102\u001a\u00020/2\u0006\u00103\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00172\f\u00100\u001a\b\u0012\u0004\u0012\u00020401H\u0016J*\u00105\u001a\u00020/2\u0006\u00103\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00172\u0010\u00100\u001a\f\u0012\b\b\u0000\u0012\u0004\u0018\u00018\u000001H\u0016J$\u00106\u001a\u00020/2\u0006\u0010+\u001a\u00020\u00172\u0012\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000701H\u0016J\u000e\u00108\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0003J\b\u00109\u001a\u00020*H\u0003J\u0016\u0010:\u001a\u00020*2\f\u0010;\u001a\b\u0012\u0004\u0012\u00028\u000007H\u0003J\u0016\u0010<\u001a\u00020*2\f\u0010;\u001a\b\u0012\u0004\u0012\u00028\u000007H\u0003J&\u0010=\u001a\u00020*2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00190?2\u0006\u0010+\u001a\u00020\u00172\u0006\u0010@\u001a\u00020AH\u0002J&\u0010B\u001a\u00020/2\u0006\u0010C\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u00172\f\u00100\u001a\b\u0012\u0004\u0012\u00020*01H\u0016J&\u0010D\u001a\u00020/2\u0006\u00103\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00172\f\u00100\u001a\b\u0012\u0004\u0012\u00020401H\u0016J\u0016\u0010E\u001a\u00020*2\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0016J\u0010\u0010F\u001a\u00020*2\u0006\u0010,\u001a\u00020#H\u0016J&\u0010G\u001a\u00020/2\u0006\u0010C\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u00172\f\u00100\u001a\b\u0012\u0004\u0012\u00020401H\u0016J+\u0010H\u001a\u00020/2\u0006\u0010I\u001a\u00028\u00002\u0006\u0010+\u001a\u00020\u00172\f\u00100\u001a\b\u0012\u0004\u0012\u00020*01H\u0016¢\u0006\u0002\u0010JJ,\u0010K\u001a\u00020/2\f\u0010;\u001a\b\u0012\u0004\u0012\u00028\u0000072\u0006\u0010+\u001a\u00020\u00172\f\u00100\u001a\b\u0012\u0004\u0012\u00020*01H\u0016J,\u0010L\u001a\b\u0012\u0004\u0012\u00028\u000007*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u00152\f\u0010M\u001a\b\u0012\u0004\u0012\u00028\u000007H\u0015R\u0014\u0010\u000e\u001a\u00020\u000fX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0016\u0012\u0004\u0012\u00020\u00170\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001dX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00170\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\bX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lcom/mapbox/search/record/LocalDataProviderImpl;", "R", "Lcom/mapbox/search/record/IndexableRecord;", "Lcom/mapbox/search/record/IndexableDataProvider;", "Lcom/mapbox/search/record/LocalDataProvider;", "dataProviderName", "", "priority", "", "recordsStorage", "Lcom/mapbox/search/record/RecordsStorage;", "dataProviderEngines", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/mapbox/search/record/IndexableDataProviderEngine;", "backgroundTaskExecutorService", "Ljava/util/concurrent/ExecutorService;", "maxRecordsAmount", "(Ljava/lang/String;ILcom/mapbox/search/record/RecordsStorage;Ljava/util/concurrent/CopyOnWriteArrayList;Ljava/util/concurrent/ExecutorService;I)V", "getBackgroundTaskExecutorService", "()Ljava/util/concurrent/ExecutorService;", "dataChangeListeners", "", "Lcom/mapbox/search/record/LocalDataProvider$OnDataChangedListener;", "Ljava/util/concurrent/Executor;", "dataProviderEngineLock", "", "getDataProviderName", "()Ljava/lang/String;", "dataState", "Lcom/mapbox/search/record/LocalDataProviderImpl$DataState;", "getDataState", "()Lcom/mapbox/search/record/LocalDataProviderImpl$DataState;", "setDataState", "(Lcom/mapbox/search/record/LocalDataProviderImpl$DataState;)V", "engineRegisterListeners", "Lcom/mapbox/search/record/LocalDataProvider$OnDataProviderEngineRegisterListener;", "initializingLock", "Ljava/lang/Object;", "getMaxRecordsAmount", "()I", "getPriority", "addOnDataChangedListener", "", "executor", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addOnDataProviderEngineRegisterListener", "clear", "Lcom/mapbox/search/common/AsyncOperationTask;", "callback", "Lcom/mapbox/search/common/CompletionCallback;", "contains", "id", "", "get", "getAll", "", "getLocalData", "initialRead", "notifyListeners", "records", "persistData", "postOnExecutorIfNeeded", "task", "Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;", "action", "Ljava/lang/Runnable;", "registerIndexableDataProviderEngine", "dataProviderEngine", "remove", "removeOnDataChangedListener", "removeOnDataProviderEngineRegisterListener", "unregisterIndexableDataProviderEngine", "upsert", "record", "(Lcom/mapbox/search/record/IndexableRecord;Ljava/util/concurrent/Executor;Lcom/mapbox/search/common/CompletionCallback;)Lcom/mapbox/search/common/AsyncOperationTask;", "upsertAll", "addAndTrimRecords", "newRecords", "Companion", "DataState", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class LocalDataProviderImpl<R extends IndexableRecord> implements IndexableDataProvider<R>, LocalDataProvider<R> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final ExecutorService backgroundTaskExecutorService;

    @NotNull
    private final Map<LocalDataProvider.OnDataChangedListener<R>, Executor> dataChangeListeners;

    @NotNull
    private final Object dataProviderEngineLock;

    @NotNull
    private final CopyOnWriteArrayList<IndexableDataProviderEngine> dataProviderEngines;

    @NotNull
    private final String dataProviderName;

    @Nullable
    private volatile DataState<R> dataState;

    @NotNull
    private final Map<LocalDataProvider.OnDataProviderEngineRegisterListener, Executor> engineRegisterListeners;

    @NotNull
    private final Object initializingLock;
    private final int maxRecordsAmount;
    private final int priority;

    @NotNull
    private final RecordsStorage<R> recordsStorage;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/record/LocalDataProviderImpl$Companion;", "", "()V", "defaultExecutor", "Ljava/util/concurrent/ExecutorService;", "providerName", "", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: defaultExecutor$lambda-0, reason: not valid java name */
        public static final Thread m2424defaultExecutor$lambda0(String providerName, Runnable runnable) {
            Intrinsics.j(providerName, "$providerName");
            return new Thread(runnable, Intrinsics.s("LocalDataProvider executor for ", providerName));
        }

        @NotNull
        public final ExecutorService defaultExecutor(@NotNull final String providerName) {
            Intrinsics.j(providerName, "providerName");
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.mapbox.search.record.l0
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    return LocalDataProviderImpl.Companion.m2424defaultExecutor$lambda0(providerName, runnable);
                }
            });
            Intrinsics.i(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor …viderName\")\n            }");
            return executorServiceNewSingleThreadExecutor;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b4\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002:\u0002\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mapbox/search/record/LocalDataProviderImpl$DataState;", "R", "", "()V", "Data", "Error", "Lcom/mapbox/search/record/LocalDataProviderImpl$DataState$Data;", "Lcom/mapbox/search/record/LocalDataProviderImpl$DataState$Error;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    protected static abstract class DataState<R> {

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0019\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00020\u0004¢\u0006\u0002\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00020\u0004HÆ\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00020\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00020\u0004J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/mapbox/search/record/LocalDataProviderImpl$DataState$Data;", "R", "Lcom/mapbox/search/record/LocalDataProviderImpl$DataState;", "records", "", "", "(Ljava/util/Map;)V", "getRecords", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "recordsCopy", "toString", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Data<R> extends DataState<R> {

            @NotNull
            private final Map<String, R> records;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Data(@NotNull Map<String, R> records) {
                super(null);
                Intrinsics.j(records, "records");
                this.records = records;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Data copy$default(Data data, Map map, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    map = data.records;
                }
                return data.copy(map);
            }

            @NotNull
            public final Map<String, R> component1() {
                return this.records;
            }

            @NotNull
            public final Data<R> copy(@NotNull Map<String, R> records) {
                Intrinsics.j(records, "records");
                return new Data<>(records);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Data) && Intrinsics.e(this.records, ((Data) other).records);
            }

            @NotNull
            public final Map<String, R> getRecords() {
                return this.records;
            }

            public int hashCode() {
                return this.records.hashCode();
            }

            @NotNull
            public final Map<String, R> recordsCopy() {
                Map<String, R> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap(this.records));
                Intrinsics.i(mapSynchronizedMap, "synchronizedMap(LinkedHashMap(records))");
                return mapSynchronizedMap;
            }

            @NotNull
            public String toString() {
                return "Data(records=" + this.records + ')';
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0011\u0012\n\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0002\u0010\u0006J\r\u0010\t\u001a\u00060\u0004j\u0002`\u0005HÆ\u0003J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\f\b\u0002\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/mapbox/search/record/LocalDataProviderImpl$DataState$Error;", "R", "Lcom/mapbox/search/record/LocalDataProviderImpl$DataState;", "error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Ljava/lang/Exception;)V", "getError", "()Ljava/lang/Exception;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Error<R> extends DataState<R> {

            @NotNull
            private final Exception error;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull Exception error) {
                super(null);
                Intrinsics.j(error, "error");
                this.error = error;
            }

            public static /* synthetic */ Error copy$default(Error error, Exception exc, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    exc = error.error;
                }
                return error.copy(exc);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Exception getError() {
                return this.error;
            }

            @NotNull
            public final Error<R> copy(@NotNull Exception error) {
                Intrinsics.j(error, "error");
                return new Error<>(error);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.e(this.error, ((Error) other).error);
            }

            @NotNull
            public final Exception getError() {
                return this.error;
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(error=" + this.error + ')';
            }
        }

        public /* synthetic */ DataState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private DataState() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.record.LocalDataProviderImpl$postOnExecutorIfNeeded$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u0006\u0012\u0002\b\u00030\u0004H\n"}, d2 = {"<anonymous>", "", "R", "Lcom/mapbox/search/record/IndexableRecord;", "Lcom/mapbox/search/base/task/ExtendedAsyncOperationTask;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<ExtendedAsyncOperationTask<?>, Unit> {
        final /* synthetic */ Runnable $action;
        final /* synthetic */ Executor $executor;
        final /* synthetic */ AsyncOperationTaskImpl<Object> $task;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Executor executor, AsyncOperationTaskImpl<Object> asyncOperationTaskImpl, Runnable runnable) {
            super(1);
            this.$executor = executor;
            this.$task = asyncOperationTaskImpl;
            this.$action = runnable;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
        public static final void m2425invoke$lambda0(AsyncOperationTaskImpl task, final Runnable action) {
            Intrinsics.j(task, "$task");
            Intrinsics.j(action, "$action");
            task.runIfNotCancelled(new Function1<ExtendedAsyncOperationTask<?>, Unit>() { // from class: com.mapbox.search.record.LocalDataProviderImpl$postOnExecutorIfNeeded$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ExtendedAsyncOperationTask<?>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ExtendedAsyncOperationTask<?> runIfNotCancelled) {
                    Intrinsics.j(runIfNotCancelled, "$this$runIfNotCancelled");
                    runIfNotCancelled.onComplete();
                    action.run();
                }
            });
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ExtendedAsyncOperationTask<?>) obj);
            return Unit.f48771a;
        }

        public final void invoke(@NotNull ExtendedAsyncOperationTask<?> runIfNotCancelled) {
            Intrinsics.j(runIfNotCancelled, "$this$runIfNotCancelled");
            Executor executor = this.$executor;
            final AsyncOperationTaskImpl<Object> asyncOperationTaskImpl = this.$task;
            final Runnable runnable = this.$action;
            executor.execute(new Runnable() { // from class: com.mapbox.search.record.m0
                @Override // java.lang.Runnable
                public final void run() {
                    LocalDataProviderImpl.AnonymousClass1.m2425invoke$lambda0(asyncOperationTaskImpl, runnable);
                }
            });
        }
    }

    public LocalDataProviderImpl(@NotNull String dataProviderName, int i7, @NotNull RecordsStorage<R> recordsStorage, @NotNull CopyOnWriteArrayList<IndexableDataProviderEngine> dataProviderEngines, @NotNull ExecutorService backgroundTaskExecutorService, int i8) {
        Intrinsics.j(dataProviderName, "dataProviderName");
        Intrinsics.j(recordsStorage, "recordsStorage");
        Intrinsics.j(dataProviderEngines, "dataProviderEngines");
        Intrinsics.j(backgroundTaskExecutorService, "backgroundTaskExecutorService");
        this.dataProviderName = dataProviderName;
        this.priority = i7;
        this.recordsStorage = recordsStorage;
        this.dataProviderEngines = dataProviderEngines;
        this.backgroundTaskExecutorService = backgroundTaskExecutorService;
        this.maxRecordsAmount = i8;
        this.dataChangeListeners = new ConcurrentHashMap();
        this.engineRegisterListeners = new ConcurrentHashMap();
        this.dataProviderEngineLock = new Object();
        this.initializingLock = new Object();
        if (i8 > 0) {
            initialRead();
            return;
        }
        throw new IllegalArgumentException(("Provided 'maxRecordsAmount' should be greater than 0 (provided value: " + getMaxRecordsAmount() + ')').toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addOnDataProviderEngineRegisterListener$lambda-46$lambda-45$lambda-44, reason: not valid java name */
    public static final void m2393x3a02321d(LocalDataProvider.OnDataProviderEngineRegisterListener listener, IndexableDataProviderEngine engine) {
        Intrinsics.j(listener, "$listener");
        Intrinsics.i(engine, "engine");
        listener.onEngineRegistered(engine);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: clear$lambda-43, reason: not valid java name */
    public static final void m2394clear$lambda43(LocalDataProviderImpl this$0, AsyncOperationTaskImpl task, Executor executor, final CompletionCallback callback) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(task, "$task");
        Intrinsics.j(executor, "$executor");
        Intrinsics.j(callback, "$callback");
        final DataState<R> localData = this$0.getLocalData();
        if (!(localData instanceof DataState.Data)) {
            if (localData instanceof DataState.Error) {
                this$0.postOnExecutorIfNeeded(task, executor, new Runnable() { // from class: com.mapbox.search.record.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        LocalDataProviderImpl.m2397clear$lambda43$lambda42(callback, localData);
                    }
                });
                return;
            }
            return;
        }
        try {
            Map mapRecordsCopy = ((DataState.Data) localData).recordsCopy();
            boolean z6 = !mapRecordsCopy.isEmpty();
            mapRecordsCopy.clear();
            List<? extends R> listS0 = CollectionsKt___CollectionsKt.S0(mapRecordsCopy.values());
            if (z6) {
                this$0.persistData(listS0);
                this$0.setDataState(new DataState.Data(mapRecordsCopy));
            }
            Iterator<T> it = this$0.dataProviderEngines.iterator();
            while (it.hasNext()) {
                ((IndexableDataProviderEngine) it.next()).clear();
            }
            this$0.postOnExecutorIfNeeded(task, executor, new Runnable() { // from class: com.mapbox.search.record.a0
                @Override // java.lang.Runnable
                public final void run() {
                    LocalDataProviderImpl.m2395clear$lambda43$lambda40(callback);
                }
            });
            this$0.notifyListeners(listS0);
        } catch (Exception e7) {
            this$0.postOnExecutorIfNeeded(task, executor, new Runnable() { // from class: com.mapbox.search.record.b0
                @Override // java.lang.Runnable
                public final void run() {
                    LocalDataProviderImpl.m2396clear$lambda43$lambda41(callback, e7);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: clear$lambda-43$lambda-40, reason: not valid java name */
    public static final void m2395clear$lambda43$lambda40(CompletionCallback callback) {
        Intrinsics.j(callback, "$callback");
        callback.onComplete(Unit.f48771a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: clear$lambda-43$lambda-41, reason: not valid java name */
    public static final void m2396clear$lambda43$lambda41(CompletionCallback callback, Exception e7) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(e7, "$e");
        callback.onError(e7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: clear$lambda-43$lambda-42, reason: not valid java name */
    public static final void m2397clear$lambda43$lambda42(CompletionCallback callback, DataState dataState) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(dataState, "$dataState");
        callback.onError(((DataState.Error) dataState).getError());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: contains$lambda-27, reason: not valid java name */
    public static final void m2398contains$lambda27(LocalDataProviderImpl this$0, String id, AsyncOperationTaskImpl task, Executor executor, final CompletionCallback callback) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(id, "$id");
        Intrinsics.j(task, "$task");
        Intrinsics.j(executor, "$executor");
        Intrinsics.j(callback, "$callback");
        final DataState<R> localData = this$0.getLocalData();
        if (localData instanceof DataState.Data) {
            final boolean zContainsKey = ((DataState.Data) localData).getRecords().containsKey(id);
            this$0.postOnExecutorIfNeeded(task, executor, new Runnable() { // from class: com.mapbox.search.record.p
                @Override // java.lang.Runnable
                public final void run() {
                    LocalDataProviderImpl.m2399contains$lambda27$lambda25(callback, zContainsKey);
                }
            });
        } else if (localData instanceof DataState.Error) {
            this$0.postOnExecutorIfNeeded(task, executor, new Runnable() { // from class: com.mapbox.search.record.q
                @Override // java.lang.Runnable
                public final void run() {
                    LocalDataProviderImpl.m2400contains$lambda27$lambda26(callback, localData);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: contains$lambda-27$lambda-25, reason: not valid java name */
    public static final void m2399contains$lambda27$lambda25(CompletionCallback callback, boolean z6) {
        Intrinsics.j(callback, "$callback");
        callback.onComplete(Boolean.valueOf(z6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: contains$lambda-27$lambda-26, reason: not valid java name */
    public static final void m2400contains$lambda27$lambda26(CompletionCallback callback, DataState dataState) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(dataState, "$dataState");
        callback.onError(((DataState.Error) dataState).getError());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: get$lambda-21, reason: not valid java name */
    public static final void m2401get$lambda21(LocalDataProviderImpl this$0, String id, AsyncOperationTaskImpl task, Executor executor, final CompletionCallback callback) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(id, "$id");
        Intrinsics.j(task, "$task");
        Intrinsics.j(executor, "$executor");
        Intrinsics.j(callback, "$callback");
        final DataState<R> localData = this$0.getLocalData();
        if (localData instanceof DataState.Data) {
            final IndexableRecord indexableRecord = (IndexableRecord) ((DataState.Data) localData).getRecords().get(id);
            this$0.postOnExecutorIfNeeded(task, executor, new Runnable() { // from class: com.mapbox.search.record.r
                @Override // java.lang.Runnable
                public final void run() {
                    LocalDataProviderImpl.m2402get$lambda21$lambda19(callback, indexableRecord);
                }
            });
        } else if (localData instanceof DataState.Error) {
            this$0.postOnExecutorIfNeeded(task, executor, new Runnable() { // from class: com.mapbox.search.record.c0
                @Override // java.lang.Runnable
                public final void run() {
                    LocalDataProviderImpl.m2403get$lambda21$lambda20(callback, localData);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: get$lambda-21$lambda-19, reason: not valid java name */
    public static final void m2402get$lambda21$lambda19(CompletionCallback callback, IndexableRecord indexableRecord) {
        Intrinsics.j(callback, "$callback");
        callback.onComplete(indexableRecord);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: get$lambda-21$lambda-20, reason: not valid java name */
    public static final void m2403get$lambda21$lambda20(CompletionCallback callback, DataState dataState) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(dataState, "$dataState");
        callback.onError(((DataState.Error) dataState).getError());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getAll$lambda-24, reason: not valid java name */
    public static final void m2404getAll$lambda24(LocalDataProviderImpl this$0, AsyncOperationTaskImpl task, Executor executor, final CompletionCallback callback) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(task, "$task");
        Intrinsics.j(executor, "$executor");
        Intrinsics.j(callback, "$callback");
        final DataState<R> localData = this$0.getLocalData();
        if (localData instanceof DataState.Data) {
            final List listS0 = CollectionsKt___CollectionsKt.S0(((DataState.Data) localData).getRecords().values());
            this$0.postOnExecutorIfNeeded(task, executor, new Runnable() { // from class: com.mapbox.search.record.f0
                @Override // java.lang.Runnable
                public final void run() {
                    LocalDataProviderImpl.m2405getAll$lambda24$lambda22(callback, listS0);
                }
            });
        } else if (localData instanceof DataState.Error) {
            this$0.postOnExecutorIfNeeded(task, executor, new Runnable() { // from class: com.mapbox.search.record.g0
                @Override // java.lang.Runnable
                public final void run() {
                    LocalDataProviderImpl.m2406getAll$lambda24$lambda23(callback, localData);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getAll$lambda-24$lambda-22, reason: not valid java name */
    public static final void m2405getAll$lambda24$lambda22(CompletionCallback callback, List result) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(result, "$result");
        callback.onComplete(result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getAll$lambda-24$lambda-23, reason: not valid java name */
    public static final void m2406getAll$lambda24$lambda23(CompletionCallback callback, DataState dataState) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(dataState, "$dataState");
        callback.onError(((DataState.Error) dataState).getError());
    }

    @WorkerThread
    private final DataState<R> getLocalData() {
        DataState<R> dataState;
        DataState<R> dataState2 = this.dataState;
        if (dataState2 != null) {
            return dataState2;
        }
        synchronized (this.initializingLock) {
            try {
                dataState = getDataState();
                while (dataState == null) {
                    this.initializingLock.wait();
                    dataState = getDataState();
                }
                Unit unit = Unit.f48771a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dataState;
    }

    @SuppressLint({"CheckResult"})
    private final void initialRead() {
        this.backgroundTaskExecutorService.submit(new Runnable() { // from class: com.mapbox.search.record.l
            @Override // java.lang.Runnable
            public final void run() {
                LocalDataProviderImpl.m2407initialRead$lambda3(this.f45693b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initialRead$lambda-3, reason: not valid java name */
    public static final void m2407initialRead$lambda3(LocalDataProviderImpl this$0) {
        Object obj;
        Intrinsics.j(this$0, "this$0");
        try {
            try {
                List<? extends R> listLoad = this$0.recordsStorage.load();
                Map<String, R> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
                Intrinsics.i(mapSynchronizedMap, "synchronizedMap(LinkedHashMap())");
                this$0.addAndTrimRecords(mapSynchronizedMap, listLoad);
                this$0.setDataState(new DataState.Data(mapSynchronizedMap));
                List listS0 = CollectionsKt___CollectionsKt.S0(mapSynchronizedMap.values());
                Iterator<T> it = this$0.dataProviderEngines.iterator();
                while (it.hasNext()) {
                    ((IndexableDataProviderEngine) it.next()).upsertAll(listS0);
                }
                obj = this$0.initializingLock;
                synchronized (obj) {
                    this$0.initializingLock.notifyAll();
                    Unit unit = Unit.f48771a;
                }
            } catch (Exception e7) {
                this$0.setDataState(new DataState.Error(e7));
                obj = this$0.initializingLock;
                synchronized (obj) {
                    this$0.initializingLock.notifyAll();
                    Unit unit2 = Unit.f48771a;
                }
            }
        } catch (Throwable th) {
            synchronized (this$0.initializingLock) {
                this$0.initializingLock.notifyAll();
                Unit unit3 = Unit.f48771a;
                throw th;
            }
        }
    }

    @WorkerThread
    private final void notifyListeners(final List<? extends R> records) {
        Iterator<T> it = this.dataChangeListeners.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            final LocalDataProvider.OnDataChangedListener onDataChangedListener = (LocalDataProvider.OnDataChangedListener) entry.getKey();
            ((Executor) entry.getValue()).execute(new Runnable() { // from class: com.mapbox.search.record.e0
                @Override // java.lang.Runnable
                public final void run() {
                    LocalDataProviderImpl.m2408notifyListeners$lambda6$lambda5(onDataChangedListener, records);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: notifyListeners$lambda-6$lambda-5, reason: not valid java name */
    public static final void m2408notifyListeners$lambda6$lambda5(LocalDataProvider.OnDataChangedListener listener, List records) {
        Intrinsics.j(listener, "$listener");
        Intrinsics.j(records, "$records");
        listener.onDataChanged(records);
    }

    @WorkerThread
    private final void persistData(List<? extends R> records) {
        this.recordsStorage.save(records);
    }

    private final void postOnExecutorIfNeeded(AsyncOperationTaskImpl<Object> task, Executor executor, Runnable action) {
        task.runIfNotCancelled(new AnonymousClass1(executor, task, action));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: registerIndexableDataProviderEngine$lambda-16, reason: not valid java name */
    public static final void m2409registerIndexableDataProviderEngine$lambda16(LocalDataProviderImpl this$0, final IndexableDataProviderEngine dataProviderEngine, AsyncOperationTaskImpl task, Executor executor, final CompletionCallback callback) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(dataProviderEngine, "$dataProviderEngine");
        Intrinsics.j(task, "$task");
        Intrinsics.j(executor, "$executor");
        Intrinsics.j(callback, "$callback");
        final DataState<R> localData = this$0.getLocalData();
        if (localData instanceof DataState.Data) {
            dataProviderEngine.upsertAll(((DataState.Data) localData).getRecords().values());
            synchronized (this$0.dataProviderEngineLock) {
                try {
                    this$0.dataProviderEngines.add(dataProviderEngine);
                    Iterator<T> it = this$0.engineRegisterListeners.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        final LocalDataProvider.OnDataProviderEngineRegisterListener onDataProviderEngineRegisterListener = (LocalDataProvider.OnDataProviderEngineRegisterListener) entry.getKey();
                        ((Executor) entry.getValue()).execute(new Runnable() { // from class: com.mapbox.search.record.w
                            @Override // java.lang.Runnable
                            public final void run() {
                                LocalDataProviderImpl.m2410xe7216aad(onDataProviderEngineRegisterListener, dataProviderEngine);
                            }
                        });
                    }
                    Unit unit = Unit.f48771a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this$0.postOnExecutorIfNeeded(task, executor, new Runnable() { // from class: com.mapbox.search.record.x
                @Override // java.lang.Runnable
                public final void run() {
                    LocalDataProviderImpl.m2411registerIndexableDataProviderEngine$lambda16$lambda11(callback);
                }
            });
            return;
        }
        if (localData instanceof DataState.Error) {
            synchronized (this$0.dataProviderEngineLock) {
                try {
                    Iterator<T> it2 = this$0.engineRegisterListeners.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it2.next();
                        final LocalDataProvider.OnDataProviderEngineRegisterListener onDataProviderEngineRegisterListener2 = (LocalDataProvider.OnDataProviderEngineRegisterListener) entry2.getKey();
                        ((Executor) entry2.getValue()).execute(new Runnable() { // from class: com.mapbox.search.record.y
                            @Override // java.lang.Runnable
                            public final void run() {
                                LocalDataProviderImpl.m2412x612612d9(onDataProviderEngineRegisterListener2, localData);
                            }
                        });
                    }
                    Unit unit2 = Unit.f48771a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this$0.postOnExecutorIfNeeded(task, executor, new Runnable() { // from class: com.mapbox.search.record.z
                @Override // java.lang.Runnable
                public final void run() {
                    LocalDataProviderImpl.m2413registerIndexableDataProviderEngine$lambda16$lambda15(callback, localData);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: registerIndexableDataProviderEngine$lambda-16$lambda-10$lambda-9$lambda-8, reason: not valid java name */
    public static final void m2410xe7216aad(LocalDataProvider.OnDataProviderEngineRegisterListener listener, IndexableDataProviderEngine dataProviderEngine) {
        Intrinsics.j(listener, "$listener");
        Intrinsics.j(dataProviderEngine, "$dataProviderEngine");
        listener.onEngineRegistered(dataProviderEngine);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: registerIndexableDataProviderEngine$lambda-16$lambda-11, reason: not valid java name */
    public static final void m2411registerIndexableDataProviderEngine$lambda16$lambda11(CompletionCallback callback) {
        Intrinsics.j(callback, "$callback");
        callback.onComplete(Unit.f48771a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: registerIndexableDataProviderEngine$lambda-16$lambda-14$lambda-13$lambda-12, reason: not valid java name */
    public static final void m2412x612612d9(LocalDataProvider.OnDataProviderEngineRegisterListener listener, DataState dataState) {
        Intrinsics.j(listener, "$listener");
        Intrinsics.j(dataState, "$dataState");
        listener.onEngineRegistrationError(((DataState.Error) dataState).getError());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: registerIndexableDataProviderEngine$lambda-16$lambda-15, reason: not valid java name */
    public static final void m2413registerIndexableDataProviderEngine$lambda16$lambda15(CompletionCallback callback, DataState dataState) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(dataState, "$dataState");
        callback.onError(((DataState.Error) dataState).getError());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: remove$lambda-38, reason: not valid java name */
    public static final void m2414remove$lambda38(LocalDataProviderImpl this$0, String id, AsyncOperationTaskImpl task, Executor executor, final CompletionCallback callback) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(id, "$id");
        Intrinsics.j(task, "$task");
        Intrinsics.j(executor, "$executor");
        Intrinsics.j(callback, "$callback");
        final DataState<R> localData = this$0.getLocalData();
        if (!(localData instanceof DataState.Data)) {
            if (localData instanceof DataState.Error) {
                this$0.postOnExecutorIfNeeded(task, executor, new Runnable() { // from class: com.mapbox.search.record.k0
                    @Override // java.lang.Runnable
                    public final void run() {
                        LocalDataProviderImpl.m2417remove$lambda38$lambda37(callback, localData);
                    }
                });
                return;
            }
            return;
        }
        try {
            Map mapRecordsCopy = ((DataState.Data) localData).recordsCopy();
            final boolean z6 = ((IndexableRecord) mapRecordsCopy.remove(id)) != null;
            List<? extends R> listS0 = CollectionsKt___CollectionsKt.S0(mapRecordsCopy.values());
            if (z6) {
                this$0.persistData(listS0);
                this$0.setDataState(new DataState.Data(mapRecordsCopy));
            }
            Iterator<T> it = this$0.dataProviderEngines.iterator();
            while (it.hasNext()) {
                ((IndexableDataProviderEngine) it.next()).remove(id);
            }
            this$0.postOnExecutorIfNeeded(task, executor, new Runnable() { // from class: com.mapbox.search.record.i0
                @Override // java.lang.Runnable
                public final void run() {
                    LocalDataProviderImpl.m2415remove$lambda38$lambda35(callback, z6);
                }
            });
            this$0.notifyListeners(listS0);
        } catch (Exception e7) {
            this$0.postOnExecutorIfNeeded(task, executor, new Runnable() { // from class: com.mapbox.search.record.j0
                @Override // java.lang.Runnable
                public final void run() {
                    LocalDataProviderImpl.m2416remove$lambda38$lambda36(callback, e7);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: remove$lambda-38$lambda-35, reason: not valid java name */
    public static final void m2415remove$lambda38$lambda35(CompletionCallback callback, boolean z6) {
        Intrinsics.j(callback, "$callback");
        callback.onComplete(Boolean.valueOf(z6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: remove$lambda-38$lambda-36, reason: not valid java name */
    public static final void m2416remove$lambda38$lambda36(CompletionCallback callback, Exception e7) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(e7, "$e");
        callback.onError(e7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: remove$lambda-38$lambda-37, reason: not valid java name */
    public static final void m2417remove$lambda38$lambda37(CompletionCallback callback, DataState dataState) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(dataState, "$dataState");
        callback.onError(((DataState.Error) dataState).getError());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: unregisterIndexableDataProviderEngine$lambda-18, reason: not valid java name */
    public static final void m2418unregisterIndexableDataProviderEngine$lambda18(LocalDataProviderImpl this$0, IndexableDataProviderEngine dataProviderEngine, AsyncOperationTaskImpl task, Executor executor, final CompletionCallback callback) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(dataProviderEngine, "$dataProviderEngine");
        Intrinsics.j(task, "$task");
        Intrinsics.j(executor, "$executor");
        Intrinsics.j(callback, "$callback");
        final boolean zRemove = this$0.dataProviderEngines.remove(dataProviderEngine);
        if (zRemove) {
            dataProviderEngine.clear();
        }
        this$0.postOnExecutorIfNeeded(task, executor, new Runnable() { // from class: com.mapbox.search.record.k
            @Override // java.lang.Runnable
            public final void run() {
                LocalDataProviderImpl.m2419unregisterIndexableDataProviderEngine$lambda18$lambda17(callback, zRemove);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: unregisterIndexableDataProviderEngine$lambda-18$lambda-17, reason: not valid java name */
    public static final void m2419unregisterIndexableDataProviderEngine$lambda18$lambda17(CompletionCallback callback, boolean z6) {
        Intrinsics.j(callback, "$callback");
        callback.onComplete(Boolean.valueOf(z6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: upsertAll$lambda-33, reason: not valid java name */
    public static final void m2420upsertAll$lambda33(LocalDataProviderImpl this$0, List records, AsyncOperationTaskImpl task, Executor executor, final CompletionCallback callback) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(records, "$records");
        Intrinsics.j(task, "$task");
        Intrinsics.j(executor, "$executor");
        Intrinsics.j(callback, "$callback");
        final DataState<R> localData = this$0.getLocalData();
        if (!(localData instanceof DataState.Data)) {
            if (localData instanceof DataState.Error) {
                this$0.postOnExecutorIfNeeded(task, executor, new Runnable() { // from class: com.mapbox.search.record.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        LocalDataProviderImpl.m2423upsertAll$lambda33$lambda32(callback, localData);
                    }
                });
                return;
            }
            return;
        }
        try {
            Map<String, R> mapRecordsCopy = ((DataState.Data) localData).recordsCopy();
            List<R> listAddAndTrimRecords = this$0.addAndTrimRecords(mapRecordsCopy, records);
            ArrayList arrayList = new ArrayList(kotlin.collections.g.v(listAddAndTrimRecords, 10));
            Iterator<T> it = listAddAndTrimRecords.iterator();
            while (it.hasNext()) {
                arrayList.add(((IndexableRecord) it.next()).getId());
            }
            List<? extends R> listS0 = CollectionsKt___CollectionsKt.S0(mapRecordsCopy.values());
            this$0.persistData(listS0);
            this$0.setDataState(new DataState.Data(mapRecordsCopy));
            for (IndexableDataProviderEngine indexableDataProviderEngine : this$0.dataProviderEngines) {
                indexableDataProviderEngine.upsertAll(records);
                indexableDataProviderEngine.removeAll(arrayList);
            }
            this$0.postOnExecutorIfNeeded(task, executor, new Runnable() { // from class: com.mapbox.search.record.t
                @Override // java.lang.Runnable
                public final void run() {
                    LocalDataProviderImpl.m2421upsertAll$lambda33$lambda30(callback);
                }
            });
            this$0.notifyListeners(listS0);
        } catch (Exception e7) {
            this$0.postOnExecutorIfNeeded(task, executor, new Runnable() { // from class: com.mapbox.search.record.u
                @Override // java.lang.Runnable
                public final void run() {
                    LocalDataProviderImpl.m2422upsertAll$lambda33$lambda31(callback, e7);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: upsertAll$lambda-33$lambda-30, reason: not valid java name */
    public static final void m2421upsertAll$lambda33$lambda30(CompletionCallback callback) {
        Intrinsics.j(callback, "$callback");
        callback.onComplete(Unit.f48771a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: upsertAll$lambda-33$lambda-31, reason: not valid java name */
    public static final void m2422upsertAll$lambda33$lambda31(CompletionCallback callback, Exception e7) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(e7, "$e");
        callback.onError(e7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: upsertAll$lambda-33$lambda-32, reason: not valid java name */
    public static final void m2423upsertAll$lambda33$lambda32(CompletionCallback callback, DataState dataState) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(dataState, "$dataState");
        callback.onError(((DataState.Error) dataState).getError());
    }

    @CheckResult
    @WorkerThread
    @NotNull
    protected List<R> addAndTrimRecords(@NotNull Map<String, R> map, @NotNull List<? extends R> newRecords) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(newRecords, "newRecords");
        List<? extends R> list = newRecords;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            IndexableRecord indexableRecord = (IndexableRecord) it.next();
            arrayList.add(TuplesKt.a(indexableRecord.getId(), indexableRecord));
        }
        kotlin.collections.t.p(map, arrayList);
        return kotlin.collections.f.k();
    }

    @Override // com.mapbox.search.record.LocalDataProvider
    public void addOnDataChangedListener(@NotNull LocalDataProvider.OnDataChangedListener<R> onDataChangedListener) {
        LocalDataProvider.DefaultImpls.addOnDataChangedListener(this, onDataChangedListener);
    }

    @Override // com.mapbox.search.record.LocalDataProvider
    public void addOnDataProviderEngineRegisterListener(@NotNull LocalDataProvider.OnDataProviderEngineRegisterListener onDataProviderEngineRegisterListener) {
        LocalDataProvider.DefaultImpls.addOnDataProviderEngineRegisterListener(this, onDataProviderEngineRegisterListener);
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    @NotNull
    public AsyncOperationTask clear(@NotNull CompletionCallback<Unit> completionCallback) {
        return IndexableDataProvider.DefaultImpls.clear(this, completionCallback);
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    @NotNull
    public AsyncOperationTask contains(@NotNull String str, @NotNull CompletionCallback<Boolean> completionCallback) {
        return IndexableDataProvider.DefaultImpls.contains(this, str, completionCallback);
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    @NotNull
    public AsyncOperationTask get(@NotNull String str, @NotNull CompletionCallback<? super R> completionCallback) {
        return IndexableDataProvider.DefaultImpls.get(this, str, completionCallback);
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    @NotNull
    public AsyncOperationTask getAll(@NotNull CompletionCallback<List<R>> completionCallback) {
        return IndexableDataProvider.DefaultImpls.getAll(this, completionCallback);
    }

    @NotNull
    protected final ExecutorService getBackgroundTaskExecutorService() {
        return this.backgroundTaskExecutorService;
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    @NotNull
    public String getDataProviderName() {
        return this.dataProviderName;
    }

    @Nullable
    protected final DataState<R> getDataState() {
        return this.dataState;
    }

    protected final int getMaxRecordsAmount() {
        return this.maxRecordsAmount;
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    public int getPriority() {
        return this.priority;
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    @NotNull
    public AsyncOperationTask registerIndexableDataProviderEngine(@NotNull IndexableDataProviderEngine indexableDataProviderEngine, @NotNull CompletionCallback<Unit> completionCallback) {
        return IndexableDataProvider.DefaultImpls.registerIndexableDataProviderEngine(this, indexableDataProviderEngine, completionCallback);
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    @NotNull
    public AsyncOperationTask remove(@NotNull String str, @NotNull CompletionCallback<Boolean> completionCallback) {
        return IndexableDataProvider.DefaultImpls.remove(this, str, completionCallback);
    }

    @Override // com.mapbox.search.record.LocalDataProvider
    public void removeOnDataChangedListener(@NotNull LocalDataProvider.OnDataChangedListener<R> listener) {
        Intrinsics.j(listener, "listener");
        this.dataChangeListeners.remove(listener);
    }

    @Override // com.mapbox.search.record.LocalDataProvider
    public void removeOnDataProviderEngineRegisterListener(@NotNull LocalDataProvider.OnDataProviderEngineRegisterListener listener) {
        Intrinsics.j(listener, "listener");
        synchronized (this.dataProviderEngineLock) {
            this.engineRegisterListeners.remove(listener);
        }
    }

    protected final void setDataState(@Nullable DataState<R> dataState) {
        this.dataState = dataState;
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    @NotNull
    public AsyncOperationTask unregisterIndexableDataProviderEngine(@NotNull IndexableDataProviderEngine indexableDataProviderEngine, @NotNull CompletionCallback<Boolean> completionCallback) {
        return IndexableDataProvider.DefaultImpls.unregisterIndexableDataProviderEngine(this, indexableDataProviderEngine, completionCallback);
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    @NotNull
    public AsyncOperationTask upsert(@NotNull R r6, @NotNull CompletionCallback<Unit> completionCallback) {
        return IndexableDataProvider.DefaultImpls.upsert(this, r6, completionCallback);
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    @NotNull
    public AsyncOperationTask upsertAll(@NotNull List<? extends R> list, @NotNull CompletionCallback<Unit> completionCallback) {
        return IndexableDataProvider.DefaultImpls.upsertAll(this, list, completionCallback);
    }

    @Override // com.mapbox.search.record.LocalDataProvider
    public void addOnDataChangedListener(@NotNull Executor executor, @NotNull LocalDataProvider.OnDataChangedListener<R> listener) {
        Intrinsics.j(executor, "executor");
        Intrinsics.j(listener, "listener");
        this.dataChangeListeners.put(listener, executor);
    }

    @Override // com.mapbox.search.record.LocalDataProvider
    public void addOnDataProviderEngineRegisterListener(@NotNull Executor executor, @NotNull final LocalDataProvider.OnDataProviderEngineRegisterListener listener) {
        Intrinsics.j(executor, "executor");
        Intrinsics.j(listener, "listener");
        synchronized (this.dataProviderEngineLock) {
            try {
                this.engineRegisterListeners.put(listener, executor);
                for (final IndexableDataProviderEngine indexableDataProviderEngine : this.dataProviderEngines) {
                    executor.execute(new Runnable() { // from class: com.mapbox.search.record.h0
                        @Override // java.lang.Runnable
                        public final void run() {
                            LocalDataProviderImpl.m2393x3a02321d(listener, indexableDataProviderEngine);
                        }
                    });
                }
                Unit unit = Unit.f48771a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    @NotNull
    public AsyncOperationTask clear(@NotNull final Executor executor, @NotNull final CompletionCallback<Unit> callback) {
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        final AsyncOperationTaskImpl asyncOperationTaskImpl = new AsyncOperationTaskImpl(null, 1, null);
        Future<?> futureSubmit = this.backgroundTaskExecutorService.submit(new Runnable() { // from class: com.mapbox.search.record.i
            @Override // java.lang.Runnable
            public final void run() {
                LocalDataProviderImpl.m2394clear$lambda43(this.f45676b, asyncOperationTaskImpl, executor, callback);
            }
        });
        Intrinsics.i(futureSubmit, "backgroundTaskExecutorSe…}\n            }\n        }");
        asyncOperationTaskImpl.plusAssign(futureSubmit);
        return asyncOperationTaskImpl;
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    @NotNull
    public AsyncOperationTask contains(@NotNull final String id, @NotNull final Executor executor, @NotNull final CompletionCallback<Boolean> callback) {
        Intrinsics.j(id, "id");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        final AsyncOperationTaskImpl asyncOperationTaskImpl = new AsyncOperationTaskImpl(null, 1, null);
        Future<?> futureSubmit = this.backgroundTaskExecutorService.submit(new Runnable() { // from class: com.mapbox.search.record.o
            @Override // java.lang.Runnable
            public final void run() {
                LocalDataProviderImpl.m2398contains$lambda27(this.f45706b, id, asyncOperationTaskImpl, executor, callback);
            }
        });
        Intrinsics.i(futureSubmit, "backgroundTaskExecutorSe…}\n            }\n        }");
        asyncOperationTaskImpl.plusAssign(futureSubmit);
        return asyncOperationTaskImpl;
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    @NotNull
    public AsyncOperationTask get(@NotNull final String id, @NotNull final Executor executor, @NotNull final CompletionCallback<? super R> callback) {
        Intrinsics.j(id, "id");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        final AsyncOperationTaskImpl asyncOperationTaskImpl = new AsyncOperationTaskImpl(null, 1, null);
        Future<?> futureSubmit = this.backgroundTaskExecutorService.submit(new Runnable() { // from class: com.mapbox.search.record.h
            @Override // java.lang.Runnable
            public final void run() {
                LocalDataProviderImpl.m2401get$lambda21(this.f45669b, id, asyncOperationTaskImpl, executor, callback);
            }
        });
        Intrinsics.i(futureSubmit, "backgroundTaskExecutorSe…}\n            }\n        }");
        asyncOperationTaskImpl.plusAssign(futureSubmit);
        return asyncOperationTaskImpl;
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    @NotNull
    public AsyncOperationTask getAll(@NotNull final Executor executor, @NotNull final CompletionCallback<List<R>> callback) {
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        final AsyncOperationTaskImpl asyncOperationTaskImpl = new AsyncOperationTaskImpl(null, 1, null);
        Future<?> futureSubmit = this.backgroundTaskExecutorService.submit(new Runnable() { // from class: com.mapbox.search.record.n
            @Override // java.lang.Runnable
            public final void run() {
                LocalDataProviderImpl.m2404getAll$lambda24(this.f45702b, asyncOperationTaskImpl, executor, callback);
            }
        });
        Intrinsics.i(futureSubmit, "backgroundTaskExecutorSe…}\n            }\n        }");
        asyncOperationTaskImpl.plusAssign(futureSubmit);
        return asyncOperationTaskImpl;
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    @NotNull
    public AsyncOperationTask registerIndexableDataProviderEngine(@NotNull final IndexableDataProviderEngine dataProviderEngine, @NotNull final Executor executor, @NotNull final CompletionCallback<Unit> callback) {
        Intrinsics.j(dataProviderEngine, "dataProviderEngine");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        final AsyncOperationTaskImpl asyncOperationTaskImpl = new AsyncOperationTaskImpl(null, 1, null);
        Future<?> futureSubmit = this.backgroundTaskExecutorService.submit(new Runnable() { // from class: com.mapbox.search.record.g
            @Override // java.lang.Runnable
            public final void run() {
                LocalDataProviderImpl.m2409registerIndexableDataProviderEngine$lambda16(this.f45662b, dataProviderEngine, asyncOperationTaskImpl, executor, callback);
            }
        });
        Intrinsics.i(futureSubmit, "backgroundTaskExecutorSe…}\n            }\n        }");
        asyncOperationTaskImpl.plusAssign(futureSubmit);
        return asyncOperationTaskImpl;
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    @NotNull
    public AsyncOperationTask remove(@NotNull final String id, @NotNull final Executor executor, @NotNull final CompletionCallback<Boolean> callback) {
        Intrinsics.j(id, "id");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        final AsyncOperationTaskImpl asyncOperationTaskImpl = new AsyncOperationTaskImpl(null, 1, null);
        Future<?> futureSubmit = this.backgroundTaskExecutorService.submit(new Runnable() { // from class: com.mapbox.search.record.j
            @Override // java.lang.Runnable
            public final void run() {
                LocalDataProviderImpl.m2414remove$lambda38(this.f45682b, id, asyncOperationTaskImpl, executor, callback);
            }
        });
        Intrinsics.i(futureSubmit, "backgroundTaskExecutorSe…}\n            }\n        }");
        asyncOperationTaskImpl.plusAssign(futureSubmit);
        return asyncOperationTaskImpl;
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    @NotNull
    public AsyncOperationTask unregisterIndexableDataProviderEngine(@NotNull final IndexableDataProviderEngine dataProviderEngine, @NotNull final Executor executor, @NotNull final CompletionCallback<Boolean> callback) {
        Intrinsics.j(dataProviderEngine, "dataProviderEngine");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        final AsyncOperationTaskImpl asyncOperationTaskImpl = new AsyncOperationTaskImpl(null, 1, null);
        Future<?> futureSubmit = this.backgroundTaskExecutorService.submit(new Runnable() { // from class: com.mapbox.search.record.m
            @Override // java.lang.Runnable
            public final void run() {
                LocalDataProviderImpl.m2418unregisterIndexableDataProviderEngine$lambda18(this.f45695b, dataProviderEngine, asyncOperationTaskImpl, executor, callback);
            }
        });
        Intrinsics.i(futureSubmit, "backgroundTaskExecutorSe…)\n            }\n        }");
        asyncOperationTaskImpl.plusAssign(futureSubmit);
        return asyncOperationTaskImpl;
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    @NotNull
    public AsyncOperationTask upsert(@NotNull R record, @NotNull Executor executor, @NotNull CompletionCallback<Unit> callback) {
        Intrinsics.j(record, "record");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        return upsertAll(kotlin.collections.e.e(record), executor, callback);
    }

    @Override // com.mapbox.search.record.IndexableDataProvider
    @NotNull
    public AsyncOperationTask upsertAll(@NotNull final List<? extends R> records, @NotNull final Executor executor, @NotNull final CompletionCallback<Unit> callback) {
        Intrinsics.j(records, "records");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        final AsyncOperationTaskImpl asyncOperationTaskImpl = new AsyncOperationTaskImpl(null, 1, null);
        Future<?> futureSubmit = this.backgroundTaskExecutorService.submit(new Runnable() { // from class: com.mapbox.search.record.s
            @Override // java.lang.Runnable
            public final void run() {
                LocalDataProviderImpl.m2420upsertAll$lambda33(this.f45717b, records, asyncOperationTaskImpl, executor, callback);
            }
        });
        Intrinsics.i(futureSubmit, "backgroundTaskExecutorSe…}\n            }\n        }");
        asyncOperationTaskImpl.plusAssign(futureSubmit);
        return asyncOperationTaskImpl;
    }

    public /* synthetic */ LocalDataProviderImpl(String str, int i7, RecordsStorage recordsStorage, CopyOnWriteArrayList copyOnWriteArrayList, ExecutorService executorService, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i7, recordsStorage, (i9 & 8) != 0 ? new CopyOnWriteArrayList() : copyOnWriteArrayList, (i9 & 16) != 0 ? INSTANCE.defaultExecutor(str) : executorService, (i9 & 32) != 0 ? Integer.MAX_VALUE : i8);
    }
}
