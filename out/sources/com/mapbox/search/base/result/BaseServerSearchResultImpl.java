package com.mapbox.search.base.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.BaseRequestOptions;
import com.mapbox.search.base.logger.LogKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J-\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u001fHÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001J\u0019\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001fHÖ\u0001R\u001a\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\f\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006,"}, d2 = {"Lcom/mapbox/search/base/result/BaseServerSearchResultImpl;", "Lcom/mapbox/search/base/result/BaseSearchResult;", "types", "", "Lcom/mapbox/search/base/result/BaseSearchResultType;", "rawSearchResult", "Lcom/mapbox/search/base/result/BaseRawSearchResult;", "requestOptions", "Lcom/mapbox/search/base/BaseRequestOptions;", "(Ljava/util/List;Lcom/mapbox/search/base/result/BaseRawSearchResult;Lcom/mapbox/search/base/BaseRequestOptions;)V", "baseType", "Lcom/mapbox/search/base/result/BaseSearchResult$Type;", "getBaseType$annotations", "()V", "getBaseType", "()Lcom/mapbox/search/base/result/BaseSearchResult$Type;", "coordinate", "Lcom/mapbox/geojson/Point;", "getCoordinate", "()Lcom/mapbox/geojson/Point;", "getRawSearchResult", "()Lcom/mapbox/search/base/result/BaseRawSearchResult;", "getRequestOptions", "()Lcom/mapbox/search/base/BaseRequestOptions;", "getTypes", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class BaseServerSearchResultImpl extends BaseSearchResult {

    @NotNull
    public static final Parcelable.Creator<BaseServerSearchResultImpl> CREATOR = new Creator();

    @NotNull
    private final BaseRawSearchResult rawSearchResult;

    @NotNull
    private final BaseRequestOptions requestOptions;

    @NotNull
    private final List<BaseSearchResultType> types;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BaseServerSearchResultImpl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseServerSearchResultImpl createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            int i7 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i7);
            for (int i8 = 0; i8 != i7; i8++) {
                arrayList.add(BaseSearchResultType.valueOf(parcel.readString()));
            }
            return new BaseServerSearchResultImpl(arrayList, BaseRawSearchResult.CREATOR.createFromParcel(parcel), BaseRequestOptions.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseServerSearchResultImpl[] newArray(int i7) {
            return new BaseServerSearchResultImpl[i7];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseServerSearchResultImpl(@NotNull List<? extends BaseSearchResultType> types, @NotNull BaseRawSearchResult rawSearchResult, @NotNull BaseRequestOptions requestOptions) {
        super(rawSearchResult);
        Intrinsics.j(types, "types");
        Intrinsics.j(rawSearchResult, "rawSearchResult");
        Intrinsics.j(requestOptions, "requestOptions");
        this.types = types;
        this.rawSearchResult = rawSearchResult;
        this.requestOptions = requestOptions;
        if (!(getRawSearchResult().getCenter() != null)) {
            LogKt.logw$default("Server search result must have a coordinate".toString(), null, 2, null);
        }
        if (!getTypes().isEmpty()) {
            return;
        }
        LogKt.logw$default("Provided types should not be empty!".toString(), null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BaseServerSearchResultImpl copy$default(BaseServerSearchResultImpl baseServerSearchResultImpl, List list, BaseRawSearchResult baseRawSearchResult, BaseRequestOptions baseRequestOptions, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = baseServerSearchResultImpl.getTypes();
        }
        if ((i7 & 2) != 0) {
            baseRawSearchResult = baseServerSearchResultImpl.getRawSearchResult();
        }
        if ((i7 & 4) != 0) {
            baseRequestOptions = baseServerSearchResultImpl.getRequestOptions();
        }
        return baseServerSearchResultImpl.copy(list, baseRawSearchResult, baseRequestOptions);
    }

    public static /* synthetic */ void getBaseType$annotations() {
    }

    @NotNull
    public final List<BaseSearchResultType> component1() {
        return getTypes();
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
    public final BaseServerSearchResultImpl copy(@NotNull List<? extends BaseSearchResultType> types, @NotNull BaseRawSearchResult rawSearchResult, @NotNull BaseRequestOptions requestOptions) {
        Intrinsics.j(types, "types");
        Intrinsics.j(rawSearchResult, "rawSearchResult");
        Intrinsics.j(requestOptions, "requestOptions");
        return new BaseServerSearchResultImpl(types, rawSearchResult, requestOptions);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseServerSearchResultImpl)) {
            return false;
        }
        BaseServerSearchResultImpl baseServerSearchResultImpl = (BaseServerSearchResultImpl) other;
        return Intrinsics.e(getTypes(), baseServerSearchResultImpl.getTypes()) && Intrinsics.e(getRawSearchResult(), baseServerSearchResultImpl.getRawSearchResult()) && Intrinsics.e(getRequestOptions(), baseServerSearchResultImpl.getRequestOptions());
    }

    @Override // com.mapbox.search.base.result.BaseSearchResult
    @NotNull
    public BaseSearchResult.Type getBaseType() {
        return new BaseSearchResult.Type.ServerResult(getCoordinate());
    }

    @Override // com.mapbox.search.base.result.BaseSearchResult
    @NotNull
    public Point getCoordinate() {
        Point center = getRawSearchResult().getCenter();
        if (center != null) {
            return center;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @Override // com.mapbox.search.base.result.BaseSearchResult
    @NotNull
    public BaseRawSearchResult getRawSearchResult() {
        return this.rawSearchResult;
    }

    @Override // com.mapbox.search.base.result.BaseSearchResult
    @NotNull
    public BaseRequestOptions getRequestOptions() {
        return this.requestOptions;
    }

    @Override // com.mapbox.search.base.result.BaseSearchResult
    @NotNull
    public List<BaseSearchResultType> getTypes() {
        return this.types;
    }

    public int hashCode() {
        return (((getTypes().hashCode() * 31) + getRawSearchResult().hashCode()) * 31) + getRequestOptions().hashCode();
    }

    @NotNull
    public String toString() {
        return "BaseServerSearchResultImpl(types=" + getTypes() + ", rawSearchResult=" + getRawSearchResult() + ", requestOptions=" + getRequestOptions() + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        List<BaseSearchResultType> list = this.types;
        parcel.writeInt(list.size());
        Iterator<BaseSearchResultType> it = list.iterator();
        while (it.hasNext()) {
            parcel.writeString(it.next().name());
        }
        this.rawSearchResult.writeToParcel(parcel, flags);
        this.requestOptions.writeToParcel(parcel, flags);
    }
}
