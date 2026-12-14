package com.mapbox.search.base.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.BaseRequestOptions;
import com.mapbox.search.base.record.BaseIndexableRecord;
import com.mapbox.search.internal.bindgen.ResultMetadata;
import com.mapbox.search.internal.bindgen.RoutablePoint;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0007HÆ\u0003J'\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\t\u00109\u001a\u00020:HÖ\u0001J\u0013\u0010;\u001a\u00020\u001c2\b\u0010<\u001a\u0004\u0018\u00010=HÖ\u0003J\t\u0010>\u001a\u00020:HÖ\u0001J\t\u0010?\u001a\u00020\u000fHÖ\u0001J\u0019\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020:HÖ\u0001R\u0016\u0010\t\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001dR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0018R\u001c\u0010 \u001a\n\u0018\u00010!j\u0004\u0018\u0001`\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R \u0010-\u001a\u000e\u0012\b\u0012\u00060.j\u0002`/\u0018\u00010\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0011R\u0014\u00101\u001a\u0002028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u0006E"}, d2 = {"Lcom/mapbox/search/base/result/BaseIndexableRecordSearchSuggestion;", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "record", "Lcom/mapbox/search/base/record/BaseIndexableRecord;", "rawSearchResult", "Lcom/mapbox/search/base/result/BaseRawSearchResult;", "requestOptions", "Lcom/mapbox/search/base/BaseRequestOptions;", "(Lcom/mapbox/search/base/record/BaseIndexableRecord;Lcom/mapbox/search/base/result/BaseRawSearchResult;Lcom/mapbox/search/base/BaseRequestOptions;)V", "address", "Lcom/mapbox/search/base/result/BaseSearchAddress;", "getAddress", "()Lcom/mapbox/search/base/result/BaseSearchAddress;", "categories", "", "", "getCategories", "()Ljava/util/List;", "coordinate", "Lcom/mapbox/geojson/Point;", "getCoordinate", "()Lcom/mapbox/geojson/Point;", "descriptionText", "getDescriptionText", "()Ljava/lang/String;", "id", "getId", "isBatchResolveSupported", "", "()Z", "makiIcon", "getMakiIcon", TtmlNode.TAG_METADATA, "Lcom/mapbox/search/internal/bindgen/ResultMetadata;", "Lcom/mapbox/search/base/core/CoreResultMetadata;", "getMetadata", "()Lcom/mapbox/search/internal/bindgen/ResultMetadata;", "name", "getName", "getRawSearchResult", "()Lcom/mapbox/search/base/result/BaseRawSearchResult;", "getRecord", "()Lcom/mapbox/search/base/record/BaseIndexableRecord;", "getRequestOptions", "()Lcom/mapbox/search/base/BaseRequestOptions;", "routablePoints", "Lcom/mapbox/search/internal/bindgen/RoutablePoint;", "Lcom/mapbox/search/base/core/CoreRoutablePoint;", "getRoutablePoints", "type", "Lcom/mapbox/search/base/result/BaseSearchSuggestionType$IndexableRecordItem;", "getType", "()Lcom/mapbox/search/base/result/BaseSearchSuggestionType$IndexableRecordItem;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class BaseIndexableRecordSearchSuggestion extends BaseSearchSuggestion {

    @NotNull
    public static final Parcelable.Creator<BaseIndexableRecordSearchSuggestion> CREATOR = new Creator();

    @NotNull
    private final BaseRawSearchResult rawSearchResult;

    @NotNull
    private final BaseIndexableRecord record;

    @NotNull
    private final BaseRequestOptions requestOptions;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BaseIndexableRecordSearchSuggestion> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseIndexableRecordSearchSuggestion createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new BaseIndexableRecordSearchSuggestion(BaseIndexableRecord.CREATOR.createFromParcel(parcel), BaseRawSearchResult.CREATOR.createFromParcel(parcel), BaseRequestOptions.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseIndexableRecordSearchSuggestion[] newArray(int i7) {
            return new BaseIndexableRecordSearchSuggestion[i7];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseIndexableRecordSearchSuggestion(@NotNull BaseIndexableRecord record, @NotNull BaseRawSearchResult rawSearchResult, @NotNull BaseRequestOptions requestOptions) {
        super(rawSearchResult, null);
        Intrinsics.j(record, "record");
        Intrinsics.j(rawSearchResult, "rawSearchResult");
        Intrinsics.j(requestOptions, "requestOptions");
        this.record = record;
        this.rawSearchResult = rawSearchResult;
        this.requestOptions = requestOptions;
        if (!(getRawSearchResult().getType() == BaseRawResultType.USER_RECORD)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (getRawSearchResult().getLayerId() == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
    }

    public static /* synthetic */ BaseIndexableRecordSearchSuggestion copy$default(BaseIndexableRecordSearchSuggestion baseIndexableRecordSearchSuggestion, BaseIndexableRecord baseIndexableRecord, BaseRawSearchResult baseRawSearchResult, BaseRequestOptions baseRequestOptions, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            baseIndexableRecord = baseIndexableRecordSearchSuggestion.record;
        }
        if ((i7 & 2) != 0) {
            baseRawSearchResult = baseIndexableRecordSearchSuggestion.getRawSearchResult();
        }
        if ((i7 & 4) != 0) {
            baseRequestOptions = baseIndexableRecordSearchSuggestion.getRequestOptions();
        }
        return baseIndexableRecordSearchSuggestion.copy(baseIndexableRecord, baseRawSearchResult, baseRequestOptions);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BaseIndexableRecord getRecord() {
        return this.record;
    }

    @NotNull
    public final BaseRawSearchResult component2() {
        return getRawSearchResult();
    }

    @NotNull
    public final BaseRequestOptions component3() {
        return getRequestOptions();
    }

    @NotNull
    public final BaseIndexableRecordSearchSuggestion copy(@NotNull BaseIndexableRecord record, @NotNull BaseRawSearchResult rawSearchResult, @NotNull BaseRequestOptions requestOptions) {
        Intrinsics.j(record, "record");
        Intrinsics.j(rawSearchResult, "rawSearchResult");
        Intrinsics.j(requestOptions, "requestOptions");
        return new BaseIndexableRecordSearchSuggestion(record, rawSearchResult, requestOptions);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseIndexableRecordSearchSuggestion)) {
            return false;
        }
        BaseIndexableRecordSearchSuggestion baseIndexableRecordSearchSuggestion = (BaseIndexableRecordSearchSuggestion) other;
        return Intrinsics.e(this.record, baseIndexableRecordSearchSuggestion.record) && Intrinsics.e(getRawSearchResult(), baseIndexableRecordSearchSuggestion.getRawSearchResult()) && Intrinsics.e(getRequestOptions(), baseIndexableRecordSearchSuggestion.getRequestOptions());
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    @Nullable
    public BaseSearchAddress getAddress() {
        List<BaseSearchAddress> addresses = getRawSearchResult().getAddresses();
        BaseSearchAddress baseSearchAddress = addresses == null ? null : (BaseSearchAddress) CollectionsKt___CollectionsKt.g0(addresses);
        return baseSearchAddress == null ? this.record.getAddress() : baseSearchAddress;
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    @Nullable
    public List<String> getCategories() {
        List<String> categories = getRawSearchResult().getCategories();
        return categories == null ? this.record.getCategories() : categories;
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    @NotNull
    public Point getCoordinate() {
        Point center = getRawSearchResult().getCenter();
        return center == null ? this.record.getCoordinate() : center;
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    @Nullable
    public String getDescriptionText() {
        String descriptionAddress = getRawSearchResult().getDescriptionAddress();
        return descriptionAddress == null ? this.record.getDescriptionText() : descriptionAddress;
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    @NotNull
    public String getId() {
        String userRecordId = getRawSearchResult().getUserRecordId();
        return userRecordId == null ? getRawSearchResult().getId() : userRecordId;
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    @Nullable
    public String getMakiIcon() {
        String icon = getRawSearchResult().getIcon();
        return icon == null ? this.record.getMakiIcon() : icon;
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    @Nullable
    public ResultMetadata getMetadata() {
        ResultMetadata metadata = getRawSearchResult().getMetadata();
        return metadata == null ? this.record.getMetadata() : metadata;
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    @NotNull
    public String getName() {
        return this.record.getName();
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    @NotNull
    public BaseRawSearchResult getRawSearchResult() {
        return this.rawSearchResult;
    }

    @NotNull
    public final BaseIndexableRecord getRecord() {
        return this.record;
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    @NotNull
    public BaseRequestOptions getRequestOptions() {
        return this.requestOptions;
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    @Nullable
    public List<RoutablePoint> getRoutablePoints() {
        List<RoutablePoint> routablePoints = getRawSearchResult().getRoutablePoints();
        return routablePoints == null ? this.record.getRoutablePoints() : routablePoints;
    }

    public int hashCode() {
        return (((this.record.hashCode() * 31) + getRawSearchResult().hashCode()) * 31) + getRequestOptions().hashCode();
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    public boolean isBatchResolveSupported() {
        return true;
    }

    @NotNull
    public String toString() {
        return "BaseIndexableRecordSearchSuggestion(record=" + this.record + ", rawSearchResult=" + getRawSearchResult() + ", requestOptions=" + getRequestOptions() + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        this.record.writeToParcel(parcel, flags);
        this.rawSearchResult.writeToParcel(parcel, flags);
        this.requestOptions.writeToParcel(parcel, flags);
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    @NotNull
    public BaseSearchSuggestionType.IndexableRecordItem getType() {
        BaseIndexableRecord baseIndexableRecord = this.record;
        String layerId = getRawSearchResult().getLayerId();
        Intrinsics.g(layerId);
        return new BaseSearchSuggestionType.IndexableRecordItem(baseIndexableRecord, layerId);
    }
}
