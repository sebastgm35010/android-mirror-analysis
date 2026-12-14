package com.carbit.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Parcelize
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\t\u0010\u000e\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/carbit/group/bean/GroupRadioInfo;", "Landroid/os/Parcelable;", "radioFrequency", "", "colorCode", "", "(DI)V", "getColorCode", "()I", "getRadioFrequency", "()D", "component1", "component2", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class GroupRadioInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<GroupRadioInfo> CREATOR = new Creator();
    private final int colorCode;
    private final double radioFrequency;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<GroupRadioInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final GroupRadioInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new GroupRadioInfo(parcel.readDouble(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final GroupRadioInfo[] newArray(int i7) {
            return new GroupRadioInfo[i7];
        }
    }

    public GroupRadioInfo(double d7, int i7) {
        this.radioFrequency = d7;
        this.colorCode = i7;
    }

    public static /* synthetic */ GroupRadioInfo copy$default(GroupRadioInfo groupRadioInfo, double d7, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            d7 = groupRadioInfo.radioFrequency;
        }
        if ((i8 & 2) != 0) {
            i7 = groupRadioInfo.colorCode;
        }
        return groupRadioInfo.copy(d7, i7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getRadioFrequency() {
        return this.radioFrequency;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getColorCode() {
        return this.colorCode;
    }

    @NotNull
    public final GroupRadioInfo copy(double radioFrequency, int colorCode) {
        return new GroupRadioInfo(radioFrequency, colorCode);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupRadioInfo)) {
            return false;
        }
        GroupRadioInfo groupRadioInfo = (GroupRadioInfo) other;
        return Intrinsics.e(Double.valueOf(this.radioFrequency), Double.valueOf(groupRadioInfo.radioFrequency)) && this.colorCode == groupRadioInfo.colorCode;
    }

    public final int getColorCode() {
        return this.colorCode;
    }

    public final double getRadioFrequency() {
        return this.radioFrequency;
    }

    public int hashCode() {
        return (Double.hashCode(this.radioFrequency) * 31) + Integer.hashCode(this.colorCode);
    }

    @NotNull
    public String toString() {
        return "GroupRadioInfo(radioFrequency=" + this.radioFrequency + ", colorCode=" + this.colorCode + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeDouble(this.radioFrequency);
        parcel.writeInt(this.colorCode);
    }
}
