package com.mapbox.search;

import com.mapbox.navigation.core.routeoptions.RouteOptionsExKt;
import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.base.record.BaseIndexableRecord;
import com.mapbox.search.base.record.IndexableRecordResolver;
import com.mapbox.search.base.task.AsyncOperationTaskImpl;
import com.mapbox.search.base.task.ExtendedAsyncOperationTask;
import com.mapbox.search.base.utils.extension.MapKt;
import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.CompletionCallback;
import com.mapbox.search.internal.bindgen.SearchEngineInterface;
import com.mapbox.search.record.DataProviderEngineRegistrationService;
import com.mapbox.search.record.IndexableDataProvider;
import com.mapbox.search.record.IndexableDataProviderEngineImpl;
import com.mapbox.search.record.IndexableRecord;
import com.mapbox.search.record.IndexableRecordKt;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\"#B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J6\u0010\b\u001a\u00020\t\"\b\b\u0000\u0010\n*\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\n0\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016JB\u0010\u0013\u001a\u00020\t\"\b\b\u0000\u0010\n*\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\n0\r2\n\u0010\u0014\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J=\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000f2\u0018\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0012\u0004\u0012\u00020\u00120\u001bH\u0016ø\u0001\u0000J\u0016\u0010\u001e\u001a\u00020\u00122\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120 H\u0002JB\u0010!\u001a\u00020\t\"\b\b\u0000\u0010\n*\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\n0\r2\n\u0010\u0014\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lcom/mapbox/search/IndexableDataProvidersRegistryImpl;", "Lcom/mapbox/search/IndexableDataProvidersRegistry;", "Lcom/mapbox/search/base/record/IndexableRecordResolver;", "dataProviderEngineRegistrationService", "Lcom/mapbox/search/record/DataProviderEngineRegistrationService;", "(Lcom/mapbox/search/record/DataProviderEngineRegistrationService;)V", "registry", "Lcom/mapbox/search/IndexableDataProvidersRegistryImpl$Registry;", "preregister", "Lcom/mapbox/search/common/AsyncOperationTask;", "R", "Lcom/mapbox/search/record/IndexableRecord;", "dataProvider", "Lcom/mapbox/search/record/IndexableDataProvider;", "executor", "Ljava/util/concurrent/Executor;", "callback", "Lcom/mapbox/search/common/CompletionCallback;", "", "register", "searchEngine", "Lcom/mapbox/search/internal/bindgen/SearchEngineInterface;", "Lcom/mapbox/search/base/core/CoreSearchEngineInterface;", "resolve", "dataProviderName", "", "userRecordId", "Lkotlin/Function1;", "Lkotlin/Result;", "Lcom/mapbox/search/base/record/BaseIndexableRecord;", "runSynchronized", "action", "Lkotlin/Function0;", "unregister", "DataProviderContext", "Registry", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class IndexableDataProvidersRegistryImpl implements IndexableDataProvidersRegistry, IndexableRecordResolver {

    @NotNull
    private final DataProviderEngineRegistrationService dataProviderEngineRegistrationService;

    @NotNull
    private final Registry registry;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\r\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/mapbox/search/IndexableDataProvidersRegistryImpl$DataProviderContext;", "", RouteOptionsExKt.ROUTE_OPTIONS_KEY_ENGINE, "Lcom/mapbox/search/record/IndexableDataProviderEngineImpl;", com.umeng.analytics.pro.f.M, "Lcom/mapbox/search/record/IndexableDataProvider;", "(Lcom/mapbox/search/record/IndexableDataProviderEngineImpl;Lcom/mapbox/search/record/IndexableDataProvider;)V", "getEngine", "()Lcom/mapbox/search/record/IndexableDataProviderEngineImpl;", "getProvider", "()Lcom/mapbox/search/record/IndexableDataProvider;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final /* data */ class DataProviderContext {

        @NotNull
        private final IndexableDataProviderEngineImpl engine;

        @NotNull
        private final IndexableDataProvider<?> provider;

        public DataProviderContext(@NotNull IndexableDataProviderEngineImpl engine, @NotNull IndexableDataProvider<?> provider) {
            Intrinsics.j(engine, "engine");
            Intrinsics.j(provider, "provider");
            this.engine = engine;
            this.provider = provider;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DataProviderContext copy$default(DataProviderContext dataProviderContext, IndexableDataProviderEngineImpl indexableDataProviderEngineImpl, IndexableDataProvider indexableDataProvider, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                indexableDataProviderEngineImpl = dataProviderContext.engine;
            }
            if ((i7 & 2) != 0) {
                indexableDataProvider = dataProviderContext.provider;
            }
            return dataProviderContext.copy(indexableDataProviderEngineImpl, indexableDataProvider);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final IndexableDataProviderEngineImpl getEngine() {
            return this.engine;
        }

        @NotNull
        public final IndexableDataProvider<?> component2() {
            return this.provider;
        }

        @NotNull
        public final DataProviderContext copy(@NotNull IndexableDataProviderEngineImpl engine, @NotNull IndexableDataProvider<?> provider) {
            Intrinsics.j(engine, "engine");
            Intrinsics.j(provider, "provider");
            return new DataProviderContext(engine, provider);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataProviderContext)) {
                return false;
            }
            DataProviderContext dataProviderContext = (DataProviderContext) other;
            return Intrinsics.e(this.engine, dataProviderContext.engine) && Intrinsics.e(this.provider, dataProviderContext.provider);
        }

        @NotNull
        public final IndexableDataProviderEngineImpl getEngine() {
            return this.engine;
        }

        @NotNull
        public final IndexableDataProvider<?> getProvider() {
            return this.provider;
        }

        public int hashCode() {
            return (this.engine.hashCode() * 31) + this.provider.hashCode();
        }

        @NotNull
        public String toString() {
            return "DataProviderContext(engine=" + this.engine + ", provider=" + this.provider + ')';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u0005J\u001e\u0010\u000e\u001a\u00020\u000f2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u00102\n\u0010\u0011\u001a\u00060\bj\u0002`\tJ\u001e\u0010\u0012\u001a\u00020\u00132\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u00102\n\u0010\u0011\u001a\u00060\bj\u0002`\tJ\u001a\u0010\u0014\u001a\u00020\u00132\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0015\u001a\u00020\u0006J\u001e\u0010\u0016\u001a\u00020\u00132\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u00102\n\u0010\u0011\u001a\u00060\bj\u0002`\tR\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u0018\u0012\b\u0012\u00060\bj\u0002`\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u000e\u0012\f\u0012\b\u0012\u00060\bj\u0002`\t0\n0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mapbox/search/IndexableDataProvidersRegistryImpl$Registry;", "", "()V", "dataProvidersContextMap", "", "", "Lcom/mapbox/search/IndexableDataProvidersRegistryImpl$DataProviderContext;", "engineProviders", "Lcom/mapbox/search/internal/bindgen/SearchEngineInterface;", "Lcom/mapbox/search/base/core/CoreSearchEngineInterface;", "", "registeredProviders", "dataProviderContext", "dataProvider", "isProviderRegistered", "", "Lcom/mapbox/search/record/IndexableDataProvider;", "searchEngine", "register", "", "registerDataProviderContext", "context", "unregister", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final class Registry {

        @NotNull
        private final Map<SearchEngineInterface, Set<String>> engineProviders = new LinkedHashMap();

        @NotNull
        private final Map<String, Set<SearchEngineInterface>> registeredProviders = new LinkedHashMap();

        @NotNull
        private final Map<String, DataProviderContext> dataProvidersContextMap = new LinkedHashMap();

        @Nullable
        public final DataProviderContext dataProviderContext(@NotNull String dataProvider) {
            Intrinsics.j(dataProvider, "dataProvider");
            return this.dataProvidersContextMap.get(dataProvider);
        }

        public final boolean isProviderRegistered(@NotNull IndexableDataProvider<?> dataProvider, @NotNull SearchEngineInterface searchEngine) {
            Intrinsics.j(dataProvider, "dataProvider");
            Intrinsics.j(searchEngine, "searchEngine");
            Set<String> set = this.engineProviders.get(searchEngine);
            return set != null && set.contains(dataProvider.getDataProviderName());
        }

        public final void register(@NotNull IndexableDataProvider<?> dataProvider, @NotNull SearchEngineInterface searchEngine) {
            Intrinsics.j(dataProvider, "dataProvider");
            Intrinsics.j(searchEngine, "searchEngine");
            MapKt.addValue$default(this.engineProviders, searchEngine, dataProvider.getDataProviderName(), null, 4, null);
            MapKt.addValue$default(this.registeredProviders, dataProvider.getDataProviderName(), searchEngine, null, 4, null);
        }

        public final void registerDataProviderContext(@NotNull IndexableDataProvider<?> dataProvider, @NotNull DataProviderContext context) {
            Intrinsics.j(dataProvider, "dataProvider");
            Intrinsics.j(context, "context");
            DataProviderContext dataProviderContext = this.dataProvidersContextMap.get(dataProvider.getDataProviderName());
            if (!(dataProviderContext == null || Intrinsics.e(context, dataProviderContext))) {
                LogKt.logw$default("Registered data provider contexts are not the same".toString(), null, 2, null);
            }
            this.dataProvidersContextMap.put(dataProvider.getDataProviderName(), context);
        }

        public final void unregister(@NotNull IndexableDataProvider<?> dataProvider, @NotNull SearchEngineInterface searchEngine) {
            Intrinsics.j(dataProvider, "dataProvider");
            Intrinsics.j(searchEngine, "searchEngine");
            Set<String> set = this.engineProviders.get(searchEngine);
            if (set != null) {
                set.remove(dataProvider.getDataProviderName());
            }
            Set<SearchEngineInterface> set2 = this.registeredProviders.get(dataProvider.getDataProviderName());
            if (set2 == null) {
                return;
            }
            set2.remove(searchEngine);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.IndexableDataProvidersRegistryImpl$preregister$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0007\u001a\u00060\bj\u0002`\tH\u0016¨\u0006\n"}, d2 = {"com/mapbox/search/IndexableDataProvidersRegistryImpl$preregister$2", "Lcom/mapbox/search/common/CompletionCallback;", "Lcom/mapbox/search/record/IndexableDataProviderEngineImpl;", "onComplete", "", "result", "onError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class AnonymousClass2 implements CompletionCallback<IndexableDataProviderEngineImpl> {
        final /* synthetic */ CompletionCallback<Unit> $callback;
        final /* synthetic */ IndexableDataProvider<R> $dataProvider;
        final /* synthetic */ Executor $executor;
        final /* synthetic */ AsyncOperationTaskImpl<Object> $task;
        final /* synthetic */ IndexableDataProvidersRegistryImpl this$0;

        AnonymousClass2(AsyncOperationTaskImpl<Object> asyncOperationTaskImpl, IndexableDataProvidersRegistryImpl indexableDataProvidersRegistryImpl, Executor executor, IndexableDataProvider<R> indexableDataProvider, CompletionCallback<Unit> completionCallback) {
            this.$task = asyncOperationTaskImpl;
            this.this$0 = indexableDataProvidersRegistryImpl;
            this.$executor = executor;
            this.$dataProvider = indexableDataProvider;
            this.$callback = completionCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onError$lambda-0, reason: not valid java name */
        public static final void m2311onError$lambda0(final AsyncOperationTaskImpl task, final CompletionCallback callback, final Exception e7) {
            Intrinsics.j(task, "$task");
            Intrinsics.j(callback, "$callback");
            Intrinsics.j(e7, "$e");
            task.runIfNotCancelled(new Function1<ExtendedAsyncOperationTask<?>, Unit>() { // from class: com.mapbox.search.IndexableDataProvidersRegistryImpl$preregister$2$onError$1$1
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
                    task.onComplete();
                    callback.onError(e7);
                }
            });
        }

        @Override // com.mapbox.search.common.CompletionCallback
        public void onError(@NotNull final Exception e7) {
            Intrinsics.j(e7, "e");
            Executor executor = this.$executor;
            final AsyncOperationTaskImpl<Object> asyncOperationTaskImpl = this.$task;
            final CompletionCallback<Unit> completionCallback = this.$callback;
            executor.execute(new Runnable() { // from class: com.mapbox.search.f
                @Override // java.lang.Runnable
                public final void run() {
                    IndexableDataProvidersRegistryImpl.AnonymousClass2.m2311onError$lambda0(asyncOperationTaskImpl, completionCallback, e7);
                }
            });
        }

        @Override // com.mapbox.search.common.CompletionCallback
        public void onComplete(@NotNull IndexableDataProviderEngineImpl result) {
            Intrinsics.j(result, "result");
            AsyncOperationTaskImpl<Object> asyncOperationTaskImpl = this.$task;
            asyncOperationTaskImpl.runIfNotCancelled(new IndexableDataProvidersRegistryImpl$preregister$2$onComplete$1(this.this$0, this.$executor, this.$dataProvider, result, asyncOperationTaskImpl, this.$callback));
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.IndexableDataProvidersRegistryImpl$register$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0007\u001a\u00060\bj\u0002`\tH\u0016¨\u0006\n"}, d2 = {"com/mapbox/search/IndexableDataProvidersRegistryImpl$register$3", "Lcom/mapbox/search/common/CompletionCallback;", "Lcom/mapbox/search/record/IndexableDataProviderEngineImpl;", "onComplete", "", "result", "onError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class AnonymousClass3 implements CompletionCallback<IndexableDataProviderEngineImpl> {
        final /* synthetic */ CompletionCallback<Unit> $callback;
        final /* synthetic */ IndexableDataProvider<R> $dataProvider;
        final /* synthetic */ Executor $executor;
        final /* synthetic */ SearchEngineInterface $searchEngine;
        final /* synthetic */ AsyncOperationTaskImpl<Object> $task;
        final /* synthetic */ IndexableDataProvidersRegistryImpl this$0;

        AnonymousClass3(AsyncOperationTaskImpl<Object> asyncOperationTaskImpl, IndexableDataProvidersRegistryImpl indexableDataProvidersRegistryImpl, Executor executor, IndexableDataProvider<R> indexableDataProvider, SearchEngineInterface searchEngineInterface, CompletionCallback<Unit> completionCallback) {
            this.$task = asyncOperationTaskImpl;
            this.this$0 = indexableDataProvidersRegistryImpl;
            this.$executor = executor;
            this.$dataProvider = indexableDataProvider;
            this.$searchEngine = searchEngineInterface;
            this.$callback = completionCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onError$lambda-0, reason: not valid java name */
        public static final void m2314onError$lambda0(final AsyncOperationTaskImpl task, final CompletionCallback callback, final Exception e7) {
            Intrinsics.j(task, "$task");
            Intrinsics.j(callback, "$callback");
            Intrinsics.j(e7, "$e");
            task.runIfNotCancelled(new Function1<ExtendedAsyncOperationTask<?>, Unit>() { // from class: com.mapbox.search.IndexableDataProvidersRegistryImpl$register$3$onError$1$1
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
                    task.onComplete();
                    callback.onError(e7);
                }
            });
        }

        @Override // com.mapbox.search.common.CompletionCallback
        public void onError(@NotNull final Exception e7) {
            Intrinsics.j(e7, "e");
            Executor executor = this.$executor;
            final AsyncOperationTaskImpl<Object> asyncOperationTaskImpl = this.$task;
            final CompletionCallback<Unit> completionCallback = this.$callback;
            executor.execute(new Runnable() { // from class: com.mapbox.search.h
                @Override // java.lang.Runnable
                public final void run() {
                    IndexableDataProvidersRegistryImpl.AnonymousClass3.m2314onError$lambda0(asyncOperationTaskImpl, completionCallback, e7);
                }
            });
        }

        @Override // com.mapbox.search.common.CompletionCallback
        public void onComplete(@NotNull IndexableDataProviderEngineImpl result) {
            Intrinsics.j(result, "result");
            AsyncOperationTaskImpl<Object> asyncOperationTaskImpl = this.$task;
            asyncOperationTaskImpl.runIfNotCancelled(new IndexableDataProvidersRegistryImpl$register$3$onComplete$1(this.this$0, this.$executor, this.$dataProvider, result, this.$searchEngine, asyncOperationTaskImpl, this.$callback));
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.IndexableDataProvidersRegistryImpl$unregister$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u0006\u0012\u0002\b\u00030\u0004H\n"}, d2 = {"<anonymous>", "", "R", "Lcom/mapbox/search/record/IndexableRecord;", "Lcom/mapbox/search/base/task/ExtendedAsyncOperationTask;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C08383 extends Lambda implements Function1<ExtendedAsyncOperationTask<?>, Unit> {
        final /* synthetic */ CompletionCallback<Unit> $callback;
        final /* synthetic */ DataProviderContext $context;
        final /* synthetic */ IndexableDataProvider<R> $dataProvider;
        final /* synthetic */ Executor $executor;
        final /* synthetic */ SearchEngineInterface $searchEngine;
        final /* synthetic */ AsyncOperationTaskImpl<Object> $task;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08383(Executor executor, IndexableDataProvider<R> indexableDataProvider, SearchEngineInterface searchEngineInterface, DataProviderContext dataProviderContext, AsyncOperationTaskImpl<Object> asyncOperationTaskImpl, CompletionCallback<Unit> completionCallback) {
            super(1);
            this.$executor = executor;
            this.$dataProvider = indexableDataProvider;
            this.$searchEngine = searchEngineInterface;
            this.$context = dataProviderContext;
            this.$task = asyncOperationTaskImpl;
            this.$callback = completionCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
        public static final void m2317invoke$lambda0(AsyncOperationTaskImpl task, CompletionCallback callback) {
            Intrinsics.j(task, "$task");
            Intrinsics.j(callback, "$callback");
            task.onComplete();
            callback.onComplete(Unit.f48771a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ExtendedAsyncOperationTask<?>) obj);
            return Unit.f48771a;
        }

        public final void invoke(@NotNull ExtendedAsyncOperationTask<?> runIfNotCancelled) {
            Intrinsics.j(runIfNotCancelled, "$this$runIfNotCancelled");
            final IndexableDataProvidersRegistryImpl indexableDataProvidersRegistryImpl = IndexableDataProvidersRegistryImpl.this;
            final IndexableDataProvider<R> indexableDataProvider = this.$dataProvider;
            final SearchEngineInterface searchEngineInterface = this.$searchEngine;
            final DataProviderContext dataProviderContext = this.$context;
            indexableDataProvidersRegistryImpl.runSynchronized(new Function0<Unit>() { // from class: com.mapbox.search.IndexableDataProvidersRegistryImpl.unregister.3.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m2318invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2318invoke() {
                    indexableDataProvidersRegistryImpl.registry.unregister(indexableDataProvider, searchEngineInterface);
                    searchEngineInterface.removeUserLayer(dataProviderContext.getEngine().getCoreLayer());
                }
            });
            Executor executor = this.$executor;
            final AsyncOperationTaskImpl<Object> asyncOperationTaskImpl = this.$task;
            final CompletionCallback<Unit> completionCallback = this.$callback;
            executor.execute(new Runnable() { // from class: com.mapbox.search.j
                @Override // java.lang.Runnable
                public final void run() {
                    IndexableDataProvidersRegistryImpl.C08383.m2317invoke$lambda0(asyncOperationTaskImpl, completionCallback);
                }
            });
        }
    }

    public IndexableDataProvidersRegistryImpl(@NotNull DataProviderEngineRegistrationService dataProviderEngineRegistrationService) {
        Intrinsics.j(dataProviderEngineRegistrationService, "dataProviderEngineRegistrationService");
        this.dataProviderEngineRegistrationService = dataProviderEngineRegistrationService;
        this.registry = new Registry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: preregister$lambda-1, reason: not valid java name */
    public static final void m2306preregister$lambda1(CompletionCallback callback) {
        Intrinsics.j(callback, "$callback");
        callback.onComplete(Unit.f48771a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: register$lambda-2, reason: not valid java name */
    public static final void m2307register$lambda2(CompletionCallback callback, IndexableDataProvider dataProvider) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(dataProvider, "$dataProvider");
        callback.onError(new IllegalStateException(Intrinsics.s(dataProvider.getDataProviderName(), " has already been registered in the provided search engine")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: register$lambda-3, reason: not valid java name */
    public static final void m2308register$lambda3(CompletionCallback callback) {
        Intrinsics.j(callback, "$callback");
        callback.onComplete(Unit.f48771a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: resolve$lambda-0, reason: not valid java name */
    public static final void m2309resolve$lambda0(Function1 callback, IndexableDataProvider indexableDataProvider) {
        Intrinsics.j(callback, "$callback");
        Result.Companion companion = Result.INSTANCE;
        callback.invoke(Result.a(Result.b(ResultKt.a(new Exception(Intrinsics.s("Unable to find data provider with name: ", indexableDataProvider))))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void runSynchronized(Function0<Unit> action) {
        action.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: unregister$lambda-4, reason: not valid java name */
    public static final void m2310unregister$lambda4(CompletionCallback callback, IndexableDataProvider dataProvider) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(dataProvider, "$dataProvider");
        callback.onError(new Exception("Data provider " + dataProvider.getDataProviderName() + " is not associated with this search engine"));
    }

    @Override // com.mapbox.search.IndexableDataProvidersRegistry
    @NotNull
    public <R extends IndexableRecord> AsyncOperationTask preregister(@NotNull IndexableDataProvider<R> dataProvider, @NotNull Executor executor, @NotNull final CompletionCallback<Unit> callback) {
        Intrinsics.j(dataProvider, "dataProvider");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        if (this.registry.dataProviderContext(dataProvider.getDataProviderName()) != null) {
            executor.execute(new Runnable() { // from class: com.mapbox.search.a
                @Override // java.lang.Runnable
                public final void run() {
                    IndexableDataProvidersRegistryImpl.m2306preregister$lambda1(callback);
                }
            });
            return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
        }
        AsyncOperationTaskImpl asyncOperationTaskImpl = new AsyncOperationTaskImpl(null, 1, null);
        asyncOperationTaskImpl.plusAssign(this.dataProviderEngineRegistrationService.register(dataProvider, new AnonymousClass2(asyncOperationTaskImpl, this, executor, dataProvider, callback)));
        return asyncOperationTaskImpl;
    }

    @Override // com.mapbox.search.IndexableDataProvidersRegistry
    @NotNull
    public synchronized <R extends IndexableRecord> AsyncOperationTask register(@NotNull final IndexableDataProvider<R> dataProvider, @NotNull SearchEngineInterface searchEngine, @NotNull Executor executor, @NotNull final CompletionCallback<Unit> callback) {
        Intrinsics.j(dataProvider, "dataProvider");
        Intrinsics.j(searchEngine, "searchEngine");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        if (this.registry.isProviderRegistered(dataProvider, searchEngine)) {
            executor.execute(new Runnable() { // from class: com.mapbox.search.d
                @Override // java.lang.Runnable
                public final void run() {
                    IndexableDataProvidersRegistryImpl.m2307register$lambda2(callback, dataProvider);
                }
            });
            return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
        }
        DataProviderContext dataProviderContext = this.registry.dataProviderContext(dataProvider.getDataProviderName());
        if (dataProviderContext == null) {
            AsyncOperationTaskImpl asyncOperationTaskImpl = new AsyncOperationTaskImpl(null, 1, null);
            asyncOperationTaskImpl.plusAssign(this.dataProviderEngineRegistrationService.register(dataProvider, new AnonymousClass3(asyncOperationTaskImpl, this, executor, dataProvider, searchEngine, callback)));
            return asyncOperationTaskImpl;
        }
        this.registry.register(dataProvider, searchEngine);
        searchEngine.addUserLayer(dataProviderContext.getEngine().getCoreLayer());
        executor.execute(new Runnable() { // from class: com.mapbox.search.e
            @Override // java.lang.Runnable
            public final void run() {
                IndexableDataProvidersRegistryImpl.m2308register$lambda3(callback);
            }
        });
        return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
    }

    @Override // com.mapbox.search.base.record.IndexableRecordResolver
    @NotNull
    public synchronized AsyncOperationTask resolve(@NotNull final String dataProviderName, @NotNull final String userRecordId, @NotNull Executor executor, @NotNull final Function1<? super Result<BaseIndexableRecord>, Unit> callback) {
        Intrinsics.j(dataProviderName, "dataProviderName");
        Intrinsics.j(userRecordId, "userRecordId");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        DataProviderContext dataProviderContext = this.registry.dataProviderContext(dataProviderName);
        final IndexableDataProvider<?> provider = dataProviderContext == null ? null : dataProviderContext.getProvider();
        if (provider != null) {
            return provider.get(userRecordId, executor, new CompletionCallback<IndexableRecord>() { // from class: com.mapbox.search.IndexableDataProvidersRegistryImpl.resolve.2
                @Override // com.mapbox.search.common.CompletionCallback
                public void onError(@NotNull Exception e7) {
                    Intrinsics.j(e7, "e");
                    Function1<Result<BaseIndexableRecord>, Unit> function1 = callback;
                    Result.Companion companion = Result.INSTANCE;
                    function1.invoke(Result.a(Result.b(ResultKt.a(e7))));
                }

                @Override // com.mapbox.search.common.CompletionCallback
                public void onComplete(@Nullable IndexableRecord result) {
                    Object objB;
                    if (result == null) {
                        Result.Companion companion = Result.INSTANCE;
                        objB = Result.b(ResultKt.a(new Exception("No record with id `" + userRecordId + "` in `" + dataProviderName + "` data provider")));
                    } else {
                        Result.Companion companion2 = Result.INSTANCE;
                        objB = Result.b(IndexableRecordKt.mapToBase(result));
                    }
                    callback.invoke(Result.a(objB));
                }
            });
        }
        executor.execute(new Runnable() { // from class: com.mapbox.search.b
            @Override // java.lang.Runnable
            public final void run() {
                IndexableDataProvidersRegistryImpl.m2309resolve$lambda0(callback, provider);
            }
        });
        return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
    }

    @Override // com.mapbox.search.IndexableDataProvidersRegistry
    @NotNull
    public synchronized <R extends IndexableRecord> AsyncOperationTask unregister(@NotNull final IndexableDataProvider<R> dataProvider, @NotNull SearchEngineInterface searchEngine, @NotNull Executor executor, @NotNull final CompletionCallback<Unit> callback) {
        Intrinsics.j(dataProvider, "dataProvider");
        Intrinsics.j(searchEngine, "searchEngine");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        if (!this.registry.isProviderRegistered(dataProvider, searchEngine)) {
            executor.execute(new Runnable() { // from class: com.mapbox.search.c
                @Override // java.lang.Runnable
                public final void run() {
                    IndexableDataProvidersRegistryImpl.m2310unregister$lambda4(callback, dataProvider);
                }
            });
            return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
        }
        DataProviderContext dataProviderContext = this.registry.dataProviderContext(dataProvider.getDataProviderName());
        if (!(dataProviderContext != null)) {
            LogKt.logw$default(Intrinsics.s("Null context for registered data provider. Data provider: ", dataProvider.getDataProviderName()).toString(), null, 2, null);
        }
        if (dataProviderContext == null) {
            return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
        }
        AsyncOperationTaskImpl asyncOperationTaskImpl = new AsyncOperationTaskImpl(null, 1, null);
        asyncOperationTaskImpl.runIfNotCancelled(new C08383(executor, dataProvider, searchEngine, dataProviderContext, asyncOperationTaskImpl, callback));
        return asyncOperationTaskImpl;
    }
}
