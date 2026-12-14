package com.mapbox.navigation.base.internal.maneuver;

import androidx.annotation.DrawableRes;
import com.mapbox.api.directions.v5.models.BannerComponents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0011J<\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\tHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/mapbox/navigation/base/internal/maneuver/ManeuverTurnIcon;", "", "degree", "", "drivingSide", "", "shouldFlipIcon", "", BannerComponents.ICON, "", "(Ljava/lang/Float;Ljava/lang/String;ZLjava/lang/Integer;)V", "getDegree", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDrivingSide", "()Ljava/lang/String;", "getIcon", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getShouldFlipIcon", "()Z", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Float;Ljava/lang/String;ZLjava/lang/Integer;)Lcom/mapbox/navigation/base/internal/maneuver/ManeuverTurnIcon;", "equals", "other", "hashCode", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ManeuverTurnIcon {

    @Nullable
    private final Float degree;

    @Nullable
    private final String drivingSide;

    @Nullable
    private final Integer icon;
    private final boolean shouldFlipIcon;

    public ManeuverTurnIcon(@Nullable Float f7, @Nullable String str, boolean z6, @DrawableRes @Nullable Integer num) {
        this.degree = f7;
        this.drivingSide = str;
        this.shouldFlipIcon = z6;
        this.icon = num;
    }

    public static /* synthetic */ ManeuverTurnIcon copy$default(ManeuverTurnIcon maneuverTurnIcon, Float f7, String str, boolean z6, Integer num, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            f7 = maneuverTurnIcon.degree;
        }
        if ((i7 & 2) != 0) {
            str = maneuverTurnIcon.drivingSide;
        }
        if ((i7 & 4) != 0) {
            z6 = maneuverTurnIcon.shouldFlipIcon;
        }
        if ((i7 & 8) != 0) {
            num = maneuverTurnIcon.icon;
        }
        return maneuverTurnIcon.copy(f7, str, z6, num);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getDegree() {
        return this.degree;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDrivingSide() {
        return this.drivingSide;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShouldFlipIcon() {
        return this.shouldFlipIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getIcon() {
        return this.icon;
    }

    @NotNull
    public final ManeuverTurnIcon copy(@Nullable Float degree, @Nullable String drivingSide, boolean shouldFlipIcon, @DrawableRes @Nullable Integer icon) {
        return new ManeuverTurnIcon(degree, drivingSide, shouldFlipIcon, icon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManeuverTurnIcon)) {
            return false;
        }
        ManeuverTurnIcon maneuverTurnIcon = (ManeuverTurnIcon) other;
        return Intrinsics.e(this.degree, maneuverTurnIcon.degree) && Intrinsics.e(this.drivingSide, maneuverTurnIcon.drivingSide) && this.shouldFlipIcon == maneuverTurnIcon.shouldFlipIcon && Intrinsics.e(this.icon, maneuverTurnIcon.icon);
    }

    @Nullable
    public final Float getDegree() {
        return this.degree;
    }

    @Nullable
    public final String getDrivingSide() {
        return this.drivingSide;
    }

    @Nullable
    public final Integer getIcon() {
        return this.icon;
    }

    public final boolean getShouldFlipIcon() {
        return this.shouldFlipIcon;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public int hashCode() {
        Float f7 = this.degree;
        int iHashCode = (f7 == null ? 0 : f7.hashCode()) * 31;
        String str = this.drivingSide;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z6 = this.shouldFlipIcon;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        int i7 = (iHashCode2 + r6) * 31;
        Integer num = this.icon;
        return i7 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ManeuverTurnIcon(degree=" + this.degree + ", drivingSide=" + ((Object) this.drivingSide) + ", shouldFlipIcon=" + this.shouldFlipIcon + ", icon=" + this.icon + ')';
    }
}
