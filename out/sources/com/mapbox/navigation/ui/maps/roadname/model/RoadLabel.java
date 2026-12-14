package com.mapbox.navigation.ui.maps.roadname.model;

import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated(message = "The model is redundant as the information can be obtained directly using Road object under com.mapbox.navigation.base.road.model. The constructor will be removed.")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B+\b\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0097\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0017J\b\u0010\u0016\u001a\u00020\u0003H\u0017R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/mapbox/navigation/ui/maps/roadname/model/RoadLabel;", "", "roadName", "", "shield", "", "shieldName", "(Ljava/lang/String;[BLjava/lang/String;)V", "getRoadName$annotations", "()V", "getRoadName", "()Ljava/lang/String;", "getShield$annotations", "getShield", "()[B", "getShieldName$annotations", "getShieldName", "equals", "", "other", "hashCode", "", "toString", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoadLabel {

    @Nullable
    private final String roadName;

    @Nullable
    private final byte[] shield;

    @Nullable
    private final String shieldName;

    @JvmOverloads
    public RoadLabel() {
        this(null, null, null, 7, null);
    }

    @Deprecated(message = "Use Road.components.text instead.")
    public static /* synthetic */ void getRoadName$annotations() {
    }

    @Deprecated(message = "Use Road.components.shield instead.")
    public static /* synthetic */ void getShield$annotations() {
    }

    @Deprecated(message = "Does not exist anymore.")
    public static /* synthetic */ void getShieldName$annotations() {
    }

    @Deprecated(message = "The method is deprecated and will be removed.")
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RoadLabel.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.roadname.model.RoadLabel");
        }
        RoadLabel roadLabel = (RoadLabel) other;
        if (!Intrinsics.e(this.roadName, roadLabel.roadName)) {
            return false;
        }
        byte[] bArr = this.shield;
        if (bArr != null) {
            byte[] bArr2 = roadLabel.shield;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (roadLabel.shield != null) {
            return false;
        }
        return Intrinsics.e(this.shieldName, roadLabel.shieldName);
    }

    @Nullable
    public final String getRoadName() {
        return this.roadName;
    }

    @Nullable
    public final byte[] getShield() {
        return this.shield;
    }

    @Nullable
    public final String getShieldName() {
        return this.shieldName;
    }

    @Deprecated(message = "The method is deprecated and will be removed.")
    public int hashCode() {
        String str = this.roadName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        byte[] bArr = this.shield;
        int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        String str2 = this.shieldName;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Deprecated(message = "The method is deprecated and will be removed.")
    @NotNull
    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        sb.append("RoadLabel(roadName=");
        sb.append((Object) this.roadName);
        sb.append(", shield=");
        byte[] bArr = this.shield;
        if (bArr == null) {
            string = null;
        } else {
            string = Arrays.toString(bArr);
            Intrinsics.i(string, "java.util.Arrays.toString(this)");
        }
        sb.append((Object) string);
        sb.append(", shieldName=");
        sb.append((Object) this.shieldName);
        sb.append(')');
        return sb.toString();
    }

    @JvmOverloads
    public RoadLabel(@Nullable String str) {
        this(str, null, null, 6, null);
    }

    @JvmOverloads
    public RoadLabel(@Nullable String str, @Nullable byte[] bArr) {
        this(str, bArr, null, 4, null);
    }

    @JvmOverloads
    public RoadLabel(@Nullable String str, @Nullable byte[] bArr, @Nullable String str2) {
        this.roadName = str;
        this.shield = bArr;
        this.shieldName = str2;
    }

    public /* synthetic */ RoadLabel(String str, byte[] bArr, String str2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : str, (i7 & 2) != 0 ? null : bArr, (i7 & 4) != 0 ? null : str2);
    }
}
