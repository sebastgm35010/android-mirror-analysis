package com.mapbox.navigation.base.trip.model.roadobject.location;

import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.mapbox.geojson.Geometry;
import com.mapbox.navigation.base.trip.model.eh.EHorizonGraphPath;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/location/PolylineLocation;", "Lcom/mapbox/navigation/base/trip/model/roadobject/location/RoadObjectLocation;", FileDownloadModel.PATH, "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPath;", "shape", "Lcom/mapbox/geojson/Geometry;", "(Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPath;Lcom/mapbox/geojson/Geometry;)V", "getPath", "()Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPath;", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PolylineLocation extends RoadObjectLocation {

    @NotNull
    private final EHorizonGraphPath path;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PolylineLocation(@NotNull EHorizonGraphPath path, @NotNull Geometry shape) {
        super(5, shape);
        Intrinsics.j(path, "path");
        Intrinsics.j(shape, "shape");
        this.path = path;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.location.RoadObjectLocation
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(PolylineLocation.class, other == null ? null : other.getClass()) || !super.equals(other)) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.path, ((PolylineLocation) other).path);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.location.PolylineLocation");
    }

    @NotNull
    public final EHorizonGraphPath getPath() {
        return this.path;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.location.RoadObjectLocation
    public int hashCode() {
        return (super.hashCode() * 31) + this.path.hashCode();
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.location.RoadObjectLocation
    @NotNull
    public String toString() {
        return "PolylineLocation(path=" + this.path + "), " + super.toString();
    }
}
