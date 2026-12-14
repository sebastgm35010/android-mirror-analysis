package com.mapbox.navigation.ui.shield.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/shield/model/RouteShieldResult;", "", "shield", "Lcom/mapbox/navigation/ui/shield/model/RouteShield;", "origin", "Lcom/mapbox/navigation/ui/shield/model/RouteShieldOrigin;", "(Lcom/mapbox/navigation/ui/shield/model/RouteShield;Lcom/mapbox/navigation/ui/shield/model/RouteShieldOrigin;)V", "getOrigin", "()Lcom/mapbox/navigation/ui/shield/model/RouteShieldOrigin;", "getShield", "()Lcom/mapbox/navigation/ui/shield/model/RouteShield;", "equals", "", "other", "hashCode", "", "toString", "", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteShieldResult {

    @NotNull
    private final RouteShieldOrigin origin;

    @NotNull
    private final RouteShield shield;

    public RouteShieldResult(@NotNull RouteShield shield, @NotNull RouteShieldOrigin origin) {
        Intrinsics.j(shield, "shield");
        Intrinsics.j(origin, "origin");
        this.shield = shield;
        this.origin = origin;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteShieldResult)) {
            return false;
        }
        RouteShieldResult routeShieldResult = (RouteShieldResult) other;
        return Intrinsics.e(this.shield, routeShieldResult.shield) && Intrinsics.e(this.origin, routeShieldResult.origin);
    }

    @NotNull
    public final RouteShieldOrigin getOrigin() {
        return this.origin;
    }

    @NotNull
    public final RouteShield getShield() {
        return this.shield;
    }

    public int hashCode() {
        return (this.shield.hashCode() * 31) + this.origin.hashCode();
    }

    @NotNull
    public String toString() {
        return "RouteShieldResult(shield=" + this.shield + ", origin=" + this.origin + ')';
    }
}
