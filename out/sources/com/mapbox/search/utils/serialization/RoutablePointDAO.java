package com.mapbox.search.utils.serialization;

import com.google.gson.annotations.SerializedName;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import com.mapbox.search.common.RoutablePoint;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.SDKConfigParams;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\b\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\b\u0010\u0012\u001a\u00020\u0002H\u0016J\u0013\u0010\u0013\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/mapbox/search/utils/serialization/RoutablePointDAO;", "Lcom/mapbox/search/utils/serialization/DataAccessObject;", "Lcom/mapbox/search/common/RoutablePoint;", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "name", "", "(Lcom/mapbox/geojson/Point;Ljava/lang/String;)V", SDKConfigParams.KEY_IS_VALID, "", "()Z", "getName", "()Ljava/lang/String;", "getPoint", "()Lcom/mapbox/geojson/Point;", "component1", "component2", "copy", "createData", "equals", "other", "", "hashCode", "", "toString", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RoutablePointDAO implements DataAccessObject<RoutablePoint> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("name")
    @Nullable
    private final String name;

    @SerializedName(TilequeryCriteria.TILEQUERY_GEOMETRY_POINT)
    @Nullable
    private final Point point;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/utils/serialization/RoutablePointDAO$Companion;", "", "()V", "create", "Lcom/mapbox/search/utils/serialization/RoutablePointDAO;", "routablePoint", "Lcom/mapbox/search/common/RoutablePoint;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final RoutablePointDAO create(@Nullable RoutablePoint routablePoint) {
            if (routablePoint == null) {
                return null;
            }
            return new RoutablePointDAO(routablePoint.getPoint(), routablePoint.getName());
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RoutablePointDAO() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ RoutablePointDAO copy$default(RoutablePointDAO routablePointDAO, Point point, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            point = routablePointDAO.point;
        }
        if ((i7 & 2) != 0) {
            str = routablePointDAO.name;
        }
        return routablePointDAO.copy(point, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Point getPoint() {
        return this.point;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final RoutablePointDAO copy(@Nullable Point point, @Nullable String name) {
        return new RoutablePointDAO(point, name);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoutablePointDAO)) {
            return false;
        }
        RoutablePointDAO routablePointDAO = (RoutablePointDAO) other;
        return Intrinsics.e(this.point, routablePointDAO.point) && Intrinsics.e(this.name, routablePointDAO.name);
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Point getPoint() {
        return this.point;
    }

    public int hashCode() {
        Point point = this.point;
        int iHashCode = (point == null ? 0 : point.hashCode()) * 31;
        String str = this.name;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // com.mapbox.search.utils.serialization.DataAccessObject
    public boolean isValid() {
        return (this.point == null || this.name == null) ? false : true;
    }

    @NotNull
    public String toString() {
        return "RoutablePointDAO(point=" + this.point + ", name=" + ((Object) this.name) + ')';
    }

    public RoutablePointDAO(@Nullable Point point, @Nullable String str) {
        this.point = point;
        this.name = str;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mapbox.search.utils.serialization.DataAccessObject
    @NotNull
    public RoutablePoint createData() {
        Point point = this.point;
        Intrinsics.g(point);
        String str = this.name;
        Intrinsics.g(str);
        return new RoutablePoint(point, str);
    }

    public /* synthetic */ RoutablePointDAO(Point point, String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : point, (i7 & 2) != 0 ? null : str);
    }
}
