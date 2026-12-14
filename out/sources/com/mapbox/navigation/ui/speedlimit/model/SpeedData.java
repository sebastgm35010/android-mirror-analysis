package com.mapbox.navigation.ui.speedlimit.model;

import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.navigation.base.formatter.UnitType;
import com.mapbox.navigation.base.speed.model.SpeedUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/model/SpeedData;", "", DirectionsCriteria.ANNOTATION_SPEED, "", "fromUnit", "Lcom/mapbox/navigation/base/speed/model/SpeedUnit;", "toUnit", "Lcom/mapbox/navigation/base/formatter/UnitType;", "(DLcom/mapbox/navigation/base/speed/model/SpeedUnit;Lcom/mapbox/navigation/base/formatter/UnitType;)V", "getFromUnit", "()Lcom/mapbox/navigation/base/speed/model/SpeedUnit;", "getSpeed", "()D", "getToUnit", "()Lcom/mapbox/navigation/base/formatter/UnitType;", "equals", "", "other", "hashCode", "", "toString", "", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SpeedData {

    @NotNull
    private final SpeedUnit fromUnit;
    private final double speed;

    @NotNull
    private final UnitType toUnit;

    public SpeedData(double d7, @NotNull SpeedUnit fromUnit, @NotNull UnitType toUnit) {
        Intrinsics.j(fromUnit, "fromUnit");
        Intrinsics.j(toUnit, "toUnit");
        this.speed = d7;
        this.fromUnit = fromUnit;
        this.toUnit = toUnit;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(SpeedData.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.speedlimit.model.SpeedData");
        }
        SpeedData speedData = (SpeedData) other;
        return this.speed == speedData.speed && this.fromUnit == speedData.fromUnit && this.toUnit == speedData.toUnit;
    }

    @NotNull
    public final SpeedUnit getFromUnit() {
        return this.fromUnit;
    }

    public final double getSpeed() {
        return this.speed;
    }

    @NotNull
    public final UnitType getToUnit() {
        return this.toUnit;
    }

    public int hashCode() {
        return (((Double.hashCode(this.speed) * 31) + this.fromUnit.hashCode()) * 31) + this.toUnit.hashCode();
    }

    @NotNull
    public String toString() {
        return "SpeedData(speed=" + this.speed + ", fromUnit=" + this.fromUnit + ", toUnit=" + this.toUnit + ')';
    }
}
