package com.mapbox.search.base.result;

import com.mapbox.search.base.BaseRequestOptions;
import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.base.record.BaseIndexableRecord;
import com.mapbox.search.base.record.IndexableRecordResolver;
import com.mapbox.search.base.task.AsyncOperationTaskImpl;
import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.internal.bindgen.ApiType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJG\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\u0010\r\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0018\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0004\u0012\u00020\u00160\u0013ø\u0001\u0000J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\bJ5\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0018\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u0014\u0012\u0004\u0012\u00020\u00160\u0013H\u0002ø\u0001\u0000J;\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\n2\u0018\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0014\u0012\u0004\u0012\u00020\u00160\u0013ø\u0001\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Lcom/mapbox/search/base/result/SearchResultFactory;", "", "recordResolver", "Lcom/mapbox/search/base/record/IndexableRecordResolver;", "(Lcom/mapbox/search/base/record/IndexableRecordResolver;)V", "createSearchResult", "Lcom/mapbox/search/base/result/BaseSearchResult;", "searchResult", "Lcom/mapbox/search/base/result/BaseRawSearchResult;", "requestOptions", "Lcom/mapbox/search/base/BaseRequestOptions;", "createSearchSuggestionAsync", "Lcom/mapbox/search/common/AsyncOperationTask;", "apiType", "Lcom/mapbox/search/internal/bindgen/ApiType;", "Lcom/mapbox/search/base/core/CoreApiType;", "callbackExecutor", "Ljava/util/concurrent/Executor;", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "", "isResolvedSearchResult", "", "isUserRecord", "resolveIndexableRecordAsync", "Lcom/mapbox/search/base/record/BaseIndexableRecord;", "resolveIndexableRecordSearchResultAsync", "Companion", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchResultFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final BaseRawResultType[] NOT_SEARCH_RESULT_TYPES = {BaseRawResultType.USER_RECORD, BaseRawResultType.CATEGORY, BaseRawResultType.BRAND, BaseRawResultType.QUERY, BaseRawResultType.UNKNOWN};

    @NotNull
    private final IndexableRecordResolver recordResolver;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u0011R\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mapbox/search/base/result/SearchResultFactory$Companion;", "", "()V", "NOT_SEARCH_RESULT_TYPES", "", "Lcom/mapbox/search/base/result/BaseRawResultType;", "getNOT_SEARCH_RESULT_TYPES", "()[Lcom/mapbox/search/base/result/BaseRawResultType;", "[Lcom/mapbox/search/base/result/BaseRawResultType;", "prepareSearchResultInfo", "", "searchResult", "Lcom/mapbox/search/base/result/BaseRawSearchResult;", "requestOptions", "Lcom/mapbox/search/base/BaseRequestOptions;", "apiType", "Lcom/mapbox/search/internal/bindgen/ApiType;", "Lcom/mapbox/search/base/core/CoreApiType;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ String prepareSearchResultInfo$default(Companion companion, BaseRawSearchResult baseRawSearchResult, BaseRequestOptions baseRequestOptions, ApiType apiType, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                baseRequestOptions = null;
            }
            if ((i7 & 4) != 0) {
                apiType = null;
            }
            return companion.prepareSearchResultInfo(baseRawSearchResult, baseRequestOptions, apiType);
        }

        @NotNull
        public final BaseRawResultType[] getNOT_SEARCH_RESULT_TYPES() {
            return SearchResultFactory.NOT_SEARCH_RESULT_TYPES;
        }

        @NotNull
        public final String prepareSearchResultInfo(@NotNull BaseRawSearchResult searchResult, @Nullable BaseRequestOptions requestOptions, @Nullable ApiType apiType) {
            Intrinsics.j(searchResult, "searchResult");
            return "[SearchResult] ID: " + searchResult.getId() + ", types: " + searchResult.getTypes() + ", request options: " + requestOptions + ", api: " + apiType;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ApiType.values().length];
            iArr[ApiType.GEOCODING.ordinal()] = 1;
            iArr[ApiType.SBS.ordinal()] = 2;
            iArr[ApiType.AUTOFILL.ordinal()] = 3;
            iArr[ApiType.SEARCH_BOX.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[BaseRawResultType.values().length];
            iArr2[BaseRawResultType.COUNTRY.ordinal()] = 1;
            iArr2[BaseRawResultType.REGION.ordinal()] = 2;
            iArr2[BaseRawResultType.PLACE.ordinal()] = 3;
            iArr2[BaseRawResultType.DISTRICT.ordinal()] = 4;
            iArr2[BaseRawResultType.LOCALITY.ordinal()] = 5;
            iArr2[BaseRawResultType.NEIGHBORHOOD.ordinal()] = 6;
            iArr2[BaseRawResultType.ADDRESS.ordinal()] = 7;
            iArr2[BaseRawResultType.POI.ordinal()] = 8;
            iArr2[BaseRawResultType.STREET.ordinal()] = 9;
            iArr2[BaseRawResultType.POSTCODE.ordinal()] = 10;
            iArr2[BaseRawResultType.BLOCK.ordinal()] = 11;
            iArr2[BaseRawResultType.QUERY.ordinal()] = 12;
            iArr2[BaseRawResultType.BRAND.ordinal()] = 13;
            iArr2[BaseRawResultType.CATEGORY.ordinal()] = 14;
            iArr2[BaseRawResultType.USER_RECORD.ordinal()] = 15;
            iArr2[BaseRawResultType.UNKNOWN.ordinal()] = 16;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public SearchResultFactory(@NotNull IndexableRecordResolver recordResolver) {
        Intrinsics.j(recordResolver, "recordResolver");
        this.recordResolver = recordResolver;
    }

    /* JADX INFO: renamed from: createSearchResult$debugInfo-2, reason: not valid java name */
    private static final String m2366createSearchResult$debugInfo2(BaseRawSearchResult baseRawSearchResult, BaseRequestOptions baseRequestOptions) {
        return Companion.prepareSearchResultInfo$default(INSTANCE, baseRawSearchResult, baseRequestOptions, null, 4, null);
    }

    /* JADX INFO: renamed from: createSearchSuggestionAsync$debugInfo-8, reason: not valid java name */
    private static final String m2367createSearchSuggestionAsync$debugInfo8(BaseRawSearchResult baseRawSearchResult, BaseRequestOptions baseRequestOptions, ApiType apiType) {
        return INSTANCE.prepareSearchResultInfo(baseRawSearchResult, baseRequestOptions, apiType);
    }

    private static final String isResolvedSearchResult$debugInfo(BaseRawSearchResult baseRawSearchResult) {
        return Companion.prepareSearchResultInfo$default(INSTANCE, baseRawSearchResult, null, null, 6, null);
    }

    private final AsyncOperationTask resolveIndexableRecordAsync(BaseRawSearchResult searchResult, Executor callbackExecutor, Function1<? super Result<BaseIndexableRecord>, Unit> callback) {
        String layerId = searchResult.getLayerId();
        if (layerId != null) {
            String userRecordId = searchResult.getUserRecordId();
            if (userRecordId == null) {
                userRecordId = searchResult.getId();
            }
            return this.recordResolver.resolve(layerId, userRecordId, callbackExecutor, callback);
        }
        Result.Companion companion = Result.INSTANCE;
        callback.invoke(Result.a(Result.b(ResultKt.a(new Exception("Can't find user records layer with id " + ((Object) searchResult.getLayerId()) + ". RawSearchResult: " + searchResult)))));
        return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
    }

    @Nullable
    public final BaseSearchResult createSearchResult(@NotNull BaseRawSearchResult searchResult, @NotNull BaseRequestOptions requestOptions) {
        Intrinsics.j(searchResult, "searchResult");
        Intrinsics.j(requestOptions, "requestOptions");
        if (searchResult.getAction() != null || searchResult.getCenter() == null) {
            new IllegalStateException(Intrinsics.s("Can't create a search result: missing 'action' for non-null 'center'. ", m2366createSearchResult$debugInfo2(searchResult, requestOptions)).toString(), null);
            LogKt.logw$default(Intrinsics.s("Can't create a search result: missing 'action' for non-null 'center'. ", m2366createSearchResult$debugInfo2(searchResult, requestOptions)).toString(), null, 2, null);
            return null;
        }
        if (BaseRawResultTypeKt.isValidMultiType(searchResult.getTypes())) {
            List<BaseRawResultType> types = searchResult.getTypes();
            if (!(types instanceof Collection) || !types.isEmpty()) {
                Iterator<T> it = types.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!((BaseRawResultType) it.next()).isSearchResultType()) {
                        }
                    }
                }
            }
            List<BaseRawResultType> types2 = searchResult.getTypes();
            ArrayList arrayList = new ArrayList(g.v(types2, 10));
            Iterator<T> it2 = types2.iterator();
            while (it2.hasNext()) {
                BaseSearchResultType baseSearchResultTypeTryMapToSearchResultType = ((BaseRawResultType) it2.next()).tryMapToSearchResultType();
                Intrinsics.g(baseSearchResultTypeTryMapToSearchResultType);
                arrayList.add(baseSearchResultTypeTryMapToSearchResultType);
            }
            return new BaseServerSearchResultImpl(arrayList, searchResult, requestOptions);
        }
        if (ArraysKt___ArraysKt.D(NOT_SEARCH_RESULT_TYPES, searchResult.getType())) {
            new IllegalStateException(("Can't create SearchResult of " + searchResult.getType() + " result type. " + m2366createSearchResult$debugInfo2(searchResult, requestOptions)).toString(), null);
            LogKt.logw$default(("Can't create SearchResult of " + searchResult.getType() + " result type. " + m2366createSearchResult$debugInfo2(searchResult, requestOptions)).toString(), null, 2, null);
            return null;
        }
        new IllegalStateException(("Illegal raw types: " + searchResult.getTypes() + ". " + m2366createSearchResult$debugInfo2(searchResult, requestOptions)).toString(), null);
        LogKt.logw$default(("Illegal raw types: " + searchResult.getTypes() + ". " + m2366createSearchResult$debugInfo2(searchResult, requestOptions)).toString(), null, 2, null);
        return null;
    }

    @NotNull
    public final AsyncOperationTask createSearchSuggestionAsync(@NotNull final BaseRawSearchResult searchResult, @NotNull final BaseRequestOptions requestOptions, @NotNull ApiType apiType, @NotNull Executor callbackExecutor, @NotNull final Function1<? super Result<? extends BaseSearchSuggestion>, Unit> callback) {
        Object objB;
        Object objB2;
        Intrinsics.j(searchResult, "searchResult");
        Intrinsics.j(requestOptions, "requestOptions");
        Intrinsics.j(apiType, "apiType");
        Intrinsics.j(callbackExecutor, "callbackExecutor");
        Intrinsics.j(callback, "callback");
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        int i7 = iArr[apiType.ordinal()];
        if (i7 != 1) {
            if (i7 == 2 || i7 == 3) {
                if (searchResult.getAction() == null && searchResult.getType() != BaseRawResultType.USER_RECORD) {
                    new IllegalStateException(Intrinsics.s("Can't create search suggestion from. ", m2367createSearchSuggestionAsync$debugInfo8(searchResult, requestOptions, apiType)).toString(), null);
                    LogKt.logw$default(Intrinsics.s("Can't create search suggestion from. ", m2367createSearchSuggestionAsync$debugInfo8(searchResult, requestOptions, apiType)).toString(), null, 2, null);
                    Result.Companion companion = Result.INSTANCE;
                    callback.invoke(Result.a(Result.b(ResultKt.a(new Exception(Intrinsics.s("Can't create search suggestion from ", searchResult))))));
                    return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
                }
            } else if (i7 == 4) {
                Result.Companion companion2 = Result.INSTANCE;
                callback.invoke(Result.a(Result.b(ResultKt.a(new Exception("Search Box is not supported yet")))));
                return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
            }
        } else if (searchResult.getAction() != null) {
            new IllegalStateException(Intrinsics.s("Can't create search suggestion. ", m2367createSearchSuggestionAsync$debugInfo8(searchResult, requestOptions, apiType)).toString(), null);
            LogKt.logw$default(Intrinsics.s("Can't create search suggestion. ", m2367createSearchSuggestionAsync$debugInfo8(searchResult, requestOptions, apiType)).toString(), null, 2, null);
            Result.Companion companion3 = Result.INSTANCE;
            callback.invoke(Result.a(Result.b(ResultKt.a(new Exception(Intrinsics.s("Can't create search suggestion from ", searchResult))))));
            return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
        }
        switch (WhenMappings.$EnumSwitchMapping$1[searchResult.getType().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                int i8 = iArr[apiType.ordinal()];
                if (i8 == 1) {
                    if (searchResult.getCenter() != null && searchResult.getType().isSearchResultType()) {
                        callback.invoke(Result.a(Result.b(new BaseGeocodingCompatSearchSuggestion(searchResult, requestOptions))));
                        return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
                    }
                    new IllegalStateException(Intrinsics.s("Can't create GeocodingCompatSearchSuggestion. ", m2367createSearchSuggestionAsync$debugInfo8(searchResult, requestOptions, apiType)).toString(), null);
                    LogKt.logw$default(Intrinsics.s("Can't create GeocodingCompatSearchSuggestion. ", m2367createSearchSuggestionAsync$debugInfo8(searchResult, requestOptions, apiType)).toString(), null, 2, null);
                    Result.Companion companion4 = Result.INSTANCE;
                    callback.invoke(Result.a(Result.b(ResultKt.a(new Exception(Intrinsics.s("Can't create GeocodingCompatSearchSuggestion from ", searchResult))))));
                    return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
                }
                if (i8 != 2 && i8 != 3) {
                    if (i8 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    throw new IllegalStateException("Unsupported api type SEARCH_BOX".toString());
                }
                if (BaseRawResultTypeKt.isValidMultiType(searchResult.getTypes())) {
                    callback.invoke(Result.a(Result.b(new BaseServerSearchSuggestion(searchResult, requestOptions))));
                    return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
                }
                new IllegalStateException(Intrinsics.s("Invalid search result types: ", m2367createSearchSuggestionAsync$debugInfo8(searchResult, requestOptions, apiType)).toString(), null);
                LogKt.logw$default(Intrinsics.s("Invalid search result types: ", m2367createSearchSuggestionAsync$debugInfo8(searchResult, requestOptions, apiType)).toString(), null, 2, null);
                Result.Companion companion5 = Result.INSTANCE;
                callback.invoke(Result.a(Result.b(ResultKt.a(new Exception(Intrinsics.s("Invalid search result types: ", searchResult))))));
                return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
            case 13:
                if (searchResult.isValidBrandType()) {
                    objB = Result.b(new BaseServerSearchSuggestion(searchResult, requestOptions));
                } else {
                    String strS = Intrinsics.s("Invalid brand search result: ", searchResult);
                    new IllegalStateException(strS.toString(), null);
                    LogKt.logw$default(strS.toString(), null, 2, null);
                    Result.Companion companion6 = Result.INSTANCE;
                    objB = Result.b(ResultKt.a(new Exception(strS)));
                }
                callback.invoke(Result.a(objB));
                return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
            case 14:
                if (searchResult.isValidCategoryType()) {
                    objB2 = Result.b(new BaseServerSearchSuggestion(searchResult, requestOptions));
                } else {
                    new IllegalStateException(Intrinsics.s("Invalid category search result without category canonical name. ", m2367createSearchSuggestionAsync$debugInfo8(searchResult, requestOptions, apiType)).toString(), null);
                    LogKt.logw$default(Intrinsics.s("Invalid category search result without category canonical name. ", m2367createSearchSuggestionAsync$debugInfo8(searchResult, requestOptions, apiType)).toString(), null, 2, null);
                    Result.Companion companion7 = Result.INSTANCE;
                    objB2 = Result.b(ResultKt.a(new Exception(Intrinsics.s("Invalid category search result without category canonical name: ", searchResult))));
                }
                callback.invoke(Result.a(objB2));
                return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
            case 15:
                if (searchResult.getLayerId() != null) {
                    return resolveIndexableRecordAsync(searchResult, callbackExecutor, new Function1<Result<? extends BaseIndexableRecord>, Unit>() { // from class: com.mapbox.search.base.result.SearchResultFactory.createSearchSuggestionAsync.5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m2368invoke(((Result) obj).getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String());
                            return Unit.f48771a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m2368invoke(@NotNull Object obj) {
                            callback.invoke(Result.a(Result.g(obj) ? Result.b(new BaseIndexableRecordSearchSuggestion((BaseIndexableRecord) obj, searchResult, requestOptions)) : Result.b(obj)));
                        }
                    });
                }
                StringBuilder sb = new StringBuilder();
                BaseRawResultType baseRawResultType = BaseRawResultType.USER_RECORD;
                sb.append(baseRawResultType);
                sb.append(" search result without layer id.");
                new IllegalStateException(sb.toString().toString(), null);
                LogKt.logw$default((baseRawResultType + " search result without layer id.").toString(), null, 2, null);
                Result.Companion companion8 = Result.INSTANCE;
                callback.invoke(Result.a(Result.b(ResultKt.a(new Exception(Intrinsics.s("USER_RECORD search result without layer id: ", searchResult))))));
                return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
            case 16:
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Invalid search result with ");
                BaseRawResultType baseRawResultType2 = BaseRawResultType.UNKNOWN;
                sb2.append(baseRawResultType2);
                sb2.append(" result type. ");
                sb2.append(m2367createSearchSuggestionAsync$debugInfo8(searchResult, requestOptions, apiType));
                new IllegalStateException(sb2.toString().toString(), null);
                LogKt.logw$default(("Invalid search result with " + baseRawResultType2 + " result type. " + m2367createSearchSuggestionAsync$debugInfo8(searchResult, requestOptions, apiType)).toString(), null, 2, null);
                Result.Companion companion9 = Result.INSTANCE;
                callback.invoke(Result.a(Result.b(ResultKt.a(new Exception(Intrinsics.s("Unknown search result type: ", searchResult))))));
                return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean isResolvedSearchResult(@NotNull BaseRawSearchResult searchResult) {
        Intrinsics.j(searchResult, "searchResult");
        if (BaseRawResultTypeKt.isValidMultiType(searchResult.getTypes())) {
            List<BaseRawResultType> types = searchResult.getTypes();
            if (!(types instanceof Collection) || !types.isEmpty()) {
                Iterator<T> it = types.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!((BaseRawResultType) it.next()).isSearchResultType()) {
                        }
                    }
                }
            }
            return searchResult.getAction() == null && searchResult.getCenter() != null;
        }
        if (ArraysKt___ArraysKt.D(NOT_SEARCH_RESULT_TYPES, searchResult.getType())) {
            return false;
        }
        new IllegalStateException(Intrinsics.s("Can't check is search result resolved: ", isResolvedSearchResult$debugInfo(searchResult)).toString(), null);
        LogKt.logw$default(Intrinsics.s("Can't check is search result resolved: ", isResolvedSearchResult$debugInfo(searchResult)).toString(), null, 2, null);
        return false;
    }

    public final boolean isUserRecord(@NotNull BaseRawSearchResult searchResult) {
        Intrinsics.j(searchResult, "searchResult");
        return searchResult.getType() == BaseRawResultType.USER_RECORD;
    }

    @NotNull
    public final AsyncOperationTask resolveIndexableRecordSearchResultAsync(@NotNull final BaseRawSearchResult searchResult, @NotNull Executor callbackExecutor, @NotNull final BaseRequestOptions requestOptions, @NotNull final Function1<? super Result<? extends BaseSearchResult>, Unit> callback) {
        Intrinsics.j(searchResult, "searchResult");
        Intrinsics.j(callbackExecutor, "callbackExecutor");
        Intrinsics.j(requestOptions, "requestOptions");
        Intrinsics.j(callback, "callback");
        return resolveIndexableRecordAsync(searchResult, callbackExecutor, new Function1<Result<? extends BaseIndexableRecord>, Unit>() { // from class: com.mapbox.search.base.result.SearchResultFactory.resolveIndexableRecordSearchResultAsync.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m2369invoke(((Result) obj).getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String());
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2369invoke(@NotNull Object obj) {
                callback.invoke(Result.a(Result.g(obj) ? Result.b(new BaseIndexableRecordSearchResultImpl((BaseIndexableRecord) obj, searchResult, requestOptions)) : Result.b(obj)));
            }
        });
    }
}
