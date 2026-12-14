package com.mapbox.navigation.base.speed.model;

import com.mapbox.api.directions.v5.DirectionsCriteria;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B!\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/base/speed/model/SpeedLimitInfo;", "", DirectionsCriteria.ANNOTATION_SPEED, "", "unit", "Lcom/mapbox/navigation/base/speed/model/SpeedUnit;", HttpConstants.SIGN, "Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;", "(Ljava/lang/Integer;Lcom/mapbox/navigation/base/speed/model/SpeedUnit;Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;)V", "getSign", "()Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;", "getSpeed", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUnit", "()Lcom/mapbox/navigation/base/speed/model/SpeedUnit;", "equals", "", "other", "hashCode", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SpeedLimitInfo {

    @NotNull
    private final SpeedLimitSign sign;

    @Nullable
    private final Integer speed;

    @NotNull
    private final SpeedUnit unit;

    public SpeedLimitInfo(@Nullable Integer num, @NotNull SpeedUnit unit, @NotNull SpeedLimitSign sign) {
        Intrinsics.j(unit, "unit");
        Intrinsics.j(sign, "sign");
        this.speed = num;
        this.unit = unit;
        this.sign = sign;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(SpeedLimitInfo.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.speed.model.SpeedLimitInfo");
        }
        SpeedLimitInfo speedLimitInfo = (SpeedLimitInfo) other;
        return Intrinsics.e(this.speed, speedLimitInfo.speed) && this.unit == speedLimitInfo.unit && this.sign == speedLimitInfo.sign;
    }

    @NotNull
    public final SpeedLimitSign getSign() {
        return this.sign;
    }

    @Nullable
    public final Integer getSpeed() {
        return this.speed;
    }

    @NotNull
    public final SpeedUnit getUnit() {
        return this.unit;
    }

    public int hashCode() {
        Integer num = this.speed;
        return ((((num == null ? 0 : num.intValue()) * 31) + this.unit.hashCode()) * 31) + this.sign.hashCode();
    }

    @NotNull
    public String toString() {
        return "SpeedLimitInfo(speed=" + this.speed + ", unit=" + this.unit + ", sign=" + this.sign + ')';
    }
}
