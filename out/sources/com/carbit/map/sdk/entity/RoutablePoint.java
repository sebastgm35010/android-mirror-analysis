package com.carbit.map.sdk.entity;

import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/carbit/map/sdk/entity/RoutablePoint;", "", EasyDriveProp.LAT, "", EasyDriveProp.LIT, "name", "", "(DDLjava/lang/String;)V", "getLatitude", "()D", "getLongitude", "getName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RoutablePoint {
    private final double latitude;
    private final double longitude;

    @NotNull
    private final String name;

    public RoutablePoint(double d7, double d8, @NotNull String name) {
        Intrinsics.j(name, "name");
        this.latitude = d7;
        this.longitude = d8;
        this.name = name;
    }

    public static /* synthetic */ RoutablePoint copy$default(RoutablePoint routablePoint, double d7, double d8, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            d7 = routablePoint.latitude;
        }
        double d9 = d7;
        if ((i7 & 2) != 0) {
            d8 = routablePoint.longitude;
        }
        double d10 = d8;
        if ((i7 & 4) != 0) {
            str = routablePoint.name;
        }
        return routablePoint.copy(d9, d10, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final RoutablePoint copy(double latitude, double longitude, @NotNull String name) {
        Intrinsics.j(name, "name");
        return new RoutablePoint(latitude, longitude, name);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoutablePoint)) {
            return false;
        }
        RoutablePoint routablePoint = (RoutablePoint) other;
        return Intrinsics.e(Double.valueOf(this.latitude), Double.valueOf(routablePoint.latitude)) && Intrinsics.e(Double.valueOf(this.longitude), Double.valueOf(routablePoint.longitude)) && Intrinsics.e(this.name, routablePoint.name);
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((Double.hashCode(this.latitude) * 31) + Double.hashCode(this.longitude)) * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "RoutablePoint(latitude=" + this.latitude + ", longitude=" + this.longitude + ", name=" + this.name + ')';
    }
}
