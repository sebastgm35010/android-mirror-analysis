package com.mapbox.search;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.search.base.result.BaseSearchResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Parcelize
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0014H\u0016J\b\u0010\u0019\u001a\u00020\u0010H\u0016J\u0019\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/mapbox/search/ResponseInfo;", "Landroid/os/Parcelable;", "requestOptions", "Lcom/mapbox/search/RequestOptions;", "coreSearchResponse", "Lcom/mapbox/search/base/result/BaseSearchResponse;", "isReproducible", "", "(Lcom/mapbox/search/RequestOptions;Lcom/mapbox/search/base/result/BaseSearchResponse;Z)V", "getCoreSearchResponse$mapbox_search_android_ndk27_release", "()Lcom/mapbox/search/base/result/BaseSearchResponse;", "isReproducible$mapbox_search_android_ndk27_release", "()Z", "getRequestOptions", "()Lcom/mapbox/search/RequestOptions;", "responseUuid", "", "getResponseUuid", "()Ljava/lang/String;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ResponseInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ResponseInfo> CREATOR = new Creator();

    @Nullable
    private final BaseSearchResponse coreSearchResponse;
    private final boolean isReproducible;

    @NotNull
    private final RequestOptions requestOptions;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ResponseInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ResponseInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new ResponseInfo(RequestOptions.CREATOR.createFromParcel(parcel), (BaseSearchResponse) parcel.readParcelable(ResponseInfo.class.getClassLoader()), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ResponseInfo[] newArray(int i7) {
            return new ResponseInfo[i7];
        }
    }

    public ResponseInfo(@NotNull RequestOptions requestOptions, @Nullable BaseSearchResponse baseSearchResponse, boolean z6) {
        Intrinsics.j(requestOptions, "requestOptions");
        this.requestOptions = requestOptions;
        this.coreSearchResponse = baseSearchResponse;
        this.isReproducible = z6;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(ResponseInfo.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.ResponseInfo");
        }
        ResponseInfo responseInfo = (ResponseInfo) other;
        return Intrinsics.e(this.requestOptions, responseInfo.requestOptions) && Intrinsics.e(this.coreSearchResponse, responseInfo.coreSearchResponse) && this.isReproducible == responseInfo.isReproducible;
    }

    /* JADX INFO: renamed from: getCoreSearchResponse$mapbox_search_android_ndk27_release, reason: from getter */
    public final /* synthetic */ BaseSearchResponse getCoreSearchResponse() {
        return this.coreSearchResponse;
    }

    @NotNull
    public final RequestOptions getRequestOptions() {
        return this.requestOptions;
    }

    @Nullable
    public final String getResponseUuid() {
        return this.requestOptions.getRequestContext().getResponseUuid();
    }

    public int hashCode() {
        int iHashCode = this.requestOptions.hashCode() * 31;
        BaseSearchResponse baseSearchResponse = this.coreSearchResponse;
        return ((iHashCode + (baseSearchResponse == null ? 0 : baseSearchResponse.hashCode())) * 31) + Boolean.hashCode(this.isReproducible);
    }

    /* JADX INFO: renamed from: isReproducible$mapbox_search_android_ndk27_release, reason: from getter */
    public final /* synthetic */ boolean getIsReproducible() {
        return this.isReproducible;
    }

    @NotNull
    public String toString() {
        return "ResponseInfo(requestOptions=" + this.requestOptions + ", responseUuid=" + ((Object) getResponseUuid()) + ", coreSearchResponse=" + this.coreSearchResponse + ", isReproducible=" + this.isReproducible + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        this.requestOptions.writeToParcel(parcel, flags);
        parcel.writeParcelable(this.coreSearchResponse, flags);
        parcel.writeInt(this.isReproducible ? 1 : 0);
    }
}
