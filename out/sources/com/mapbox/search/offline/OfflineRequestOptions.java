package com.mapbox.search.offline;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.actions.SearchIntents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\u0019\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/mapbox/search/offline/OfflineRequestOptions;", "Landroid/os/Parcelable;", SearchIntents.EXTRA_QUERY, "", "proximityRewritten", "", "originRewritten", "(Ljava/lang/String;ZZ)V", "getOriginRewritten", "()Z", "getProximityRewritten", "getQuery", "()Ljava/lang/String;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OfflineRequestOptions implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OfflineRequestOptions> CREATOR = new Creator();
    private final boolean originRewritten;
    private final boolean proximityRewritten;

    @NotNull
    private final String query;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OfflineRequestOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final OfflineRequestOptions createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new OfflineRequestOptions(parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final OfflineRequestOptions[] newArray(int i7) {
            return new OfflineRequestOptions[i7];
        }
    }

    public OfflineRequestOptions(@NotNull String query, boolean z6, boolean z7) {
        Intrinsics.j(query, "query");
        this.query = query;
        this.proximityRewritten = z6;
        this.originRewritten = z7;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(OfflineRequestOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.offline.OfflineRequestOptions");
        }
        OfflineRequestOptions offlineRequestOptions = (OfflineRequestOptions) other;
        return Intrinsics.e(this.query, offlineRequestOptions.query) && this.proximityRewritten == offlineRequestOptions.proximityRewritten && this.originRewritten == offlineRequestOptions.originRewritten;
    }

    public final boolean getOriginRewritten() {
        return this.originRewritten;
    }

    public final boolean getProximityRewritten() {
        return this.proximityRewritten;
    }

    @NotNull
    public final String getQuery() {
        return this.query;
    }

    public int hashCode() {
        return (((this.query.hashCode() * 31) + Boolean.hashCode(this.proximityRewritten)) * 31) + Boolean.hashCode(this.originRewritten);
    }

    @NotNull
    public String toString() {
        return "OfflineRequestOptions(query='" + this.query + "', proximityRewritten=" + this.proximityRewritten + ", originRewritten=" + this.originRewritten + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeString(this.query);
        parcel.writeInt(this.proximityRewritten ? 1 : 0);
        parcel.writeInt(this.originRewritten ? 1 : 0);
    }
}
