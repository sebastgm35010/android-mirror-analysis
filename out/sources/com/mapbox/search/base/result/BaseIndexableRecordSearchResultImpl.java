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
import kotlin.collections.e;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0007HÆ\u0003J'\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\t\u0010;\u001a\u00020<HÖ\u0001J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010@HÖ\u0003J\t\u0010A\u001a\u00020<HÖ\u0001J\t\u0010B\u001a\u00020\u0015HÖ\u0001J\u0019\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020<HÖ\u0001R\u0016\u0010\t\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u0016\u0010!\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u001eR\u001c\u0010#\u001a\n\u0018\u00010$j\u0004\u0018\u0001`%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R \u00100\u001a\u000e\u0012\b\u0012\u000601j\u0002`2\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0017R\u001a\u00104\u001a\b\u0012\u0004\u0012\u0002050\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u0017¨\u0006H"}, d2 = {"Lcom/mapbox/search/base/result/BaseIndexableRecordSearchResultImpl;", "Lcom/mapbox/search/base/result/BaseSearchResult;", "record", "Lcom/mapbox/search/base/record/BaseIndexableRecord;", "rawSearchResult", "Lcom/mapbox/search/base/result/BaseRawSearchResult;", "requestOptions", "Lcom/mapbox/search/base/BaseRequestOptions;", "(Lcom/mapbox/search/base/record/BaseIndexableRecord;Lcom/mapbox/search/base/result/BaseRawSearchResult;Lcom/mapbox/search/base/BaseRequestOptions;)V", "address", "Lcom/mapbox/search/base/result/BaseSearchAddress;", "getAddress", "()Lcom/mapbox/search/base/result/BaseSearchAddress;", "baseType", "Lcom/mapbox/search/base/result/BaseSearchResult$Type;", "getBaseType$annotations", "()V", "getBaseType", "()Lcom/mapbox/search/base/result/BaseSearchResult$Type;", "categories", "", "", "getCategories", "()Ljava/util/List;", "coordinate", "Lcom/mapbox/geojson/Point;", "getCoordinate", "()Lcom/mapbox/geojson/Point;", "descriptionText", "getDescriptionText", "()Ljava/lang/String;", "id", "getId", "makiIcon", "getMakiIcon", TtmlNode.TAG_METADATA, "Lcom/mapbox/search/internal/bindgen/ResultMetadata;", "Lcom/mapbox/search/base/core/CoreResultMetadata;", "getMetadata", "()Lcom/mapbox/search/internal/bindgen/ResultMetadata;", "name", "getName", "getRawSearchResult", "()Lcom/mapbox/search/base/result/BaseRawSearchResult;", "getRecord", "()Lcom/mapbox/search/base/record/BaseIndexableRecord;", "getRequestOptions", "()Lcom/mapbox/search/base/BaseRequestOptions;", "routablePoints", "Lcom/mapbox/search/internal/bindgen/RoutablePoint;", "Lcom/mapbox/search/base/core/CoreRoutablePoint;", "getRoutablePoints", "types", "Lcom/mapbox/search/base/result/BaseSearchResultType;", "getTypes", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class BaseIndexableRecordSearchResultImpl extends BaseSearchResult {

    @NotNull
    public static final Parcelable.Creator<BaseIndexableRecordSearchResultImpl> CREATOR = new Creator();

    @NotNull
    private final BaseSearchResult.Type baseType;

    @NotNull
    private final BaseRawSearchResult rawSearchResult;

    @NotNull
    private final BaseIndexableRecord record;

    @NotNull
    private final BaseRequestOptions requestOptions;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BaseIndexableRecordSearchResultImpl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseIndexableRecordSearchResultImpl createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new BaseIndexableRecordSearchResultImpl(BaseIndexableRecord.CREATOR.createFromParcel(parcel), BaseRawSearchResult.CREATOR.createFromParcel(parcel), BaseRequestOptions.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseIndexableRecordSearchResultImpl[] newArray(int i7) {
            return new BaseIndexableRecordSearchResultImpl[i7];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseIndexableRecordSearchResultImpl(@NotNull BaseIndexableRecord record, @NotNull BaseRawSearchResult rawSearchResult, @NotNull BaseRequestOptions requestOptions) {
        super(rawSearchResult);
        Intrinsics.j(record, "record");
        Intrinsics.j(rawSearchResult, "rawSearchResult");
        Intrinsics.j(requestOptions, "requestOptions");
        this.record = record;
        this.rawSearchResult = rawSearchResult;
        this.requestOptions = requestOptions;
        this.baseType = new BaseSearchResult.Type.IndexableRecordSearchResult(record);
    }

    public static /* synthetic */ BaseIndexableRecordSearchResultImpl copy$default(BaseIndexableRecordSearchResultImpl baseIndexableRecordSearchResultImpl, BaseIndexableRecord baseIndexableRecord, BaseRawSearchResult baseRawSearchResult, BaseRequestOptions baseRequestOptions, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            baseIndexableRecord = baseIndexableRecordSearchResultImpl.record;
        }
        if ((i7 & 2) != 0) {
            baseRawSearchResult = baseIndexableRecordSearchResultImpl.getRawSearchResult();
        }
        if ((i7 & 4) != 0) {
            baseRequestOptions = baseIndexableRecordSearchResultImpl.getRequestOptions();
        }
        return baseIndexableRecordSearchResultImpl.copy(baseIndexableRecord, baseRawSearchResult, baseRequestOptions);
    }

    public static /* synthetic */ void getBaseType$annotations() {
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
    public final BaseIndexableRecordSearchResultImpl copy(@NotNull BaseIndexableRecord record, @NotNull BaseRawSearchResult rawSearchResult, @NotNull BaseRequestOptions requestOptions) {
        Intrinsics.j(record, "record");
        Intrinsics.j(rawSearchResult, "rawSearchResult");
        Intrinsics.j(requestOptions, "requestOptions");
        return new BaseIndexableRecordSearchResultImpl(record, rawSearchResult, requestOptions);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseIndexableRecordSearchResultImpl)) {
            return false;
        }
        BaseIndexableRecordSearchResultImpl baseIndexableRecordSearchResultImpl = (BaseIndexableRecordSearchResultImpl) other;
        return Intrinsics.e(this.record, baseIndexableRecordSearchResultImpl.record) && Intrinsics.e(getRawSearchResult(), baseIndexableRecordSearchResultImpl.getRawSearchResult()) && Intrinsics.e(getRequestOptions(), baseIndexableRecordSearchResultImpl.getRequestOptions());
    }

    @Override // com.mapbox.search.base.result.BaseSearchResult
    @Nullable
    public BaseSearchAddress getAddress() {
        List<BaseSearchAddress> addresses = getRawSearchResult().getAddresses();
        BaseSearchAddress baseSearchAddress = addresses == null ? null : (BaseSearchAddress) CollectionsKt___CollectionsKt.g0(addresses);
        return baseSearchAddress == null ? this.record.getAddress() : baseSearchAddress;
    }

    @Override // com.mapbox.search.base.result.BaseSearchResult
    @NotNull
    public BaseSearchResult.Type getBaseType() {
        return this.baseType;
    }

    @Override // com.mapbox.search.base.result.BaseSearchResult
    @Nullable
    public List<String> getCategories() {
        List<String> categories = getRawSearchResult().getCategories();
        return categories == null ? this.record.getCategories() : categories;
    }

    @Override // com.mapbox.search.base.result.BaseSearchResult
    @NotNull
    public Point getCoordinate() {
        Point center = getRawSearchResult().getCenter();
        return center == null ? this.record.getCoordinate() : center;
    }

    @Override // com.mapbox.search.base.result.BaseSearchResult
    @Nullable
    public String getDescriptionText() {
        String descriptionAddress = getRawSearchResult().getDescriptionAddress();
        return descriptionAddress == null ? this.record.getDescriptionText() : descriptionAddress;
    }

    @Override // com.mapbox.search.base.result.BaseSearchResult
    @NotNull
    public String getId() {
        String userRecordId = getRawSearchResult().getUserRecordId();
        return userRecordId == null ? getRawSearchResult().getId() : userRecordId;
    }

    @Override // com.mapbox.search.base.result.BaseSearchResult
    @Nullable
    public String getMakiIcon() {
        String icon = getRawSearchResult().getIcon();
        return icon == null ? this.record.getMakiIcon() : icon;
    }

    @Override // com.mapbox.search.base.result.BaseSearchResult
    @Nullable
    public ResultMetadata getMetadata() {
        ResultMetadata metadata = getRawSearchResult().getMetadata();
        return metadata == null ? this.record.getMetadata() : metadata;
    }

    @Override // com.mapbox.search.base.result.BaseSearchResult
    @NotNull
    public String getName() {
        return this.record.getName();
    }

    @Override // com.mapbox.search.base.result.BaseSearchResult
    @NotNull
    public BaseRawSearchResult getRawSearchResult() {
        return this.rawSearchResult;
    }

    @NotNull
    public final BaseIndexableRecord getRecord() {
        return this.record;
    }

    @Override // com.mapbox.search.base.result.BaseSearchResult
    @NotNull
    public BaseRequestOptions getRequestOptions() {
        return this.requestOptions;
    }

    @Override // com.mapbox.search.base.result.BaseSearchResult
    @Nullable
    public List<RoutablePoint> getRoutablePoints() {
        List<RoutablePoint> routablePoints = getRawSearchResult().getRoutablePoints();
        return routablePoints == null ? this.record.getRoutablePoints() : routablePoints;
    }

    @Override // com.mapbox.search.base.result.BaseSearchResult
    @NotNull
    public List<BaseSearchResultType> getTypes() {
        return e.e(this.record.getType());
    }

    public int hashCode() {
        return (((this.record.hashCode() * 31) + getRawSearchResult().hashCode()) * 31) + getRequestOptions().hashCode();
    }

    @NotNull
    public String toString() {
        return "BaseIndexableRecordSearchResultImpl(record=" + this.record + ", rawSearchResult=" + getRawSearchResult() + ", requestOptions=" + getRequestOptions() + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        this.record.writeToParcel(parcel, flags);
        this.rawSearchResult.writeToParcel(parcel, flags);
        this.requestOptions.writeToParcel(parcel, flags);
    }
}
