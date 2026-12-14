package com.mapbox.search.offline;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.geojson.Point;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0019\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/mapbox/search/offline/OfflineReverseGeoOptions;", "Landroid/os/Parcelable;", TtmlNode.CENTER, "Lcom/mapbox/geojson/Point;", "(Lcom/mapbox/geojson/Point;)V", "getCenter", "()Lcom/mapbox/geojson/Point;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OfflineReverseGeoOptions implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OfflineReverseGeoOptions> CREATOR = new Creator();

    @NotNull
    private final Point center;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OfflineReverseGeoOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final OfflineReverseGeoOptions createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new OfflineReverseGeoOptions((Point) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final OfflineReverseGeoOptions[] newArray(int i7) {
            return new OfflineReverseGeoOptions[i7];
        }
    }

    public OfflineReverseGeoOptions(@NotNull Point center) {
        Intrinsics.j(center, "center");
        this.center = center;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(OfflineReverseGeoOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.center, ((OfflineReverseGeoOptions) other).center);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.offline.OfflineReverseGeoOptions");
    }

    @NotNull
    public final Point getCenter() {
        return this.center;
    }

    public int hashCode() {
        return this.center.hashCode();
    }

    @NotNull
    public String toString() {
        return "OfflineReverseGeoOptions(center=" + this.center + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeSerializable(this.center);
    }
}
