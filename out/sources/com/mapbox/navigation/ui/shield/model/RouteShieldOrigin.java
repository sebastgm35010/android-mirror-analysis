package com.mapbox.navigation.ui.shield.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/shield/model/RouteShieldOrigin;", "", "isFallback", "", "originalUrl", "", "originalErrorMessage", "(ZLjava/lang/String;Ljava/lang/String;)V", "()Z", "getOriginalErrorMessage", "()Ljava/lang/String;", "getOriginalUrl", "equals", "other", "hashCode", "", "toString", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteShieldOrigin {
    private final boolean isFallback;

    @NotNull
    private final String originalErrorMessage;

    @NotNull
    private final String originalUrl;

    public RouteShieldOrigin(boolean z6, @NotNull String originalUrl, @NotNull String originalErrorMessage) {
        Intrinsics.j(originalUrl, "originalUrl");
        Intrinsics.j(originalErrorMessage, "originalErrorMessage");
        this.isFallback = z6;
        this.originalUrl = originalUrl;
        this.originalErrorMessage = originalErrorMessage;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteShieldOrigin)) {
            return false;
        }
        RouteShieldOrigin routeShieldOrigin = (RouteShieldOrigin) other;
        return this.isFallback == routeShieldOrigin.isFallback && Intrinsics.e(this.originalUrl, routeShieldOrigin.originalUrl) && Intrinsics.e(this.originalErrorMessage, routeShieldOrigin.originalErrorMessage);
    }

    @NotNull
    public final String getOriginalErrorMessage() {
        return this.originalErrorMessage;
    }

    @NotNull
    public final String getOriginalUrl() {
        return this.originalUrl;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isFallback) * 31) + this.originalUrl.hashCode()) * 31) + this.originalErrorMessage.hashCode();
    }

    /* JADX INFO: renamed from: isFallback, reason: from getter */
    public final boolean getIsFallback() {
        return this.isFallback;
    }

    @NotNull
    public String toString() {
        return "RouteShieldOrigin(isFallback=" + this.isFallback + ", originalUrl='" + this.originalUrl + "', originalErrorMessage='" + this.originalErrorMessage + "')";
    }
}
