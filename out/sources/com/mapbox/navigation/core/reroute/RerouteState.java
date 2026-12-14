package com.mapbox.navigation.core.reroute;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.mapbox.navigation.base.route.RouterExKt;
import com.mapbox.navigation.base.route.RouterFailure;
import com.mapbox.navigation.base.route.RouterOrigin;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/core/reroute/RerouteState;", "", "()V", "Failed", "FetchingRoute", "Idle", "Interrupted", "RouteFetched", "Lcom/mapbox/navigation/core/reroute/RerouteState$Idle;", "Lcom/mapbox/navigation/core/reroute/RerouteState$Interrupted;", "Lcom/mapbox/navigation/core/reroute/RerouteState$Failed;", "Lcom/mapbox/navigation/core/reroute/RerouteState$FetchingRoute;", "Lcom/mapbox/navigation/core/reroute/RerouteState$RouteFetched;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class RerouteState {

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\n\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/mapbox/navigation/core/reroute/RerouteState$Failed;", "Lcom/mapbox/navigation/core/reroute/RerouteState;", CrashHianalyticsData.MESSAGE, "", "throwable", "", "reasons", "", "Lcom/mapbox/navigation/base/route/RouterFailure;", "(Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/List;)V", "isRetryable", "", "()Z", "getMessage", "()Ljava/lang/String;", "getReasons", "()Ljava/util/List;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class Failed extends RerouteState {

        @NotNull
        private final String message;

        @Nullable
        private final List<RouterFailure> reasons;

        @Nullable
        private final Throwable throwable;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Failed(@NotNull String message) {
            this(message, null, null, 6, null);
            Intrinsics.j(message, "message");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Failed copy$default(Failed failed, String str, Throwable th, List list, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = failed.message;
            }
            if ((i7 & 2) != 0) {
                th = failed.throwable;
            }
            if ((i7 & 4) != 0) {
                list = failed.reasons;
            }
            return failed.copy(str, th, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        @Nullable
        public final List<RouterFailure> component3() {
            return this.reasons;
        }

        @NotNull
        public final Failed copy(@NotNull String message, @Nullable Throwable throwable, @Nullable List<RouterFailure> reasons) {
            Intrinsics.j(message, "message");
            return new Failed(message, throwable, reasons);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return Intrinsics.e(this.message, failed.message) && Intrinsics.e(this.throwable, failed.throwable) && Intrinsics.e(this.reasons, failed.reasons);
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final List<RouterFailure> getReasons() {
            return this.reasons;
        }

        @Nullable
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            int iHashCode = this.message.hashCode() * 31;
            Throwable th = this.throwable;
            int iHashCode2 = (iHashCode + (th == null ? 0 : th.hashCode())) * 31;
            List<RouterFailure> list = this.reasons;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        public final boolean isRetryable() {
            return RouterExKt.isRetryable(this.reasons);
        }

        @NotNull
        public String toString() {
            return "Failed(message=" + this.message + ", throwable=" + this.throwable + ", reasons=" + this.reasons + ')';
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Failed(@NotNull String message, @Nullable Throwable th) {
            this(message, th, null, 4, null);
            Intrinsics.j(message, "message");
        }

        public /* synthetic */ Failed(String str, Throwable th, List list, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i7 & 2) != 0 ? null : th, (i7 & 4) != 0 ? null : list);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Failed(@NotNull String message, @Nullable Throwable th, @Nullable List<RouterFailure> list) {
            super(null);
            Intrinsics.j(message, "message");
            this.message = message;
            this.throwable = th;
            this.reasons = list;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/core/reroute/RerouteState$FetchingRoute;", "Lcom/mapbox/navigation/core/reroute/RerouteState;", "()V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class FetchingRoute extends RerouteState {

        @NotNull
        public static final FetchingRoute INSTANCE = new FetchingRoute();

        private FetchingRoute() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/core/reroute/RerouteState$Idle;", "Lcom/mapbox/navigation/core/reroute/RerouteState;", "()V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Idle extends RerouteState {

        @NotNull
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/core/reroute/RerouteState$Interrupted;", "Lcom/mapbox/navigation/core/reroute/RerouteState;", "()V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Interrupted extends RerouteState {

        @NotNull
        public static final Interrupted INSTANCE = new Interrupted();

        private Interrupted() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/core/reroute/RerouteState$RouteFetched;", "Lcom/mapbox/navigation/core/reroute/RerouteState;", "routerOrigin", "Lcom/mapbox/navigation/base/route/RouterOrigin;", "(Lcom/mapbox/navigation/base/route/RouterOrigin;)V", "getRouterOrigin", "()Lcom/mapbox/navigation/base/route/RouterOrigin;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class RouteFetched extends RerouteState {

        @NotNull
        private final RouterOrigin routerOrigin;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RouteFetched(@NotNull RouterOrigin routerOrigin) {
            super(null);
            Intrinsics.j(routerOrigin, "routerOrigin");
            this.routerOrigin = routerOrigin;
        }

        public static /* synthetic */ RouteFetched copy$default(RouteFetched routeFetched, RouterOrigin routerOrigin, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                routerOrigin = routeFetched.routerOrigin;
            }
            return routeFetched.copy(routerOrigin);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RouterOrigin getRouterOrigin() {
            return this.routerOrigin;
        }

        @NotNull
        public final RouteFetched copy(@NotNull RouterOrigin routerOrigin) {
            Intrinsics.j(routerOrigin, "routerOrigin");
            return new RouteFetched(routerOrigin);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RouteFetched) && Intrinsics.e(this.routerOrigin, ((RouteFetched) other).routerOrigin);
        }

        @NotNull
        public final RouterOrigin getRouterOrigin() {
            return this.routerOrigin;
        }

        public int hashCode() {
            return this.routerOrigin.hashCode();
        }

        @NotNull
        public String toString() {
            return "RouteFetched(routerOrigin=" + this.routerOrigin + ')';
        }
    }

    public /* synthetic */ RerouteState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private RerouteState() {
    }
}
