package com.mapbox.search.autofill;

import android.app.Application;
import com.google.android.gms.actions.SearchIntents;
import com.mapbox.android.core.location.LocationEngine;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.MapboxApiClient;
import com.mapbox.search.base.SearchRequestContextProvider;
import com.mapbox.search.base.core.CoreFactoryFunctionsKt;
import com.mapbox.search.base.core.UserActivityReporterKt;
import com.mapbox.search.base.location.LocationEngineAdapter;
import com.mapbox.search.base.location.WrapperLocationProvider;
import com.mapbox.search.base.record.IndexableRecordResolver;
import com.mapbox.search.base.record.SearchHistoryService;
import com.mapbox.search.base.result.BaseSearchResult;
import com.mapbox.search.base.result.BaseSearchSuggestion;
import com.mapbox.search.base.result.SearchResultFactory;
import com.mapbox.search.base.utils.UserAgentProvider;
import com.mapbox.search.base.utils.extension.ExpectedKt;
import com.mapbox.search.common.Country;
import com.mapbox.search.common.Language;
import com.mapbox.search.internal.bindgen.ApiType;
import com.mapbox.search.internal.bindgen.EngineOptions;
import com.mapbox.search.internal.bindgen.ReverseGeoOptions;
import com.mapbox.search.internal.bindgen.SearchEngine;
import com.mapbox.search.internal.bindgen.SearchOptions;
import com.mapbox.search.internal.bindgen.UserActivityReporterInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0001%B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ7\u0010\u000e\u001a\u0018\u0012\b\u0012\u00060\u0010j\u0002`\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0018J)\u0010\u0019\u001a\u0012\u0012\b\u0012\u00060\u0010j\u0002`\u0011\u0012\u0004\u0012\u00020\u00130\u000f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001cJ)\u0010\u001d\u001a\u0012\u0012\b\u0012\u00060\u0010j\u0002`\u0011\u0012\u0004\u0012\u00020\u001e0\u000f2\u0006\u0010\u001a\u001a\u00020\u001fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010 J7\u0010!\u001a\u0018\u0012\b\u0012\u00060\u0010j\u0002`\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00120\u000f2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010$R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&"}, d2 = {"Lcom/mapbox/search/autofill/AddressAutofillImpl;", "Lcom/mapbox/search/autofill/AddressAutofill;", "Lcom/mapbox/search/base/MapboxApiClient;", "accessToken", "", "autofillEngine", "Lcom/mapbox/search/autofill/AutofillSearchEngine;", "activityReporter", "Lcom/mapbox/search/internal/bindgen/UserActivityReporterInterface;", "resultFactory", "Lcom/mapbox/search/autofill/AddressAutofillResultFactory;", "(Ljava/lang/String;Lcom/mapbox/search/autofill/AutofillSearchEngine;Lcom/mapbox/search/internal/bindgen/UserActivityReporterInterface;Lcom/mapbox/search/autofill/AddressAutofillResultFactory;)V", "getAccessToken", "()Ljava/lang/String;", "reverse", "Lcom/mapbox/bindgen/Expected;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "Lcom/mapbox/search/autofill/AddressAutofillResult;", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "options", "Lcom/mapbox/search/autofill/AddressAutofillOptions;", "(Lcom/mapbox/geojson/Point;Lcom/mapbox/search/autofill/AddressAutofillOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "select", "suggestion", "Lcom/mapbox/search/autofill/AddressAutofillSuggestion;", "(Lcom/mapbox/search/autofill/AddressAutofillSuggestion;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectRaw", "Lcom/mapbox/search/base/result/BaseSearchResult;", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "(Lcom/mapbox/search/base/result/BaseSearchSuggestion;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "suggestions", SearchIntents.EXTRA_QUERY, "Lcom/mapbox/search/autofill/Query;", "(Lcom/mapbox/search/autofill/Query;Lcom/mapbox/search/autofill/AddressAutofillOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "autofill-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AddressAutofillImpl implements AddressAutofill, MapboxApiClient {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final ExecutorService DEFAULT_EXECUTOR;

    @NotNull
    private final String accessToken;

    @NotNull
    private final UserActivityReporterInterface activityReporter;

    @NotNull
    private final AutofillSearchEngine autofillEngine;

    @NotNull
    private final AddressAutofillResultFactory resultFactory;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/search/autofill/AddressAutofillImpl$Companion;", "", "()V", "DEFAULT_EXECUTOR", "Ljava/util/concurrent/ExecutorService;", "create", "Lcom/mapbox/search/autofill/AddressAutofillImpl;", "accessToken", "", "app", "Landroid/app/Application;", "locationEngine", "Lcom/mapbox/android/core/location/LocationEngine;", "autofill-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AddressAutofillImpl create(@NotNull String accessToken, @NotNull Application app, @NotNull LocationEngine locationEngine) {
            Intrinsics.j(accessToken, "accessToken");
            Intrinsics.j(app, "app");
            Intrinsics.j(locationEngine, "locationEngine");
            AddressAutofillResultFactory addressAutofillResultFactory = null;
            return new AddressAutofillImpl(accessToken, new AutofillSearchEngine(new SearchEngine(new EngineOptions(accessToken, null, ApiType.AUTOFILL, UserAgentProvider.INSTANCE.getUserAgent(), null), new WrapperLocationProvider(new LocationEngineAdapter(app, locationEngine, null, null, 12, null), null)), new SearchRequestContextProvider(app), SearchHistoryService.INSTANCE.getSTUB(), new SearchResultFactory(IndexableRecordResolver.INSTANCE.getEMPTY()), AddressAutofillImpl.DEFAULT_EXECUTOR), UserActivityReporterKt.getUserActivityReporter$default(accessToken, null, null, 6, null), addressAutofillResultFactory, 8, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.autofill.AddressAutofillImpl$reverse$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.search.autofill.AddressAutofillImpl", f = "AddressAutofillImpl.kt", i = {0, 0}, l = {51}, m = "reverse", n = {"this", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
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
            return AddressAutofillImpl.this.reverse(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.autofill.AddressAutofillImpl$select$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.search.autofill.AddressAutofillImpl", f = "AddressAutofillImpl.kt", i = {0, 0}, l = {92}, m = "select", n = {"this", "suggestion"}, s = {"L$0", "L$1"})
    static final class C08491 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C08491(Continuation<? super C08491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AddressAutofillImpl.this.select(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.autofill.AddressAutofillImpl$selectRaw$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.search.autofill.AddressAutofillImpl", f = "AddressAutofillImpl.kt", i = {0}, l = {102}, m = "selectRaw", n = {"suggestion"}, s = {"L$0"})
    static final class C08501 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08501(Continuation<? super C08501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AddressAutofillImpl.this.selectRaw(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.autofill.AddressAutofillImpl$suggestions$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.search.autofill.AddressAutofillImpl", f = "AddressAutofillImpl.kt", i = {0}, l = {79}, m = "suggestions", n = {"this"}, s = {"L$0"})
    static final class C08511 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08511(Continuation<? super C08511> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AddressAutofillImpl.this.suggestions(null, null, this);
        }
    }

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.mapbox.search.autofill.b
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return AddressAutofillImpl.m2346DEFAULT_EXECUTOR$lambda8(runnable);
            }
        });
        Intrinsics.i(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor …fill executor\")\n        }");
        DEFAULT_EXECUTOR = executorServiceNewSingleThreadExecutor;
    }

    public AddressAutofillImpl(@NotNull String accessToken, @NotNull AutofillSearchEngine autofillEngine, @NotNull UserActivityReporterInterface activityReporter, @NotNull AddressAutofillResultFactory resultFactory) {
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(autofillEngine, "autofillEngine");
        Intrinsics.j(activityReporter, "activityReporter");
        Intrinsics.j(resultFactory, "resultFactory");
        this.accessToken = accessToken;
        this.autofillEngine = autofillEngine;
        this.activityReporter = activityReporter;
        this.resultFactory = resultFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: DEFAULT_EXECUTOR$lambda-8, reason: not valid java name */
    public static final Thread m2346DEFAULT_EXECUTOR$lambda8(Runnable runnable) {
        return new Thread(runnable, "AddressAutofill executor");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reverse$lambda-3, reason: not valid java name */
    public static final List m2347reverse$lambda3(AddressAutofillImpl this$0, Pair dstr$results$_u24__u24) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(dstr$results$_u24__u24, "$dstr$results$_u24__u24");
        List list = (List) dstr$results$_u24__u24.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Expected<Exception, AddressAutofillResult> expectedCreateAddressAutofillResultOrNull = this$0.resultFactory.createAddressAutofillResultOrNull((BaseSearchResult) it.next());
            AddressAutofillResult value = expectedCreateAddressAutofillResultOrNull.isValue() ? expectedCreateAddressAutofillResultOrNull.getValue() : null;
            if (value != null) {
                arrayList.add(value);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object selectRaw(final BaseSearchSuggestion baseSearchSuggestion, Continuation<? super Expected<Exception, BaseSearchResult>> continuation) throws Throwable {
        C08501 c08501;
        if (continuation instanceof C08501) {
            c08501 = (C08501) continuation;
            int i7 = c08501.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c08501.label = i7 - Integer.MIN_VALUE;
            } else {
                c08501 = new C08501(continuation);
            }
        } else {
            c08501 = new C08501(continuation);
        }
        Object objSelect = c08501.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = c08501.label;
        if (i8 == 0) {
            ResultKt.b(objSelect);
            AutofillSearchEngine autofillSearchEngine = this.autofillEngine;
            c08501.L$0 = baseSearchSuggestion;
            c08501.label = 1;
            objSelect = autofillSearchEngine.select(baseSearchSuggestion, c08501);
            if (objSelect == objC) {
                return objC;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            baseSearchSuggestion = (BaseSearchSuggestion) c08501.L$0;
            ResultKt.b(objSelect);
        }
        return ExpectedKt.flatMap((Expected) objSelect, new Function1<AutofillSearchEngine.SearchSelectionResponse, Expected<Exception, BaseSearchResult>>() { // from class: com.mapbox.search.autofill.AddressAutofillImpl.selectRaw.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Expected<Exception, BaseSearchResult> invoke(@NotNull AutofillSearchEngine.SearchSelectionResponse it) {
                Intrinsics.j(it, "it");
                if (it instanceof AutofillSearchEngine.SearchSelectionResponse.Result) {
                    Expected<Exception, BaseSearchResult> expectedCreateValue = ExpectedFactory.createValue(((AutofillSearchEngine.SearchSelectionResponse.Result) it).getResult());
                    Intrinsics.i(expectedCreateValue, "createValue(it.result)");
                    return expectedCreateValue;
                }
                Expected<Exception, BaseSearchResult> expectedCreateError = ExpectedFactory.createError(new Exception(Intrinsics.s("Unsupported suggestion type: ", baseSearchSuggestion)));
                Intrinsics.i(expectedCreateError, "{\n                    //…tion\"))\n                }");
                return expectedCreateError;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: suggestions$lambda-7, reason: not valid java name */
    public static final List m2348suggestions$lambda7(AddressAutofillImpl this$0, Pair dstr$suggestions$_u24__u24) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(dstr$suggestions$_u24__u24, "$dstr$suggestions$_u24__u24");
        return this$0.resultFactory.createAddressAutofillSuggestions((List) dstr$suggestions$_u24__u24.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String());
    }

    @Override // com.mapbox.search.base.MapboxApiClient
    @NotNull
    public String getAccessToken() {
        return this.accessToken;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.mapbox.search.autofill.AddressAutofill
    @Nullable
    public Object reverse(@NotNull Point point, @NotNull AddressAutofillOptions addressAutofillOptions, @NotNull Continuation<? super Expected<Exception, List<AddressAutofillResult>>> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ArrayList arrayList;
        final AddressAutofillImpl addressAutofillImpl;
        Point point2;
        Collection collection;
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
            this.activityReporter.reportActivity("address-autofill-reverse-geocoding");
            List<Country> countries = addressAutofillOptions.getCountries();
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
            Language language = addressAutofillOptions.getLanguage();
            ReverseGeoOptions reverseGeoOptionsCreateCoreReverseGeoOptions$default = CoreFactoryFunctionsKt.createCoreReverseGeoOptions$default(point, null, arrayList, language != null ? kotlin.collections.e.e(language.getCode()) : null, null, null, 50, null);
            AutofillSearchEngine autofillSearchEngine = this.autofillEngine;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = point;
            anonymousClass1.label = 1;
            objSearch = autofillSearchEngine.search(reverseGeoOptionsCreateCoreReverseGeoOptions$default, anonymousClass1);
            if (objSearch == objC) {
                return objC;
            }
            addressAutofillImpl = this;
            point2 = point;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            point2 = (Point) anonymousClass1.L$1;
            addressAutofillImpl = (AddressAutofillImpl) anonymousClass1.L$0;
            ResultKt.b(objSearch);
        }
        Expected expectedMapValue = ((Expected) objSearch).mapValue(new Expected.Transformer() { // from class: com.mapbox.search.autofill.a
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return AddressAutofillImpl.m2347reverse$lambda3(this.f45567a, (Pair) obj);
            }
        });
        if (expectedMapValue.isValue() && ((collection = (Collection) expectedMapValue.getValue()) == null || collection.isEmpty())) {
            expectedMapValue = ExpectedFactory.createError(new Exception(Intrinsics.s("No results for point ", point2)));
        }
        Intrinsics.i(expectedMapValue, "autofillEngine.search(co…t\n            }\n        }");
        return expectedMapValue;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.mapbox.search.autofill.AddressAutofill
    @Nullable
    public Object select(@NotNull AddressAutofillSuggestion addressAutofillSuggestion, @NotNull Continuation<? super Expected<Exception, AddressAutofillResult>> continuation) throws Throwable {
        C08491 c08491;
        AddressAutofillImpl addressAutofillImpl;
        if (continuation instanceof C08491) {
            c08491 = (C08491) continuation;
            int i7 = c08491.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c08491.label = i7 - Integer.MIN_VALUE;
            } else {
                c08491 = new C08491(continuation);
            }
        } else {
            c08491 = new C08491(continuation);
        }
        Object objSelectRaw = c08491.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = c08491.label;
        if (i8 == 0) {
            ResultKt.b(objSelectRaw);
            this.activityReporter.reportActivity("address-autofill-suggestion-select");
            if (addressAutofillSuggestion.getUnderlying() == null) {
                Expected expectedCreateError = ExpectedFactory.createError(new Exception("AddressAutofillSuggestion doesn't contain underlying suggestion"));
                Intrinsics.i(expectedCreateError, "{\n            ExpectedFa… suggestion\"))\n         }");
                return expectedCreateError;
            }
            BaseSearchSuggestion underlying = addressAutofillSuggestion.getUnderlying();
            c08491.L$0 = this;
            c08491.L$1 = addressAutofillSuggestion;
            c08491.label = 1;
            objSelectRaw = selectRaw(underlying, c08491);
            if (objSelectRaw == objC) {
                return objC;
            }
            addressAutofillImpl = this;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            addressAutofillSuggestion = (AddressAutofillSuggestion) c08491.L$1;
            addressAutofillImpl = (AddressAutofillImpl) c08491.L$0;
            ResultKt.b(objSelectRaw);
        }
        BaseSearchResult baseSearchResult = (BaseSearchResult) ((Expected) objSelectRaw).getValue();
        if (baseSearchResult != null) {
            return addressAutofillImpl.resultFactory.createAddressAutofillResultOrNull(baseSearchResult);
        }
        Expected expectedCreateError2 = ExpectedFactory.createError(new Exception(Intrinsics.s("No results for suggestion ", addressAutofillSuggestion)));
        Intrinsics.i(expectedCreateError2, "{\n                Expect…ggestion\"))\n            }");
        return expectedCreateError2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.mapbox.search.autofill.AddressAutofill
    @Nullable
    public Object suggestions(@NotNull Query query, @NotNull AddressAutofillOptions addressAutofillOptions, @NotNull Continuation<? super Expected<Exception, List<AddressAutofillSuggestion>>> continuation) throws Throwable {
        C08511 c08511;
        ArrayList arrayList;
        final AddressAutofillImpl addressAutofillImpl;
        if (continuation instanceof C08511) {
            c08511 = (C08511) continuation;
            int i7 = c08511.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c08511.label = i7 - Integer.MIN_VALUE;
            } else {
                c08511 = new C08511(continuation);
            }
        } else {
            c08511 = new C08511(continuation);
        }
        Object objSearch = c08511.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = c08511.label;
        if (i8 == 0) {
            ResultKt.b(objSearch);
            this.activityReporter.reportActivity("address-autofill-forward-geocoding");
            List<Country> countries = addressAutofillOptions.getCountries();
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
            Language language = addressAutofillOptions.getLanguage();
            SearchOptions searchOptionsCreateCoreSearchOptions = CoreFactoryFunctionsKt.createCoreSearchOptions((64095 & 1) != 0 ? null : null, (64095 & 2) != 0 ? null : null, (64095 & 4) != 0 ? null : null, (64095 & 8) != 0 ? null : null, (64095 & 16) != 0 ? null : null, (64095 & 32) != 0 ? null : arrayList, (64095 & 64) != 0 ? null : null, (64095 & 128) != 0 ? null : language != null ? kotlin.collections.e.e(language.getCode()) : null, (64095 & 256) != 0 ? null : Boxing.d(10), (64095 & 512) != 0 ? null : null, (64095 & 1024) != 0 ? false : true, (64095 & 2048) != 0 ? null : null, (64095 & 4096) != 0 ? null : null, (64095 & 8192) != 0 ? null : null, (64095 & 16384) != 0 ? null : null, (64095 & 32768) != 0 ? null : null, (64095 & 65536) != 0 ? null : t.l(TuplesKt.a("types", "address"), TuplesKt.a("streets", "true")));
            AutofillSearchEngine autofillSearchEngine = this.autofillEngine;
            String query2 = query.getQuery();
            c08511.L$0 = this;
            c08511.label = 1;
            objSearch = autofillSearchEngine.search(query2, searchOptionsCreateCoreSearchOptions, c08511);
            if (objSearch == objC) {
                return objC;
            }
            addressAutofillImpl = this;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            addressAutofillImpl = (AddressAutofillImpl) c08511.L$0;
            ResultKt.b(objSearch);
        }
        Expected expectedMapValue = ((Expected) objSearch).mapValue(new Expected.Transformer() { // from class: com.mapbox.search.autofill.c
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return AddressAutofillImpl.m2348suggestions$lambda7(this.f45568a, (Pair) obj);
            }
        });
        Intrinsics.i(expectedMapValue, "autofillEngine.search(qu…ns(suggestions)\n        }");
        return expectedMapValue;
    }

    public /* synthetic */ AddressAutofillImpl(String str, AutofillSearchEngine autofillSearchEngine, UserActivityReporterInterface userActivityReporterInterface, AddressAutofillResultFactory addressAutofillResultFactory, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, autofillSearchEngine, userActivityReporterInterface, (i7 & 8) != 0 ? new AddressAutofillResultFactory() : addressAutofillResultFactory);
    }
}
