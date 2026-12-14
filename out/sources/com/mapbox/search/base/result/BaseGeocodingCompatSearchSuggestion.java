package com.mapbox.search.base.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.BaseRequestOptions;
import com.mapbox.search.base.logger.LogKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.e;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001J\u0013\u0010\"\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020!HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001J\u0019\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020!HÖ\u0001R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\rR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\u0013¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001c¨\u0006-"}, d2 = {"Lcom/mapbox/search/base/result/BaseGeocodingCompatSearchSuggestion;", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "rawSearchResult", "Lcom/mapbox/search/base/result/BaseRawSearchResult;", "requestOptions", "Lcom/mapbox/search/base/BaseRequestOptions;", "(Lcom/mapbox/search/base/result/BaseRawSearchResult;Lcom/mapbox/search/base/BaseRequestOptions;)V", "coordinate", "Lcom/mapbox/geojson/Point;", "getCoordinate", "()Lcom/mapbox/geojson/Point;", "isBatchResolveSupported", "", "()Z", "getRawSearchResult", "()Lcom/mapbox/search/base/result/BaseRawSearchResult;", "getRequestOptions", "()Lcom/mapbox/search/base/BaseRequestOptions;", "searchResultType", "Lcom/mapbox/search/base/result/BaseSearchResultType;", "getSearchResultType$annotations", "()V", "getSearchResultType", "()Lcom/mapbox/search/base/result/BaseSearchResultType;", "type", "Lcom/mapbox/search/base/result/BaseSearchSuggestionType;", "getType$annotations", "getType", "()Lcom/mapbox/search/base/result/BaseSearchSuggestionType;", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class BaseGeocodingCompatSearchSuggestion extends BaseSearchSuggestion {

    @NotNull
    public static final Parcelable.Creator<BaseGeocodingCompatSearchSuggestion> CREATOR = new Creator();

    @NotNull
    private final BaseRawSearchResult rawSearchResult;

    @NotNull
    private final BaseRequestOptions requestOptions;

    @NotNull
    private final BaseSearchResultType searchResultType;

    @NotNull
    private final BaseSearchSuggestionType type;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BaseGeocodingCompatSearchSuggestion> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseGeocodingCompatSearchSuggestion createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new BaseGeocodingCompatSearchSuggestion(BaseRawSearchResult.CREATOR.createFromParcel(parcel), BaseRequestOptions.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseGeocodingCompatSearchSuggestion[] newArray(int i7) {
            return new BaseGeocodingCompatSearchSuggestion[i7];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseGeocodingCompatSearchSuggestion(@NotNull BaseRawSearchResult rawSearchResult, @NotNull BaseRequestOptions requestOptions) {
        super(rawSearchResult, null);
        Intrinsics.j(rawSearchResult, "rawSearchResult");
        Intrinsics.j(requestOptions, "requestOptions");
        this.rawSearchResult = rawSearchResult;
        this.requestOptions = requestOptions;
        if (!(getRawSearchResult().getAction() == null && getRawSearchResult().getCenter() != null)) {
            LogKt.logw$default(("Illegal geocoding search result. `Action`: " + getRawSearchResult().getAction() + ", `center`: " + getRawSearchResult().getCenter()).toString(), null, 2, null);
        }
        BaseSearchResultType baseSearchResultTypeTryMapToSearchResultType = getRawSearchResult().getType().tryMapToSearchResultType();
        if (baseSearchResultTypeTryMapToSearchResultType == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        this.searchResultType = baseSearchResultTypeTryMapToSearchResultType;
        this.type = new BaseSearchSuggestionType.SearchResultSuggestion((List<? extends BaseSearchResultType>) e.e(baseSearchResultTypeTryMapToSearchResultType));
    }

    public static /* synthetic */ BaseGeocodingCompatSearchSuggestion copy$default(BaseGeocodingCompatSearchSuggestion baseGeocodingCompatSearchSuggestion, BaseRawSearchResult baseRawSearchResult, BaseRequestOptions baseRequestOptions, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            baseRawSearchResult = baseGeocodingCompatSearchSuggestion.getRawSearchResult();
        }
        if ((i7 & 2) != 0) {
            baseRequestOptions = baseGeocodingCompatSearchSuggestion.getRequestOptions();
        }
        return baseGeocodingCompatSearchSuggestion.copy(baseRawSearchResult, baseRequestOptions);
    }

    public static /* synthetic */ void getSearchResultType$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    @NotNull
    public final BaseRawSearchResult component1() {
        return getRawSearchResult();
    }

    @NotNull
    public final BaseRequestOptions component2() {
        return getRequestOptions();
    }

    @NotNull
    public final BaseGeocodingCompatSearchSuggestion copy(@NotNull BaseRawSearchResult rawSearchResult, @NotNull BaseRequestOptions requestOptions) {
        Intrinsics.j(rawSearchResult, "rawSearchResult");
        Intrinsics.j(requestOptions, "requestOptions");
        return new BaseGeocodingCompatSearchSuggestion(rawSearchResult, requestOptions);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseGeocodingCompatSearchSuggestion)) {
            return false;
        }
        BaseGeocodingCompatSearchSuggestion baseGeocodingCompatSearchSuggestion = (BaseGeocodingCompatSearchSuggestion) other;
        return Intrinsics.e(getRawSearchResult(), baseGeocodingCompatSearchSuggestion.getRawSearchResult()) && Intrinsics.e(getRequestOptions(), baseGeocodingCompatSearchSuggestion.getRequestOptions());
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    @NotNull
    public Point getCoordinate() {
        Point center = getRawSearchResult().getCenter();
        if (center != null) {
            return center;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    @NotNull
    public BaseRawSearchResult getRawSearchResult() {
        return this.rawSearchResult;
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    @NotNull
    public BaseRequestOptions getRequestOptions() {
        return this.requestOptions;
    }

    @NotNull
    public final BaseSearchResultType getSearchResultType() {
        return this.searchResultType;
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    @NotNull
    public BaseSearchSuggestionType getType() {
        return this.type;
    }

    public int hashCode() {
        return (getRawSearchResult().hashCode() * 31) + getRequestOptions().hashCode();
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    public boolean isBatchResolveSupported() {
        return true;
    }

    @NotNull
    public String toString() {
        return "BaseGeocodingCompatSearchSuggestion(rawSearchResult=" + getRawSearchResult() + ", requestOptions=" + getRequestOptions() + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        this.rawSearchResult.writeToParcel(parcel, flags);
        this.requestOptions.writeToParcel(parcel, flags);
    }
}
