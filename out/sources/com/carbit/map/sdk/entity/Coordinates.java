package com.carbit.map.sdk.entity;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/carbit/map/sdk/entity/Coordinates;", "", EasyDriveProp.LAT, "", EasyDriveProp.LIT, "routable_points", "", "Lcom/carbit/map/sdk/entity/RoutablePoint;", "(DDLjava/util/List;)V", "getLatitude", "()D", "getLongitude", "getRoutable_points", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class Coordinates {
    private final double latitude;
    private final double longitude;

    @NotNull
    private final List<RoutablePoint> routable_points;

    public Coordinates(double d7, double d8, @NotNull List<RoutablePoint> routable_points) {
        Intrinsics.j(routable_points, "routable_points");
        this.latitude = d7;
        this.longitude = d8;
        this.routable_points = routable_points;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Coordinates copy$default(Coordinates coordinates, double d7, double d8, List list, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            d7 = coordinates.latitude;
        }
        double d9 = d7;
        if ((i7 & 2) != 0) {
            d8 = coordinates.longitude;
        }
        double d10 = d8;
        if ((i7 & 4) != 0) {
            list = coordinates.routable_points;
        }
        return coordinates.copy(d9, d10, list);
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
    public final List<RoutablePoint> component3() {
        return this.routable_points;
    }

    @NotNull
    public final Coordinates copy(double latitude, double longitude, @NotNull List<RoutablePoint> routable_points) {
        Intrinsics.j(routable_points, "routable_points");
        return new Coordinates(latitude, longitude, routable_points);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Coordinates)) {
            return false;
        }
        Coordinates coordinates = (Coordinates) other;
        return Intrinsics.e(Double.valueOf(this.latitude), Double.valueOf(coordinates.latitude)) && Intrinsics.e(Double.valueOf(this.longitude), Double.valueOf(coordinates.longitude)) && Intrinsics.e(this.routable_points, coordinates.routable_points);
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    @NotNull
    public final List<RoutablePoint> getRoutable_points() {
        return this.routable_points;
    }

    public int hashCode() {
        return (((Double.hashCode(this.latitude) * 31) + Double.hashCode(this.longitude)) * 31) + this.routable_points.hashCode();
    }

    @NotNull
    public String toString() {
        return "Coordinates(latitude=" + this.latitude + ", longitude=" + this.longitude + ", routable_points=" + this.routable_points + ')';
    }
}
