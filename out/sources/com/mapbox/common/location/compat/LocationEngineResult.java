package com.mapbox.common.location.compat;

import android.location.Location;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0005¨\u0006\u0014"}, d2 = {"Lcom/mapbox/common/location/compat/LocationEngineResult;", "", com.umeng.analytics.pro.f.B, "", "Landroid/location/Location;", "(Ljava/util/List;)V", "lastLocation", "getLastLocation", "()Landroid/location/Location;", "getLocations", "()Ljava/util/List;", "setLocations", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LocationEngineResult {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private List<? extends Location> locations;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u001a\u0010\u0003\u001a\u00020\u00042\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\bH\u0007¨\u0006\t"}, d2 = {"Lcom/mapbox/common/location/compat/LocationEngineResult$Companion;", "", "()V", "create", "Lcom/mapbox/common/location/compat/LocationEngineResult;", EasyDriveProp.LOC, "Landroid/location/Location;", com.umeng.analytics.pro.f.B, "", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final LocationEngineResult create(@Nullable Location location) {
            return new LocationEngineResult(location != null ? kotlin.collections.e.e(location) : kotlin.collections.f.k());
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final LocationEngineResult create(@Nullable List<? extends Location> locations) {
            List listD0 = locations == null ? null : CollectionsKt___CollectionsKt.d0(locations);
            if (listD0 == null) {
                listD0 = kotlin.collections.f.k();
            }
            return new LocationEngineResult(listD0);
        }
    }

    public LocationEngineResult(@Nullable List<? extends Location> list) {
        this.locations = list;
    }

    @JvmStatic
    @NotNull
    public static final LocationEngineResult create(@Nullable Location location) {
        return INSTANCE.create(location);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(LocationEngineResult.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.common.location.compat.LocationEngineResult");
        }
        LocationEngineResult locationEngineResult = (LocationEngineResult) other;
        return Intrinsics.e(this.locations, locationEngineResult.locations) && Intrinsics.e(getLastLocation(), locationEngineResult.getLastLocation());
    }

    @Nullable
    public final Location getLastLocation() {
        List<? extends Location> list = this.locations;
        if (list == null) {
            return null;
        }
        return (Location) CollectionsKt___CollectionsKt.t0(list);
    }

    @Nullable
    public final List<Location> getLocations() {
        return this.locations;
    }

    public int hashCode() {
        List<? extends Location> list = this.locations;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Location lastLocation = getLastLocation();
        return iHashCode + (lastLocation != null ? lastLocation.hashCode() : 0);
    }

    public final void setLocations(@Nullable List<? extends Location> list) {
        this.locations = list;
    }

    @NotNull
    public String toString() {
        return "LocationEngineResult(locations=" + this.locations + ", lastLocation=" + getLastLocation() + ')';
    }

    @JvmStatic
    @NotNull
    public static final LocationEngineResult create(@Nullable List<? extends Location> list) {
        return INSTANCE.create(list);
    }
}
