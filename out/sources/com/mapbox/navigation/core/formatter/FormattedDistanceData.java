package com.mapbox.navigation.core.formatter;

import com.mapbox.navigation.base.formatter.UnitType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/mapbox/navigation/core/formatter/FormattedDistanceData;", "", "distance", "", "distanceAsString", "", "distanceSuffix", "unitType", "Lcom/mapbox/navigation/base/formatter/UnitType;", "(DLjava/lang/String;Ljava/lang/String;Lcom/mapbox/navigation/base/formatter/UnitType;)V", "getDistance", "()D", "getDistanceAsString", "()Ljava/lang/String;", "getDistanceSuffix", "getUnitType", "()Lcom/mapbox/navigation/base/formatter/UnitType;", "equals", "", "other", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FormattedDistanceData {
    private final double distance;

    @NotNull
    private final String distanceAsString;

    @NotNull
    private final String distanceSuffix;

    @NotNull
    private final UnitType unitType;

    public FormattedDistanceData(double d7, @NotNull String distanceAsString, @NotNull String distanceSuffix, @NotNull UnitType unitType) {
        Intrinsics.j(distanceAsString, "distanceAsString");
        Intrinsics.j(distanceSuffix, "distanceSuffix");
        Intrinsics.j(unitType, "unitType");
        this.distance = d7;
        this.distanceAsString = distanceAsString;
        this.distanceSuffix = distanceSuffix;
        this.unitType = unitType;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(FormattedDistanceData.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.formatter.FormattedDistanceData");
        }
        FormattedDistanceData formattedDistanceData = (FormattedDistanceData) other;
        return this.distance == formattedDistanceData.distance && Intrinsics.e(this.distanceAsString, formattedDistanceData.distanceAsString) && Intrinsics.e(this.distanceSuffix, formattedDistanceData.distanceSuffix) && this.unitType == formattedDistanceData.unitType;
    }

    public final double getDistance() {
        return this.distance;
    }

    @NotNull
    public final String getDistanceAsString() {
        return this.distanceAsString;
    }

    @NotNull
    public final String getDistanceSuffix() {
        return this.distanceSuffix;
    }

    @NotNull
    public final UnitType getUnitType() {
        return this.unitType;
    }

    public int hashCode() {
        return (((((Double.hashCode(this.distance) * 31) + this.distanceAsString.hashCode()) * 31) + this.distanceSuffix.hashCode()) * 31) + this.unitType.hashCode();
    }

    @NotNull
    public String toString() {
        return "FormattedDistanceData(distance=" + this.distance + ", distanceAsString=" + this.distanceAsString + ", distanceSuffix=" + this.distanceSuffix + ", unitType=" + this.unitType + ')';
    }
}
