package com.mapbox.navigation.core.preview;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.core.routealternatives.AlternativeRouteMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B9\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0017\u001a\u00020\tH\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/mapbox/navigation/core/preview/RoutesPreview;", "", "routesList", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "alternativesMetadata", "Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteMetadata;", "originalRoutesList", "primaryRouteIndex", "", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;I)V", "getAlternativesMetadata", "()Ljava/util/List;", "getOriginalRoutesList", "primaryRoute", "getPrimaryRoute", "()Lcom/mapbox/navigation/base/route/NavigationRoute;", "getPrimaryRouteIndex", "()I", "getRoutesList", "equals", "", "other", "hashCode", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class RoutesPreview {

    @NotNull
    private final List<AlternativeRouteMetadata> alternativesMetadata;

    @NotNull
    private final List<NavigationRoute> originalRoutesList;

    @NotNull
    private final NavigationRoute primaryRoute;
    private final int primaryRouteIndex;

    @NotNull
    private final List<NavigationRoute> routesList;

    public RoutesPreview(@NotNull List<NavigationRoute> routesList, @NotNull List<AlternativeRouteMetadata> alternativesMetadata, @NotNull List<NavigationRoute> originalRoutesList, int i7) {
        Intrinsics.j(routesList, "routesList");
        Intrinsics.j(alternativesMetadata, "alternativesMetadata");
        Intrinsics.j(originalRoutesList, "originalRoutesList");
        this.routesList = routesList;
        this.alternativesMetadata = alternativesMetadata;
        this.originalRoutesList = originalRoutesList;
        this.primaryRouteIndex = i7;
        this.primaryRoute = originalRoutesList.get(i7);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RoutesPreview.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.preview.RoutesPreview");
        }
        RoutesPreview routesPreview = (RoutesPreview) other;
        return Intrinsics.e(this.routesList, routesPreview.routesList) && Intrinsics.e(this.alternativesMetadata, routesPreview.alternativesMetadata) && Intrinsics.e(this.originalRoutesList, routesPreview.originalRoutesList) && this.primaryRouteIndex == routesPreview.primaryRouteIndex;
    }

    @NotNull
    public final List<AlternativeRouteMetadata> getAlternativesMetadata() {
        return this.alternativesMetadata;
    }

    @NotNull
    public final List<NavigationRoute> getOriginalRoutesList() {
        return this.originalRoutesList;
    }

    @NotNull
    public final NavigationRoute getPrimaryRoute() {
        return this.primaryRoute;
    }

    public final int getPrimaryRouteIndex() {
        return this.primaryRouteIndex;
    }

    @NotNull
    public final List<NavigationRoute> getRoutesList() {
        return this.routesList;
    }

    public int hashCode() {
        return (((((this.routesList.hashCode() * 31) + this.alternativesMetadata.hashCode()) * 31) + this.originalRoutesList.hashCode()) * 31) + Integer.hashCode(this.primaryRouteIndex);
    }

    @NotNull
    public String toString() {
        return "RoutesPreview(routesList=" + this.routesList + ", alternativesMetadata=" + this.alternativesMetadata + ", originalRoutesList=" + this.originalRoutesList + ", primaryRouteIndex=" + this.primaryRouteIndex + ')';
    }
}
