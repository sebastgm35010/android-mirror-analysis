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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0019\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/mapbox/search/common/metadata/WeekTimestamp;", "Landroid/os/Parcelable;", "day", "Lcom/mapbox/search/common/metadata/WeekDay;", "hour", "", "minute", "(Lcom/mapbox/search/common/metadata/WeekDay;II)V", "getDay", "()Lcom/mapbox/search/common/metadata/WeekDay;", "getHour", "()I", "getMinute", "component1", "component2", "component3", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class WeekTimestamp implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<WeekTimestamp> CREATOR = new Creator();

    @NotNull
    private final WeekDay day;
    private final int hour;
    private final int minute;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<WeekTimestamp> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final WeekTimestamp createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new WeekTimestamp(WeekDay.valueOf(parcel.readString()), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final WeekTimestamp[] newArray(int i7) {
            return new WeekTimestamp[i7];
        }
    }

    public WeekTimestamp(@NotNull WeekDay day, int i7, int i8) {
        Intrinsics.j(day, "day");
        this.day = day;
        this.hour = i7;
        this.minute = i8;
        if (!(i7 >= 0 && i7 <= 24)) {
            throw new IllegalArgumentException("Hour should be specified in [0..24] range.".toString());
        }
        if (!(i8 >= 0 && i8 <= 59)) {
            throw new IllegalArgumentException("Minute should be specified in [0..60) range.".toString());
        }
        int i9 = (i7 * 60) + i8;
        if (i9 >= 0 && i9 <= 1440) {
            return;
        }
        throw new IllegalArgumentException(("There can't be " + getHour() + " hours and " + getMinute() + " minutes in the day.").toString());
    }

    public static /* synthetic */ WeekTimestamp copy$default(WeekTimestamp weekTimestamp, WeekDay weekDay, int i7, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            weekDay = weekTimestamp.day;
        }
        if ((i9 & 2) != 0) {
            i7 = weekTimestamp.hour;
        }
        if ((i9 & 4) != 0) {
            i8 = weekTimestamp.minute;
        }
        return weekTimestamp.copy(weekDay, i7, i8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WeekDay getDay() {
        return this.day;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getHour() {
        return this.hour;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMinute() {
        return this.minute;
    }

    @NotNull
    public final WeekTimestamp copy(@NotNull WeekDay day, int hour, int minute) {
        Intrinsics.j(day, "day");
        return new WeekTimestamp(day, hour, minute);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WeekTimestamp)) {
            return false;
        }
        WeekTimestamp weekTimestamp = (WeekTimestamp) other;
        return this.day == weekTimestamp.day && this.hour == weekTimestamp.hour && this.minute == weekTimestamp.minute;
    }

    @NotNull
    public final WeekDay getDay() {
        return this.day;
    }

    public final int getHour() {
        return this.hour;
    }

    public final int getMinute() {
        return this.minute;
    }

    public int hashCode() {
        return (((this.day.hashCode() * 31) + Integer.hashCode(this.hour)) * 31) + Integer.hashCode(this.minute);
    }

    @NotNull
    public String toString() {
        return "WeekTimestamp(day=" + this.day + ", hour=" + this.hour + ", minute=" + this.minute + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeString(this.day.name());
        parcel.writeInt(this.hour);
        parcel.writeInt(this.minute);
    }
}
