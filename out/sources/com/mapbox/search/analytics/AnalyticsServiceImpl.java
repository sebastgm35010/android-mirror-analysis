package com.mapbox.search.analytics;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.mapbox.android.core.location.LocationEngine;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Event;
import com.mapbox.common.EventsServiceError;
import com.mapbox.common.EventsServiceInterface;
import com.mapbox.common.EventsServiceResponseCallback;
import com.mapbox.geojson.Point;
import com.mapbox.search.ResponseInfo;
import com.mapbox.search.analytics.events.SearchFeedbackEvent;
import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.base.utils.extension.LocationEngineKt;
import com.mapbox.search.common.CompletionCallback;
import com.mapbox.search.record.FavoriteRecord;
import com.mapbox.search.record.HistoryRecord;
import com.mapbox.search.result.SearchResult;
import com.mapbox.search.result.SearchSuggestion;
import com.mapbox.search.result.SearchSuggestionKt;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJH\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002JH\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002J,\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020!0\u001aJ,\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020!0\u001aJ\u0010\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020!H\u0002J\u0018\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010$\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J \u0010$\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J \u0010$\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u001bH\u0002J\u0010\u0010+\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020,H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/mapbox/search/analytics/AnalyticsServiceImpl;", "Lcom/mapbox/search/analytics/AnalyticsService;", "context", "Landroid/content/Context;", "eventsService", "Lcom/mapbox/common/EventsServiceInterface;", "eventsJsonParser", "Lcom/mapbox/search/analytics/AnalyticsEventJsonParser;", "feedbackEventsFactory", "Lcom/mapbox/search/analytics/SearchFeedbackEventsFactory;", "locationEngine", "Lcom/mapbox/android/core/location/LocationEngine;", "(Landroid/content/Context;Lcom/mapbox/common/EventsServiceInterface;Lcom/mapbox/search/analytics/AnalyticsEventJsonParser;Lcom/mapbox/search/analytics/SearchFeedbackEventsFactory;Lcom/mapbox/android/core/location/LocationEngine;)V", "createFeedbackEvent", "", "searchResult", "Lcom/mapbox/search/result/SearchResult;", "responseInfo", "Lcom/mapbox/search/ResponseInfo;", "currentLocation", "Lcom/mapbox/geojson/Point;", NotificationCompat.CATEGORY_EVENT, "Lcom/mapbox/search/analytics/FeedbackEvent;", "asTemplate", "", "callback", "Lcom/mapbox/search/common/CompletionCallback;", "Lcom/mapbox/search/analytics/events/SearchFeedbackEvent;", "searchSuggestion", "Lcom/mapbox/search/result/SearchSuggestion;", "createRawFeedbackEvent", "executor", "Ljava/util/concurrent/Executor;", "", "sendEventJson", "eventJson", "sendFeedback", "favoriteRecord", "Lcom/mapbox/search/record/FavoriteRecord;", "historyRecord", "Lcom/mapbox/search/record/HistoryRecord;", "sendFeedbackInternal", "feedbackEvent", "sendMissingResultFeedback", "Lcom/mapbox/search/analytics/MissingResultFeedbackEvent;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AnalyticsServiceImpl implements AnalyticsService {

    @NotNull
    private final Context context;

    @NotNull
    private final AnalyticsEventJsonParser eventsJsonParser;

    @NotNull
    private final EventsServiceInterface eventsService;

    @NotNull
    private final SearchFeedbackEventsFactory feedbackEventsFactory;

    @NotNull
    private final LocationEngine locationEngine;

    /* JADX INFO: renamed from: com.mapbox.search.analytics.AnalyticsServiceImpl$createRawFeedbackEvent$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0007\u001a\u00060\bj\u0002`\tH\u0016¨\u0006\n"}, d2 = {"com/mapbox/search/analytics/AnalyticsServiceImpl$createRawFeedbackEvent$1", "Lcom/mapbox/search/common/CompletionCallback;", "Lcom/mapbox/search/analytics/events/SearchFeedbackEvent;", "onComplete", "", "result", "onError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class AnonymousClass1 implements CompletionCallback<SearchFeedbackEvent> {
        final /* synthetic */ CompletionCallback<String> $callback;
        final /* synthetic */ Executor $executor;
        final /* synthetic */ AnalyticsServiceImpl this$0;

        AnonymousClass1(Executor executor, CompletionCallback<String> completionCallback, AnalyticsServiceImpl analyticsServiceImpl) {
            this.$executor = executor;
            this.$callback = completionCallback;
            this.this$0 = analyticsServiceImpl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onComplete$lambda-0, reason: not valid java name */
        public static final void m2331onComplete$lambda0(CompletionCallback callback, AnalyticsServiceImpl this$0, SearchFeedbackEvent result) {
            Intrinsics.j(callback, "$callback");
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(result, "$result");
            callback.onComplete(this$0.eventsJsonParser.serialize(result));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onError$lambda-1, reason: not valid java name */
        public static final void m2332onError$lambda1(CompletionCallback callback, Exception e7) {
            Intrinsics.j(callback, "$callback");
            Intrinsics.j(e7, "$e");
            callback.onError(e7);
        }

        @Override // com.mapbox.search.common.CompletionCallback
        public void onError(@NotNull final Exception e7) {
            Intrinsics.j(e7, "e");
            Executor executor = this.$executor;
            final CompletionCallback<String> completionCallback = this.$callback;
            executor.execute(new Runnable() { // from class: com.mapbox.search.analytics.b
                @Override // java.lang.Runnable
                public final void run() {
                    AnalyticsServiceImpl.AnonymousClass1.m2332onError$lambda1(completionCallback, e7);
                }
            });
        }

        @Override // com.mapbox.search.common.CompletionCallback
        public void onComplete(@NotNull final SearchFeedbackEvent result) {
            Intrinsics.j(result, "result");
            Executor executor = this.$executor;
            final CompletionCallback<String> completionCallback = this.$callback;
            final AnalyticsServiceImpl analyticsServiceImpl = this.this$0;
            executor.execute(new Runnable() { // from class: com.mapbox.search.analytics.c
                @Override // java.lang.Runnable
                public final void run() {
                    AnalyticsServiceImpl.AnonymousClass1.m2331onComplete$lambda0(completionCallback, analyticsServiceImpl, result);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.analytics.AnalyticsServiceImpl$createRawFeedbackEvent$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0007\u001a\u00060\bj\u0002`\tH\u0016¨\u0006\n"}, d2 = {"com/mapbox/search/analytics/AnalyticsServiceImpl$createRawFeedbackEvent$2", "Lcom/mapbox/search/common/CompletionCallback;", "Lcom/mapbox/search/analytics/events/SearchFeedbackEvent;", "onComplete", "", "result", "onError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class AnonymousClass2 implements CompletionCallback<SearchFeedbackEvent> {
        final /* synthetic */ CompletionCallback<String> $callback;
        final /* synthetic */ Executor $executor;
        final /* synthetic */ AnalyticsServiceImpl this$0;

        AnonymousClass2(Executor executor, CompletionCallback<String> completionCallback, AnalyticsServiceImpl analyticsServiceImpl) {
            this.$executor = executor;
            this.$callback = completionCallback;
            this.this$0 = analyticsServiceImpl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onComplete$lambda-0, reason: not valid java name */
        public static final void m2333onComplete$lambda0(CompletionCallback callback, AnalyticsServiceImpl this$0, SearchFeedbackEvent result) {
            Intrinsics.j(callback, "$callback");
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(result, "$result");
            callback.onComplete(this$0.eventsJsonParser.serialize(result));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onError$lambda-1, reason: not valid java name */
        public static final void m2334onError$lambda1(CompletionCallback callback, Exception e7) {
            Intrinsics.j(callback, "$callback");
            Intrinsics.j(e7, "$e");
            callback.onError(e7);
        }

        @Override // com.mapbox.search.common.CompletionCallback
        public void onError(@NotNull final Exception e7) {
            Intrinsics.j(e7, "e");
            Executor executor = this.$executor;
            final CompletionCallback<String> completionCallback = this.$callback;
            executor.execute(new Runnable() { // from class: com.mapbox.search.analytics.e
                @Override // java.lang.Runnable
                public final void run() {
                    AnalyticsServiceImpl.AnonymousClass2.m2334onError$lambda1(completionCallback, e7);
                }
            });
        }

        @Override // com.mapbox.search.common.CompletionCallback
        public void onComplete(@NotNull final SearchFeedbackEvent result) {
            Intrinsics.j(result, "result");
            Executor executor = this.$executor;
            final CompletionCallback<String> completionCallback = this.$callback;
            final AnalyticsServiceImpl analyticsServiceImpl = this.this$0;
            executor.execute(new Runnable() { // from class: com.mapbox.search.analytics.d
                @Override // java.lang.Runnable
                public final void run() {
                    AnalyticsServiceImpl.AnonymousClass2.m2333onComplete$lambda0(completionCallback, analyticsServiceImpl, result);
                }
            });
        }
    }

    public AnalyticsServiceImpl(@NotNull Context context, @NotNull EventsServiceInterface eventsService, @NotNull AnalyticsEventJsonParser eventsJsonParser, @NotNull SearchFeedbackEventsFactory feedbackEventsFactory, @NotNull LocationEngine locationEngine) {
        Intrinsics.j(context, "context");
        Intrinsics.j(eventsService, "eventsService");
        Intrinsics.j(eventsJsonParser, "eventsJsonParser");
        Intrinsics.j(feedbackEventsFactory, "feedbackEventsFactory");
        Intrinsics.j(locationEngine, "locationEngine");
        this.context = context;
        this.eventsService = eventsService;
        this.eventsJsonParser = eventsJsonParser;
        this.feedbackEventsFactory = feedbackEventsFactory;
        this.locationEngine = locationEngine;
    }

    private final void createFeedbackEvent(SearchResult searchResult, ResponseInfo responseInfo, Point currentLocation, FeedbackEvent event, boolean asTemplate, CompletionCallback<SearchFeedbackEvent> callback) {
        this.feedbackEventsFactory.createSearchFeedbackEvent(searchResult.getBase().getRawSearchResult(), searchResult.getRequestOptions(), responseInfo == null ? null : responseInfo.getCoreSearchResponse(), currentLocation, responseInfo != null ? Boolean.valueOf(responseInfo.getIsReproducible()) : null, event, Boolean.valueOf(searchResult.getIndexableRecord() != null), asTemplate, callback);
    }

    static /* synthetic */ void createFeedbackEvent$default(AnalyticsServiceImpl analyticsServiceImpl, SearchResult searchResult, ResponseInfo responseInfo, Point point, FeedbackEvent feedbackEvent, boolean z6, CompletionCallback completionCallback, int i7, Object obj) {
        if ((i7 & 8) != 0) {
            feedbackEvent = null;
        }
        FeedbackEvent feedbackEvent2 = feedbackEvent;
        if ((i7 & 16) != 0) {
            z6 = false;
        }
        analyticsServiceImpl.createFeedbackEvent(searchResult, responseInfo, point, feedbackEvent2, z6, (CompletionCallback<SearchFeedbackEvent>) completionCallback);
    }

    private final void sendEventJson(String eventJson) {
        Expected<String, Value> expectedFromJson = Value.fromJson(eventJson);
        Intrinsics.i(expectedFromJson, "fromJson(eventJson)");
        if (!expectedFromJson.isValue()) {
            LogKt.loge$default(Intrinsics.s("Unable to create event from json event: ", expectedFromJson.getError()), null, 2, null);
            return;
        }
        Value value = expectedFromJson.getValue();
        Intrinsics.g(value);
        this.eventsService.sendEvent(new Event(value, null), new EventsServiceResponseCallback() { // from class: com.mapbox.search.analytics.a
            @Override // com.mapbox.common.EventsServiceResponseCallback
            public final void run(EventsServiceError eventsServiceError) {
                AnalyticsServiceImpl.m2330sendEventJson$lambda2(eventsServiceError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: sendEventJson$lambda-2, reason: not valid java name */
    public static final void m2330sendEventJson$lambda2(EventsServiceError eventsServiceError) {
        if (eventsServiceError != null) {
            LogKt.loge$default(Intrinsics.s("Unable to send event: ", eventsServiceError), null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendFeedbackInternal(SearchFeedbackEvent feedbackEvent) {
        try {
            if (!feedbackEvent.isValid()) {
                throw new IllegalStateException(Intrinsics.s("Event is not valid ", feedbackEvent).toString());
            }
            sendEventJson(this.eventsJsonParser.serialize(feedbackEvent));
            LogKt.logd$default(Intrinsics.s("Feedback event: ", feedbackEvent), null, 2, null);
        } catch (Exception e7) {
            new IllegalStateException(("Unable to send event: " + feedbackEvent + ": " + ((Object) e7.getMessage())).toString(), e7);
            LogKt.loge$default(("Unable to send event: " + feedbackEvent + ": " + ((Object) e7.getMessage())).toString(), null, 2, null);
        }
    }

    public final void createRawFeedbackEvent(@NotNull SearchResult searchResult, @NotNull ResponseInfo responseInfo, @NotNull Executor executor, @NotNull CompletionCallback<String> callback) {
        Intrinsics.j(searchResult, "searchResult");
        Intrinsics.j(responseInfo, "responseInfo");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        createFeedbackEvent$default(this, searchResult, responseInfo, (Point) null, (FeedbackEvent) null, true, (CompletionCallback) new AnonymousClass1(executor, callback, this), 8, (Object) null);
    }

    @Override // com.mapbox.search.analytics.AnalyticsService
    public void sendFeedback(@NotNull final SearchResult searchResult, @NotNull final ResponseInfo responseInfo, @NotNull final FeedbackEvent event) {
        Intrinsics.j(searchResult, "searchResult");
        Intrinsics.j(responseInfo, "responseInfo");
        Intrinsics.j(event, "event");
        LocationEngineKt.lastKnownLocationOrNull(this.locationEngine, this.context, new Function1<Point, Unit>() { // from class: com.mapbox.search.analytics.AnalyticsServiceImpl.sendFeedback.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Point) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Point point) {
                final AnalyticsServiceImpl analyticsServiceImpl = AnalyticsServiceImpl.this;
                SearchResult searchResult2 = searchResult;
                ResponseInfo responseInfo2 = responseInfo;
                final FeedbackEvent feedbackEvent = event;
                AnalyticsServiceImpl.createFeedbackEvent$default(analyticsServiceImpl, searchResult2, responseInfo2, point, feedbackEvent, false, (CompletionCallback) new CompletionCallback<SearchFeedbackEvent>() { // from class: com.mapbox.search.analytics.AnalyticsServiceImpl.sendFeedback.1.1
                    @Override // com.mapbox.search.common.CompletionCallback
                    public void onError(@NotNull Exception e7) {
                        Intrinsics.j(e7, "e");
                        LogKt.loge$default("Unable to send event " + feedbackEvent + ": " + ((Object) e7.getMessage()), null, 2, null);
                    }

                    @Override // com.mapbox.search.common.CompletionCallback
                    public void onComplete(@NotNull SearchFeedbackEvent result) {
                        Intrinsics.j(result, "result");
                        analyticsServiceImpl.sendFeedbackInternal(result);
                    }
                }, 16, (Object) null);
            }
        });
    }

    @Override // com.mapbox.search.analytics.AnalyticsService
    public void sendMissingResultFeedback(@NotNull final MissingResultFeedbackEvent event) {
        Intrinsics.j(event, "event");
        LocationEngineKt.lastKnownLocationOrNull(this.locationEngine, this.context, new Function1<Point, Unit>() { // from class: com.mapbox.search.analytics.AnalyticsServiceImpl.sendMissingResultFeedback.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Point) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Point point) {
                SearchFeedbackEventsFactory searchFeedbackEventsFactory = AnalyticsServiceImpl.this.feedbackEventsFactory;
                final MissingResultFeedbackEvent missingResultFeedbackEvent = event;
                final AnalyticsServiceImpl analyticsServiceImpl = AnalyticsServiceImpl.this;
                searchFeedbackEventsFactory.createSearchFeedbackEvent(missingResultFeedbackEvent, point, new CompletionCallback<SearchFeedbackEvent>() { // from class: com.mapbox.search.analytics.AnalyticsServiceImpl.sendMissingResultFeedback.1.1
                    @Override // com.mapbox.search.common.CompletionCallback
                    public void onError(@NotNull Exception e7) {
                        Intrinsics.j(e7, "e");
                        LogKt.loge$default("Unable to send event " + missingResultFeedbackEvent + ": " + ((Object) e7.getMessage()), null, 2, null);
                    }

                    @Override // com.mapbox.search.common.CompletionCallback
                    public void onComplete(@NotNull SearchFeedbackEvent result) {
                        Intrinsics.j(result, "result");
                        analyticsServiceImpl.sendFeedbackInternal(result);
                    }
                });
            }
        });
    }

    static /* synthetic */ void createFeedbackEvent$default(AnalyticsServiceImpl analyticsServiceImpl, SearchSuggestion searchSuggestion, ResponseInfo responseInfo, Point point, FeedbackEvent feedbackEvent, boolean z6, CompletionCallback completionCallback, int i7, Object obj) {
        if ((i7 & 8) != 0) {
            feedbackEvent = null;
        }
        FeedbackEvent feedbackEvent2 = feedbackEvent;
        if ((i7 & 16) != 0) {
            z6 = false;
        }
        analyticsServiceImpl.createFeedbackEvent(searchSuggestion, responseInfo, point, feedbackEvent2, z6, (CompletionCallback<SearchFeedbackEvent>) completionCallback);
    }

    @Override // com.mapbox.search.analytics.AnalyticsService
    public void sendFeedback(@NotNull final SearchSuggestion searchSuggestion, @NotNull final ResponseInfo responseInfo, @NotNull final FeedbackEvent event) {
        Intrinsics.j(searchSuggestion, "searchSuggestion");
        Intrinsics.j(responseInfo, "responseInfo");
        Intrinsics.j(event, "event");
        LocationEngineKt.lastKnownLocationOrNull(this.locationEngine, this.context, new Function1<Point, Unit>() { // from class: com.mapbox.search.analytics.AnalyticsServiceImpl.sendFeedback.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Point) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Point point) {
                final AnalyticsServiceImpl analyticsServiceImpl = AnalyticsServiceImpl.this;
                SearchSuggestion searchSuggestion2 = searchSuggestion;
                ResponseInfo responseInfo2 = responseInfo;
                final FeedbackEvent feedbackEvent = event;
                AnalyticsServiceImpl.createFeedbackEvent$default(analyticsServiceImpl, searchSuggestion2, responseInfo2, point, feedbackEvent, false, (CompletionCallback) new CompletionCallback<SearchFeedbackEvent>() { // from class: com.mapbox.search.analytics.AnalyticsServiceImpl.sendFeedback.2.1
                    @Override // com.mapbox.search.common.CompletionCallback
                    public void onError(@NotNull Exception e7) {
                        Intrinsics.j(e7, "e");
                        LogKt.loge$default("Unable to send event " + feedbackEvent + ": " + ((Object) e7.getMessage()), null, 2, null);
                    }

                    @Override // com.mapbox.search.common.CompletionCallback
                    public void onComplete(@NotNull SearchFeedbackEvent result) {
                        Intrinsics.j(result, "result");
                        analyticsServiceImpl.sendFeedbackInternal(result);
                    }
                }, 16, (Object) null);
            }
        });
    }

    public final void createRawFeedbackEvent(@NotNull SearchSuggestion searchSuggestion, @NotNull ResponseInfo responseInfo, @NotNull Executor executor, @NotNull CompletionCallback<String> callback) {
        Intrinsics.j(searchSuggestion, "searchSuggestion");
        Intrinsics.j(responseInfo, "responseInfo");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        createFeedbackEvent$default(this, searchSuggestion, responseInfo, (Point) null, (FeedbackEvent) null, true, (CompletionCallback) new AnonymousClass2(executor, callback, this), 8, (Object) null);
    }

    @Override // com.mapbox.search.analytics.AnalyticsService
    public void sendFeedback(@NotNull final HistoryRecord historyRecord, @NotNull final FeedbackEvent event) {
        Intrinsics.j(historyRecord, "historyRecord");
        Intrinsics.j(event, "event");
        LocationEngineKt.lastKnownLocationOrNull(this.locationEngine, this.context, new Function1<Point, Unit>() { // from class: com.mapbox.search.analytics.AnalyticsServiceImpl.sendFeedback.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Point) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Point point) {
                AnalyticsServiceImpl.this.sendFeedbackInternal(AnalyticsServiceImpl.this.feedbackEventsFactory.createSearchFeedbackEvent(historyRecord, event, point));
            }
        });
    }

    @Override // com.mapbox.search.analytics.AnalyticsService
    public void sendFeedback(@NotNull final FavoriteRecord favoriteRecord, @NotNull final FeedbackEvent event) {
        Intrinsics.j(favoriteRecord, "favoriteRecord");
        Intrinsics.j(event, "event");
        LocationEngineKt.lastKnownLocationOrNull(this.locationEngine, this.context, new Function1<Point, Unit>() { // from class: com.mapbox.search.analytics.AnalyticsServiceImpl.sendFeedback.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Point) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Point point) {
                AnalyticsServiceImpl.this.sendFeedbackInternal(AnalyticsServiceImpl.this.feedbackEventsFactory.createSearchFeedbackEvent(favoriteRecord, event, point));
            }
        });
    }

    private final void createFeedbackEvent(SearchSuggestion searchSuggestion, ResponseInfo responseInfo, Point currentLocation, FeedbackEvent event, boolean asTemplate, CompletionCallback<SearchFeedbackEvent> callback) {
        this.feedbackEventsFactory.createSearchFeedbackEvent(searchSuggestion.getBase().getRawSearchResult(), searchSuggestion.getRequestOptions(), responseInfo == null ? null : responseInfo.getCoreSearchResponse(), currentLocation, responseInfo != null ? Boolean.valueOf(responseInfo.getIsReproducible()) : null, event, Boolean.valueOf(SearchSuggestionKt.isIndexableRecordSuggestion(searchSuggestion)), asTemplate, callback);
    }
}
