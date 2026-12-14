package com.carbit.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Parcelize
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\t\u001a\u00020\u0003HÖ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u0019\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/carbit/group/bean/GroupConfig;", "Landroid/os/Parcelable;", "roomJoinedMaxSize", "", "(I)V", "getRoomJoinedMaxSize", "()I", "component1", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class GroupConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<GroupConfig> CREATOR = new Creator();
    private final int roomJoinedMaxSize;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<GroupConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final GroupConfig createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new GroupConfig(parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final GroupConfig[] newArray(int i7) {
            return new GroupConfig[i7];
        }
    }

    public GroupConfig() {
        this(0, 1, null);
    }

    public static /* synthetic */ GroupConfig copy$default(GroupConfig groupConfig, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = groupConfig.roomJoinedMaxSize;
        }
        return groupConfig.copy(i7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRoomJoinedMaxSize() {
        return this.roomJoinedMaxSize;
    }

    @NotNull
    public final GroupConfig copy(int roomJoinedMaxSize) {
        return new GroupConfig(roomJoinedMaxSize);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GroupConfig) && this.roomJoinedMaxSize == ((GroupConfig) other).roomJoinedMaxSize;
    }

    public final int getRoomJoinedMaxSize() {
        return this.roomJoinedMaxSize;
    }

    public int hashCode() {
        return Integer.hashCode(this.roomJoinedMaxSize);
    }

    @NotNull
    public String toString() {
        return "GroupConfig(roomJoinedMaxSize=" + this.roomJoinedMaxSize + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeInt(this.roomJoinedMaxSize);
    }

    public GroupConfig(int i7) {
        this.roomJoinedMaxSize = i7;
    }

    public /* synthetic */ GroupConfig(int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? 50 : i7);
    }
}
