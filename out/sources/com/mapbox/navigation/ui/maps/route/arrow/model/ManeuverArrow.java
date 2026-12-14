package com.mapbox.navigation.ui.maps.route.arrow.model;

import com.mapbox.geojson.Point;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/arrow/model/ManeuverArrow;", "", "points", "", "Lcom/mapbox/geojson/Point;", "(Ljava/util/List;)V", "getPoints", "()Ljava/util/List;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ManeuverArrow {

    @NotNull
    private final List<Point> points;

    public ManeuverArrow(@NotNull List<Point> points) {
        Intrinsics.j(points, "points");
        this.points = points;
    }

    @NotNull
    public final List<Point> getPoints() {
        return this.points;
    }
}
