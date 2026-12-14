package com.mapbox.navigation.base.route;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B7\b\u0000\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0017\u001a\u00020\tH\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/mapbox/navigation/base/route/NavigationRouterRefreshError;", "", CrashHianalyticsData.MESSAGE, "", "throwable", "", "routerFailure", "Lcom/mapbox/navigation/base/route/RouterFailure;", "refreshTtl", "", "(Ljava/lang/String;Ljava/lang/Throwable;Lcom/mapbox/navigation/base/route/RouterFailure;Ljava/lang/Integer;)V", "getMessage", "()Ljava/lang/String;", "getRefreshTtl", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRouterFailure", "()Lcom/mapbox/navigation/base/route/RouterFailure;", "getThrowable", "()Ljava/lang/Throwable;", "equals", "", "other", "hashCode", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationRouterRefreshError {

    @Nullable
    private final String message;

    @Nullable
    private final Integer refreshTtl;

    @Nullable
    private final RouterFailure routerFailure;

    @Nullable
    private final Throwable throwable;

    public NavigationRouterRefreshError() {
        this(null, null, null, null, 15, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(NavigationRouterRefreshError.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.route.NavigationRouterRefreshError");
        }
        NavigationRouterRefreshError navigationRouterRefreshError = (NavigationRouterRefreshError) other;
        return Intrinsics.e(this.message, navigationRouterRefreshError.message) && Intrinsics.e(this.throwable, navigationRouterRefreshError.throwable) && Intrinsics.e(this.routerFailure, navigationRouterRefreshError.routerFailure) && Intrinsics.e(this.refreshTtl, navigationRouterRefreshError.refreshTtl);
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final Integer getRefreshTtl() {
        return this.refreshTtl;
    }

    @Nullable
    public final RouterFailure getRouterFailure() {
        return this.routerFailure;
    }

    @Nullable
    public final Throwable getThrowable() {
        return this.throwable;
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Throwable th = this.throwable;
        int iHashCode2 = (iHashCode + (th != null ? th.hashCode() : 0)) * 31;
        RouterFailure routerFailure = this.routerFailure;
        int iHashCode3 = (iHashCode2 + (routerFailure != null ? routerFailure.hashCode() : 0)) * 31;
        Integer num = this.refreshTtl;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NavigationRouterRefreshError(message=" + ((Object) this.message) + ", throwable=" + this.throwable + ", routerFailure=" + this.routerFailure + ", refreshTtl=" + this.refreshTtl + ')';
    }

    public NavigationRouterRefreshError(@Nullable String str, @Nullable Throwable th, @Nullable RouterFailure routerFailure, @Nullable Integer num) {
        this.message = str;
        this.throwable = th;
        this.routerFailure = routerFailure;
        this.refreshTtl = num;
    }

    public /* synthetic */ NavigationRouterRefreshError(String str, Throwable th, RouterFailure routerFailure, Integer num, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : str, (i7 & 2) != 0 ? null : th, (i7 & 4) != 0 ? null : routerFailure, (i7 & 8) != 0 ? null : num);
    }
}
