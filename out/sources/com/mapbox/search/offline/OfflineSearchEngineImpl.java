package com.mapbox.search.offline;

import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.BaseSearchSdkInitializerImpl;
import com.mapbox.search.base.SearchRequestContextProvider;
import com.mapbox.search.base.engine.BaseSearchEngine;
import com.mapbox.search.base.engine.OneStepRequestCallbackWrapper;
import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.base.result.SearchResultFactory;
import com.mapbox.search.base.task.AsyncOperationTaskImpl;
import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.internal.bindgen.ApiType;
import com.mapbox.search.internal.bindgen.OfflineIndexError;
import com.mapbox.search.internal.bindgen.OfflineIndexObserver;
import com.mapbox.search.internal.bindgen.SearchEngineInterface;
import com.mapbox.search.internal.bindgen.UserActivityReporterInterface;
import com.mapbox.search.internal.bindgen.VoidCallback;
import com.mapbox.search.result.SearchAddress;
import com.mapbox.turf.TurfMeasurement;
import com.mapbox.turf.TurfMisc;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\b\u0000\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0002EFB;\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0013H\u0016J\u0018\u0010$\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u001aH\u0016J\u001a\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\b\b\u0002\u0010)\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0013H\u0016J\u0010\u0010,\u001a\u00020!2\u0006\u0010%\u001a\u00020\u001aH\u0016J \u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u000201H\u0016J \u00102\u001a\u00020.2\u0006\u00103\u001a\u0002042\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u000205H\u0016J(\u00106\u001a\u00020.2\u0006\u00107\u001a\u0002082\u0006\u00103\u001a\u0002092\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u000205H\u0016J0\u0010:\u001a\u00020.2\u0006\u0010;\u001a\u0002082\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020*2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u000205H\u0016J6\u0010?\u001a\u00020.2\u0006\u00107\u001a\u0002082\u0006\u0010<\u001a\u00020=2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020=0A2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u000205H\u0016J\u001c\u0010B\u001a\u00020!2\b\u0010C\u001a\u0004\u0018\u0001082\b\u0010D\u001a\u0004\u0018\u000108H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u001a\u0012\b\u0012\u00060\u001bj\u0002`\u001c0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006G"}, d2 = {"Lcom/mapbox/search/offline/OfflineSearchEngineImpl;", "Lcom/mapbox/search/base/engine/BaseSearchEngine;", "Lcom/mapbox/search/offline/OfflineSearchEngine;", "settings", "Lcom/mapbox/search/offline/OfflineSearchEngineSettings;", "coreEngine", "Lcom/mapbox/search/internal/bindgen/SearchEngineInterface;", "Lcom/mapbox/search/base/core/CoreSearchEngineInterface;", "activityReporter", "Lcom/mapbox/search/internal/bindgen/UserActivityReporterInterface;", "requestContextProvider", "Lcom/mapbox/search/base/SearchRequestContextProvider;", "searchResultFactory", "Lcom/mapbox/search/base/result/SearchResultFactory;", "engineExecutorService", "Ljava/util/concurrent/ExecutorService;", "(Lcom/mapbox/search/offline/OfflineSearchEngineSettings;Lcom/mapbox/search/internal/bindgen/SearchEngineInterface;Lcom/mapbox/search/internal/bindgen/UserActivityReporterInterface;Lcom/mapbox/search/base/SearchRequestContextProvider;Lcom/mapbox/search/base/result/SearchResultFactory;Ljava/util/concurrent/ExecutorService;)V", "engineReadyCallbacks", "", "Lcom/mapbox/search/offline/OfflineSearchEngine$EngineReadyCallback;", "Ljava/util/concurrent/Executor;", "initializationLock", "", "isEngineReady", "", "onIndexChangeListeners", "Lcom/mapbox/search/offline/OfflineSearchEngine$OnIndexChangeListener;", "Lcom/mapbox/search/internal/bindgen/OfflineIndexObserver;", "Lcom/mapbox/search/base/core/CoreOfflineIndexObserver;", "onIndexChangeListenersLock", "getSettings", "()Lcom/mapbox/search/offline/OfflineSearchEngineSettings;", "addEngineReadyCallback", "", "executor", "callback", "addOnIndexChangeListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "bufferBoundingBox", "", "coords", "percentage", "", "removeEngineReadyCallback", "removeOnIndexChangeListener", "retrieve", "Lcom/mapbox/search/common/AsyncOperationTask;", "feature", "Lcom/mapbox/geojson/Feature;", "Lcom/mapbox/search/offline/OfflineSearchResultCallback;", "reverseGeocoding", "options", "Lcom/mapbox/search/offline/OfflineReverseGeoOptions;", "Lcom/mapbox/search/offline/OfflineSearchCallback;", "search", SearchIntents.EXTRA_QUERY, "", "Lcom/mapbox/search/offline/OfflineSearchOptions;", "searchAddressesNearby", V6FeatureType.STREET, "proximity", "Lcom/mapbox/geojson/Point;", "radiusMeters", "searchAlongRoute", PlaceTypes.ROUTE, "", "selectTileset", "dataset", WiseOpenHianalyticsData.UNION_VERSION, "Companion", "OnIndexChangeListenerAdapter", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OfflineSearchEngineImpl extends BaseSearchEngine implements OfflineSearchEngine {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final ExecutorService DEFAULT_EXECUTOR;

    @NotNull
    private final UserActivityReporterInterface activityReporter;

    @NotNull
    private final SearchEngineInterface coreEngine;

    @NotNull
    private final ExecutorService engineExecutorService;

    @NotNull
    private final Map<OfflineSearchEngine.EngineReadyCallback, Executor> engineReadyCallbacks;

    @NotNull
    private final Object initializationLock;
    private volatile boolean isEngineReady;

    @NotNull
    private final Map<OfflineSearchEngine.OnIndexChangeListener, OfflineIndexObserver> onIndexChangeListeners;

    @NotNull
    private final Object onIndexChangeListenersLock;

    @NotNull
    private final SearchRequestContextProvider requestContextProvider;

    @NotNull
    private final SearchResultFactory searchResultFactory;

    @NotNull
    private final OfflineSearchEngineSettings settings;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/offline/OfflineSearchEngineImpl$Companion;", "", "()V", "DEFAULT_EXECUTOR", "Ljava/util/concurrent/ExecutorService;", "getDEFAULT_EXECUTOR", "()Ljava/util/concurrent/ExecutorService;", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ExecutorService getDEFAULT_EXECUTOR() {
            return OfflineSearchEngineImpl.DEFAULT_EXECUTOR;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\rH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mapbox/search/offline/OfflineSearchEngineImpl$OnIndexChangeListenerAdapter;", "Lcom/mapbox/search/internal/bindgen/OfflineIndexObserver;", "Lcom/mapbox/search/base/core/CoreOfflineIndexObserver;", "executor", "Ljava/util/concurrent/Executor;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/search/offline/OfflineSearchEngine$OnIndexChangeListener;", "(Ljava/util/concurrent/Executor;Lcom/mapbox/search/offline/OfflineSearchEngine$OnIndexChangeListener;)V", "onError", "", "e", "Lcom/mapbox/search/internal/bindgen/OfflineIndexError;", "onIndexChanged", "Lcom/mapbox/search/internal/bindgen/OfflineIndexChangeEvent;", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final class OnIndexChangeListenerAdapter implements OfflineIndexObserver {

        @NotNull
        private final Executor executor;

        @NotNull
        private final OfflineSearchEngine.OnIndexChangeListener listener;

        public OnIndexChangeListenerAdapter(@NotNull Executor executor, @NotNull OfflineSearchEngine.OnIndexChangeListener listener) {
            Intrinsics.j(executor, "executor");
            Intrinsics.j(listener, "listener");
            this.executor = executor;
            this.listener = listener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onError$lambda-1, reason: not valid java name */
        public static final void m2385onError$lambda1(OnIndexChangeListenerAdapter this$0, OfflineIndexError e7) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(e7, "$e");
            this$0.listener.onError(OfflineIndexErrorEventKt.mapToPlatformType(e7));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onIndexChanged$lambda-0, reason: not valid java name */
        public static final void m2386onIndexChanged$lambda0(OnIndexChangeListenerAdapter this$0, com.mapbox.search.internal.bindgen.OfflineIndexChangeEvent e7) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(e7, "$e");
            this$0.listener.onIndexChange(OfflineIndexChangeEventKt.mapToPlatformType(e7));
        }

        @Override // com.mapbox.search.internal.bindgen.OfflineIndexObserver
        public void onError(@NotNull final OfflineIndexError e7) {
            Intrinsics.j(e7, "e");
            this.executor.execute(new Runnable() { // from class: com.mapbox.search.offline.h
                @Override // java.lang.Runnable
                public final void run() {
                    OfflineSearchEngineImpl.OnIndexChangeListenerAdapter.m2385onError$lambda1(this.f45635b, e7);
                }
            });
        }

        @Override // com.mapbox.search.internal.bindgen.OfflineIndexObserver
        public void onIndexChanged(@NotNull final com.mapbox.search.internal.bindgen.OfflineIndexChangeEvent e7) {
            Intrinsics.j(e7, "e");
            this.executor.execute(new Runnable() { // from class: com.mapbox.search.offline.g
                @Override // java.lang.Runnable
                public final void run() {
                    OfflineSearchEngineImpl.OnIndexChangeListenerAdapter.m2386onIndexChanged$lambda0(this.f45633b, e7);
                }
            });
        }
    }

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.mapbox.search.offline.e
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return OfflineSearchEngineImpl.m2379DEFAULT_EXECUTOR$lambda12(runnable);
            }
        });
        Intrinsics.i(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor …gine executor\")\n        }");
        DEFAULT_EXECUTOR = executorServiceNewSingleThreadExecutor;
    }

    public /* synthetic */ OfflineSearchEngineImpl(OfflineSearchEngineSettings offlineSearchEngineSettings, SearchEngineInterface searchEngineInterface, UserActivityReporterInterface userActivityReporterInterface, SearchRequestContextProvider searchRequestContextProvider, SearchResultFactory searchResultFactory, ExecutorService executorService, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(offlineSearchEngineSettings, searchEngineInterface, userActivityReporterInterface, searchRequestContextProvider, searchResultFactory, (i7 & 32) != 0 ? DEFAULT_EXECUTOR : executorService);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: DEFAULT_EXECUTOR$lambda-12, reason: not valid java name */
    public static final Thread m2379DEFAULT_EXECUTOR$lambda12(Runnable runnable) {
        return new Thread(runnable, "OfflineSearchEngine executor");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-3, reason: not valid java name */
    public static final void m2380_init_$lambda3(OfflineSearchEngineImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        synchronized (this$0.initializationLock) {
            try {
                this$0.isEngineReady = true;
                for (Map.Entry<OfflineSearchEngine.EngineReadyCallback, Executor> entry : this$0.engineReadyCallbacks.entrySet()) {
                    final OfflineSearchEngine.EngineReadyCallback key = entry.getKey();
                    entry.getValue().execute(new Runnable() { // from class: com.mapbox.search.offline.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            OfflineSearchEngineImpl.m2382lambda3$lambda2$lambda1$lambda0(key);
                        }
                    });
                }
                this$0.engineReadyCallbacks.clear();
                Unit unit = Unit.f48771a;
            } catch (Throwable th) {
                throw th;
            }
        }
        LogKt.logd$default("setTileStore done", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addEngineReadyCallback$lambda-7$lambda-6, reason: not valid java name */
    public static final void m2381addEngineReadyCallback$lambda7$lambda6(OfflineSearchEngine.EngineReadyCallback callback) {
        Intrinsics.j(callback, "$callback");
        callback.onEngineReady();
    }

    private final double[] bufferBoundingBox(double[] coords, double percentage) {
        double d7 = coords[0];
        double d8 = coords[1];
        double d9 = coords[2];
        double d10 = coords[3];
        double d11 = 100;
        double d12 = ((d10 - d8) * percentage) / d11;
        double d13 = ((d9 - d7) * percentage) / d11;
        return new double[]{d7 - d13, d8 - d12, d9 + d13, d10 + d12};
    }

    static /* synthetic */ double[] bufferBoundingBox$default(OfflineSearchEngineImpl offlineSearchEngineImpl, double[] dArr, double d7, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            d7 = 5.0d;
        }
        return offlineSearchEngineImpl.bufferBoundingBox(dArr, d7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lambda-3$lambda-2$lambda-1$lambda-0, reason: not valid java name */
    public static final void m2382lambda3$lambda2$lambda1$lambda0(OfflineSearchEngine.EngineReadyCallback callback) {
        Intrinsics.j(callback, "$callback");
        callback.onEngineReady();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: searchAddressesNearby$lambda-4, reason: not valid java name */
    public static final void m2383searchAddressesNearby$lambda4(OfflineSearchCallback callback, double d7) {
        Intrinsics.j(callback, "$callback");
        callback.onError(new IllegalArgumentException(Intrinsics.s("Negative or zero radius: ", Double.valueOf(d7))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: searchAddressesNearby$lambda-5, reason: not valid java name */
    public static final void m2384searchAddressesNearby$lambda5(OfflineSearchCallback callback, double d7, double d8) {
        Intrinsics.j(callback, "$callback");
        callback.onError(new IllegalArgumentException("Invalid proximity(lon=" + d7 + ",lat=" + d8 + ')'));
    }

    @Override // com.mapbox.search.offline.OfflineSearchEngine
    public void addEngineReadyCallback(@NotNull OfflineSearchEngine.EngineReadyCallback engineReadyCallback) {
        OfflineSearchEngine.DefaultImpls.addEngineReadyCallback(this, engineReadyCallback);
    }

    @Override // com.mapbox.search.offline.OfflineSearchEngine
    public void addOnIndexChangeListener(@NotNull OfflineSearchEngine.OnIndexChangeListener onIndexChangeListener) {
        OfflineSearchEngine.DefaultImpls.addOnIndexChangeListener(this, onIndexChangeListener);
    }

    @Override // com.mapbox.search.offline.OfflineSearchEngine
    @NotNull
    public OfflineSearchEngineSettings getSettings() {
        return this.settings;
    }

    @Override // com.mapbox.search.offline.OfflineSearchEngine
    public void removeEngineReadyCallback(@NotNull OfflineSearchEngine.EngineReadyCallback callback) {
        Intrinsics.j(callback, "callback");
        synchronized (this.initializationLock) {
            this.engineReadyCallbacks.remove(callback);
        }
    }

    @Override // com.mapbox.search.offline.OfflineSearchEngine
    public void removeOnIndexChangeListener(@NotNull OfflineSearchEngine.OnIndexChangeListener listener) {
        Intrinsics.j(listener, "listener");
        synchronized (this.onIndexChangeListenersLock) {
            OfflineIndexObserver offlineIndexObserver = this.onIndexChangeListeners.get(listener);
            if (offlineIndexObserver != null) {
                this.coreEngine.removeOfflineIndexObserver(offlineIndexObserver);
            }
            this.onIndexChangeListeners.remove(listener);
        }
    }

    @Override // com.mapbox.search.offline.OfflineSearchEngine
    @NotNull
    public AsyncOperationTask retrieve(@NotNull Feature feature, @NotNull OfflineSearchResultCallback offlineSearchResultCallback) {
        return OfflineSearchEngine.DefaultImpls.retrieve(this, feature, offlineSearchResultCallback);
    }

    @Override // com.mapbox.search.offline.OfflineSearchEngine
    @NotNull
    public AsyncOperationTask reverseGeocoding(@NotNull OfflineReverseGeoOptions offlineReverseGeoOptions, @NotNull OfflineSearchCallback offlineSearchCallback) {
        return OfflineSearchEngine.DefaultImpls.reverseGeocoding(this, offlineReverseGeoOptions, offlineSearchCallback);
    }

    @Override // com.mapbox.search.offline.OfflineSearchEngine
    @NotNull
    public AsyncOperationTask search(@NotNull String str, @NotNull OfflineSearchOptions offlineSearchOptions, @NotNull OfflineSearchCallback offlineSearchCallback) {
        return OfflineSearchEngine.DefaultImpls.search(this, str, offlineSearchOptions, offlineSearchCallback);
    }

    @Override // com.mapbox.search.offline.OfflineSearchEngine
    @NotNull
    public AsyncOperationTask searchAddressesNearby(@NotNull String str, @NotNull Point point, double d7, @NotNull OfflineSearchCallback offlineSearchCallback) {
        return OfflineSearchEngine.DefaultImpls.searchAddressesNearby(this, str, point, d7, offlineSearchCallback);
    }

    @Override // com.mapbox.search.offline.OfflineSearchEngine
    @NotNull
    public AsyncOperationTask searchAlongRoute(@NotNull String str, @NotNull Point point, @NotNull List<Point> list, @NotNull OfflineSearchCallback offlineSearchCallback) {
        return OfflineSearchEngine.DefaultImpls.searchAlongRoute(this, str, point, list, offlineSearchCallback);
    }

    @Override // com.mapbox.search.offline.OfflineSearchEngine
    public void selectTileset(@Nullable String dataset, @Nullable String version) {
        this.coreEngine.selectTileset(dataset, version);
    }

    @Override // com.mapbox.search.offline.OfflineSearchEngine
    public void addEngineReadyCallback(@NotNull Executor executor, @NotNull final OfflineSearchEngine.EngineReadyCallback callback) {
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        synchronized (this.initializationLock) {
            try {
                if (this.isEngineReady) {
                    executor.execute(new Runnable() { // from class: com.mapbox.search.offline.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            OfflineSearchEngineImpl.m2381addEngineReadyCallback$lambda7$lambda6(callback);
                        }
                    });
                } else {
                    this.engineReadyCallbacks.put(callback, executor);
                }
                Unit unit = Unit.f48771a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.mapbox.search.offline.OfflineSearchEngine
    public void addOnIndexChangeListener(@NotNull Executor executor, @NotNull OfflineSearchEngine.OnIndexChangeListener listener) {
        Intrinsics.j(executor, "executor");
        Intrinsics.j(listener, "listener");
        synchronized (this.onIndexChangeListenersLock) {
            if (this.onIndexChangeListeners.containsKey(listener)) {
                return;
            }
            OnIndexChangeListenerAdapter onIndexChangeListenerAdapter = new OnIndexChangeListenerAdapter(executor, listener);
            this.coreEngine.addOfflineIndexObserver(onIndexChangeListenerAdapter);
            this.onIndexChangeListeners.put(listener, onIndexChangeListenerAdapter);
            Unit unit = Unit.f48771a;
        }
    }

    @Override // com.mapbox.search.offline.OfflineSearchEngine
    @NotNull
    public AsyncOperationTask retrieve(@NotNull Feature feature, @NotNull final Executor executor, @NotNull OfflineSearchResultCallback callback) {
        final OfflineSearchOptions offlineSearchOptions;
        Intrinsics.j(feature, "feature");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        final String stringProperty = feature.getStringProperty("name");
        Geometry geometry = feature.geometry();
        if (geometry instanceof Point) {
            Point point = (Point) geometry;
            offlineSearchOptions = new OfflineSearchOptions(point, null, point, null, 10, null);
        } else {
            double[] dArrBbox = TurfMeasurement.bbox(geometry);
            Geometry geometry2 = TurfMeasurement.center(feature).geometry();
            if (geometry2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.geojson.Point");
            }
            offlineSearchOptions = new OfflineSearchOptions(null, null, (Point) geometry2, BoundingBox.fromLngLats(dArrBbox[0], dArrBbox[1], dArrBbox[2], dArrBbox[3]), 3, null);
        }
        return makeRequest(new OfflineSearchResultCallbackAdapter(feature, callback), new Function1<AsyncOperationTaskImpl<OfflineSearchResultCallbackAdapter>, Unit>() { // from class: com.mapbox.search.offline.OfflineSearchEngineImpl.retrieve.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AsyncOperationTaskImpl<OfflineSearchResultCallbackAdapter>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull AsyncOperationTaskImpl<OfflineSearchResultCallbackAdapter> request) {
                Intrinsics.j(request, "request");
                OfflineSearchEngineImpl.this.coreEngine.searchOffline(stringProperty, kotlin.collections.f.k(), OfflineSearchOptionsKt.mapToCore(offlineSearchOptions), new OneStepRequestCallbackWrapper(OfflineSearchEngineImpl.this.searchResultFactory, executor, OfflineSearchEngineImpl.this.engineExecutorService, request, OfflineSearchEngineImpl.this.requestContextProvider.provide(ApiType.SBS), true));
            }
        });
    }

    @Override // com.mapbox.search.offline.OfflineSearchEngine
    @NotNull
    public AsyncOperationTask reverseGeocoding(@NotNull final OfflineReverseGeoOptions options, @NotNull final Executor executor, @NotNull OfflineSearchCallback callback) {
        Intrinsics.j(options, "options");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        this.activityReporter.reportActivity("offline-search-engine-reverse-geocoding");
        return makeRequest(new OfflineSearchCallbackAdapter(callback), new Function1<AsyncOperationTaskImpl<OfflineSearchCallbackAdapter>, Unit>() { // from class: com.mapbox.search.offline.OfflineSearchEngineImpl.reverseGeocoding.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AsyncOperationTaskImpl<OfflineSearchCallbackAdapter>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull AsyncOperationTaskImpl<OfflineSearchCallbackAdapter> request) {
                Intrinsics.j(request, "request");
                OfflineSearchEngineImpl.this.coreEngine.reverseGeocodingOffline(OfflineReverseGeoOptionsKt.mapToCore(options), new OneStepRequestCallbackWrapper(OfflineSearchEngineImpl.this.searchResultFactory, executor, OfflineSearchEngineImpl.this.engineExecutorService, request, OfflineSearchEngineImpl.this.requestContextProvider.provide(ApiType.SBS), true));
            }
        });
    }

    @Override // com.mapbox.search.offline.OfflineSearchEngine
    @NotNull
    public AsyncOperationTask search(@NotNull final String query, @NotNull final OfflineSearchOptions options, @NotNull final Executor executor, @NotNull OfflineSearchCallback callback) {
        Intrinsics.j(query, "query");
        Intrinsics.j(options, "options");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        LogKt.logd$default("search(" + query + SearchAddress.SEPARATOR + options + ") called", null, 2, null);
        this.activityReporter.reportActivity("offline-search-engine-forward-geocoding");
        return makeRequest(new OfflineSearchCallbackAdapter(callback), new Function1<AsyncOperationTaskImpl<OfflineSearchCallbackAdapter>, Unit>() { // from class: com.mapbox.search.offline.OfflineSearchEngineImpl.search.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AsyncOperationTaskImpl<OfflineSearchCallbackAdapter>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull AsyncOperationTaskImpl<OfflineSearchCallbackAdapter> request) {
                Intrinsics.j(request, "request");
                OfflineSearchEngineImpl.this.coreEngine.searchOffline(query, kotlin.collections.f.k(), OfflineSearchOptionsKt.mapToCore(options), new OneStepRequestCallbackWrapper(OfflineSearchEngineImpl.this.searchResultFactory, executor, OfflineSearchEngineImpl.this.engineExecutorService, request, OfflineSearchEngineImpl.this.requestContextProvider.provide(ApiType.SBS), true));
            }
        });
    }

    @Override // com.mapbox.search.offline.OfflineSearchEngine
    @NotNull
    public AsyncOperationTask searchAddressesNearby(@NotNull final String street, @NotNull final Point proximity, final double radiusMeters, @NotNull final Executor executor, @NotNull final OfflineSearchCallback callback) {
        Intrinsics.j(street, "street");
        Intrinsics.j(proximity, "proximity");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        this.activityReporter.reportActivity("offline-search-engine-search-nearby-street");
        if (radiusMeters <= 0.0d) {
            executor.execute(new Runnable() { // from class: com.mapbox.search.offline.c
                @Override // java.lang.Runnable
                public final void run() {
                    OfflineSearchEngineImpl.m2383searchAddressesNearby$lambda4(callback, radiusMeters);
                }
            });
            return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
        }
        final double dLongitude = proximity.longitude();
        final double dLatitude = proximity.latitude();
        if (dLongitude > -180.0d && dLongitude < 180.0d && dLatitude > -90.0d && dLatitude < 90.0d) {
            return makeRequest(new OfflineSearchCallbackAdapter(callback), new Function1<AsyncOperationTaskImpl<OfflineSearchCallbackAdapter>, Unit>() { // from class: com.mapbox.search.offline.OfflineSearchEngineImpl.searchAddressesNearby.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((AsyncOperationTaskImpl<OfflineSearchCallbackAdapter>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull AsyncOperationTaskImpl<OfflineSearchCallbackAdapter> request) {
                    Intrinsics.j(request, "request");
                    OfflineSearchEngineImpl.this.coreEngine.getAddressesOffline(street, proximity, radiusMeters, new OneStepRequestCallbackWrapper(OfflineSearchEngineImpl.this.searchResultFactory, executor, OfflineSearchEngineImpl.this.engineExecutorService, request, OfflineSearchEngineImpl.this.requestContextProvider.provide(ApiType.SBS), true));
                }
            });
        }
        executor.execute(new Runnable() { // from class: com.mapbox.search.offline.d
            @Override // java.lang.Runnable
            public final void run() {
                OfflineSearchEngineImpl.m2384searchAddressesNearby$lambda5(callback, dLongitude, dLatitude);
            }
        });
        return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
    }

    @Override // com.mapbox.search.offline.OfflineSearchEngine
    @NotNull
    public AsyncOperationTask searchAlongRoute(@NotNull String query, @NotNull Point proximity, @NotNull List<Point> route, @NotNull Executor executor, @NotNull OfflineSearchCallback callback) {
        Intrinsics.j(query, "query");
        Intrinsics.j(proximity, "proximity");
        Intrinsics.j(route, "route");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        LineString lineStringLineSlice = TurfMisc.lineSlice(proximity, (Point) CollectionsKt___CollectionsKt.r0(route), LineString.fromLngLats(route));
        Intrinsics.i(lineStringLineSlice, "lineSlice(proximity, rou…tring.fromLngLats(route))");
        double[] dArrBbox = TurfMeasurement.bbox(lineStringLineSlice);
        Intrinsics.i(dArrBbox, "bbox(remainingRoute)");
        double[] dArrBufferBoundingBox$default = bufferBoundingBox$default(this, dArrBbox, 0.0d, 2, null);
        return search(query, new OfflineSearchOptions(proximity, null, null, BoundingBox.fromLngLats(dArrBufferBoundingBox$default[0], dArrBufferBoundingBox$default[1], dArrBufferBoundingBox$default[2], dArrBufferBoundingBox$default[3]), 6, null), executor, callback);
    }

    public OfflineSearchEngineImpl(@NotNull OfflineSearchEngineSettings settings, @NotNull SearchEngineInterface coreEngine, @NotNull UserActivityReporterInterface activityReporter, @NotNull SearchRequestContextProvider requestContextProvider, @NotNull SearchResultFactory searchResultFactory, @NotNull ExecutorService engineExecutorService) {
        Intrinsics.j(settings, "settings");
        Intrinsics.j(coreEngine, "coreEngine");
        Intrinsics.j(activityReporter, "activityReporter");
        Intrinsics.j(requestContextProvider, "requestContextProvider");
        Intrinsics.j(searchResultFactory, "searchResultFactory");
        Intrinsics.j(engineExecutorService, "engineExecutorService");
        this.settings = settings;
        this.coreEngine = coreEngine;
        this.activityReporter = activityReporter;
        this.requestContextProvider = requestContextProvider;
        this.searchResultFactory = searchResultFactory;
        this.engineExecutorService = engineExecutorService;
        this.initializationLock = new Object();
        this.engineReadyCallbacks = new LinkedHashMap();
        this.onIndexChangeListenersLock = new Object();
        this.onIndexChangeListeners = new LinkedHashMap();
        this.isEngineReady = true;
        BaseMapboxInitializer.INSTANCE.init(BaseSearchSdkInitializerImpl.class);
        coreEngine.setTileStore(getSettings().getTileStore(), new VoidCallback() { // from class: com.mapbox.search.offline.f
            @Override // com.mapbox.search.internal.bindgen.VoidCallback
            public final void run() {
                OfflineSearchEngineImpl.m2380_init_$lambda3(this.f45632a);
            }
        });
    }
}
