package com.mapbox.navigation.ui.maneuver.model;

import com.mapbox.navigation.base.ExperimentalMapboxNavigationAPI;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@ExperimentalMapboxNavigationAPI
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/LaneFactory;", "", "()V", "buildLane", "Lcom/mapbox/navigation/ui/maneuver/model/Lane;", "allLanes", "", "Lcom/mapbox/navigation/ui/maneuver/model/LaneIndicator;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LaneFactory {

    @NotNull
    public static final LaneFactory INSTANCE = new LaneFactory();

    private LaneFactory() {
    }

    @JvmStatic
    @NotNull
    public static final Lane buildLane(@NotNull List<LaneIndicator> allLanes) {
        Intrinsics.j(allLanes, "allLanes");
        return new Lane(allLanes);
    }
}
