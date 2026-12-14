package com.mapbox.navigation.core.internal;

import com.mapbox.common.ReachabilityFactory;
import com.mapbox.common.ReachabilityInterface;
import com.mapbox.navigation.utils.internal.ConnectivityHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/core/internal/ReachabilityService;", "", "()V", "reachabilityInterface", "Lcom/mapbox/common/ReachabilityInterface;", "addReachabilityObserver", "", "connectivityHandler", "Lcom/mapbox/navigation/utils/internal/ConnectivityHandler;", "removeReachabilityObserver", "", "reachabilityObserverId", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ReachabilityService {

    @NotNull
    public static final ReachabilityService INSTANCE = new ReachabilityService();

    @NotNull
    private static final ReachabilityInterface reachabilityInterface;

    static {
        ReachabilityInterface reachabilityInterfaceReachability = ReachabilityFactory.reachability(null);
        Intrinsics.i(reachabilityInterfaceReachability, "reachability(null)");
        reachabilityInterface = reachabilityInterfaceReachability;
    }

    private ReachabilityService() {
    }

    public final long addReachabilityObserver(@NotNull ConnectivityHandler connectivityHandler) {
        Intrinsics.j(connectivityHandler, "connectivityHandler");
        return reachabilityInterface.addListener(connectivityHandler);
    }

    public final void removeReachabilityObserver(long reachabilityObserverId) {
        reachabilityInterface.removeListener(reachabilityObserverId);
    }
}
