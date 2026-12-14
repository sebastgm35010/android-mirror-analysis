package com.mapbox.navigation.base.speed.model;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated(message = "Use SpeedLimitInfo", replaceWith = @ReplaceWith(expression = "SpeedLimitInfo", imports = {}))
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J.\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/mapbox/navigation/base/speed/model/SpeedLimit;", "", "speedKmph", "", "speedLimitUnit", "Lcom/mapbox/navigation/base/speed/model/SpeedLimitUnit;", "speedLimitSign", "Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;", "(Ljava/lang/Integer;Lcom/mapbox/navigation/base/speed/model/SpeedLimitUnit;Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;)V", "getSpeedKmph", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSpeedLimitSign", "()Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;", "getSpeedLimitUnit", "()Lcom/mapbox/navigation/base/speed/model/SpeedLimitUnit;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Lcom/mapbox/navigation/base/speed/model/SpeedLimitUnit;Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;)Lcom/mapbox/navigation/base/speed/model/SpeedLimit;", "equals", "", "other", "hashCode", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class SpeedLimit {

    @Nullable
    private final Integer speedKmph;

    @NotNull
    private final SpeedLimitSign speedLimitSign;

    @NotNull
    private final SpeedLimitUnit speedLimitUnit;

    public SpeedLimit(@Nullable Integer num, @NotNull SpeedLimitUnit speedLimitUnit, @NotNull SpeedLimitSign speedLimitSign) {
        Intrinsics.j(speedLimitUnit, "speedLimitUnit");
        Intrinsics.j(speedLimitSign, "speedLimitSign");
        this.speedKmph = num;
        this.speedLimitUnit = speedLimitUnit;
        this.speedLimitSign = speedLimitSign;
    }

    public static /* synthetic */ SpeedLimit copy$default(SpeedLimit speedLimit, Integer num, SpeedLimitUnit speedLimitUnit, SpeedLimitSign speedLimitSign, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            num = speedLimit.speedKmph;
        }
        if ((i7 & 2) != 0) {
            speedLimitUnit = speedLimit.speedLimitUnit;
        }
        if ((i7 & 4) != 0) {
            speedLimitSign = speedLimit.speedLimitSign;
        }
        return speedLimit.copy(num, speedLimitUnit, speedLimitSign);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getSpeedKmph() {
        return this.speedKmph;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SpeedLimitUnit getSpeedLimitUnit() {
        return this.speedLimitUnit;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SpeedLimitSign getSpeedLimitSign() {
        return this.speedLimitSign;
    }

    @NotNull
    public final SpeedLimit copy(@Nullable Integer speedKmph, @NotNull SpeedLimitUnit speedLimitUnit, @NotNull SpeedLimitSign speedLimitSign) {
        Intrinsics.j(speedLimitUnit, "speedLimitUnit");
        Intrinsics.j(speedLimitSign, "speedLimitSign");
        return new SpeedLimit(speedKmph, speedLimitUnit, speedLimitSign);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeedLimit)) {
            return false;
        }
        SpeedLimit speedLimit = (SpeedLimit) other;
        return Intrinsics.e(this.speedKmph, speedLimit.speedKmph) && this.speedLimitUnit == speedLimit.speedLimitUnit && this.speedLimitSign == speedLimit.speedLimitSign;
    }

    @Nullable
    public final Integer getSpeedKmph() {
        return this.speedKmph;
    }

    @NotNull
    public final SpeedLimitSign getSpeedLimitSign() {
        return this.speedLimitSign;
    }

    @NotNull
    public final SpeedLimitUnit getSpeedLimitUnit() {
        return this.speedLimitUnit;
    }

    public int hashCode() {
        Integer num = this.speedKmph;
        return ((((num == null ? 0 : num.hashCode()) * 31) + this.speedLimitUnit.hashCode()) * 31) + this.speedLimitSign.hashCode();
    }

    @NotNull
    public String toString() {
        return "SpeedLimit(speedKmph=" + this.speedKmph + ", speedLimitUnit=" + this.speedLimitUnit + ", speedLimitSign=" + this.speedLimitSign + ')';
    }
}
