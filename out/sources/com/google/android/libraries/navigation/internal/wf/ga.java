package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.ListenableResultFuture;
import com.google.android.libraries.navigation.Navigator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public final class ga implements ListenableResultFuture {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.uv.b f38556a;

    public ga(com.google.android.libraries.navigation.internal.uv.b bVar) {
        this.f38556a = bVar;
    }

    public static Navigator.RouteStatus a(com.google.android.libraries.navigation.internal.uu.c cVar) {
        switch (cVar) {
            case OK:
            case NAVIGATION_DISALLOWED:
                return Navigator.RouteStatus.OK;
            case NO_ROUTE_FOUND:
                return Navigator.RouteStatus.NO_ROUTE_FOUND;
            case NETWORK_ERROR:
                return Navigator.RouteStatus.NETWORK_ERROR;
            case QUOTA_CHECK_FAILED:
                return Navigator.RouteStatus.QUOTA_CHECK_FAILED;
            case ROUTE_CANCELED:
                return Navigator.RouteStatus.ROUTE_CANCELED;
            case LOCATION_DISABLED:
                return Navigator.RouteStatus.LOCATION_DISABLED;
            case LOCATION_UNKNOWN:
                return Navigator.RouteStatus.LOCATION_UNKNOWN;
            case WAYPOINT_ERROR:
                return Navigator.RouteStatus.WAYPOINT_ERROR;
            default:
                throw new IllegalArgumentException("Unsupported RouteStatus: ".concat(String.valueOf(cVar)));
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z6) {
        return this.f38556a.cancel(z6);
    }

    @Override // java.util.concurrent.Future
    public final /* bridge */ /* synthetic */ Object get() throws ExecutionException, InterruptedException {
        return a((com.google.android.libraries.navigation.internal.uu.c) this.f38556a.get());
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f38556a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f38556a.isDone();
    }

    @Override // com.google.android.libraries.navigation.ListenableResultFuture
    public final void setOnResultListener(ListenableResultFuture.OnResultListener<Navigator.RouteStatus> onResultListener) {
        this.f38556a.c(new fz(onResultListener));
    }

    @Override // java.util.concurrent.Future
    public final /* bridge */ /* synthetic */ Object get(long j7, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return a((com.google.android.libraries.navigation.internal.uu.c) this.f38556a.get(j7, timeUnit));
    }
}
