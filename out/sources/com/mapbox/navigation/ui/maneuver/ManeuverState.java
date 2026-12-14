package com.mapbox.navigation.ui.maneuver;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.navigation.ui.maneuver.model.LegIndexToManeuvers;
import com.mapbox.navigation.ui.maneuver.model.RoadShield;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012$\b\u0002\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J%\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bHÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JK\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032$\b\u0002\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR-\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/ManeuverState;", "", PlaceTypes.ROUTE, "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "roadShields", "Ljava/util/HashMap;", "", "Lcom/mapbox/navigation/ui/maneuver/model/RoadShield;", "Lkotlin/collections/HashMap;", "allManeuvers", "", "Lcom/mapbox/navigation/ui/maneuver/model/LegIndexToManeuvers;", "(Lcom/mapbox/api/directions/v5/models/DirectionsRoute;Ljava/util/HashMap;Ljava/util/List;)V", "getAllManeuvers", "()Ljava/util/List;", "getRoadShields", "()Ljava/util/HashMap;", "getRoute", "()Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "setRoute", "(Lcom/mapbox/api/directions/v5/models/DirectionsRoute;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ManeuverState {

    @NotNull
    private final List<LegIndexToManeuvers> allManeuvers;

    @NotNull
    private final HashMap<String, RoadShield> roadShields;

    @Nullable
    private DirectionsRoute route;

    public ManeuverState() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ManeuverState copy$default(ManeuverState maneuverState, DirectionsRoute directionsRoute, HashMap map, List list, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            directionsRoute = maneuverState.route;
        }
        if ((i7 & 2) != 0) {
            map = maneuverState.roadShields;
        }
        if ((i7 & 4) != 0) {
            list = maneuverState.allManeuvers;
        }
        return maneuverState.copy(directionsRoute, map, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DirectionsRoute getRoute() {
        return this.route;
    }

    @NotNull
    public final HashMap<String, RoadShield> component2() {
        return this.roadShields;
    }

    @NotNull
    public final List<LegIndexToManeuvers> component3() {
        return this.allManeuvers;
    }

    @NotNull
    public final ManeuverState copy(@Nullable DirectionsRoute route, @NotNull HashMap<String, RoadShield> roadShields, @NotNull List<LegIndexToManeuvers> allManeuvers) {
        Intrinsics.j(roadShields, "roadShields");
        Intrinsics.j(allManeuvers, "allManeuvers");
        return new ManeuverState(route, roadShields, allManeuvers);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManeuverState)) {
            return false;
        }
        ManeuverState maneuverState = (ManeuverState) other;
        return Intrinsics.e(this.route, maneuverState.route) && Intrinsics.e(this.roadShields, maneuverState.roadShields) && Intrinsics.e(this.allManeuvers, maneuverState.allManeuvers);
    }

    @NotNull
    public final List<LegIndexToManeuvers> getAllManeuvers() {
        return this.allManeuvers;
    }

    @NotNull
    public final HashMap<String, RoadShield> getRoadShields() {
        return this.roadShields;
    }

    @Nullable
    public final DirectionsRoute getRoute() {
        return this.route;
    }

    public int hashCode() {
        DirectionsRoute directionsRoute = this.route;
        return ((((directionsRoute == null ? 0 : directionsRoute.hashCode()) * 31) + this.roadShields.hashCode()) * 31) + this.allManeuvers.hashCode();
    }

    public final void setRoute(@Nullable DirectionsRoute directionsRoute) {
        this.route = directionsRoute;
    }

    @NotNull
    public String toString() {
        return "ManeuverState(route=" + this.route + ", roadShields=" + this.roadShields + ", allManeuvers=" + this.allManeuvers + ')';
    }

    public ManeuverState(@Nullable DirectionsRoute directionsRoute, @NotNull HashMap<String, RoadShield> roadShields, @NotNull List<LegIndexToManeuvers> allManeuvers) {
        Intrinsics.j(roadShields, "roadShields");
        Intrinsics.j(allManeuvers, "allManeuvers");
        this.route = directionsRoute;
        this.roadShields = roadShields;
        this.allManeuvers = allManeuvers;
    }

    public /* synthetic */ ManeuverState(DirectionsRoute directionsRoute, HashMap map, List list, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : directionsRoute, (i7 & 2) != 0 ? new HashMap() : map, (i7 & 4) != 0 ? new CopyOnWriteArrayList() : list);
    }
}
