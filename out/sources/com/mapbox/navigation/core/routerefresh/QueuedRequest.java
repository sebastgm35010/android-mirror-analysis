package com.mapbox.navigation.core.routerefresh;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.navigation.base.route.NavigationRoute;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\u0010\u000bJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tHÆ\u0003J?\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/QueuedRequest;", "", MapExtensionsKt.ROUTES_SOURCE, "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "startCallback", "Lkotlin/Function0;", "", "finishCallback", "Lkotlin/Function1;", "Lcom/mapbox/navigation/core/routerefresh/RoutesRefresherExecutorResult;", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "getFinishCallback", "()Lkotlin/jvm/functions/Function1;", "getRoutes", "()Ljava/util/List;", "getStartCallback", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
final /* data */ class QueuedRequest {

    @NotNull
    private final Function1<RoutesRefresherExecutorResult, Unit> finishCallback;

    @NotNull
    private final List<NavigationRoute> routes;

    @NotNull
    private final Function0<Unit> startCallback;

    /* JADX WARN: Multi-variable type inference failed */
    public QueuedRequest(@NotNull List<NavigationRoute> routes, @NotNull Function0<Unit> startCallback, @NotNull Function1<? super RoutesRefresherExecutorResult, Unit> finishCallback) {
        Intrinsics.j(routes, "routes");
        Intrinsics.j(startCallback, "startCallback");
        Intrinsics.j(finishCallback, "finishCallback");
        this.routes = routes;
        this.startCallback = startCallback;
        this.finishCallback = finishCallback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QueuedRequest copy$default(QueuedRequest queuedRequest, List list, Function0 function0, Function1 function1, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = queuedRequest.routes;
        }
        if ((i7 & 2) != 0) {
            function0 = queuedRequest.startCallback;
        }
        if ((i7 & 4) != 0) {
            function1 = queuedRequest.finishCallback;
        }
        return queuedRequest.copy(list, function0, function1);
    }

    @NotNull
    public final List<NavigationRoute> component1() {
        return this.routes;
    }

    @NotNull
    public final Function0<Unit> component2() {
        return this.startCallback;
    }

    @NotNull
    public final Function1<RoutesRefresherExecutorResult, Unit> component3() {
        return this.finishCallback;
    }

    @NotNull
    public final QueuedRequest copy(@NotNull List<NavigationRoute> routes, @NotNull Function0<Unit> startCallback, @NotNull Function1<? super RoutesRefresherExecutorResult, Unit> finishCallback) {
        Intrinsics.j(routes, "routes");
        Intrinsics.j(startCallback, "startCallback");
        Intrinsics.j(finishCallback, "finishCallback");
        return new QueuedRequest(routes, startCallback, finishCallback);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueuedRequest)) {
            return false;
        }
        QueuedRequest queuedRequest = (QueuedRequest) other;
        return Intrinsics.e(this.routes, queuedRequest.routes) && Intrinsics.e(this.startCallback, queuedRequest.startCallback) && Intrinsics.e(this.finishCallback, queuedRequest.finishCallback);
    }

    @NotNull
    public final Function1<RoutesRefresherExecutorResult, Unit> getFinishCallback() {
        return this.finishCallback;
    }

    @NotNull
    public final List<NavigationRoute> getRoutes() {
        return this.routes;
    }

    @NotNull
    public final Function0<Unit> getStartCallback() {
        return this.startCallback;
    }

    public int hashCode() {
        return (((this.routes.hashCode() * 31) + this.startCallback.hashCode()) * 31) + this.finishCallback.hashCode();
    }

    @NotNull
    public String toString() {
        return "QueuedRequest(routes=" + this.routes + ", startCallback=" + this.startCallback + ", finishCallback=" + this.finishCallback + ')';
    }
}
