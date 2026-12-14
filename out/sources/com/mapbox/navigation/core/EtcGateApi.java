package com.mapbox.navigation.core;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigator.ETCGateInfo;
import com.mapbox.navigator.Experimental;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\f\u0010\f\u001a\u00020\r*\u00020\u000bH\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u000e"}, d2 = {"Lcom/mapbox/navigation/core/EtcGateApi;", "", "experimental", "Lcom/mapbox/navigator/Experimental;", "(Lcom/mapbox/navigator/Experimental;)V", "getExperimental$libnavigation_core_release", "()Lcom/mapbox/navigator/Experimental;", "setExperimental$libnavigation_core_release", "updateEtcGateInfo", "", "info", "Lcom/mapbox/navigation/core/EtcGateInfo;", "toNativeInfo", "Lcom/mapbox/navigator/ETCGateInfo;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class EtcGateApi {

    @NotNull
    private Experimental experimental;

    public EtcGateApi(@NotNull Experimental experimental) {
        Intrinsics.j(experimental, "experimental");
        this.experimental = experimental;
    }

    private final ETCGateInfo toNativeInfo(ETCGateInfo eTCGateInfo) {
        return new ETCGateInfo(eTCGateInfo.getId(), eTCGateInfo.getMonotonicTimestampNanoseconds());
    }

    @NotNull
    /* JADX INFO: renamed from: getExperimental$libnavigation_core_release, reason: from getter */
    public final Experimental getExperimental() {
        return this.experimental;
    }

    public final void setExperimental$libnavigation_core_release(@NotNull Experimental experimental) {
        Intrinsics.j(experimental, "<set-?>");
        this.experimental = experimental;
    }

    public final void updateEtcGateInfo(@NotNull ETCGateInfo info) {
        Intrinsics.j(info, "info");
        this.experimental.updateETCGateInfo(toNativeInfo(info));
    }
}
