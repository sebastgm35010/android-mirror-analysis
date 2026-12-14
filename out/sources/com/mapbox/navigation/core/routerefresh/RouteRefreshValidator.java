package com.mapbox.navigation.core.routerefresh;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.navigation.base.route.NavigationRoute;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0006J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\t¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RouteRefreshValidator;", "", "()V", "joinValidationErrorMessages", "", "validations", "", "Lkotlin/Pair;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshValidator$RouteValidationResult;", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "validateRoute", PlaceTypes.ROUTE, "RouteValidationResult", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteRefreshValidator {

    @NotNull
    public static final RouteRefreshValidator INSTANCE = new RouteRefreshValidator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RouteRefreshValidator$RouteValidationResult;", "", "()V", "Invalid", "Valid", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshValidator$RouteValidationResult$Valid;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshValidator$RouteValidationResult$Invalid;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class RouteValidationResult {

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RouteRefreshValidator$RouteValidationResult$Invalid;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshValidator$RouteValidationResult;", "reason", "", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Invalid extends RouteValidationResult {

            @NotNull
            private final String reason;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Invalid(@NotNull String reason) {
                super(null);
                Intrinsics.j(reason, "reason");
                this.reason = reason;
            }

            public static /* synthetic */ Invalid copy$default(Invalid invalid, String str, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    str = invalid.reason;
                }
                return invalid.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            @NotNull
            public final Invalid copy(@NotNull String reason) {
                Intrinsics.j(reason, "reason");
                return new Invalid(reason);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Invalid) && Intrinsics.e(this.reason, ((Invalid) other).reason);
            }

            @NotNull
            public final String getReason() {
                return this.reason;
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            @NotNull
            public String toString() {
                return "Invalid(reason=" + this.reason + ')';
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RouteRefreshValidator$RouteValidationResult$Valid;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshValidator$RouteValidationResult;", "()V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Valid extends RouteValidationResult {

            @NotNull
            public static final Valid INSTANCE = new Valid();

            private Valid() {
                super(null);
            }
        }

        public /* synthetic */ RouteValidationResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private RouteValidationResult() {
        }
    }

    private RouteRefreshValidator() {
    }

    @NotNull
    public final String joinValidationErrorMessages(@NotNull List<? extends Pair<? extends RouteValidationResult, NavigationRoute>> validations) {
        Intrinsics.j(validations, "validations");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = validations.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Object objH = pair.h();
            String str = null;
            RouteValidationResult.Invalid invalid = objH instanceof RouteValidationResult.Invalid ? (RouteValidationResult.Invalid) objH : null;
            if (invalid != null) {
                str = ((NavigationRoute) pair.i()).getId() + ' ' + invalid.getReason();
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        return CollectionsKt___CollectionsKt.p0(arrayList, ". ", null, null, 0, null, null, 62, null);
    }

    @NotNull
    public final RouteValidationResult validateRoute(@NotNull NavigationRoute route) {
        Intrinsics.j(route, "route");
        if (!Intrinsics.e(route.getRouteOptions().enableRefresh(), Boolean.TRUE)) {
            return new RouteValidationResult.Invalid("RouteOptions#enableRefresh is false");
        }
        String strRequestUuid = route.getDirectionsRoute().requestUuid();
        return (strRequestUuid != null && (StringsKt__StringsKt.c0(strRequestUuid) ^ true)) ? RouteValidationResult.Valid.INSTANCE : new RouteValidationResult.Invalid("DirectionsRoute#requestUuid is blank. This can be caused by a route being generated by an Onboard router (in offline mode). Make sure to switch to an Offboard route when possible, only Offboard routes support the refresh feature.");
    }
}
