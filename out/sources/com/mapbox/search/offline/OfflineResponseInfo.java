package com.mapbox.search.offline;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0019\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/mapbox/search/offline/OfflineResponseInfo;", "Landroid/os/Parcelable;", "requestOptions", "Lcom/mapbox/search/offline/OfflineRequestOptions;", "(Lcom/mapbox/search/offline/OfflineRequestOptions;)V", "getRequestOptions", "()Lcom/mapbox/search/offline/OfflineRequestOptions;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OfflineResponseInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OfflineResponseInfo> CREATOR = new Creator();

    @NotNull
    private final OfflineRequestOptions requestOptions;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OfflineResponseInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final OfflineResponseInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new OfflineResponseInfo(OfflineRequestOptions.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final OfflineResponseInfo[] newArray(int i7) {
            return new OfflineResponseInfo[i7];
        }
    }

    public OfflineResponseInfo(@NotNull OfflineRequestOptions requestOptions) {
        Intrinsics.j(requestOptions, "requestOptions");
        this.requestOptions = requestOptions;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(OfflineResponseInfo.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.requestOptions, ((OfflineResponseInfo) other).requestOptions);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.offline.OfflineResponseInfo");
    }

    @NotNull
    public final OfflineRequestOptions getRequestOptions() {
        return this.requestOptions;
    }

    public int hashCode() {
        return this.requestOptions.hashCode();
    }

    @NotNull
    public String toString() {
        return "OfflineResponseInfo(requestOptions=" + this.requestOptions + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        this.requestOptions.writeToParcel(parcel, flags);
    }
}
