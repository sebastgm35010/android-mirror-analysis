package com.mapbox.search.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\u0019\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/mapbox/search/common/RoutablePoint;", "Landroid/os/Parcelable;", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "name", "", "(Lcom/mapbox/geojson/Point;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getPoint", "()Lcom/mapbox/geojson/Point;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoutablePoint implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RoutablePoint> CREATOR = new Creator();

    @NotNull
    private final String name;

    @NotNull
    private final Point point;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RoutablePoint> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final RoutablePoint createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new RoutablePoint((Point) parcel.readSerializable(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final RoutablePoint[] newArray(int i7) {
            return new RoutablePoint[i7];
        }
    }

    public RoutablePoint(@NotNull Point point, @NotNull String name) {
        Intrinsics.j(point, "point");
        Intrinsics.j(name, "name");
        this.point = point;
        this.name = name;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RoutablePoint.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.common.RoutablePoint");
        }
        RoutablePoint routablePoint = (RoutablePoint) other;
        return Intrinsics.e(this.point, routablePoint.point) && Intrinsics.e(this.name, routablePoint.name);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final Point getPoint() {
        return this.point;
    }

    public int hashCode() {
        return (this.point.hashCode() * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "RoutablePoint(point=" + this.point + ", name='" + this.name + "')";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeSerializable(this.point);
        parcel.writeString(this.name);
    }
}
