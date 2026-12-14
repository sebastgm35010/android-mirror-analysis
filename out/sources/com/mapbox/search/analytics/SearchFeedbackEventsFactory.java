package com.mapbox.search.analytics;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.Point;
import com.mapbox.search.QueryType;
import com.mapbox.search.QueryTypeKt;
import com.mapbox.search.RequestOptions;
import com.mapbox.search.RequestOptionsKt;
import com.mapbox.search.ViewportProvider;
import com.mapbox.search.analytics.events.AppMetadata;
import com.mapbox.search.analytics.events.SearchFeedbackEvent;
import com.mapbox.search.analytics.events.SearchResultEntry;
import com.mapbox.search.analytics.events.SearchResultsInfo;
import com.mapbox.search.base.location.LocationUtilsKt;
import com.mapbox.search.base.result.BaseRawResultType;
import com.mapbox.search.base.result.BaseRawSearchResult;
import com.mapbox.search.base.result.BaseRawSearchResultKt;
import com.mapbox.search.base.result.BaseSearchAddress;
import com.mapbox.search.base.result.BaseSearchResponse;
import com.mapbox.search.base.utils.FormattedTimeProvider;
import com.mapbox.search.base.utils.UUIDProvider;
import com.mapbox.search.base.utils.orientation.ScreenOrientation;
import com.mapbox.search.common.CompletionCallback;
import com.mapbox.search.common.Country;
import com.mapbox.search.common.Language;
import com.mapbox.search.internal.bindgen.FeedbackEventCallback;
import com.mapbox.search.internal.bindgen.SearchEngineInterface;
import com.mapbox.search.record.IndexableRecord;
import com.mapbox.search.result.SearchAddress;
import com.mapbox.search.result.SearchAddressKt;
import com.mapbox.search.utils.bitmap.BitmapEncodeOptions;
import com.mapbox.search.utils.bitmap.BitmapsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 /2\u00020\u0001:\u0001/BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\u0010\b\u001a\u00060\tj\u0002`\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u0010¢\u0006\u0002\u0010\u0012J(\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0007Jm\u0010\u0013\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010&\u001a\u00020#2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0002\u0010'J \u0010\u0013\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020)2\u0006\u0010\u0015\u001a\u00020$2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u001e\u0010*\u001a\u00020\u0014*\u00020\u001b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010+\u001a\u00020\u0003H\u0002J\u0014\u0010,\u001a\u00020\u0014*\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J%\u0010-\u001a\u00020\u0014*\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0002\u0010.R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00060\tj\u0002`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/mapbox/search/analytics/SearchFeedbackEventsFactory;", "", "providedUserAgent", "", "viewportProvider", "Lcom/mapbox/search/ViewportProvider;", "uuidProvider", "Lcom/mapbox/search/base/utils/UUIDProvider;", "coreSearchEngine", "Lcom/mapbox/search/internal/bindgen/SearchEngineInterface;", "Lcom/mapbox/search/base/core/CoreSearchEngineInterface;", "eventJsonParser", "Lcom/mapbox/search/analytics/AnalyticsEventJsonParser;", "formattedTimeProvider", "Lcom/mapbox/search/base/utils/FormattedTimeProvider;", "bitmapEncoder", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "(Ljava/lang/String;Lcom/mapbox/search/ViewportProvider;Lcom/mapbox/search/base/utils/UUIDProvider;Lcom/mapbox/search/internal/bindgen/SearchEngineInterface;Lcom/mapbox/search/analytics/AnalyticsEventJsonParser;Lcom/mapbox/search/base/utils/FormattedTimeProvider;Lkotlin/jvm/functions/Function1;)V", "createSearchFeedbackEvent", "", NotificationCompat.CATEGORY_EVENT, "Lcom/mapbox/search/analytics/MissingResultFeedbackEvent;", "currentLocation", "Lcom/mapbox/geojson/Point;", "callback", "Lcom/mapbox/search/common/CompletionCallback;", "Lcom/mapbox/search/analytics/events/SearchFeedbackEvent;", "baseRawSearchResult", "Lcom/mapbox/search/base/result/BaseRawSearchResult;", "requestOptions", "Lcom/mapbox/search/RequestOptions;", "searchResponse", "Lcom/mapbox/search/base/result/BaseSearchResponse;", "isReproducible", "", "Lcom/mapbox/search/analytics/FeedbackEvent;", "isCached", "asTemplate", "(Lcom/mapbox/search/base/result/BaseRawSearchResult;Lcom/mapbox/search/RequestOptions;Lcom/mapbox/search/base/result/BaseSearchResponse;Lcom/mapbox/geojson/Point;Ljava/lang/Boolean;Lcom/mapbox/search/analytics/FeedbackEvent;Ljava/lang/Boolean;ZLcom/mapbox/search/common/CompletionCallback;)V", "record", "Lcom/mapbox/search/record/IndexableRecord;", "fillCommonData", "feedbackId", "fillRequestOptionsData", "fillSearchResultData", "(Lcom/mapbox/search/analytics/events/SearchFeedbackEvent;Lcom/mapbox/search/base/result/BaseSearchResponse;Ljava/lang/Boolean;)V", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchFeedbackEventsFactory {

    @Deprecated
    @NotNull
    public static final String INDEXABLE_RECORD_FALLBACK_FEEDBACK_NAME = "<No address>";

    @Deprecated
    @NotNull
    public static final String INDEXABLE_RECORD_SESSION_IDENTIFIER = "<Not available>";

    @Deprecated
    @NotNull
    public static final String MISSING_RESULT_FEEDBACK_REASON = "cannot_find";

    @Deprecated
    @NotNull
    public static final String SEARCH_FEEDBACK_SCHEMA_VERSION = "2.3";

    @NotNull
    private final Function1<Bitmap, String> bitmapEncoder;

    @NotNull
    private final SearchEngineInterface coreSearchEngine;

    @NotNull
    private final AnalyticsEventJsonParser eventJsonParser;

    @NotNull
    private final FormattedTimeProvider formattedTimeProvider;

    @NotNull
    private final String providedUserAgent;

    @NotNull
    private final UUIDProvider uuidProvider;

    @Nullable
    private final ViewportProvider viewportProvider;

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final BitmapEncodeOptions BITMAP_ENCODE_OPTIONS = new BitmapEncodeOptions(400, 90);

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mapbox/search/analytics/SearchFeedbackEventsFactory$Companion;", "", "()V", "BITMAP_ENCODE_OPTIONS", "Lcom/mapbox/search/utils/bitmap/BitmapEncodeOptions;", "getBITMAP_ENCODE_OPTIONS", "()Lcom/mapbox/search/utils/bitmap/BitmapEncodeOptions;", "INDEXABLE_RECORD_FALLBACK_FEEDBACK_NAME", "", "INDEXABLE_RECORD_SESSION_IDENTIFIER", "MISSING_RESULT_FEEDBACK_REASON", "SEARCH_FEEDBACK_SCHEMA_VERSION", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final BitmapEncodeOptions getBITMAP_ENCODE_OPTIONS() {
            return SearchFeedbackEventsFactory.BITMAP_ENCODE_OPTIONS;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchFeedbackEventsFactory(@NotNull String providedUserAgent, @Nullable ViewportProvider viewportProvider, @NotNull UUIDProvider uuidProvider, @NotNull SearchEngineInterface coreSearchEngine, @NotNull AnalyticsEventJsonParser eventJsonParser, @NotNull FormattedTimeProvider formattedTimeProvider, @NotNull Function1<? super Bitmap, String> bitmapEncoder) {
        Intrinsics.j(providedUserAgent, "providedUserAgent");
        Intrinsics.j(uuidProvider, "uuidProvider");
        Intrinsics.j(coreSearchEngine, "coreSearchEngine");
        Intrinsics.j(eventJsonParser, "eventJsonParser");
        Intrinsics.j(formattedTimeProvider, "formattedTimeProvider");
        Intrinsics.j(bitmapEncoder, "bitmapEncoder");
        this.providedUserAgent = providedUserAgent;
        this.viewportProvider = viewportProvider;
        this.uuidProvider = uuidProvider;
        this.coreSearchEngine = coreSearchEngine;
        this.eventJsonParser = eventJsonParser;
        this.formattedTimeProvider = formattedTimeProvider;
        this.bitmapEncoder = bitmapEncoder;
    }

    public static /* synthetic */ void createSearchFeedbackEvent$default(SearchFeedbackEventsFactory searchFeedbackEventsFactory, BaseRawSearchResult baseRawSearchResult, RequestOptions requestOptions, BaseSearchResponse baseSearchResponse, Point point, Boolean bool, FeedbackEvent feedbackEvent, Boolean bool2, boolean z6, CompletionCallback completionCallback, int i7, Object obj) {
        searchFeedbackEventsFactory.createSearchFeedbackEvent(baseRawSearchResult, requestOptions, baseSearchResponse, point, (i7 & 16) != 0 ? null : bool, (i7 & 32) != 0 ? null : feedbackEvent, (i7 & 64) != 0 ? null : bool2, (i7 & 128) != 0 ? false : z6, completionCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createSearchFeedbackEvent$lambda-2, reason: not valid java name */
    public static final void m2335createSearchFeedbackEvent$lambda2(SearchFeedbackEventsFactory this$0, CompletionCallback callback, BaseRawSearchResult baseRawSearchResult, Boolean bool, RequestOptions requestOptions, FeedbackEvent feedbackEvent, BaseSearchResponse baseSearchResponse, Boolean bool2, boolean z6, Point point, String it) throws JSONException {
        Integer serverIndex;
        Bitmap screenshot;
        Point center;
        List<String> names;
        String str;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(requestOptions, "$requestOptions");
        Intrinsics.j(it, "it");
        SearchFeedbackEvent searchFeedbackEvent = this$0.eventJsonParser.parse(it);
        if (!(searchFeedbackEvent instanceof SearchFeedbackEvent)) {
            searchFeedbackEvent = null;
        }
        if (searchFeedbackEvent == null) {
            callback.onError(new Exception(Intrinsics.s("Unable to parse event: ", it)));
            return;
        }
        searchFeedbackEvent.setEvent(SearchFeedbackEvent.EVENT_NAME);
        searchFeedbackEvent.setCreated(this$0.formattedTimeProvider.currentTimeIso8601Formatted());
        searchFeedbackEvent.setResultIndex((baseRawSearchResult == null || (serverIndex = baseRawSearchResult.getServerIndex()) == null) ? -1 : serverIndex);
        Boolean bool3 = Boolean.TRUE;
        searchFeedbackEvent.setSessionIdentifier(Intrinsics.e(bool, bool3) ? INDEXABLE_RECORD_SESSION_IDENTIFIER : requestOptions.getSessionID());
        String str2 = "";
        if (baseRawSearchResult != null && (names = baseRawSearchResult.getNames()) != null && (str = (String) CollectionsKt___CollectionsKt.i0(names)) != null) {
            str2 = str;
        }
        searchFeedbackEvent.setSelectedItemName(str2);
        searchFeedbackEvent.setFeedbackReason(feedbackEvent == null ? null : feedbackEvent.getReason());
        searchFeedbackEvent.setQueryString(requestOptions.getQuery());
        this$0.fillRequestOptionsData(searchFeedbackEvent, requestOptions);
        this$0.fillSearchResultData(searchFeedbackEvent, baseSearchResponse, bool2);
        searchFeedbackEvent.setFeedbackText(feedbackEvent == null ? null : feedbackEvent.getText());
        searchFeedbackEvent.setScreenshot((feedbackEvent == null || (screenshot = feedbackEvent.getScreenshot()) == null) ? null : (String) this$0.bitmapEncoder.invoke(screenshot));
        if ((feedbackEvent == null ? null : feedbackEvent.getSessionId()) != null) {
            searchFeedbackEvent.setAppMetadata(new AppMetadata(null, null, null, feedbackEvent.getSessionId(), 7, null));
        }
        searchFeedbackEvent.setResultId((Intrinsics.e(bool, bool3) || baseRawSearchResult == null) ? null : baseRawSearchResult.getId());
        searchFeedbackEvent.setResultCoordinates((baseRawSearchResult == null || (center = baseRawSearchResult.getCenter()) == null) ? null : center.coordinates());
        searchFeedbackEvent.setSchema("search.feedback-2.3");
        if (z6) {
            searchFeedbackEvent.setLatitude(null);
            searchFeedbackEvent.setLongitude(null);
            searchFeedbackEvent.setUserAgent(null);
        } else {
            String feedbackId = feedbackEvent != null ? feedbackEvent.getFeedbackId() : null;
            if (feedbackId == null) {
                feedbackId = this$0.uuidProvider.generateUUID();
            }
            this$0.fillCommonData(searchFeedbackEvent, point, feedbackId);
            searchFeedbackEvent.setCached(bool);
        }
        callback.onComplete(searchFeedbackEvent);
    }

    private final void fillCommonData(SearchFeedbackEvent searchFeedbackEvent, Point point, String str) {
        BoundingBox viewport;
        searchFeedbackEvent.setLatitude(point == null ? null : Double.valueOf(point.latitude()));
        searchFeedbackEvent.setLongitude(point != null ? Double.valueOf(point.longitude()) : null);
        searchFeedbackEvent.setUserAgent(this.providedUserAgent);
        ViewportProvider viewportProvider = this.viewportProvider;
        if (viewportProvider != null && (viewport = viewportProvider.getViewport()) != null) {
            searchFeedbackEvent.setMapZoom(Float.valueOf(LocationUtilsKt.calculateMapZoom(viewport)));
            double d7 = 2;
            searchFeedbackEvent.setMapCenterLatitude(Double.valueOf((viewport.north() + viewport.south()) / d7));
            searchFeedbackEvent.setMapCenterLongitude(Double.valueOf((viewport.east() + viewport.west()) / d7));
        }
        searchFeedbackEvent.setFeedbackId(str);
    }

    private final void fillRequestOptionsData(SearchFeedbackEvent searchFeedbackEvent, RequestOptions requestOptions) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        List<Language> languages = requestOptions.getOptions().getLanguages();
        if (languages == null) {
            arrayList = null;
        } else {
            List<Language> list = languages;
            arrayList = new ArrayList(g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Language) it.next()).getCode());
            }
        }
        searchFeedbackEvent.setLanguage(arrayList);
        BoundingBox boundingBox = requestOptions.getOptions().getBoundingBox();
        searchFeedbackEvent.setBoundingBox(boundingBox == null ? null : kotlin.collections.f.n(Double.valueOf(boundingBox.west()), Double.valueOf(boundingBox.south()), Double.valueOf(boundingBox.east()), Double.valueOf(boundingBox.north())));
        List<Country> countries = requestOptions.getOptions().getCountries();
        if (countries == null) {
            arrayList2 = null;
        } else {
            List<Country> list2 = countries;
            arrayList2 = new ArrayList(g.v(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Country) it2.next()).getCode());
            }
        }
        searchFeedbackEvent.setCountry(arrayList2);
        List<QueryType> types = requestOptions.getOptions().getTypes();
        if (types == null) {
            arrayList3 = null;
        } else {
            List<QueryType> list3 = types;
            arrayList3 = new ArrayList(g.v(list3, 10));
            Iterator<T> it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList3.add(QueryTypeKt.mapToCore((QueryType) it3.next()).toString());
            }
        }
        searchFeedbackEvent.setTypes(arrayList3);
        searchFeedbackEvent.setFuzzyMatch(requestOptions.getOptions().getFuzzyMatch());
        searchFeedbackEvent.setLimit(requestOptions.getOptions().getLimit());
        Point proximity = requestOptions.getOptions().getProximity();
        searchFeedbackEvent.setProximity(proximity == null ? null : proximity.coordinates());
        searchFeedbackEvent.setResponseUuid(requestOptions.getRequestContext().getResponseUuid());
        Locale keyboardLocale = requestOptions.getRequestContext().getKeyboardLocale();
        searchFeedbackEvent.setKeyboardLocale(keyboardLocale == null ? null : keyboardLocale.getLanguage());
        ScreenOrientation screenOrientation = requestOptions.getRequestContext().getScreenOrientation();
        searchFeedbackEvent.setOrientation(screenOrientation != null ? screenOrientation.getRawValue() : null);
    }

    private final void fillSearchResultData(SearchFeedbackEvent searchFeedbackEvent, BaseSearchResponse baseSearchResponse, Boolean bool) {
        ArrayList arrayList;
        String str;
        String str2;
        BaseSearchAddress baseSearchAddress;
        SearchAddress searchAddressMapToPlatform;
        String strSerializeAny = null;
        BaseSearchResponse.Result result = baseSearchResponse == null ? null : baseSearchResponse.getResult();
        BaseSearchResponse.Result.Success success = result instanceof BaseSearchResponse.Result.Success ? (BaseSearchResponse.Result.Success) result : null;
        List<BaseRawSearchResult> result2 = success == null ? null : success.getResult();
        if (result2 == null) {
            arrayList = null;
        } else {
            List<BaseRawSearchResult> list = result2;
            arrayList = new ArrayList(g.v(list, 10));
            for (BaseRawSearchResult baseRawSearchResult : list) {
                BaseRawResultType baseRawResultType = BaseRawResultType.USER_RECORD;
                if (baseRawResultType == CollectionsKt___CollectionsKt.i0(baseRawSearchResult.getTypes())) {
                    str = "<Local item>";
                } else {
                    str = (String) CollectionsKt___CollectionsKt.i0(baseRawSearchResult.getNames());
                    if (str == null) {
                        str = "";
                    }
                }
                String str3 = str;
                String descriptionAddress = baseRawSearchResult.getDescriptionAddress();
                if (descriptionAddress != null) {
                    str2 = descriptionAddress;
                } else {
                    List<BaseSearchAddress> addresses = baseRawSearchResult.getAddresses();
                    if (addresses == null || (baseSearchAddress = (BaseSearchAddress) CollectionsKt___CollectionsKt.j0(addresses, 0)) == null || (searchAddressMapToPlatform = SearchAddressKt.mapToPlatform(baseSearchAddress)) == null) {
                        str2 = null;
                    } else {
                        descriptionAddress = searchAddressMapToPlatform.formattedAddress(SearchAddress.FormatStyle.Full.INSTANCE);
                        str2 = descriptionAddress;
                    }
                }
                Point center = baseRawSearchResult.getCenter();
                List<Double> listCoordinates = center == null ? null : center.coordinates();
                String id = baseRawResultType == CollectionsKt___CollectionsKt.i0(baseRawSearchResult.getTypes()) ? "<Local id>" : baseRawSearchResult.getId();
                List<String> languages = baseRawSearchResult.getLanguages();
                List<BaseRawResultType> types = baseRawSearchResult.getTypes();
                ArrayList arrayList2 = new ArrayList(g.v(types, 10));
                Iterator<T> it = types.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((BaseRawResultType) it.next()).toString());
                }
                Map<String, String> externalIDs = baseRawSearchResult.getExternalIDs();
                arrayList.add(new SearchResultEntry(str3, str2, listCoordinates, id, languages, arrayList2, externalIDs == null ? null : new TreeMap(externalIDs), baseRawSearchResult.getCategories()));
            }
        }
        if (arrayList != null && bool != null) {
            strSerializeAny = this.eventJsonParser.serializeAny(new SearchResultsInfo(arrayList, Boolean.valueOf(!bool.booleanValue())));
        }
        searchFeedbackEvent.setSearchResultsJson(strSerializeAny);
    }

    @SuppressLint({"WrongConstant"})
    public final void createSearchFeedbackEvent(@NotNull MissingResultFeedbackEvent event, @Nullable Point currentLocation, @NotNull CompletionCallback<SearchFeedbackEvent> callback) {
        Intrinsics.j(event, "event");
        Intrinsics.j(callback, "callback");
        createSearchFeedbackEvent$default(this, null, event.getResponseInfo().getRequestOptions(), event.getResponseInfo().getCoreSearchResponse(), currentLocation, Boolean.valueOf(event.getResponseInfo().getIsReproducible()), new FeedbackEvent(MISSING_RESULT_FEEDBACK_REASON, event.getText(), event.getScreenshot(), event.getSessionId(), event.getFeedbackId()), null, false, callback, 64, null);
    }

    public /* synthetic */ SearchFeedbackEventsFactory(String str, ViewportProvider viewportProvider, UUIDProvider uUIDProvider, SearchEngineInterface searchEngineInterface, AnalyticsEventJsonParser analyticsEventJsonParser, FormattedTimeProvider formattedTimeProvider, Function1 function1, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, viewportProvider, uUIDProvider, searchEngineInterface, analyticsEventJsonParser, formattedTimeProvider, (i7 & 64) != 0 ? new Function1<Bitmap, String>() { // from class: com.mapbox.search.analytics.SearchFeedbackEventsFactory.1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final String invoke(@NotNull Bitmap it) {
                Intrinsics.j(it, "it");
                return BitmapsKt.encodeBase64(it, SearchFeedbackEventsFactory.Companion.getBITMAP_ENCODE_OPTIONS());
            }
        } : function1);
    }

    @NotNull
    public final SearchFeedbackEvent createSearchFeedbackEvent(@NotNull IndexableRecord record, @NotNull FeedbackEvent event, @Nullable Point currentLocation) {
        Intrinsics.j(record, "record");
        Intrinsics.j(event, "event");
        SearchAddress address = record.getAddress();
        String str = address == null ? null : address.formattedAddress(SearchAddress.FormatStyle.Full.INSTANCE);
        SearchFeedbackEvent searchFeedbackEvent = new SearchFeedbackEvent(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 31, null);
        searchFeedbackEvent.setEvent(SearchFeedbackEvent.EVENT_NAME);
        searchFeedbackEvent.setCreated(this.formattedTimeProvider.currentTimeIso8601Formatted());
        searchFeedbackEvent.setResultIndex(-1);
        searchFeedbackEvent.setSessionIdentifier(INDEXABLE_RECORD_SESSION_IDENTIFIER);
        if (str == null) {
            str = INDEXABLE_RECORD_FALLBACK_FEEDBACK_NAME;
        }
        searchFeedbackEvent.setSelectedItemName(str);
        searchFeedbackEvent.setFeedbackReason(event.getReason());
        searchFeedbackEvent.setQueryString("");
        String feedbackId = event.getFeedbackId();
        if (feedbackId == null) {
            feedbackId = this.uuidProvider.generateUUID();
        }
        fillCommonData(searchFeedbackEvent, currentLocation, feedbackId);
        searchFeedbackEvent.setCached(Boolean.TRUE);
        searchFeedbackEvent.setFeedbackText(event.getText());
        Bitmap screenshot = event.getScreenshot();
        searchFeedbackEvent.setScreenshot(screenshot == null ? null : (String) this.bitmapEncoder.invoke(screenshot));
        if (event.getSessionId() != null) {
            searchFeedbackEvent.setAppMetadata(new AppMetadata(null, null, null, event.getSessionId(), 7, null));
        }
        searchFeedbackEvent.setResultCoordinates(record.getCoordinate().coordinates());
        searchFeedbackEvent.setSchema("search.feedback-2.3");
        return searchFeedbackEvent;
    }

    public final void createSearchFeedbackEvent(@Nullable final BaseRawSearchResult baseRawSearchResult, @NotNull final RequestOptions requestOptions, @Nullable final BaseSearchResponse searchResponse, @Nullable final Point currentLocation, @Nullable final Boolean isReproducible, @Nullable final FeedbackEvent event, @Nullable final Boolean isCached, final boolean asTemplate, @NotNull final CompletionCallback<SearchFeedbackEvent> callback) {
        Intrinsics.j(requestOptions, "requestOptions");
        Intrinsics.j(callback, "callback");
        this.coreSearchEngine.makeFeedbackEvent(RequestOptionsKt.mapToCore(requestOptions), baseRawSearchResult == null ? null : BaseRawSearchResultKt.mapToCore(baseRawSearchResult), new FeedbackEventCallback() { // from class: com.mapbox.search.analytics.f
            @Override // com.mapbox.search.internal.bindgen.FeedbackEventCallback
            public final void run(String str) throws JSONException {
                SearchFeedbackEventsFactory.m2335createSearchFeedbackEvent$lambda2(this.f45540a, callback, baseRawSearchResult, isCached, requestOptions, event, searchResponse, isReproducible, asTemplate, currentLocation, str);
            }
        });
    }
}
