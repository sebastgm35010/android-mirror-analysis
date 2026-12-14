package com.mapbox.search.base.result;

import android.os.Parcelable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.BaseRequestOptions;
import com.mapbox.search.internal.bindgen.ResultMetadata;
import com.mapbox.search.internal.bindgen.RoutablePoint;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0014R\u0014\u0010!\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0014R\u0014\u0010#\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010%R\u0016\u0010&\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0014R\u0016\u0010(\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0014R\u001c\u0010*\u001a\n\u0018\u00010+j\u0004\u0018\u0001`,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0014R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0012\u00103\u001a\u000204X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R \u00107\u001a\u000e\u0012\b\u0012\u000608j\u0002`9\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\rR\u0016\u0010;\u001a\u0004\u0018\u00010<8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0012\u0010?\u001a\u00020@X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B\u0082\u0001\u0003CDE¨\u0006F"}, d2 = {"Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "Landroid/os/Parcelable;", "rawSearchResult", "Lcom/mapbox/search/base/result/BaseRawSearchResult;", "(Lcom/mapbox/search/base/result/BaseRawSearchResult;)V", "address", "Lcom/mapbox/search/base/result/BaseSearchAddress;", "getAddress", "()Lcom/mapbox/search/base/result/BaseSearchAddress;", "categories", "", "", "getCategories", "()Ljava/util/List;", "coordinate", "Lcom/mapbox/geojson/Point;", "getCoordinate", "()Lcom/mapbox/geojson/Point;", "descriptionText", "getDescriptionText", "()Ljava/lang/String;", "distanceMeters", "", "getDistanceMeters", "()Ljava/lang/Double;", "etaMinutes", "getEtaMinutes", "externalIDs", "", "getExternalIDs", "()Ljava/util/Map;", "fullAddress", "getFullAddress", "id", "getId", "isBatchResolveSupported", "", "()Z", "makiIcon", "getMakiIcon", "matchingName", "getMatchingName", TtmlNode.TAG_METADATA, "Lcom/mapbox/search/internal/bindgen/ResultMetadata;", "Lcom/mapbox/search/base/core/CoreResultMetadata;", "getMetadata", "()Lcom/mapbox/search/internal/bindgen/ResultMetadata;", "name", "getName", "getRawSearchResult", "()Lcom/mapbox/search/base/result/BaseRawSearchResult;", "requestOptions", "Lcom/mapbox/search/base/BaseRequestOptions;", "getRequestOptions", "()Lcom/mapbox/search/base/BaseRequestOptions;", "routablePoints", "Lcom/mapbox/search/internal/bindgen/RoutablePoint;", "Lcom/mapbox/search/base/core/CoreRoutablePoint;", "getRoutablePoints", "serverIndex", "", "getServerIndex", "()Ljava/lang/Integer;", "type", "Lcom/mapbox/search/base/result/BaseSearchSuggestionType;", "getType", "()Lcom/mapbox/search/base/result/BaseSearchSuggestionType;", "Lcom/mapbox/search/base/result/BaseGeocodingCompatSearchSuggestion;", "Lcom/mapbox/search/base/result/BaseIndexableRecordSearchSuggestion;", "Lcom/mapbox/search/base/result/BaseServerSearchSuggestion;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class BaseSearchSuggestion implements Parcelable {

    @NotNull
    private final transient BaseRawSearchResult rawSearchResult;

    public /* synthetic */ BaseSearchSuggestion(BaseRawSearchResult baseRawSearchResult, DefaultConstructorMarker defaultConstructorMarker) {
        this(baseRawSearchResult);
    }

    @Nullable
    public BaseSearchAddress getAddress() {
        List<BaseSearchAddress> addresses = getRawSearchResult().getAddresses();
        if (addresses == null) {
            return null;
        }
        return (BaseSearchAddress) CollectionsKt___CollectionsKt.g0(addresses);
    }

    @Nullable
    public List<String> getCategories() {
        return getRawSearchResult().getCategories();
    }

    @Nullable
    public Point getCoordinate() {
        return getRawSearchResult().getCenter();
    }

    @Nullable
    public String getDescriptionText() {
        return getRawSearchResult().getDescriptionAddress();
    }

    @Nullable
    public Double getDistanceMeters() {
        return getRawSearchResult().getDistanceMeters();
    }

    @Nullable
    public Double getEtaMinutes() {
        return getRawSearchResult().getEtaMinutes();
    }

    @NotNull
    public Map<String, String> getExternalIDs() {
        Map<String, String> externalIDs = getRawSearchResult().getExternalIDs();
        if (externalIDs == null) {
            externalIDs = t.i();
        }
        Map<String, String> mapUnmodifiableMap = Collections.unmodifiableMap(externalIDs);
        Intrinsics.i(mapUnmodifiableMap, "unmodifiableMap(rawSearc…xternalIDs ?: emptyMap())");
        return mapUnmodifiableMap;
    }

    @Nullable
    public String getFullAddress() {
        return getRawSearchResult().getFullAddress();
    }

    @NotNull
    public String getId() {
        return getRawSearchResult().getId();
    }

    @Nullable
    public String getMakiIcon() {
        return getRawSearchResult().getIcon();
    }

    @Nullable
    public String getMatchingName() {
        return getRawSearchResult().getMatchingName();
    }

    @Nullable
    public ResultMetadata getMetadata() {
        return getRawSearchResult().getMetadata();
    }

    @NotNull
    public String getName() {
        return getRawSearchResult().getNames().get(0);
    }

    @NotNull
    public BaseRawSearchResult getRawSearchResult() {
        return this.rawSearchResult;
    }

    @NotNull
    public abstract BaseRequestOptions getRequestOptions();

    @Nullable
    public List<RoutablePoint> getRoutablePoints() {
        return getRawSearchResult().getRoutablePoints();
    }

    @Nullable
    public Integer getServerIndex() {
        return getRawSearchResult().getServerIndex();
    }

    @NotNull
    public abstract BaseSearchSuggestionType getType();

    public boolean isBatchResolveSupported() {
        BaseSuggestAction action = getRawSearchResult().getAction();
        return action != null && action.getMultiRetrievable();
    }

    private BaseSearchSuggestion(BaseRawSearchResult baseRawSearchResult) {
        this.rawSearchResult = baseRawSearchResult;
    }
}
