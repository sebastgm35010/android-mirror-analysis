package com.mapbox.navigation.ui.maps.route.line.api;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B?\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\bJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/api/RoutesRenderedResult;", "", "successfullyRenderedRouteIds", "", "", "renderingCancelledRouteIds", "successfullyClearedRouteIds", "clearingCancelledRouteIds", "(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)V", "getClearingCancelledRouteIds", "()Ljava/util/Set;", "getRenderingCancelledRouteIds", "getSuccessfullyClearedRouteIds", "getSuccessfullyRenderedRouteIds", "equals", "", "other", "hashCode", "", "toString", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class RoutesRenderedResult {

    @NotNull
    private final Set<String> clearingCancelledRouteIds;

    @NotNull
    private final Set<String> renderingCancelledRouteIds;

    @NotNull
    private final Set<String> successfullyClearedRouteIds;

    /* JADX INFO: renamed from: successfullyRenderedRouteIds, reason: from kotlin metadata and from toString */
    @NotNull
    private final Set<String> successfullyRouteIds;

    public RoutesRenderedResult(@NotNull Set<String> successfullyRenderedRouteIds, @NotNull Set<String> renderingCancelledRouteIds, @NotNull Set<String> successfullyClearedRouteIds, @NotNull Set<String> clearingCancelledRouteIds) {
        Intrinsics.j(successfullyRenderedRouteIds, "successfullyRenderedRouteIds");
        Intrinsics.j(renderingCancelledRouteIds, "renderingCancelledRouteIds");
        Intrinsics.j(successfullyClearedRouteIds, "successfullyClearedRouteIds");
        Intrinsics.j(clearingCancelledRouteIds, "clearingCancelledRouteIds");
        this.successfullyRouteIds = successfullyRenderedRouteIds;
        this.renderingCancelledRouteIds = renderingCancelledRouteIds;
        this.successfullyClearedRouteIds = successfullyClearedRouteIds;
        this.clearingCancelledRouteIds = clearingCancelledRouteIds;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RoutesRenderedResult.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.route.line.api.RoutesRenderedResult");
        }
        RoutesRenderedResult routesRenderedResult = (RoutesRenderedResult) other;
        return Intrinsics.e(this.successfullyRouteIds, routesRenderedResult.successfullyRouteIds) && Intrinsics.e(this.renderingCancelledRouteIds, routesRenderedResult.renderingCancelledRouteIds) && Intrinsics.e(this.successfullyClearedRouteIds, routesRenderedResult.successfullyClearedRouteIds) && Intrinsics.e(this.clearingCancelledRouteIds, routesRenderedResult.clearingCancelledRouteIds);
    }

    @NotNull
    public final Set<String> getClearingCancelledRouteIds() {
        return this.clearingCancelledRouteIds;
    }

    @NotNull
    public final Set<String> getRenderingCancelledRouteIds() {
        return this.renderingCancelledRouteIds;
    }

    @NotNull
    public final Set<String> getSuccessfullyClearedRouteIds() {
        return this.successfullyClearedRouteIds;
    }

    @NotNull
    public final Set<String> getSuccessfullyRenderedRouteIds() {
        return this.successfullyRouteIds;
    }

    public int hashCode() {
        return (((((this.successfullyRouteIds.hashCode() * 31) + this.renderingCancelledRouteIds.hashCode()) * 31) + this.successfullyClearedRouteIds.hashCode()) * 31) + this.clearingCancelledRouteIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "RoutesRenderedResult(successfullyRouteIds=" + this.successfullyRouteIds + ", renderingCancelledRouteIds=" + this.renderingCancelledRouteIds + ", successfullyClearedRouteIds=" + this.successfullyClearedRouteIds + ", clearingCancelledRouteIds=" + this.clearingCancelledRouteIds + ')';
    }
}
