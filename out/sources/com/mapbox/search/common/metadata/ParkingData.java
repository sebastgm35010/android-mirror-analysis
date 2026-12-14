package com.mapbox.search.common.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÖ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0019\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mapbox/search/common/metadata/ParkingData;", "Landroid/os/Parcelable;", "totalCapacity", "", "reservedForDisabilities", "(II)V", "getReservedForDisabilities", "()I", "getTotalCapacity", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ParkingData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ParkingData> CREATOR = new Creator();
    private final int reservedForDisabilities;
    private final int totalCapacity;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ParkingData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ParkingData createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new ParkingData(parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ParkingData[] newArray(int i7) {
            return new ParkingData[i7];
        }
    }

    public ParkingData(int i7, int i8) {
        this.totalCapacity = i7;
        this.reservedForDisabilities = i8;
        if (!(i7 >= 0)) {
            throw new IllegalArgumentException(Intrinsics.s("Negative `totalCapacity`: ", Integer.valueOf(getTotalCapacity())).toString());
        }
        if (!(i8 >= 0)) {
            throw new IllegalArgumentException(Intrinsics.s("Negative `reservedForDisabilities`: ", Integer.valueOf(getReservedForDisabilities())).toString());
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(ParkingData.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.common.metadata.ParkingData");
        }
        ParkingData parkingData = (ParkingData) other;
        return this.totalCapacity == parkingData.totalCapacity && this.reservedForDisabilities == parkingData.reservedForDisabilities;
    }

    public final int getReservedForDisabilities() {
        return this.reservedForDisabilities;
    }

    public final int getTotalCapacity() {
        return this.totalCapacity;
    }

    public int hashCode() {
        return (this.totalCapacity * 31) + this.reservedForDisabilities;
    }

    @NotNull
    public String toString() {
        return "ParkingData(totalCapacity=" + this.totalCapacity + ", reservedForDisabilities=" + this.reservedForDisabilities + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeInt(this.totalCapacity);
        parcel.writeInt(this.reservedForDisabilities);
    }
}
