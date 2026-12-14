package com.mapbox.navigation.core.preview;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/core/preview/RoutesPreviewUpdate;", "", "reason", "", "routesPreview", "Lcom/mapbox/navigation/core/preview/RoutesPreview;", "(Ljava/lang/String;Lcom/mapbox/navigation/core/preview/RoutesPreview;)V", "getReason", "()Ljava/lang/String;", "getRoutesPreview", "()Lcom/mapbox/navigation/core/preview/RoutesPreview;", "equals", "", "other", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class RoutesPreviewUpdate {

    @NotNull
    private final String reason;

    @Nullable
    private final RoutesPreview routesPreview;

    public RoutesPreviewUpdate(@RoutesPreviewExtra.RoutePreviewUpdateReason @NotNull String reason, @Nullable RoutesPreview routesPreview) {
        Intrinsics.j(reason, "reason");
        this.reason = reason;
        this.routesPreview = routesPreview;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RoutesPreviewUpdate.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.preview.RoutesPreviewUpdate");
        }
        RoutesPreviewUpdate routesPreviewUpdate = (RoutesPreviewUpdate) other;
        return Intrinsics.e(this.reason, routesPreviewUpdate.reason) && Intrinsics.e(this.routesPreview, routesPreviewUpdate.routesPreview);
    }

    @NotNull
    public final String getReason() {
        return this.reason;
    }

    @Nullable
    public final RoutesPreview getRoutesPreview() {
        return this.routesPreview;
    }

    public int hashCode() {
        int iHashCode = this.reason.hashCode() * 31;
        RoutesPreview routesPreview = this.routesPreview;
        return iHashCode + (routesPreview != null ? routesPreview.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RoutesPreviewUpdate(reason='" + this.reason + "', routesPreview=" + this.routesPreview + ')';
    }
}
