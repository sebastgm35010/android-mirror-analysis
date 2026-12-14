package com.mapbox.search.common;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mapbox.geojson.Point;
import com.mapbox.search.internal.bindgen.DistanceCalculatorInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0011\u0012\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u0012\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/search/common/DistanceCalculatorImpl;", "Lcom/mapbox/search/common/DistanceCalculator;", EasyDriveProp.LAT, "", "(D)V", "coreDistanceCalculator", "Lcom/mapbox/search/internal/bindgen/DistanceCalculatorInterface;", "Lcom/mapbox/search/common/CoreDistanceCalculatorInterface;", "(Lcom/mapbox/search/internal/bindgen/DistanceCalculatorInterface;)V", "distance", TypedValues.TransitionType.S_FROM, "Lcom/mapbox/geojson/Point;", TypedValues.TransitionType.S_TO, "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DistanceCalculatorImpl implements DistanceCalculator {

    @NotNull
    private final DistanceCalculatorInterface coreDistanceCalculator;

    public DistanceCalculatorImpl(@NotNull DistanceCalculatorInterface coreDistanceCalculator) {
        Intrinsics.j(coreDistanceCalculator, "coreDistanceCalculator");
        this.coreDistanceCalculator = coreDistanceCalculator;
    }

    @Override // com.mapbox.search.common.DistanceCalculator
    public double distance(@NotNull Point from, @NotNull Point to) {
        Intrinsics.j(from, "from");
        Intrinsics.j(to, "to");
        return this.coreDistanceCalculator.distance(from, to);
    }

    public DistanceCalculatorImpl(double d7) {
        this(new com.mapbox.search.internal.bindgen.DistanceCalculator(d7));
    }
}
