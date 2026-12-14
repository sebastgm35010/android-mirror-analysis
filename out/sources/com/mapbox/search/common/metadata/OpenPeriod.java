package com.mapbox.search.common.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u0019\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u001a"}, d2 = {"Lcom/mapbox/search/common/metadata/OpenPeriod;", "Landroid/os/Parcelable;", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "Lcom/mapbox/search/common/metadata/WeekTimestamp;", RouteLayerConstants.CLOSURE_CONGESTION_VALUE, "(Lcom/mapbox/search/common/metadata/WeekTimestamp;Lcom/mapbox/search/common/metadata/WeekTimestamp;)V", "getClosed", "()Lcom/mapbox/search/common/metadata/WeekTimestamp;", "getOpen", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class OpenPeriod implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OpenPeriod> CREATOR = new Creator();

    @NotNull
    private final WeekTimestamp closed;

    @NotNull
    private final WeekTimestamp open;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OpenPeriod> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final OpenPeriod createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            Parcelable.Creator<WeekTimestamp> creator = WeekTimestamp.CREATOR;
            return new OpenPeriod(creator.createFromParcel(parcel), creator.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final OpenPeriod[] newArray(int i7) {
            return new OpenPeriod[i7];
        }
    }

    public OpenPeriod(@NotNull WeekTimestamp open, @NotNull WeekTimestamp closed) {
        Intrinsics.j(open, "open");
        Intrinsics.j(closed, "closed");
        this.open = open;
        this.closed = closed;
    }

    public static /* synthetic */ OpenPeriod copy$default(OpenPeriod openPeriod, WeekTimestamp weekTimestamp, WeekTimestamp weekTimestamp2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            weekTimestamp = openPeriod.open;
        }
        if ((i7 & 2) != 0) {
            weekTimestamp2 = openPeriod.closed;
        }
        return openPeriod.copy(weekTimestamp, weekTimestamp2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WeekTimestamp getOpen() {
        return this.open;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WeekTimestamp getClosed() {
        return this.closed;
    }

    @NotNull
    public final OpenPeriod copy(@NotNull WeekTimestamp open, @NotNull WeekTimestamp closed) {
        Intrinsics.j(open, "open");
        Intrinsics.j(closed, "closed");
        return new OpenPeriod(open, closed);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenPeriod)) {
            return false;
        }
        OpenPeriod openPeriod = (OpenPeriod) other;
        return Intrinsics.e(this.open, openPeriod.open) && Intrinsics.e(this.closed, openPeriod.closed);
    }

    @NotNull
    public final WeekTimestamp getClosed() {
        return this.closed;
    }

    @NotNull
    public final WeekTimestamp getOpen() {
        return this.open;
    }

    public int hashCode() {
        return (this.open.hashCode() * 31) + this.closed.hashCode();
    }

    @NotNull
    public String toString() {
        return "OpenPeriod(open=" + this.open + ", closed=" + this.closed + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        this.open.writeToParcel(parcel, flags);
        this.closed.writeToParcel(parcel, flags);
    }
}
