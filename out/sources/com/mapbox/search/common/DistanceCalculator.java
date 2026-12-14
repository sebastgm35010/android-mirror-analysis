package com.mapbox.search.common;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mapbox.geojson.Point;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\b"}, d2 = {"Lcom/mapbox/search/common/DistanceCalculator;", "", "distance", "", TypedValues.TransitionType.S_FROM, "Lcom/mapbox/geojson/Point;", TypedValues.TransitionType.S_TO, "Companion", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface DistanceCalculator {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0007¨\u0006\u000b"}, d2 = {"Lcom/mapbox/search/common/DistanceCalculator$Companion;", "", "()V", "distanceOnSphere", "", TypedValues.TransitionType.S_FROM, "Lcom/mapbox/geojson/Point;", TypedValues.TransitionType.S_TO, "instance", "Lcom/mapbox/search/common/DistanceCalculator;", EasyDriveProp.LAT, "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @JvmStatic
        public final double distanceOnSphere(@NotNull Point from, @NotNull Point to) {
            Intrinsics.j(from, "from");
            Intrinsics.j(to, "to");
            return com.mapbox.search.internal.bindgen.DistanceCalculator.distanceOnSphere(from, to);
        }

        @JvmStatic
        @NotNull
        public final DistanceCalculator instance(double latitude) {
            return new DistanceCalculatorImpl(latitude);
        }
    }

    @JvmStatic
    static double distanceOnSphere(@NotNull Point point, @NotNull Point point2) {
        return INSTANCE.distanceOnSphere(point, point2);
    }

    @JvmStatic
    @NotNull
    static DistanceCalculator instance(double d7) {
        return INSTANCE.instance(d7);
    }

    double distance(@NotNull Point from, @NotNull Point to);
}
