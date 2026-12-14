package com.mapbox.maps.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u001d\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/mapbox/maps/util/MathUtils;", "", "()V", "normalize", "", "angle", "prepareOptimalBearingPath", "", "targets", "shortestRotation", "targetHeading", "currentHeading", "shortestRotation$sdk_base_publicRelease", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MathUtils {

    @NotNull
    public static final MathUtils INSTANCE = new MathUtils();

    private MathUtils() {
    }

    private final double normalize(double angle) {
        return ((angle % 360.0d) + 360.0d) % 360.0d;
    }

    @NotNull
    public final double[] prepareOptimalBearingPath(@NotNull double[] targets) {
        double dShortestRotation$sdk_base_publicRelease;
        Intrinsics.j(targets, "targets");
        double[] dArr = new double[targets.length];
        int length = targets.length - 1;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                int i8 = i7 + 1;
                if (i7 == 0) {
                    dShortestRotation$sdk_base_publicRelease = INSTANCE.normalize(targets[i7]);
                } else {
                    MathUtils mathUtils = INSTANCE;
                    dShortestRotation$sdk_base_publicRelease = mathUtils.shortestRotation$sdk_base_publicRelease(mathUtils.normalize(targets[i7]), dArr[i7 - 1]);
                }
                dArr[i7] = dShortestRotation$sdk_base_publicRelease;
                if (i8 > length) {
                    break;
                }
                i7 = i8;
            }
        }
        return dArr;
    }

    public final double shortestRotation$sdk_base_publicRelease(double targetHeading, double currentHeading) {
        double d7 = currentHeading - targetHeading;
        if (d7 > 180.0d) {
            return targetHeading + ((double) 360.0f);
        }
        return d7 < -180.0d ? targetHeading - ((double) 360.0f) : targetHeading;
    }
}
