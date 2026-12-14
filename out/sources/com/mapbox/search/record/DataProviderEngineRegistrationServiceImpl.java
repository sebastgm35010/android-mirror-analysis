package com.mapbox.search.record;

import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.base.task.AsyncOperationTaskImpl;
import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.CompletionCallback;
import com.mapbox.search.internal.bindgen.SearchEngine;
import com.mapbox.search.internal.bindgen.UserRecordsLayer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0002\"#B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u001e\b\u0002\u0010\u0004\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\b\u0012\u00060\bj\u0002`\t0\u0005¢\u0006\u0002\u0010\nJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\rH\u0002J\u001c\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\n\u0010\u0015\u001a\u00060\u0016j\u0002`\u0017H\u0002J&\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u001a2\u0006\u0010\u001b\u001a\u00020\u000fH\u0002J.\u0010\u001c\u001a\u00020\u001d\"\b\b\u0000\u0010\u001e*\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u0002H\u001e0!2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u001aH\u0016R$\u0010\u0004\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\b\u0012\u00060\bj\u0002`\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/mapbox/search/record/DataProviderEngineRegistrationServiceImpl;", "Lcom/mapbox/search/record/DataProviderEngineRegistrationService;", "registryExecutor", "Ljava/util/concurrent/Executor;", "coreLayerProvider", "Lkotlin/Function2;", "", "", "Lcom/mapbox/search/internal/bindgen/UserRecordsLayer;", "Lcom/mapbox/search/base/core/CoreUserRecordsLayer;", "(Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function2;)V", "processedProvider", "", "Lcom/mapbox/search/record/IndexableDataProviderEngineImpl;", "processingProviders", "Lcom/mapbox/search/record/DataProviderEngineRegistrationServiceImpl$RegistrationProcessMetadata;", "onEngineRegistered", "", "providerName", "layer", "onEngineRegistrationError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onRegistrationTaskCancelled", "callback", "Lcom/mapbox/search/common/CompletionCallback;", "processMetadata", "register", "Lcom/mapbox/search/common/AsyncOperationTask;", "R", "Lcom/mapbox/search/record/IndexableRecord;", "dataProvider", "Lcom/mapbox/search/record/IndexableDataProvider;", "Companion", "RegistrationProcessMetadata", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DataProviderEngineRegistrationServiceImpl implements DataProviderEngineRegistrationService {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final ExecutorService DEFAULT_EXECUTOR;

    @NotNull
    private final Function2<String, Integer, UserRecordsLayer> coreLayerProvider;

    @NotNull
    private final Map<String, IndexableDataProviderEngineImpl> processedProvider;

    @NotNull
    private final Map<String, RegistrationProcessMetadata> processingProviders;

    @NotNull
    private final Executor registryExecutor;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.mapbox.search.record.DataProviderEngineRegistrationServiceImpl$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<String, Integer, UserRecordsLayer> {
        AnonymousClass1(Object obj) {
            super(2, obj, Companion.class, "createCoreLayer", "createCoreLayer(Ljava/lang/String;I)Lcom/mapbox/search/internal/bindgen/UserRecordsLayer;", 0);
        }

        @NotNull
        public final UserRecordsLayer invoke(@NotNull String p6, int i7) {
            Intrinsics.j(p6, "p0");
            return ((Companion) this.receiver).createCoreLayer(p6, i7);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((String) obj, ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0007\u001a\u00060\bj\u0002`\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/mapbox/search/record/DataProviderEngineRegistrationServiceImpl$Companion;", "", "()V", "DEFAULT_EXECUTOR", "Ljava/util/concurrent/ExecutorService;", "getDEFAULT_EXECUTOR", "()Ljava/util/concurrent/ExecutorService;", "createCoreLayer", "Lcom/mapbox/search/internal/bindgen/UserRecordsLayer;", "Lcom/mapbox/search/base/core/CoreUserRecordsLayer;", "name", "", "priority", "", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final UserRecordsLayer createCoreLayer(@NotNull String name, int priority) {
            Intrinsics.j(name, "name");
            UserRecordsLayer userRecordsLayerCreateUserLayer = SearchEngine.createUserLayer(name, priority);
            Intrinsics.i(userRecordsLayerCreateUserLayer, "createUserLayer(name, priority)");
            return userRecordsLayerCreateUserLayer;
        }

        @NotNull
        public final ExecutorService getDEFAULT_EXECUTOR() {
            return DataProviderEngineRegistrationServiceImpl.DEFAULT_EXECUTOR;
        }

        private Companion() {
        }
    }

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.mapbox.search.record.a
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return DataProviderEngineRegistrationServiceImpl.m2387DEFAULT_EXECUTOR$lambda7(runnable);
            }
        });
        Intrinsics.i(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor …stry executor\")\n        }");
        DEFAULT_EXECUTOR = executorServiceNewSingleThreadExecutor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DataProviderEngineRegistrationServiceImpl() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: DEFAULT_EXECUTOR$lambda-7, reason: not valid java name */
    public static final Thread m2387DEFAULT_EXECUTOR$lambda7(Runnable runnable) {
        return new Thread(runnable, "Global DataProviderRegistry executor");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void onEngineRegistered(String providerName, final IndexableDataProviderEngineImpl layer) {
        this.processedProvider.put(providerName, layer);
        final RegistrationProcessMetadata registrationProcessMetadataRemove = this.processingProviders.remove(providerName);
        if (registrationProcessMetadataRemove != null) {
            this.registryExecutor.execute(new Runnable() { // from class: com.mapbox.search.record.c
                @Override // java.lang.Runnable
                public final void run() {
                    DataProviderEngineRegistrationServiceImpl.m2388onEngineRegistered$lambda3(registrationProcessMetadataRemove, layer);
                }
            });
        } else {
            new IllegalStateException("No callbacks registered".toString(), null);
            LogKt.logw$default("No callbacks registered".toString(), null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onEngineRegistered$lambda-3, reason: not valid java name */
    public static final void m2388onEngineRegistered$lambda3(RegistrationProcessMetadata registrationProcessMetadata, IndexableDataProviderEngineImpl layer) {
        Intrinsics.j(layer, "$layer");
        Iterator<T> it = registrationProcessMetadata.getSubscribers().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            CompletionCallback completionCallback = (CompletionCallback) entry.getKey();
            ((AsyncOperationTaskImpl) entry.getValue()).onComplete();
            completionCallback.onComplete(layer);
        }
        registrationProcessMetadata.getSubscribers().clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void onEngineRegistrationError(String providerName, final Exception e7) {
        final RegistrationProcessMetadata registrationProcessMetadataRemove = this.processingProviders.remove(providerName);
        if (registrationProcessMetadataRemove != null) {
            this.registryExecutor.execute(new Runnable() { // from class: com.mapbox.search.record.b
                @Override // java.lang.Runnable
                public final void run() {
                    DataProviderEngineRegistrationServiceImpl.m2389onEngineRegistrationError$lambda6(registrationProcessMetadataRemove, e7);
                }
            });
        } else {
            new IllegalStateException("No callbacks registered".toString(), null);
            LogKt.logw$default("No callbacks registered".toString(), null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onEngineRegistrationError$lambda-6, reason: not valid java name */
    public static final void m2389onEngineRegistrationError$lambda6(RegistrationProcessMetadata registrationProcessMetadata, Exception e7) {
        Intrinsics.j(e7, "$e");
        Iterator<T> it = registrationProcessMetadata.getSubscribers().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            CompletionCallback completionCallback = (CompletionCallback) entry.getKey();
            ((AsyncOperationTaskImpl) entry.getValue()).onComplete();
            completionCallback.onError(e7);
        }
        registrationProcessMetadata.getSubscribers().clear();
    }

    private final synchronized void onRegistrationTaskCancelled(String providerName, CompletionCallback<IndexableDataProviderEngineImpl> callback, RegistrationProcessMetadata processMetadata) {
        processMetadata.getSubscribers().remove(callback);
        if (processMetadata.getSubscribers().isEmpty()) {
            processMetadata.getProcessTask().cancel();
            this.processingProviders.remove(providerName);
        }
    }

    private static final <R extends IndexableRecord> AsyncOperationTaskImpl<Object> register$createTask(final DataProviderEngineRegistrationServiceImpl dataProviderEngineRegistrationServiceImpl, final IndexableDataProvider<R> indexableDataProvider, final CompletionCallback<IndexableDataProviderEngineImpl> completionCallback, final RegistrationProcessMetadata registrationProcessMetadata) {
        AsyncOperationTaskImpl<Object> asyncOperationTaskImpl = new AsyncOperationTaskImpl<>(null, 1, null);
        asyncOperationTaskImpl.addOnCancelledCallback(new AsyncOperationTaskImpl.OnCancelledCallback() { // from class: com.mapbox.search.record.d
            @Override // com.mapbox.search.base.task.AsyncOperationTaskImpl.OnCancelledCallback
            public final void onCancelled() {
                DataProviderEngineRegistrationServiceImpl.m2390register$createTask$lambda0(this.f45650a, indexableDataProvider, completionCallback, registrationProcessMetadata);
            }
        });
        return asyncOperationTaskImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: register$createTask$lambda-0, reason: not valid java name */
    public static final void m2390register$createTask$lambda0(DataProviderEngineRegistrationServiceImpl this$0, IndexableDataProvider dataProvider, CompletionCallback callback, RegistrationProcessMetadata processMetadata) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(dataProvider, "$dataProvider");
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(processMetadata, "$processMetadata");
        this$0.onRegistrationTaskCancelled(dataProvider.getDataProviderName(), callback, processMetadata);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mapbox.search.record.DataProviderEngineRegistrationService
    @NotNull
    public synchronized <R extends IndexableRecord> AsyncOperationTask register(@NotNull final IndexableDataProvider<R> dataProvider, @NotNull CompletionCallback<IndexableDataProviderEngineImpl> callback) {
        Intrinsics.j(dataProvider, "dataProvider");
        Intrinsics.j(callback, "callback");
        IndexableDataProviderEngineImpl indexableDataProviderEngineImpl = this.processedProvider.get(dataProvider.getDataProviderName());
        if (indexableDataProviderEngineImpl != null) {
            callback.onComplete(indexableDataProviderEngineImpl);
            return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
        }
        RegistrationProcessMetadata registrationProcessMetadata = this.processingProviders.get(dataProvider.getDataProviderName());
        if (registrationProcessMetadata != null) {
            AsyncOperationTaskImpl<Object> asyncOperationTaskImplRegister$createTask = register$createTask(this, dataProvider, callback, registrationProcessMetadata);
            registrationProcessMetadata.addSubscriber(callback, asyncOperationTaskImplRegister$createTask);
            return asyncOperationTaskImplRegister$createTask;
        }
        final IndexableDataProviderEngineImpl indexableDataProviderEngineImpl2 = new IndexableDataProviderEngineImpl((UserRecordsLayer) this.coreLayerProvider.invoke(dataProvider.getDataProviderName(), Integer.valueOf(dataProvider.getPriority())));
        RegistrationProcessMetadata registrationProcessMetadata2 = new RegistrationProcessMetadata(dataProvider.registerIndexableDataProviderEngine(indexableDataProviderEngineImpl2, this.registryExecutor, new CompletionCallback<Unit>() { // from class: com.mapbox.search.record.DataProviderEngineRegistrationServiceImpl$register$processTask$1
            @Override // com.mapbox.search.common.CompletionCallback
            public void onError(@NotNull Exception e7) {
                Intrinsics.j(e7, "e");
                this.this$0.onEngineRegistrationError(dataProvider.getDataProviderName(), e7);
            }

            @Override // com.mapbox.search.common.CompletionCallback
            public void onComplete(@NotNull Unit result) {
                Intrinsics.j(result, "result");
                this.this$0.onEngineRegistered(dataProvider.getDataProviderName(), indexableDataProviderEngineImpl2);
            }
        }), null, 2, 0 == true ? 1 : 0);
        AsyncOperationTaskImpl<Object> asyncOperationTaskImplRegister$createTask2 = register$createTask(this, dataProvider, callback, registrationProcessMetadata2);
        registrationProcessMetadata2.addSubscriber(callback, asyncOperationTaskImplRegister$createTask2);
        this.processingProviders.put(dataProvider.getDataProviderName(), registrationProcessMetadata2);
        return asyncOperationTaskImplRegister$createTask2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DataProviderEngineRegistrationServiceImpl(@NotNull Executor registryExecutor, @NotNull Function2<? super String, ? super Integer, ? extends UserRecordsLayer> coreLayerProvider) {
        Intrinsics.j(registryExecutor, "registryExecutor");
        Intrinsics.j(coreLayerProvider, "coreLayerProvider");
        this.registryExecutor = registryExecutor;
        this.coreLayerProvider = coreLayerProvider;
        this.processingProviders = new LinkedHashMap();
        this.processedProvider = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012 \b\u0002\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u0005¢\u0006\u0002\u0010\tJ\"\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J!\u0010\u0013\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u0005HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032 \b\u0002\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR)\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/mapbox/search/record/DataProviderEngineRegistrationServiceImpl$RegistrationProcessMetadata;", "", "processTask", "Lcom/mapbox/search/common/AsyncOperationTask;", "subscribers", "", "Lcom/mapbox/search/common/CompletionCallback;", "Lcom/mapbox/search/record/IndexableDataProviderEngineImpl;", "Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;", "(Lcom/mapbox/search/common/AsyncOperationTask;Ljava/util/Map;)V", "getProcessTask", "()Lcom/mapbox/search/common/AsyncOperationTask;", "getSubscribers", "()Ljava/util/Map;", "addSubscriber", "", "callback", "task", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final /* data */ class RegistrationProcessMetadata {

        @NotNull
        private final AsyncOperationTask processTask;

        @NotNull
        private final Map<CompletionCallback<IndexableDataProviderEngineImpl>, AsyncOperationTaskImpl<Object>> subscribers;

        public RegistrationProcessMetadata(@NotNull AsyncOperationTask processTask, @NotNull Map<CompletionCallback<IndexableDataProviderEngineImpl>, AsyncOperationTaskImpl<Object>> subscribers) {
            Intrinsics.j(processTask, "processTask");
            Intrinsics.j(subscribers, "subscribers");
            this.processTask = processTask;
            this.subscribers = subscribers;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RegistrationProcessMetadata copy$default(RegistrationProcessMetadata registrationProcessMetadata, AsyncOperationTask asyncOperationTask, Map map, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                asyncOperationTask = registrationProcessMetadata.processTask;
            }
            if ((i7 & 2) != 0) {
                map = registrationProcessMetadata.subscribers;
            }
            return registrationProcessMetadata.copy(asyncOperationTask, map);
        }

        public final void addSubscriber(@NotNull CompletionCallback<IndexableDataProviderEngineImpl> callback, @NotNull AsyncOperationTaskImpl<Object> task) {
            Intrinsics.j(callback, "callback");
            Intrinsics.j(task, "task");
            if (this.subscribers.containsKey(callback)) {
                return;
            }
            this.subscribers.put(callback, task);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AsyncOperationTask getProcessTask() {
            return this.processTask;
        }

        @NotNull
        public final Map<CompletionCallback<IndexableDataProviderEngineImpl>, AsyncOperationTaskImpl<Object>> component2() {
            return this.subscribers;
        }

        @NotNull
        public final RegistrationProcessMetadata copy(@NotNull AsyncOperationTask processTask, @NotNull Map<CompletionCallback<IndexableDataProviderEngineImpl>, AsyncOperationTaskImpl<Object>> subscribers) {
            Intrinsics.j(processTask, "processTask");
            Intrinsics.j(subscribers, "subscribers");
            return new RegistrationProcessMetadata(processTask, subscribers);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RegistrationProcessMetadata)) {
                return false;
            }
            RegistrationProcessMetadata registrationProcessMetadata = (RegistrationProcessMetadata) other;
            return Intrinsics.e(this.processTask, registrationProcessMetadata.processTask) && Intrinsics.e(this.subscribers, registrationProcessMetadata.subscribers);
        }

        @NotNull
        public final AsyncOperationTask getProcessTask() {
            return this.processTask;
        }

        @NotNull
        public final Map<CompletionCallback<IndexableDataProviderEngineImpl>, AsyncOperationTaskImpl<Object>> getSubscribers() {
            return this.subscribers;
        }

        public int hashCode() {
            return (this.processTask.hashCode() * 31) + this.subscribers.hashCode();
        }

        @NotNull
        public String toString() {
            return "RegistrationProcessMetadata(processTask=" + this.processTask + ", subscribers=" + this.subscribers + ')';
        }

        public /* synthetic */ RegistrationProcessMetadata(AsyncOperationTask asyncOperationTask, Map map, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this(asyncOperationTask, (i7 & 2) != 0 ? new LinkedHashMap() : map);
        }
    }

    public /* synthetic */ DataProviderEngineRegistrationServiceImpl(ExecutorService executorService, Function2 function2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? DEFAULT_EXECUTOR : executorService, (i7 & 2) != 0 ? new AnonymousClass1(Companion) : function2);
    }
}
