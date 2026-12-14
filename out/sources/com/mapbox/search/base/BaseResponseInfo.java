package com.mapbox.search.base;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.search.base.result.BaseSearchResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0007HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u0019\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/mapbox/search/base/BaseResponseInfo;", "Landroid/os/Parcelable;", "requestOptions", "Lcom/mapbox/search/base/BaseRequestOptions;", "coreSearchResponse", "Lcom/mapbox/search/base/result/BaseSearchResponse;", "isReproducible", "", "(Lcom/mapbox/search/base/BaseRequestOptions;Lcom/mapbox/search/base/result/BaseSearchResponse;Z)V", "getCoreSearchResponse", "()Lcom/mapbox/search/base/result/BaseSearchResponse;", "()Z", "getRequestOptions", "()Lcom/mapbox/search/base/BaseRequestOptions;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class BaseResponseInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<BaseResponseInfo> CREATOR = new Creator();

    @Nullable
    private final BaseSearchResponse coreSearchResponse;
    private final boolean isReproducible;

    @NotNull
    private final BaseRequestOptions requestOptions;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BaseResponseInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseResponseInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new BaseResponseInfo(BaseRequestOptions.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : BaseSearchResponse.CREATOR.createFromParcel(parcel), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseResponseInfo[] newArray(int i7) {
            return new BaseResponseInfo[i7];
        }
    }

    public BaseResponseInfo(@NotNull BaseRequestOptions requestOptions, @Nullable BaseSearchResponse baseSearchResponse, boolean z6) {
        Intrinsics.j(requestOptions, "requestOptions");
        this.requestOptions = requestOptions;
        this.coreSearchResponse = baseSearchResponse;
        this.isReproducible = z6;
    }

    public static /* synthetic */ BaseResponseInfo copy$default(BaseResponseInfo baseResponseInfo, BaseRequestOptions baseRequestOptions, BaseSearchResponse baseSearchResponse, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            baseRequestOptions = baseResponseInfo.requestOptions;
        }
        if ((i7 & 2) != 0) {
            baseSearchResponse = baseResponseInfo.coreSearchResponse;
        }
        if ((i7 & 4) != 0) {
            z6 = baseResponseInfo.isReproducible;
        }
        return baseResponseInfo.copy(baseRequestOptions, baseSearchResponse, z6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BaseRequestOptions getRequestOptions() {
        return this.requestOptions;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BaseSearchResponse getCoreSearchResponse() {
        return this.coreSearchResponse;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsReproducible() {
        return this.isReproducible;
    }

    @NotNull
    public final BaseResponseInfo copy(@NotNull BaseRequestOptions requestOptions, @Nullable BaseSearchResponse coreSearchResponse, boolean isReproducible) {
        Intrinsics.j(requestOptions, "requestOptions");
        return new BaseResponseInfo(requestOptions, coreSearchResponse, isReproducible);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseResponseInfo)) {
            return false;
        }
        BaseResponseInfo baseResponseInfo = (BaseResponseInfo) other;
        return Intrinsics.e(this.requestOptions, baseResponseInfo.requestOptions) && Intrinsics.e(this.coreSearchResponse, baseResponseInfo.coreSearchResponse) && this.isReproducible == baseResponseInfo.isReproducible;
    }

    @Nullable
    public final BaseSearchResponse getCoreSearchResponse() {
        return this.coreSearchResponse;
    }

    @NotNull
    public final BaseRequestOptions getRequestOptions() {
        return this.requestOptions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = this.requestOptions.hashCode() * 31;
        BaseSearchResponse baseSearchResponse = this.coreSearchResponse;
        int iHashCode2 = (iHashCode + (baseSearchResponse == null ? 0 : baseSearchResponse.hashCode())) * 31;
        boolean z6 = this.isReproducible;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        return iHashCode2 + r6;
    }

    public final boolean isReproducible() {
        return this.isReproducible;
    }

    @NotNull
    public String toString() {
        return "BaseResponseInfo(requestOptions=" + this.requestOptions + ", coreSearchResponse=" + this.coreSearchResponse + ", isReproducible=" + this.isReproducible + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        this.requestOptions.writeToParcel(parcel, flags);
        BaseSearchResponse baseSearchResponse = this.coreSearchResponse;
        if (baseSearchResponse == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            baseSearchResponse.writeToParcel(parcel, flags);
        }
        parcel.writeInt(this.isReproducible ? 1 : 0);
    }
}
