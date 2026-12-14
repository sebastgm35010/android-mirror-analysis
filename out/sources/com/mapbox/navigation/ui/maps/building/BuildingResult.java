package com.mapbox.navigation.ui.maps.building;

import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.bindgen.Expected;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.ui.maps.building.model.BuildingError;
import com.mapbox.navigation.ui.maps.building.model.BuildingValue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/maps/building/BuildingResult;", "", "()V", "GetDestination", "QueriedBuildings", "Lcom/mapbox/navigation/ui/maps/building/BuildingResult$QueriedBuildings;", "Lcom/mapbox/navigation/ui/maps/building/BuildingResult$GetDestination;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class BuildingResult {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/maps/building/BuildingResult$GetDestination;", "Lcom/mapbox/navigation/ui/maps/building/BuildingResult;", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "(Lcom/mapbox/geojson/Point;)V", "getPoint", "()Lcom/mapbox/geojson/Point;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class GetDestination extends BuildingResult {

        @Nullable
        private final Point point;

        public GetDestination(@Nullable Point point) {
            super(null);
            this.point = point;
        }

        public static /* synthetic */ GetDestination copy$default(GetDestination getDestination, Point point, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                point = getDestination.point;
            }
            return getDestination.copy(point);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Point getPoint() {
            return this.point;
        }

        @NotNull
        public final GetDestination copy(@Nullable Point point) {
            return new GetDestination(point);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetDestination) && Intrinsics.e(this.point, ((GetDestination) other).point);
        }

        @Nullable
        public final Point getPoint() {
            return this.point;
        }

        public int hashCode() {
            Point point = this.point;
            if (point == null) {
                return 0;
            }
            return point.hashCode();
        }

        @NotNull
        public String toString() {
            return "GetDestination(point=" + this.point + ')';
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/ui/maps/building/BuildingResult$QueriedBuildings;", "Lcom/mapbox/navigation/ui/maps/building/BuildingResult;", "queriedBuildings", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/maps/building/model/BuildingError;", "Lcom/mapbox/navigation/ui/maps/building/model/BuildingValue;", "(Lcom/mapbox/bindgen/Expected;)V", "getQueriedBuildings", "()Lcom/mapbox/bindgen/Expected;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class QueriedBuildings extends BuildingResult {

        @NotNull
        private final Expected<BuildingError, BuildingValue> queriedBuildings;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QueriedBuildings(@NotNull Expected<BuildingError, BuildingValue> queriedBuildings) {
            super(null);
            Intrinsics.j(queriedBuildings, "queriedBuildings");
            this.queriedBuildings = queriedBuildings;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QueriedBuildings copy$default(QueriedBuildings queriedBuildings, Expected expected, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                expected = queriedBuildings.queriedBuildings;
            }
            return queriedBuildings.copy(expected);
        }

        @NotNull
        public final Expected<BuildingError, BuildingValue> component1() {
            return this.queriedBuildings;
        }

        @NotNull
        public final QueriedBuildings copy(@NotNull Expected<BuildingError, BuildingValue> queriedBuildings) {
            Intrinsics.j(queriedBuildings, "queriedBuildings");
            return new QueriedBuildings(queriedBuildings);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof QueriedBuildings) && Intrinsics.e(this.queriedBuildings, ((QueriedBuildings) other).queriedBuildings);
        }

        @NotNull
        public final Expected<BuildingError, BuildingValue> getQueriedBuildings() {
            return this.queriedBuildings;
        }

        public int hashCode() {
            return this.queriedBuildings.hashCode();
        }

        @NotNull
        public String toString() {
            return "QueriedBuildings(queriedBuildings=" + this.queriedBuildings + ')';
        }
    }

    public /* synthetic */ BuildingResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private BuildingResult() {
    }
}
