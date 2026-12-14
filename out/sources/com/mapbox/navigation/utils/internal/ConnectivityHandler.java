package com.mapbox.navigation.utils.internal;

import c1.f;
import c1.j;
import c1.v;
import com.mapbox.common.NetworkStatus;
import com.mapbox.common.ReachabilityChanged;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0015\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/utils/internal/ConnectivityHandler;", "Lcom/mapbox/common/ReachabilityChanged;", "Lc1/v;", "", "getNetworkStatusChannel", "()Lc1/v;", "Lcom/mapbox/common/NetworkStatus;", "status", "", "run", "(Lcom/mapbox/common/NetworkStatus;)V", "Lc1/f;", "networkStatusChannel", "Lc1/f;", "<init>", "(Lc1/f;)V", "Companion", "libnavigation-util_release"}, k = 1, mv = {1, 5, 1})
public final class ConnectivityHandler implements ReachabilityChanged {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String LOG_CATEGORY = "ConnectivityHandler";

    @NotNull
    private final f networkStatusChannel;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/utils/internal/ConnectivityHandler$Companion;", "", "()V", "LOG_CATEGORY", "", "libnavigation-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NetworkStatus.values().length];
            iArr[NetworkStatus.NOT_REACHABLE.ordinal()] = 1;
            iArr[NetworkStatus.REACHABLE_VIA_WI_FI.ordinal()] = 2;
            iArr[NetworkStatus.REACHABLE_VIA_ETHERNET.ordinal()] = 3;
            iArr[NetworkStatus.REACHABLE_VIA_WWAN.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ConnectivityHandler(@NotNull f networkStatusChannel) {
        Intrinsics.j(networkStatusChannel, "networkStatusChannel");
        this.networkStatusChannel = networkStatusChannel;
    }

    @NotNull
    public final v getNetworkStatusChannel() {
        return this.networkStatusChannel;
    }

    @Override // com.mapbox.common.ReachabilityChanged
    public void run(@NotNull NetworkStatus status) {
        Intrinsics.j(status, "status");
        int i7 = WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
        if (i7 == 1) {
            LoggerProviderKt.logD(Intrinsics.s("NetworkStatus=", status), LOG_CATEGORY);
            j.j(this.networkStatusChannel.m(Boolean.FALSE));
        } else if (i7 == 2 || i7 == 3 || i7 == 4) {
            LoggerProviderKt.logD(Intrinsics.s("NetworkStatus=", status), LOG_CATEGORY);
            j.j(this.networkStatusChannel.m(Boolean.TRUE));
        }
    }
}
