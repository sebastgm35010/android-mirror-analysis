package com.mapbox.search.autocomplete;

import android.app.Application;
import com.google.android.gms.actions.SearchIntents;
import com.mapbox.android.core.location.LocationEngine;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.BaseResponseInfo;
import com.mapbox.search.base.MapboxApiClient;
import com.mapbox.search.base.SearchRequestContextProvider;
import com.mapbox.search.base.core.CoreFactoryFunctionsKt;
import com.mapbox.search.base.core.UserActivityReporterKt;
import com.mapbox.search.base.location.LocationEngineAdapter;
import com.mapbox.search.base.location.WrapperLocationProvider;
import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.base.record.IndexableRecordResolver;
import com.mapbox.search.base.record.SearchHistoryService;
import com.mapbox.search.base.result.BaseSearchResult;
import com.mapbox.search.base.result.BaseSearchResultType;
import com.mapbox.search.base.result.BaseSearchSuggestion;
import com.mapbox.search.base.result.BaseSearchSuggestionType;
import com.mapbox.search.base.result.SearchResultFactory;
import com.mapbox.search.base.utils.UserAgentProvider;
import com.mapbox.search.base.utils.extension.BoundingBoxKt;
import com.mapbox.search.base.utils.extension.ExpectedKt;
import com.mapbox.search.common.Country;
import com.mapbox.search.common.SearchNavigationProfile;
import com.mapbox.search.internal.bindgen.ApiType;
import com.mapbox.search.internal.bindgen.EngineOptions;
import com.mapbox.search.internal.bindgen.LonLatBBox;
import com.mapbox.search.internal.bindgen.QueryType;
import com.mapbox.search.internal.bindgen.ReverseGeoOptions;
import com.mapbox.search.internal.bindgen.SearchEngine;
import com.mapbox.search.internal.bindgen.SearchOptions;
import com.mapbox.search.internal.bindgen.UserActivityReporterInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0001.B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ5\u0010\u000e\u001a\u0018\u0012\b\u0012\u00060\u0010j\u0002`\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0016J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00122\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0012H\u0002J7\u0010\u001b\u001a\u0018\u0012\b\u0012\u00060\u0010j\u0002`\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u000f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010 J)\u0010!\u001a\u0012\u0012\b\u0012\u00060\u0010j\u0002`\u0011\u0012\u0004\u0012\u00020\"0\u000f2\u0006\u0010#\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010$J)\u0010%\u001a\u0012\u0012\b\u0012\u00060\u0010j\u0002`\u0011\u0012\u0004\u0012\u00020&0\u000f2\u0006\u0010#\u001a\u00020\u0015H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010'JK\u0010(\u001a\u0018\u0012\b\u0012\u00060\u0010j\u0002`\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u000f2\u0006\u0010)\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010-R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006/"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteImpl;", "Lcom/mapbox/search/autocomplete/PlaceAutocomplete;", "Lcom/mapbox/search/base/MapboxApiClient;", "accessToken", "", "searchEngine", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteEngine;", "activityReporter", "Lcom/mapbox/search/internal/bindgen/UserActivityReporterInterface;", "resultFactory", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteResultFactory;", "(Ljava/lang/String;Lcom/mapbox/search/autocomplete/PlaceAutocompleteEngine;Lcom/mapbox/search/internal/bindgen/UserActivityReporterInterface;Lcom/mapbox/search/autocomplete/PlaceAutocompleteResultFactory;)V", "getAccessToken", "()Ljava/lang/String;", "createSuggestions", "Lcom/mapbox/bindgen/Expected;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion;", "rawSuggestions", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateCoreTypes", "Lcom/mapbox/search/internal/bindgen/QueryType;", "types", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteType;", "reverse", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "options", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteOptions;", "(Lcom/mapbox/geojson/Point;Lcom/mapbox/search/autocomplete/PlaceAutocompleteOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "select", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteResult;", "suggestion", "(Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectRaw", "Lcom/mapbox/search/base/result/BaseSearchResult;", "(Lcom/mapbox/search/base/result/BaseSearchSuggestion;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "suggestions", SearchIntents.EXTRA_QUERY, "region", "Lcom/mapbox/geojson/BoundingBox;", "proximity", "(Ljava/lang/String;Lcom/mapbox/geojson/BoundingBox;Lcom/mapbox/geojson/Point;Lcom/mapbox/search/autocomplete/PlaceAutocompleteOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PlaceAutocompleteImpl implements PlaceAutocomplete, MapboxApiClient {

    @NotNull
    private static final List<QueryType> ALL_TYPES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DEFAULT_ETA_TYPE = "navigation";

    @NotNull
    private static final ExecutorService DEFAULT_EXECUTOR;

    @NotNull
    private final String accessToken;

    @NotNull
    private final UserActivityReporterInterface activityReporter;

    @NotNull
    private final PlaceAutocompleteResultFactory resultFactory;

    @NotNull
    private final PlaceAutocompleteEngine searchEngine;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u0018\u0010\u0003\u001a\f\u0012\b\u0012\u00060\u0005j\u0002`\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteImpl$Companion;", "", "()V", "ALL_TYPES", "", "Lcom/mapbox/search/internal/bindgen/QueryType;", "Lcom/mapbox/search/base/core/CoreQueryType;", "DEFAULT_ETA_TYPE", "", "DEFAULT_EXECUTOR", "Ljava/util/concurrent/ExecutorService;", "create", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteImpl;", "accessToken", "app", "Landroid/app/Application;", "locationEngine", "Lcom/mapbox/android/core/location/LocationEngine;", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlaceAutocompleteImpl create(@NotNull String accessToken, @NotNull Application app, @NotNull LocationEngine locationEngine) {
            Intrinsics.j(accessToken, "accessToken");
            Intrinsics.j(app, "app");
            Intrinsics.j(locationEngine, "locationEngine");
            return new PlaceAutocompleteImpl(accessToken, new PlaceAutocompleteEngine(new SearchEngine(new EngineOptions(accessToken, null, ApiType.SBS, UserAgentProvider.INSTANCE.getUserAgent(), null), new WrapperLocationProvider(new LocationEngineAdapter(app, locationEngine, null, null, 12, null), null)), new SearchRequestContextProvider(app), SearchHistoryService.INSTANCE.getSTUB(), new SearchResultFactory(IndexableRecordResolver.INSTANCE.getEMPTY()), PlaceAutocompleteImpl.DEFAULT_EXECUTOR, null, 32, null), UserActivityReporterKt.getUserActivityReporter$default(accessToken, null, null, 6, null), null, 8, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.autocomplete.PlaceAutocompleteImpl$reverse$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.search.autocomplete.PlaceAutocompleteImpl", f = "PlaceAutocompleteImpl.kt", i = {0}, l = {83}, m = "reverse", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlaceAutocompleteImpl.this.reverse(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.autocomplete.PlaceAutocompleteImpl$select$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.search.autocomplete.PlaceAutocompleteImpl", f = "PlaceAutocompleteImpl.kt", i = {0}, l = {91}, m = "select", n = {"this"}, s = {"L$0"})
    static final class C08441 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08441(Continuation<? super C08441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlaceAutocompleteImpl.this.select(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.autocomplete.PlaceAutocompleteImpl$selectRaw$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.search.autocomplete.PlaceAutocompleteImpl", f = "PlaceAutocompleteImpl.kt", i = {0}, l = {140}, m = "selectRaw", n = {"suggestion"}, s = {"L$0"})
    static final class C08451 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08451(Continuation<? super C08451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlaceAutocompleteImpl.this.selectRaw(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.autocomplete.PlaceAutocompleteImpl$suggestions$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.search.autocomplete.PlaceAutocompleteImpl", f = "PlaceAutocompleteImpl.kt", i = {0}, l = {64, 64}, m = "suggestions", n = {"this"}, s = {"L$0"})
    static final class C08471 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08471(Continuation<? super C08471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlaceAutocompleteImpl.this.suggestions(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.autocomplete.PlaceAutocompleteImpl$suggestions$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0018\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00012\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0004\u0012\u00020\t0\u0007H\u008a@"}, d2 = {"<anonymous>", "Lcom/mapbox/bindgen/Expected;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion;", "<name for destructuring parameter 0>", "Lkotlin/Pair;", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "Lcom/mapbox/search/base/BaseResponseInfo;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.search.autocomplete.PlaceAutocompleteImpl$suggestions$2", f = "PlaceAutocompleteImpl.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
    static final class C08482 extends SuspendLambda implements Function2<Pair<? extends List<? extends BaseSearchSuggestion>, ? extends BaseResponseInfo>, Continuation<? super Expected<Exception, List<? extends PlaceAutocompleteSuggestion>>>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C08482(Continuation<? super C08482> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C08482 c08482 = PlaceAutocompleteImpl.this.new C08482(continuation);
            c08482.L$0 = obj;
            return c08482;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                List list = (List) ((Pair) this.L$0).getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
                PlaceAutocompleteImpl placeAutocompleteImpl = PlaceAutocompleteImpl.this;
                this.label = 1;
                obj = placeAutocompleteImpl.createSuggestions(list, this);
                if (obj == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return obj;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull Pair<? extends List<? extends BaseSearchSuggestion>, BaseResponseInfo> pair, @Nullable Continuation<? super Expected<Exception, List<PlaceAutocompleteSuggestion>>> continuation) {
            return ((C08482) create(pair, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    static {
        List<PlaceAutocompleteType> aLL_DECLARED_TYPES$place_autocomplete_ndk27_release = PlaceAutocompleteType.INSTANCE.getALL_DECLARED_TYPES$place_autocomplete_ndk27_release();
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(aLL_DECLARED_TYPES$place_autocomplete_ndk27_release, 10));
        Iterator<T> it = aLL_DECLARED_TYPES$place_autocomplete_ndk27_release.iterator();
        while (it.hasNext()) {
            arrayList.add(((PlaceAutocompleteType) it.next()).getCoreType());
        }
        ALL_TYPES = arrayList;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.mapbox.search.autocomplete.j
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return PlaceAutocompleteImpl.m2344DEFAULT_EXECUTOR$lambda10(runnable);
            }
        });
        Intrinsics.i(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor … executor\")\n            }");
        DEFAULT_EXECUTOR = executorServiceNewSingleThreadExecutor;
    }

    public PlaceAutocompleteImpl(@NotNull String accessToken, @NotNull PlaceAutocompleteEngine searchEngine, @NotNull UserActivityReporterInterface activityReporter, @NotNull PlaceAutocompleteResultFactory resultFactory) {
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(searchEngine, "searchEngine");
        Intrinsics.j(activityReporter, "activityReporter");
        Intrinsics.j(resultFactory, "resultFactory");
        this.accessToken = accessToken;
        this.searchEngine = searchEngine;
        this.activityReporter = activityReporter;
        this.resultFactory = resultFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: DEFAULT_EXECUTOR$lambda-10, reason: not valid java name */
    public static final Thread m2344DEFAULT_EXECUTOR$lambda10(Runnable runnable) {
        return new Thread(runnable, "Place Autocomplete executor");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object createSuggestions(List<? extends BaseSearchSuggestion> list, Continuation<? super Expected<Exception, List<PlaceAutocompleteSuggestion>>> continuation) {
        List<BaseSearchResultType> types;
        PlaceAutocompleteType placeAutocompleteTypeCreateFromBaseType;
        ArrayList arrayList = new ArrayList();
        for (BaseSearchSuggestion baseSearchSuggestion : list) {
            BaseSearchSuggestionType type = baseSearchSuggestion.getType();
            if (type instanceof BaseSearchSuggestionType.SearchResultSuggestion) {
                types = ((BaseSearchSuggestionType.SearchResultSuggestion) type).getTypes();
            } else {
                if (type instanceof BaseSearchSuggestionType.IndexableRecordItem) {
                    new IllegalStateException("Suggestion of IndexableRecordItem type returned while indexable records was not requested".toString(), null);
                    LogKt.logw$default("Suggestion of IndexableRecordItem type returned while indexable records was not requested".toString(), null, 2, null);
                } else if (!(type instanceof BaseSearchSuggestionType.Category) && !(type instanceof BaseSearchSuggestionType.Brand) && !(type instanceof BaseSearchSuggestionType.Query)) {
                    throw new NoWhenBranchMatchedException();
                }
                types = null;
            }
            if (types == null) {
                placeAutocompleteTypeCreateFromBaseType = null;
                break;
            }
            Iterator<T> it = types.iterator();
            do {
                if (!it.hasNext()) {
                    placeAutocompleteTypeCreateFromBaseType = null;
                    break;
                }
                placeAutocompleteTypeCreateFromBaseType = PlaceAutocompleteType.INSTANCE.createFromBaseType((BaseSearchResultType) it.next());
            } while (placeAutocompleteTypeCreateFromBaseType == null);
            Expected expectedCreateValue = placeAutocompleteTypeCreateFromBaseType != null ? ExpectedFactory.createValue(this.resultFactory.createPlaceAutocompleteSuggestion(placeAutocompleteTypeCreateFromBaseType, baseSearchSuggestion)) : null;
            if (expectedCreateValue != null) {
                arrayList.add(expectedCreateValue);
            }
        }
        if (!arrayList.isEmpty()) {
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (!((Expected) it2.next()).isError()) {
                    }
                }
            }
            Object error = ((Expected) CollectionsKt___CollectionsKt.g0(arrayList)).getError();
            if (error == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            Expected expectedCreateError = ExpectedFactory.createError(error);
            Intrinsics.i(expectedCreateError, "{\n            ExpectedFa…first().error))\n        }");
            return expectedCreateError;
        }
        Expected expectedCreateValue2 = ExpectedFactory.createValue(SequencesKt___SequencesKt.H(SequencesKt___SequencesKt.B(CollectionsKt___CollectionsKt.W(arrayList), new Function1<Expected<Exception, PlaceAutocompleteSuggestion>, PlaceAutocompleteSuggestion>() { // from class: com.mapbox.search.autocomplete.PlaceAutocompleteImpl.createSuggestions.3
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final PlaceAutocompleteSuggestion invoke(@NotNull Expected<Exception, PlaceAutocompleteSuggestion> it3) {
                Intrinsics.j(it3, "it");
                return it3.getValue();
            }
        })));
        Intrinsics.i(expectedCreateValue2, "{\n            suggestion…              }\n        }");
        return expectedCreateValue2;
    }

    private final List<QueryType> generateCoreTypes(List<? extends PlaceAutocompleteType> types) {
        ArrayList arrayList;
        if (types == null) {
            arrayList = null;
        } else {
            List<? extends PlaceAutocompleteType> list = types;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((PlaceAutocompleteType) it.next()).getCoreType());
            }
            arrayList = arrayList2;
        }
        return (arrayList == null || arrayList.isEmpty()) ? ALL_TYPES : arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reverse$lambda-2, reason: not valid java name */
    public static final List m2345reverse$lambda2(PlaceAutocompleteImpl this$0, Pair it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        return this$0.resultFactory.createPlaceAutocompleteSuggestions((List) it.h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object selectRaw(final BaseSearchSuggestion baseSearchSuggestion, Continuation<? super Expected<Exception, BaseSearchResult>> continuation) throws Throwable {
        C08451 c08451;
        if (continuation instanceof C08451) {
            c08451 = (C08451) continuation;
            int i7 = c08451.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c08451.label = i7 - Integer.MIN_VALUE;
            } else {
                c08451 = new C08451(continuation);
            }
        } else {
            c08451 = new C08451(continuation);
        }
        Object objSelect = c08451.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = c08451.label;
        if (i8 == 0) {
            ResultKt.b(objSelect);
            PlaceAutocompleteEngine placeAutocompleteEngine = this.searchEngine;
            c08451.L$0 = baseSearchSuggestion;
            c08451.label = 1;
            objSelect = placeAutocompleteEngine.select(baseSearchSuggestion, c08451);
            if (objSelect == objC) {
                return objC;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            baseSearchSuggestion = (BaseSearchSuggestion) c08451.L$0;
            ResultKt.b(objSelect);
        }
        return ExpectedKt.flatMap((Expected) objSelect, new Function1<PlaceAutocompleteEngine.SearchSelectionResponse, Expected<Exception, BaseSearchResult>>() { // from class: com.mapbox.search.autocomplete.PlaceAutocompleteImpl.selectRaw.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Expected<Exception, BaseSearchResult> invoke(@NotNull PlaceAutocompleteEngine.SearchSelectionResponse it) {
                Intrinsics.j(it, "it");
                if (it instanceof PlaceAutocompleteEngine.SearchSelectionResponse.Result) {
                    Expected<Exception, BaseSearchResult> expectedCreateValue = ExpectedFactory.createValue(((PlaceAutocompleteEngine.SearchSelectionResponse.Result) it).getResult());
                    Intrinsics.i(expectedCreateValue, "createValue(it.result)");
                    return expectedCreateValue;
                }
                Expected<Exception, BaseSearchResult> expectedCreateError = ExpectedFactory.createError(new Exception(Intrinsics.s("Unsupported suggestion type: ", baseSearchSuggestion)));
                Intrinsics.i(expectedCreateError, "{\n                    //…tion\"))\n                }");
                return expectedCreateError;
            }
        });
    }

    @Override // com.mapbox.search.base.MapboxApiClient
    @NotNull
    public String getAccessToken() {
        return this.accessToken;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // com.mapbox.search.autocomplete.PlaceAutocomplete
    @Nullable
    public Object reverse(@NotNull Point point, @NotNull PlaceAutocompleteOptions placeAutocompleteOptions, @NotNull Continuation<? super Expected<Exception, List<PlaceAutocompleteSuggestion>>> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ArrayList arrayList;
        final PlaceAutocompleteImpl placeAutocompleteImpl;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i7 = anonymousClass1.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i7 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objSearch = anonymousClass1.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = anonymousClass1.label;
        if (i8 == 0) {
            ResultKt.b(objSearch);
            this.activityReporter.reportActivity("place-autocomplete-reverse-geocoding");
            List<Country> countries = placeAutocompleteOptions.getCountries();
            if (countries == null) {
                arrayList = null;
            } else {
                List<Country> list = countries;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((Country) it.next()).getCode());
                }
                arrayList = arrayList2;
            }
            ReverseGeoOptions reverseGeoOptionsCreateCoreReverseGeoOptions$default = CoreFactoryFunctionsKt.createCoreReverseGeoOptions$default(point, null, arrayList, kotlin.collections.e.e(placeAutocompleteOptions.getLanguage().getCode()), Boxing.d(placeAutocompleteOptions.getLimit()), generateCoreTypes(placeAutocompleteOptions.getTypes()), 2, null);
            PlaceAutocompleteEngine placeAutocompleteEngine = this.searchEngine;
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            objSearch = placeAutocompleteEngine.search(reverseGeoOptionsCreateCoreReverseGeoOptions$default, anonymousClass1);
            if (objSearch == objC) {
                return objC;
            }
            placeAutocompleteImpl = this;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            placeAutocompleteImpl = (PlaceAutocompleteImpl) anonymousClass1.L$0;
            ResultKt.b(objSearch);
        }
        Expected expectedMapValue = ((Expected) objSearch).mapValue(new Expected.Transformer() { // from class: com.mapbox.search.autocomplete.i
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return PlaceAutocompleteImpl.m2345reverse$lambda2(this.f45565a, (Pair) obj);
            }
        });
        Intrinsics.i(expectedMapValue, "searchEngine.search(core…teSuggestions(it.first) }");
        return expectedMapValue;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.mapbox.search.autocomplete.PlaceAutocomplete
    @Nullable
    public Object select(@NotNull PlaceAutocompleteSuggestion placeAutocompleteSuggestion, @NotNull Continuation<? super Expected<Exception, PlaceAutocompleteResult>> continuation) throws Throwable {
        C08441 c08441;
        PlaceAutocompleteImpl placeAutocompleteImpl;
        if (continuation instanceof C08441) {
            c08441 = (C08441) continuation;
            int i7 = c08441.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c08441.label = i7 - Integer.MIN_VALUE;
            } else {
                c08441 = new C08441(continuation);
            }
        } else {
            c08441 = new C08441(continuation);
        }
        Object objSelectRaw = c08441.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = c08441.label;
        if (i8 == 0) {
            ResultKt.b(objSelectRaw);
            this.activityReporter.reportActivity("place-autocomplete-suggestion-select");
            PlaceAutocompleteSuggestion.Underlying underlying = placeAutocompleteSuggestion.getUnderlying();
            if (!(underlying instanceof PlaceAutocompleteSuggestion.Underlying.Suggestion)) {
                if (underlying instanceof PlaceAutocompleteSuggestion.Underlying.Result) {
                    return this.resultFactory.createPlaceAutocompleteResultOrError(((PlaceAutocompleteSuggestion.Underlying.Result) underlying).getResult());
                }
                throw new NoWhenBranchMatchedException();
            }
            BaseSearchSuggestion suggestion = ((PlaceAutocompleteSuggestion.Underlying.Suggestion) underlying).getSuggestion();
            c08441.L$0 = this;
            c08441.label = 1;
            objSelectRaw = selectRaw(suggestion, c08441);
            if (objSelectRaw == objC) {
                return objC;
            }
            placeAutocompleteImpl = this;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            placeAutocompleteImpl = (PlaceAutocompleteImpl) c08441.L$0;
            ResultKt.b(objSelectRaw);
        }
        return ExpectedKt.flatMap((Expected) objSelectRaw, new Function1<BaseSearchResult, Expected<Exception, PlaceAutocompleteResult>>() { // from class: com.mapbox.search.autocomplete.PlaceAutocompleteImpl.select.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Expected<Exception, PlaceAutocompleteResult> invoke(@NotNull BaseSearchResult it) {
                Intrinsics.j(it, "it");
                return PlaceAutocompleteImpl.this.resultFactory.createPlaceAutocompleteResultOrError(it);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.mapbox.search.autocomplete.PlaceAutocomplete
    @Nullable
    public Object suggestions(@NotNull String str, @Nullable BoundingBox boundingBox, @Nullable Point point, @NotNull PlaceAutocompleteOptions placeAutocompleteOptions, @NotNull Continuation<? super Expected<Exception, List<PlaceAutocompleteSuggestion>>> continuation) throws Throwable {
        C08471 c08471;
        ArrayList arrayList;
        PlaceAutocompleteImpl placeAutocompleteImpl;
        if (continuation instanceof C08471) {
            c08471 = (C08471) continuation;
            int i7 = c08471.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c08471.label = i7 - Integer.MIN_VALUE;
            } else {
                c08471 = new C08471(continuation);
            }
        } else {
            c08471 = new C08471(continuation);
        }
        Object objSearch = c08471.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = c08471.label;
        if (i8 != 0) {
            if (i8 == 1) {
                placeAutocompleteImpl = (PlaceAutocompleteImpl) c08471.L$0;
                ResultKt.b(objSearch);
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(objSearch);
            }
        }
        ResultKt.b(objSearch);
        this.activityReporter.reportActivity("place-autocomplete-forward-geocoding");
        LonLatBBox lonLatBBoxMapToCore = boundingBox == null ? null : BoundingBoxKt.mapToCore(boundingBox);
        List<Country> countries = placeAutocompleteOptions.getCountries();
        if (countries == null) {
            arrayList = null;
        } else {
            List<Country> list = countries;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Country) it.next()).getCode());
            }
            arrayList = arrayList2;
        }
        List listE = kotlin.collections.e.e(placeAutocompleteOptions.getLanguage().getCode());
        int limit = placeAutocompleteOptions.getLimit();
        List<QueryType> listGenerateCoreTypes = generateCoreTypes(placeAutocompleteOptions.getTypes());
        SearchNavigationProfile navigationProfile = placeAutocompleteOptions.getNavigationProfile();
        SearchOptions searchOptionsCreateCoreSearchOptions = CoreFactoryFunctionsKt.createCoreSearchOptions((64095 & 1) != 0 ? null : point, (64095 & 2) != 0 ? null : point, (64095 & 4) != 0 ? null : navigationProfile == null ? null : navigationProfile.getRawName(), (64095 & 8) != 0 ? null : "navigation", (64095 & 16) != 0 ? null : lonLatBBoxMapToCore, (64095 & 32) != 0 ? null : arrayList, (64095 & 64) != 0 ? null : null, (64095 & 128) != 0 ? null : listE, (64095 & 256) != 0 ? null : Boxing.d(limit), (64095 & 512) != 0 ? null : listGenerateCoreTypes, (64095 & 1024) != 0 ? false : false, (64095 & 2048) != 0 ? null : null, (64095 & 4096) != 0 ? null : null, (64095 & 8192) != 0 ? null : null, (64095 & 16384) != 0 ? null : null, (64095 & 32768) != 0 ? null : null, (64095 & 65536) != 0 ? null : null);
        PlaceAutocompleteEngine placeAutocompleteEngine = this.searchEngine;
        c08471.L$0 = this;
        c08471.label = 1;
        objSearch = placeAutocompleteEngine.search(str, searchOptionsCreateCoreSearchOptions, c08471);
        if (objSearch == objC) {
            return objC;
        }
        placeAutocompleteImpl = this;
        C08482 c08482 = placeAutocompleteImpl.new C08482(null);
        c08471.L$0 = null;
        c08471.label = 2;
        objSearch = ExpectedKt.suspendFlatMap((Expected) objSearch, c08482, c08471);
        return objSearch == objC ? objC : objSearch;
    }

    public /* synthetic */ PlaceAutocompleteImpl(String str, PlaceAutocompleteEngine placeAutocompleteEngine, UserActivityReporterInterface userActivityReporterInterface, PlaceAutocompleteResultFactory placeAutocompleteResultFactory, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, placeAutocompleteEngine, userActivityReporterInterface, (i7 & 8) != 0 ? new PlaceAutocompleteResultFactory() : placeAutocompleteResultFactory);
    }
}
