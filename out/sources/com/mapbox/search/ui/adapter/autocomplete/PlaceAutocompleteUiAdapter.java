package com.mapbox.search.ui.adapter.autocomplete;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewKt;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.bindgen.Expected;
import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.Point;
import com.mapbox.search.autocomplete.PlaceAutocomplete;
import com.mapbox.search.autocomplete.PlaceAutocompleteOptions;
import com.mapbox.search.autocomplete.PlaceAutocompleteSuggestion;
import com.mapbox.search.base.MapboxApiClient;
import com.mapbox.search.base.core.UserActivityReporterKt;
import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.internal.bindgen.UserActivityReporter;
import com.mapbox.search.ui.view.SearchResultAdapterItem;
import com.mapbox.search.ui.view.SearchResultsView;
import com.mapbox.search.ui.view.UiError;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.j;
import kotlinx.coroutines.l;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002,-B\u0017\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b*\u0010+J=\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0087@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u0004\u0018\u00010'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, d2 = {"Lcom/mapbox/search/ui/adapter/autocomplete/PlaceAutocompleteUiAdapter;", "", "", SearchIntents.EXTRA_QUERY, "Lcom/mapbox/geojson/BoundingBox;", "region", "Lcom/mapbox/geojson/Point;", "proximity", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteOptions;", "options", "", "search", "(Ljava/lang/String;Lcom/mapbox/geojson/BoundingBox;Lcom/mapbox/geojson/Point;Lcom/mapbox/search/autocomplete/PlaceAutocompleteOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mapbox/search/ui/adapter/autocomplete/PlaceAutocompleteUiAdapter$SearchListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addSearchListener", "(Lcom/mapbox/search/ui/adapter/autocomplete/PlaceAutocompleteUiAdapter$SearchListener;)V", "removeSearchListener", "Lcom/mapbox/search/ui/view/SearchResultsView;", "view", "Lcom/mapbox/search/ui/view/SearchResultsView;", "Lcom/mapbox/search/autocomplete/PlaceAutocomplete;", "placeAutocomplete", "Lcom/mapbox/search/autocomplete/PlaceAutocomplete;", "Lcom/mapbox/search/ui/adapter/autocomplete/PlaceAutocompleteItemsCreator;", "itemsCreator", "Lcom/mapbox/search/ui/adapter/autocomplete/PlaceAutocompleteItemsCreator;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "searchListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/mapbox/search/ui/adapter/autocomplete/PlaceAutocompleteUiAdapter$QueryOptions;", "latestQueryOptions", "Lcom/mapbox/search/ui/adapter/autocomplete/PlaceAutocompleteUiAdapter$QueryOptions;", "Lkotlinx/coroutines/z1;", "currentRequestJob", "Lkotlinx/coroutines/z1;", "", "searchResultsShown", "Z", "Lcom/mapbox/search/internal/bindgen/UserActivityReporter;", "activityReporter", "Lcom/mapbox/search/internal/bindgen/UserActivityReporter;", "<init>", "(Lcom/mapbox/search/ui/view/SearchResultsView;Lcom/mapbox/search/autocomplete/PlaceAutocomplete;)V", "QueryOptions", "SearchListener", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1})
public final class PlaceAutocompleteUiAdapter {

    @Nullable
    private final UserActivityReporter activityReporter;

    @Nullable
    private volatile z1 currentRequestJob;

    @NotNull
    private final PlaceAutocompleteItemsCreator itemsCreator;

    @Nullable
    private volatile QueryOptions latestQueryOptions;

    @NotNull
    private final PlaceAutocomplete placeAutocomplete;

    @NotNull
    private final CopyOnWriteArrayList<SearchListener> searchListeners;
    private boolean searchResultsShown;

    @NotNull
    private final SearchResultsView view;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J5\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/mapbox/search/ui/adapter/autocomplete/PlaceAutocompleteUiAdapter$QueryOptions;", "", SearchIntents.EXTRA_QUERY, "", "region", "Lcom/mapbox/geojson/BoundingBox;", "proximity", "Lcom/mapbox/geojson/Point;", "options", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteOptions;", "(Ljava/lang/String;Lcom/mapbox/geojson/BoundingBox;Lcom/mapbox/geojson/Point;Lcom/mapbox/search/autocomplete/PlaceAutocompleteOptions;)V", "getOptions", "()Lcom/mapbox/search/autocomplete/PlaceAutocompleteOptions;", "getProximity", "()Lcom/mapbox/geojson/Point;", "getQuery", "()Ljava/lang/String;", "getRegion", "()Lcom/mapbox/geojson/BoundingBox;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final /* data */ class QueryOptions {

        @NotNull
        private final PlaceAutocompleteOptions options;

        @Nullable
        private final Point proximity;

        @NotNull
        private final String query;

        @Nullable
        private final BoundingBox region;

        public QueryOptions(@NotNull String query, @Nullable BoundingBox boundingBox, @Nullable Point point, @NotNull PlaceAutocompleteOptions options) {
            Intrinsics.j(query, "query");
            Intrinsics.j(options, "options");
            this.query = query;
            this.region = boundingBox;
            this.proximity = point;
            this.options = options;
        }

        public static /* synthetic */ QueryOptions copy$default(QueryOptions queryOptions, String str, BoundingBox boundingBox, Point point, PlaceAutocompleteOptions placeAutocompleteOptions, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = queryOptions.query;
            }
            if ((i7 & 2) != 0) {
                boundingBox = queryOptions.region;
            }
            if ((i7 & 4) != 0) {
                point = queryOptions.proximity;
            }
            if ((i7 & 8) != 0) {
                placeAutocompleteOptions = queryOptions.options;
            }
            return queryOptions.copy(str, boundingBox, point, placeAutocompleteOptions);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getQuery() {
            return this.query;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BoundingBox getRegion() {
            return this.region;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Point getProximity() {
            return this.proximity;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final PlaceAutocompleteOptions getOptions() {
            return this.options;
        }

        @NotNull
        public final QueryOptions copy(@NotNull String query, @Nullable BoundingBox region, @Nullable Point proximity, @NotNull PlaceAutocompleteOptions options) {
            Intrinsics.j(query, "query");
            Intrinsics.j(options, "options");
            return new QueryOptions(query, region, proximity, options);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueryOptions)) {
                return false;
            }
            QueryOptions queryOptions = (QueryOptions) other;
            return Intrinsics.e(this.query, queryOptions.query) && Intrinsics.e(this.region, queryOptions.region) && Intrinsics.e(this.proximity, queryOptions.proximity) && Intrinsics.e(this.options, queryOptions.options);
        }

        @NotNull
        public final PlaceAutocompleteOptions getOptions() {
            return this.options;
        }

        @Nullable
        public final Point getProximity() {
            return this.proximity;
        }

        @NotNull
        public final String getQuery() {
            return this.query;
        }

        @Nullable
        public final BoundingBox getRegion() {
            return this.region;
        }

        public int hashCode() {
            int iHashCode = this.query.hashCode() * 31;
            BoundingBox boundingBox = this.region;
            int iHashCode2 = (iHashCode + (boundingBox == null ? 0 : boundingBox.hashCode())) * 31;
            Point point = this.proximity;
            return ((iHashCode2 + (point != null ? point.hashCode() : 0)) * 31) + this.options.hashCode();
        }

        @NotNull
        public String toString() {
            return "QueryOptions(query=" + this.query + ", region=" + this.region + ", proximity=" + this.proximity + ", options=" + this.options + ')';
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0016\u0010\u000b\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\rH&¨\u0006\u000e"}, d2 = {"Lcom/mapbox/search/ui/adapter/autocomplete/PlaceAutocompleteUiAdapter$SearchListener;", "", "onError", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onPopulateQueryClick", "suggestion", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion;", "onSuggestionSelected", "onSuggestionsShown", "suggestions", "", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface SearchListener {
        void onError(@NotNull Exception e7);

        void onPopulateQueryClick(@NotNull PlaceAutocompleteSuggestion suggestion);

        void onSuggestionSelected(@NotNull PlaceAutocompleteSuggestion suggestion);

        void onSuggestionsShown(@NotNull List<PlaceAutocompleteSuggestion> suggestions);
    }

    /* JADX INFO: renamed from: com.mapbox.search.ui.adapter.autocomplete.PlaceAutocompleteUiAdapter$search$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.search.ui.adapter.autocomplete.PlaceAutocompleteUiAdapter$search$3", f = "PlaceAutocompleteUiAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PlaceAutocompleteOptions $options;
        final /* synthetic */ Point $proximity;
        final /* synthetic */ String $query;
        final /* synthetic */ BoundingBox $region;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.mapbox.search.ui.adapter.autocomplete.PlaceAutocompleteUiAdapter$search$3$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
        @DebugMetadata(c = "com.mapbox.search.ui.adapter.autocomplete.PlaceAutocompleteUiAdapter$search$3$1", f = "PlaceAutocompleteUiAdapter.kt", i = {}, l = {120, 128, 132}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
            final /* synthetic */ PlaceAutocompleteOptions $options;
            final /* synthetic */ Point $proximity;
            final /* synthetic */ String $query;
            final /* synthetic */ BoundingBox $region;
            int label;
            final /* synthetic */ PlaceAutocompleteUiAdapter this$0;

            /* JADX INFO: renamed from: com.mapbox.search.ui.adapter.autocomplete.PlaceAutocompleteUiAdapter$search$3$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
            @DebugMetadata(c = "com.mapbox.search.ui.adapter.autocomplete.PlaceAutocompleteUiAdapter$search$3$1$1", f = "PlaceAutocompleteUiAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C01791 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ PlaceAutocompleteUiAdapter this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01791(PlaceAutocompleteUiAdapter placeAutocompleteUiAdapter, Continuation<? super C01791> continuation) {
                    super(2, continuation);
                    this.this$0 = placeAutocompleteUiAdapter;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C01791(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                    a.c();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                    if (!this.this$0.searchResultsShown) {
                        this.this$0.view.setAdapterItems(this.this$0.itemsCreator.createForLoading());
                    }
                    return Unit.f48771a;
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
                    return ((C01791) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
                }
            }

            /* JADX INFO: renamed from: com.mapbox.search.ui.adapter.autocomplete.PlaceAutocompleteUiAdapter$search$3$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
            @DebugMetadata(c = "com.mapbox.search.ui.adapter.autocomplete.PlaceAutocompleteUiAdapter$search$3$1$2", f = "PlaceAutocompleteUiAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
                final /* synthetic */ String $query;
                final /* synthetic */ Expected<Exception, List<PlaceAutocompleteSuggestion>> $response;
                int label;
                final /* synthetic */ PlaceAutocompleteUiAdapter this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(Expected<Exception, List<PlaceAutocompleteSuggestion>> expected, PlaceAutocompleteUiAdapter placeAutocompleteUiAdapter, String str, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.$response = expected;
                    this.this$0 = placeAutocompleteUiAdapter;
                    this.$query = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass2(this.$response, this.this$0, this.$query, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                    a.c();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                    if (this.$response.isValue()) {
                        List<PlaceAutocompleteSuggestion> value = this.$response.getValue();
                        if (value == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        List<PlaceAutocompleteSuggestion> list = value;
                        this.this$0.searchResultsShown = true;
                        Iterator it = this.this$0.searchListeners.iterator();
                        while (it.hasNext()) {
                            ((SearchListener) it.next()).onSuggestionsShown(list);
                        }
                        this.this$0.view.setAdapterItems(this.this$0.itemsCreator.createForSuggestions(list, this.$query));
                    } else {
                        Exception error = this.$response.getError();
                        if (error == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        Exception exc = error;
                        this.this$0.searchResultsShown = false;
                        Iterator it2 = this.this$0.searchListeners.iterator();
                        while (it2.hasNext()) {
                            ((SearchListener) it2.next()).onError(exc);
                        }
                        this.this$0.view.setAdapterItems(this.this$0.itemsCreator.createForError(UiError.INSTANCE.createFromException(exc)));
                    }
                    return Unit.f48771a;
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PlaceAutocompleteUiAdapter placeAutocompleteUiAdapter, String str, BoundingBox boundingBox, Point point, PlaceAutocompleteOptions placeAutocompleteOptions, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = placeAutocompleteUiAdapter;
                this.$query = str;
                this.$region = boundingBox;
                this.$proximity = point;
                this.$options = placeAutocompleteOptions;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$query, this.$region, this.$proximity, this.$options, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:24:0x007a A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                l2 l2VarC;
                AnonymousClass2 anonymousClass2;
                Object objC = a.c();
                int i7 = this.label;
                if (i7 != 0) {
                    if (i7 == 1) {
                        ResultKt.b(obj);
                    } else if (i7 == 2) {
                        ResultKt.b(obj);
                        l2VarC = d1.c();
                        anonymousClass2 = new AnonymousClass2((Expected) obj, this.this$0, this.$query, null);
                        this.label = 3;
                        if (j.g(l2VarC, anonymousClass2, this) == objC) {
                            return objC;
                        }
                    } else {
                        if (i7 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj);
                    }
                    return Unit.f48771a;
                }
                ResultKt.b(obj);
                l2 l2VarC2 = d1.c();
                C01791 c01791 = new C01791(this.this$0, null);
                this.label = 1;
                if (j.g(l2VarC2, c01791, this) == objC) {
                    return objC;
                }
                UserActivityReporter userActivityReporter = this.this$0.activityReporter;
                if (userActivityReporter != null) {
                    userActivityReporter.reportActivity("place-autocomplete-forward-geocoding-ui");
                }
                PlaceAutocomplete placeAutocomplete = this.this$0.placeAutocomplete;
                String str = this.$query;
                BoundingBox boundingBox = this.$region;
                Point point = this.$proximity;
                PlaceAutocompleteOptions placeAutocompleteOptions = this.$options;
                this.label = 2;
                obj = placeAutocomplete.suggestions(str, boundingBox, point, placeAutocompleteOptions, this);
                if (obj == objC) {
                    return objC;
                }
                l2VarC = d1.c();
                anonymousClass2 = new AnonymousClass2((Expected) obj, this.this$0, this.$query, null);
                this.label = 3;
                if (j.g(l2VarC, anonymousClass2, this) == objC) {
                    return objC;
                }
                return Unit.f48771a;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(String str, BoundingBox boundingBox, Point point, PlaceAutocompleteOptions placeAutocompleteOptions, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$query = str;
            this.$region = boundingBox;
            this.$proximity = point;
            this.$options = placeAutocompleteOptions;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = PlaceAutocompleteUiAdapter.this.new AnonymousClass3(this.$query, this.$region, this.$proximity, this.$options, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            PlaceAutocompleteUiAdapter placeAutocompleteUiAdapter = PlaceAutocompleteUiAdapter.this;
            placeAutocompleteUiAdapter.currentRequestJob = l.d(n0Var, null, null, new AnonymousClass1(placeAutocompleteUiAdapter, this.$query, this.$region, this.$proximity, this.$options, null), 3, null);
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public PlaceAutocompleteUiAdapter(@NotNull SearchResultsView view, @NotNull PlaceAutocomplete placeAutocomplete) {
        String accessToken;
        Intrinsics.j(view, "view");
        Intrinsics.j(placeAutocomplete, "placeAutocomplete");
        this.view = view;
        this.placeAutocomplete = placeAutocomplete;
        Context context = view.getContext();
        Intrinsics.i(context, "view.context");
        this.itemsCreator = new PlaceAutocompleteItemsCreator(context, null, 0, null, 14, null);
        this.searchListeners = new CopyOnWriteArrayList<>();
        UserActivityReporter userActivityReporter$default = null;
        MapboxApiClient mapboxApiClient = placeAutocomplete instanceof MapboxApiClient ? (MapboxApiClient) placeAutocomplete : null;
        if (mapboxApiClient != null && (accessToken = mapboxApiClient.getAccessToken()) != null) {
            userActivityReporter$default = UserActivityReporterKt.getUserActivityReporter$default(accessToken, null, null, 6, null);
        }
        this.activityReporter = userActivityReporter$default;
        view.addActionListener(new SearchResultsView.ActionListener() { // from class: com.mapbox.search.ui.adapter.autocomplete.PlaceAutocompleteUiAdapter.1
            @Override // com.mapbox.search.ui.view.SearchResultsView.ActionListener
            public void onErrorItemClick(@NotNull SearchResultAdapterItem.Error item) {
                Lifecycle viewLifecycleRegistry;
                LifecycleCoroutineScope coroutineScope;
                Intrinsics.j(item, "item");
                LifecycleOwner lifecycleOwnerFindViewTreeLifecycleOwner = ViewKt.findViewTreeLifecycleOwner(PlaceAutocompleteUiAdapter.this.view);
                if (lifecycleOwnerFindViewTreeLifecycleOwner == null || (viewLifecycleRegistry = lifecycleOwnerFindViewTreeLifecycleOwner.getViewLifecycleRegistry()) == null || (coroutineScope = LifecycleKt.getCoroutineScope(viewLifecycleRegistry)) == null) {
                    return;
                }
                coroutineScope.launchWhenStarted(new PlaceAutocompleteUiAdapter$1$onErrorItemClick$1(PlaceAutocompleteUiAdapter.this, null));
            }

            @Override // com.mapbox.search.ui.view.SearchResultsView.ActionListener
            public void onHistoryItemClick(@NotNull SearchResultAdapterItem.History item) {
                Intrinsics.j(item, "item");
            }

            @Override // com.mapbox.search.ui.view.SearchResultsView.ActionListener
            public void onMissingResultFeedbackClick(@NotNull SearchResultAdapterItem.MissingResultFeedback item) {
                Intrinsics.j(item, "item");
            }

            @Override // com.mapbox.search.ui.view.SearchResultsView.ActionListener
            public void onPopulateQueryClick(@NotNull SearchResultAdapterItem.Result item) {
                Intrinsics.j(item, "item");
                Object payload = item.getPayload();
                if (!(payload instanceof PlaceAutocompleteSuggestion)) {
                    new IllegalStateException(Intrinsics.s("Unknown adapter item payload: ", payload).toString(), null);
                    LogKt.logw$default(Intrinsics.s("Unknown adapter item payload: ", payload).toString(), null, 2, null);
                } else {
                    Iterator it = PlaceAutocompleteUiAdapter.this.searchListeners.iterator();
                    while (it.hasNext()) {
                        ((SearchListener) it.next()).onPopulateQueryClick((PlaceAutocompleteSuggestion) payload);
                    }
                }
            }

            @Override // com.mapbox.search.ui.view.SearchResultsView.ActionListener
            public void onResultItemClick(@NotNull SearchResultAdapterItem.Result item) {
                Intrinsics.j(item, "item");
                Object payload = item.getPayload();
                if (!(payload instanceof PlaceAutocompleteSuggestion)) {
                    new IllegalStateException(Intrinsics.s("Unknown adapter item payload: ", payload).toString(), null);
                    LogKt.logw$default(Intrinsics.s("Unknown adapter item payload: ", payload).toString(), null, 2, null);
                } else {
                    Iterator it = PlaceAutocompleteUiAdapter.this.searchListeners.iterator();
                    while (it.hasNext()) {
                        ((SearchListener) it.next()).onSuggestionSelected((PlaceAutocompleteSuggestion) payload);
                    }
                }
            }
        });
    }

    public static /* synthetic */ Object search$default(PlaceAutocompleteUiAdapter placeAutocompleteUiAdapter, String str, BoundingBox boundingBox, Point point, PlaceAutocompleteOptions placeAutocompleteOptions, Continuation continuation, int i7, Object obj) {
        return placeAutocompleteUiAdapter.search(str, (i7 & 2) != 0 ? null : boundingBox, (i7 & 4) != 0 ? null : point, (i7 & 8) != 0 ? new PlaceAutocompleteOptions(0, null, null, null, null, 31, null) : placeAutocompleteOptions, continuation);
    }

    public final void addSearchListener(@NotNull SearchListener listener) {
        Intrinsics.j(listener, "listener");
        this.searchListeners.add(listener);
    }

    public final void removeSearchListener(@NotNull SearchListener listener) {
        Intrinsics.j(listener, "listener");
        this.searchListeners.remove(listener);
    }

    @JvmOverloads
    @Nullable
    public final Object search(@NotNull String str, @Nullable BoundingBox boundingBox, @Nullable Point point, @NotNull Continuation<? super Unit> continuation) {
        return search$default(this, str, boundingBox, point, null, continuation, 8, null);
    }

    @JvmOverloads
    @Nullable
    public final Object search(@NotNull String str, @Nullable BoundingBox boundingBox, @NotNull Continuation<? super Unit> continuation) {
        return search$default(this, str, boundingBox, null, null, continuation, 12, null);
    }

    @JvmOverloads
    @Nullable
    public final Object search(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        return search$default(this, str, null, null, null, continuation, 14, null);
    }

    @JvmOverloads
    @Nullable
    public final Object search(@NotNull String str, @Nullable BoundingBox boundingBox, @Nullable Point point, @NotNull PlaceAutocompleteOptions placeAutocompleteOptions, @NotNull Continuation<? super Unit> continuation) {
        z1 z1Var = this.currentRequestJob;
        if (z1Var != null && z1Var.isActive()) {
            z1.a.a(z1Var, null, 1, null);
        }
        this.latestQueryOptions = new QueryOptions(str, boundingBox, point, placeAutocompleteOptions);
        Object objE = o0.e(new AnonymousClass3(str, boundingBox, point, placeAutocompleteOptions, null), continuation);
        return objE == a.c() ? objE : Unit.f48771a;
    }
}
