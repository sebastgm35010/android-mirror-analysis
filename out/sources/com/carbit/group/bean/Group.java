package com.carbit.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Parcelize
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\nJ\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J?\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103H\u0096\u0002J\b\u00104\u001a\u00020/H\u0016J\t\u00105\u001a\u00020\u0005HÖ\u0001J\u0019\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020/HÖ\u0001R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\rR*\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00168F¢\u0006\f\u0012\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006;"}, d2 = {"Lcom/carbit/group/bean/Group;", "Landroid/os/Parcelable;", "roomId", "", "name", "", "joinType", "Lcom/carbit/group/bean/JoinType;", "joinPasswd", "params", "(JLjava/lang/String;Lcom/carbit/group/bean/JoinType;Ljava/lang/String;Ljava/lang/String;)V", "dest", "getDest$annotations", "()V", EasyDriveProp.VALUE, "Lcom/carbit/group/bean/GroupDestination;", RouteLayerConstants.WAYPOINT_DESTINATION_VALUE, "getDestination", "()Lcom/carbit/group/bean/GroupDestination;", "setDestination", "(Lcom/carbit/group/bean/GroupDestination;)V", "groupRadioInfo", "Lcom/carbit/group/bean/GroupRadioInfo;", "getGroupRadioInfo$annotations", "getGroupRadioInfo", "()Lcom/carbit/group/bean/GroupRadioInfo;", "getJoinPasswd", "()Ljava/lang/String;", "setJoinPasswd", "(Ljava/lang/String;)V", "getJoinType", "()Lcom/carbit/group/bean/JoinType;", "setJoinType", "(Lcom/carbit/group/bean/JoinType;)V", "getName", "setName", "getParams", "setParams", "getRoomId", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class Group implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Group> CREATOR = new Creator();

    @Nullable
    private String dest;

    @Nullable
    private GroupDestination destination;

    @Nullable
    private String joinPasswd;

    @NotNull
    private JoinType joinType;

    @NotNull
    private String name;

    @Nullable
    private String params;
    private final long roomId;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Group> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Group createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new Group(parcel.readLong(), parcel.readString(), JoinType.valueOf(parcel.readString()), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Group[] newArray(int i7) {
            return new Group[i7];
        }
    }

    public Group(long j7, @NotNull String name, @NotNull JoinType joinType, @Nullable String str, @Nullable String str2) {
        Intrinsics.j(name, "name");
        Intrinsics.j(joinType, "joinType");
        this.roomId = j7;
        this.name = name;
        this.joinType = joinType;
        this.joinPasswd = str;
        this.params = str2;
        this.dest = "";
    }

    public static /* synthetic */ Group copy$default(Group group, long j7, String str, JoinType joinType, String str2, String str3, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j7 = group.roomId;
        }
        long j8 = j7;
        if ((i7 & 2) != 0) {
            str = group.name;
        }
        String str4 = str;
        if ((i7 & 4) != 0) {
            joinType = group.joinType;
        }
        JoinType joinType2 = joinType;
        if ((i7 & 8) != 0) {
            str2 = group.joinPasswd;
        }
        String str5 = str2;
        if ((i7 & 16) != 0) {
            str3 = group.params;
        }
        return group.copy(j8, str4, joinType2, str5, str3);
    }

    private static /* synthetic */ void getDest$annotations() {
    }

    public static /* synthetic */ void getGroupRadioInfo$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getRoomId() {
        return this.roomId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JoinType getJoinType() {
        return this.joinType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getJoinPasswd() {
        return this.joinPasswd;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getParams() {
        return this.params;
    }

    @NotNull
    public final Group copy(long roomId, @NotNull String name, @NotNull JoinType joinType, @Nullable String joinPasswd, @Nullable String params) {
        Intrinsics.j(name, "name");
        Intrinsics.j(joinType, "joinType");
        return new Group(roomId, name, joinType, joinPasswd, params);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(Group.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return this.roomId == ((Group) other).roomId;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.carbit.group.bean.Group");
    }

    @Nullable
    public final GroupDestination getDestination() {
        String str;
        GroupDestination groupDestinationConvertInstance;
        if (this.destination == null && (str = this.dest) != null && str.length() != 0) {
            try {
                GroupDestination.Companion companion = GroupDestination.INSTANCE;
                String str2 = this.dest;
                Intrinsics.g(str2);
                groupDestinationConvertInstance = companion.convertInstance(new JSONObject(str2));
            } catch (Exception unused) {
                groupDestinationConvertInstance = null;
            }
            this.destination = groupDestinationConvertInstance;
        }
        return this.destination;
    }

    @Nullable
    public final GroupRadioInfo getGroupRadioInfo() {
        try {
            String str = this.params;
            if (str != null && str.length() != 0) {
                String str2 = this.params;
                Intrinsics.g(str2);
                JSONObject jSONObject = new JSONObject(str2);
                return new GroupRadioInfo(jSONObject.optDouble("radioFrequency"), jSONObject.optInt("colorCode"));
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final String getJoinPasswd() {
        return this.joinPasswd;
    }

    @NotNull
    public final JoinType getJoinType() {
        return this.joinType;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getParams() {
        return this.params;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public int hashCode() {
        return Long.hashCode(this.roomId);
    }

    public final void setDestination(@Nullable GroupDestination groupDestination) {
        String requestJsonString;
        String str = "";
        if (groupDestination != null && (requestJsonString = groupDestination.toRequestJsonString()) != null) {
            str = requestJsonString;
        }
        this.dest = str;
        this.destination = groupDestination;
    }

    public final void setJoinPasswd(@Nullable String str) {
        this.joinPasswd = str;
    }

    public final void setJoinType(@NotNull JoinType joinType) {
        Intrinsics.j(joinType, "<set-?>");
        this.joinType = joinType;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.name = str;
    }

    public final void setParams(@Nullable String str) {
        this.params = str;
    }

    @NotNull
    public String toString() {
        return "Group(roomId=" + this.roomId + ", name=" + this.name + ", joinType=" + this.joinType + ", joinPasswd=" + ((Object) this.joinPasswd) + ", params=" + ((Object) this.params) + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeLong(this.roomId);
        parcel.writeString(this.name);
        parcel.writeString(this.joinType.name());
        parcel.writeString(this.joinPasswd);
        parcel.writeString(this.params);
    }

    public /* synthetic */ Group(long j7, String str, JoinType joinType, String str2, String str3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(j7, (i7 & 2) != 0 ? "" : str, (i7 & 4) != 0 ? JoinType.ALLIN : joinType, (i7 & 8) != 0 ? "" : str2, (i7 & 16) != 0 ? null : str3);
    }
}
