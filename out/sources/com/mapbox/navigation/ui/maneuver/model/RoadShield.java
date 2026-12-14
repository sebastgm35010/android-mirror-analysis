package com.mapbox.navigation.ui.maneuver.model;

import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated(message = "The data class is incapable of delivering Mapbox designed route shields.")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/RoadShield;", "", "shieldUrl", "", "shieldIcon", "", "(Ljava/lang/String;[B)V", "getShieldIcon", "()[B", "setShieldIcon", "([B)V", "getShieldUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RoadShield {

    @NotNull
    private byte[] shieldIcon;

    @NotNull
    private final String shieldUrl;

    public RoadShield(@NotNull String shieldUrl, @NotNull byte[] shieldIcon) {
        Intrinsics.j(shieldUrl, "shieldUrl");
        Intrinsics.j(shieldIcon, "shieldIcon");
        this.shieldUrl = shieldUrl;
        this.shieldIcon = shieldIcon;
    }

    public static /* synthetic */ RoadShield copy$default(RoadShield roadShield, String str, byte[] bArr, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = roadShield.shieldUrl;
        }
        if ((i7 & 2) != 0) {
            bArr = roadShield.shieldIcon;
        }
        return roadShield.copy(str, bArr);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getShieldUrl() {
        return this.shieldUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final byte[] getShieldIcon() {
        return this.shieldIcon;
    }

    @NotNull
    public final RoadShield copy(@NotNull String shieldUrl, @NotNull byte[] shieldIcon) {
        Intrinsics.j(shieldUrl, "shieldUrl");
        Intrinsics.j(shieldIcon, "shieldIcon");
        return new RoadShield(shieldUrl, shieldIcon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RoadShield.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maneuver.model.RoadShield");
        }
        RoadShield roadShield = (RoadShield) other;
        return Intrinsics.e(this.shieldUrl, roadShield.shieldUrl) && Arrays.equals(this.shieldIcon, roadShield.shieldIcon);
    }

    @NotNull
    public final byte[] getShieldIcon() {
        return this.shieldIcon;
    }

    @NotNull
    public final String getShieldUrl() {
        return this.shieldUrl;
    }

    public int hashCode() {
        return (this.shieldUrl.hashCode() * 31) + Arrays.hashCode(this.shieldIcon);
    }

    public final void setShieldIcon(@NotNull byte[] bArr) {
        Intrinsics.j(bArr, "<set-?>");
        this.shieldIcon = bArr;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("RoadShield(shieldUrl='");
        sb.append(this.shieldUrl);
        sb.append("', shieldIcon=");
        String string = Arrays.toString(this.shieldIcon);
        Intrinsics.i(string, "java.util.Arrays.toString(this)");
        sb.append(string);
        sb.append(", )");
        return sb.toString();
    }
}
