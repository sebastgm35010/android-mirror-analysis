package com.mapbox.search.ui.adapter.autofill;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewKt;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.bindgen.Expected;
import com.mapbox.search.autofill.AddressAutofill;
import com.mapbox.search.autofill.AddressAutofillOptions;
import com.mapbox.search.autofill.AddressAutofillSuggestion;
import com.mapbox.search.autofill.Query;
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
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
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
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001(B\u0017\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b&\u0010'J%\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u0004\u0018\u00010#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006)"}, d2 = {"Lcom/mapbox/search/ui/adapter/autofill/AddressAutofillUiAdapter;", "", "Lcom/mapbox/search/autofill/Query;", SearchIntents.EXTRA_QUERY, "Lcom/mapbox/search/autofill/AddressAutofillOptions;", "options", "", "search", "(Lcom/mapbox/search/autofill/Query;Lcom/mapbox/search/autofill/AddressAutofillOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mapbox/search/ui/adapter/autofill/AddressAutofillUiAdapter$SearchListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addSearchListener", "(Lcom/mapbox/search/ui/adapter/autofill/AddressAutofillUiAdapter$SearchListener;)V", "removeSearchListener", "Lcom/mapbox/search/ui/view/SearchResultsView;", "view", "Lcom/mapbox/search/ui/view/SearchResultsView;", "Lcom/mapbox/search/autofill/AddressAutofill;", "addressAutofill", "Lcom/mapbox/search/autofill/AddressAutofill;", "Lcom/mapbox/search/ui/adapter/autofill/AutofillItemsCreator;", "itemsCreator", "Lcom/mapbox/search/ui/adapter/autofill/AutofillItemsCreator;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "searchListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lkotlin/Pair;", "latestQueryOptions", "Lkotlin/Pair;", "Lkotlinx/coroutines/z1;", "currentRequestJob", "Lkotlinx/coroutines/z1;", "", "searchResultsShown", "Z", "Lcom/mapbox/search/internal/bindgen/UserActivityReporter;", "activityReporter", "Lcom/mapbox/search/internal/bindgen/UserActivityReporter;", "<init>", "(Lcom/mapbox/search/ui/view/SearchResultsView;Lcom/mapbox/search/autofill/AddressAutofill;)V", "SearchListener", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1})
public final class AddressAutofillUiAdapter {

    @Nullable
    private final UserActivityReporter activityReporter;

    @NotNull
    private final AddressAutofill addressAutofill;

    @Nullable
    private volatile z1 currentRequestJob;

    @NotNull
    private final AutofillItemsCreator itemsCreator;

    @Nullable
    private volatile Pair<Query, AddressAutofillOptions> latestQueryOptions;

    @NotNull
    private final CopyOnWriteArrayList<SearchListener> searchListeners;
    private boolean searchResultsShown;

    @NotNull
    private final SearchResultsView view;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0016\u0010\n\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\fH&¨\u0006\r"}, d2 = {"Lcom/mapbox/search/ui/adapter/autofill/AddressAutofillUiAdapter$SearchListener;", "", "onError", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onSuggestionSelected", "suggestion", "Lcom/mapbox/search/autofill/AddressAutofillSuggestion;", "onSuggestionsShown", "suggestions", "", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface SearchListener {
        void onError(@NotNull Exception e7);

        void onSuggestionSelected(@NotNull AddressAutofillSuggestion suggestion);

        void onSuggestionsShown(@NotNull List<AddressAutofillSuggestion> suggestions);
    }

    /* JADX INFO: renamed from: com.mapbox.search.ui.adapter.autofill.AddressAutofillUiAdapter$search$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.search.ui.adapter.autofill.AddressAutofillUiAdapter$search$3", f = "AddressAutofillUiAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ AddressAutofillOptions $options;
        final /* synthetic */ Query $query;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.mapbox.search.ui.adapter.autofill.AddressAutofillUiAdapter$search$3$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
        @DebugMetadata(c = "com.mapbox.search.ui.adapter.autofill.AddressAutofillUiAdapter$search$3$1", f = "AddressAutofillUiAdapter.kt", i = {}, l = {108, 114, 115}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
            final /* synthetic */ AddressAutofillOptions $options;
            final /* synthetic */ Query $query;
            int label;
            final /* synthetic */ AddressAutofillUiAdapter this$0;

            /* JADX INFO: renamed from: com.mapbox.search.ui.adapter.autofill.AddressAutofillUiAdapter$search$3$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
            @DebugMetadata(c = "com.mapbox.search.ui.adapter.autofill.AddressAutofillUiAdapter$search$3$1$1", f = "AddressAutofillUiAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C01801 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ AddressAutofillUiAdapter this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01801(AddressAutofillUiAdapter addressAutofillUiAdapter, Continuation<? super C01801> continuation) {
                    super(2, continuation);
                    this.this$0 = addressAutofillUiAdapter;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C01801(this.this$0, continuation);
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
                    return ((C01801) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
                }
            }

            /* JADX INFO: renamed from: com.mapbox.search.ui.adapter.autofill.AddressAutofillUiAdapter$search$3$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
            @DebugMetadata(c = "com.mapbox.search.ui.adapter.autofill.AddressAutofillUiAdapter$search$3$1$2", f = "AddressAutofillUiAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
                final /* synthetic */ Query $query;
                final /* synthetic */ Expected<Exception, List<AddressAutofillSuggestion>> $response;
                int label;
                final /* synthetic */ AddressAutofillUiAdapter this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(Expected<Exception, List<AddressAutofillSuggestion>> expected, AddressAutofillUiAdapter addressAutofillUiAdapter, Query query, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.$response = expected;
                    this.this$0 = addressAutofillUiAdapter;
                    this.$query = query;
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
                        List<AddressAutofillSuggestion> value = this.$response.getValue();
                        if (value == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        List<AddressAutofillSuggestion> list = value;
                        this.this$0.searchResultsShown = true;
                        Iterator it = this.this$0.searchListeners.iterator();
                        while (it.hasNext()) {
                            ((SearchListener) it.next()).onSuggestionsShown(list);
                        }
                        this.this$0.view.setAdapterItems(this.this$0.itemsCreator.createForSuggestions(list, this.$query.getQuery()));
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
            AnonymousClass1(AddressAutofillUiAdapter addressAutofillUiAdapter, Query query, AddressAutofillOptions addressAutofillOptions, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = addressAutofillUiAdapter;
                this.$query = query;
                this.$options = addressAutofillOptions;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$query, this.$options, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0067 A[RETURN] */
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
                C01801 c01801 = new C01801(this.this$0, null);
                this.label = 1;
                if (j.g(l2VarC2, c01801, this) == objC) {
                    return objC;
                }
                AddressAutofill addressAutofill = this.this$0.addressAutofill;
                Query query = this.$query;
                AddressAutofillOptions addressAutofillOptions = this.$options;
                this.label = 2;
                obj = addressAutofill.suggestions(query, addressAutofillOptions, this);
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
        AnonymousClass3(Query query, AddressAutofillOptions addressAutofillOptions, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$query = query;
            this.$options = addressAutofillOptions;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = AddressAutofillUiAdapter.this.new AnonymousClass3(this.$query, this.$options, continuation);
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
            AddressAutofillUiAdapter addressAutofillUiAdapter = AddressAutofillUiAdapter.this;
            addressAutofillUiAdapter.currentRequestJob = l.d(n0Var, null, null, new AnonymousClass1(addressAutofillUiAdapter, this.$query, this.$options, null), 3, null);
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public AddressAutofillUiAdapter(@NotNull SearchResultsView view, @NotNull AddressAutofill addressAutofill) {
        String accessToken;
        Intrinsics.j(view, "view");
        Intrinsics.j(addressAutofill, "addressAutofill");
        this.view = view;
        this.addressAutofill = addressAutofill;
        Context context = view.getContext();
        Intrinsics.i(context, "view.context");
        this.itemsCreator = new AutofillItemsCreator(context, 0, null, 6, null);
        this.searchListeners = new CopyOnWriteArrayList<>();
        UserActivityReporter userActivityReporter$default = null;
        MapboxApiClient mapboxApiClient = addressAutofill instanceof MapboxApiClient ? (MapboxApiClient) addressAutofill : null;
        if (mapboxApiClient != null && (accessToken = mapboxApiClient.getAccessToken()) != null) {
            userActivityReporter$default = UserActivityReporterKt.getUserActivityReporter$default(accessToken, null, null, 6, null);
        }
        this.activityReporter = userActivityReporter$default;
        view.addActionListener(new SearchResultsView.ActionListener() { // from class: com.mapbox.search.ui.adapter.autofill.AddressAutofillUiAdapter.1
            @Override // com.mapbox.search.ui.view.SearchResultsView.ActionListener
            public void onErrorItemClick(@NotNull SearchResultAdapterItem.Error item) {
                Lifecycle viewLifecycleRegistry;
                LifecycleCoroutineScope coroutineScope;
                Intrinsics.j(item, "item");
                LifecycleOwner lifecycleOwnerFindViewTreeLifecycleOwner = ViewKt.findViewTreeLifecycleOwner(AddressAutofillUiAdapter.this.view);
                if (lifecycleOwnerFindViewTreeLifecycleOwner == null || (viewLifecycleRegistry = lifecycleOwnerFindViewTreeLifecycleOwner.getViewLifecycleRegistry()) == null || (coroutineScope = LifecycleKt.getCoroutineScope(viewLifecycleRegistry)) == null) {
                    return;
                }
                coroutineScope.launchWhenStarted(new AddressAutofillUiAdapter$1$onErrorItemClick$1(AddressAutofillUiAdapter.this, null));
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
            }

            @Override // com.mapbox.search.ui.view.SearchResultsView.ActionListener
            public void onResultItemClick(@NotNull SearchResultAdapterItem.Result item) {
                Intrinsics.j(item, "item");
                Object payload = item.getPayload();
                if (!(payload instanceof AddressAutofillSuggestion)) {
                    new IllegalStateException(Intrinsics.s("Unknown adapter item payload: ", payload).toString(), null);
                    LogKt.logw$default(Intrinsics.s("Unknown adapter item payload: ", payload).toString(), null, 2, null);
                } else {
                    Iterator it = AddressAutofillUiAdapter.this.searchListeners.iterator();
                    while (it.hasNext()) {
                        ((SearchListener) it.next()).onSuggestionSelected((AddressAutofillSuggestion) payload);
                    }
                }
            }
        });
    }

    public static /* synthetic */ Object search$default(AddressAutofillUiAdapter addressAutofillUiAdapter, Query query, AddressAutofillOptions addressAutofillOptions, Continuation continuation, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            addressAutofillOptions = new AddressAutofillOptions(null, null, 3, null);
        }
        return addressAutofillUiAdapter.search(query, addressAutofillOptions, continuation);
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
    public final Object search(@NotNull Query query, @NotNull Continuation<? super Unit> continuation) {
        return search$default(this, query, null, continuation, 2, null);
    }

    @JvmOverloads
    @Nullable
    public final Object search(@NotNull Query query, @NotNull AddressAutofillOptions addressAutofillOptions, @NotNull Continuation<? super Unit> continuation) {
        UserActivityReporter userActivityReporter = this.activityReporter;
        if (userActivityReporter != null) {
            userActivityReporter.reportActivity("address-autofill-forward-geocoding-ui");
        }
        z1 z1Var = this.currentRequestJob;
        if (z1Var != null && z1Var.isActive()) {
            z1.a.a(z1Var, null, 1, null);
        }
        this.latestQueryOptions = TuplesKt.a(query, addressAutofillOptions);
        Object objE = o0.e(new AnonymousClass3(query, addressAutofillOptions, null), continuation);
        return objE == a.c() ? objE : Unit.f48771a;
    }
}
