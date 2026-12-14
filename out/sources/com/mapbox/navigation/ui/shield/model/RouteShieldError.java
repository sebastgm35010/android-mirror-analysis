package com.mapbox.navigation.ui.shield.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/ui/shield/model/RouteShieldError;", "", "url", "", "errorMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "getUrl", "equals", "", "other", "hashCode", "", "toString", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteShieldError {

    @NotNull
    private final String errorMessage;

    @NotNull
    private final String url;

    public RouteShieldError(@NotNull String url, @NotNull String errorMessage) {
        Intrinsics.j(url, "url");
        Intrinsics.j(errorMessage, "errorMessage");
        this.url = url;
        this.errorMessage = errorMessage;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteShieldError)) {
            return false;
        }
        RouteShieldError routeShieldError = (RouteShieldError) other;
        return Intrinsics.e(this.url, routeShieldError.url) && Intrinsics.e(this.errorMessage, routeShieldError.errorMessage);
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (this.url.hashCode() * 31) + this.errorMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "RouteShieldError(url='" + this.url + "', errorMessage='" + this.errorMessage + "')";
    }
}
