package com.mapbox.navigator;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u001a2\u0010\u0003\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0002\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\u0004H\u0002¨\u0006\f"}, d2 = {"normalizeAngle", "", "angle", "copyFrom", "", TypedValues.TransitionType.S_FROM, "destinationOffset", "", "startIndex", "endIndex", "toPoint3d", "Lcom/mapbox/navigator/Point3d;", "mapbox-navigation-native_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class IMUServiceKt {
    private static final float[] copyFrom(float[] fArr, float[] fArr2, int i7, int i8, int i9) {
        return ArraysKt___ArraysJvmKt.h(fArr2, fArr, i7, i8, i9);
    }

    static /* synthetic */ float[] copyFrom$default(float[] fArr, float[] fArr2, int i7, int i8, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i7 = 0;
        }
        if ((i10 & 4) != 0) {
            i8 = 0;
        }
        if ((i10 & 8) != 0) {
            i9 = fArr2.length;
        }
        return copyFrom(fArr, fArr2, i7, i8, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double normalizeAngle(double d7) {
        while (d7 < 0.0d) {
            d7 += (double) 360;
        }
        while (d7 > 360.0d) {
            d7 -= (double) 360;
        }
        return d7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Point3d toPoint3d(float[] fArr) {
        return new Point3d(fArr[0], fArr[1], fArr[2]);
    }
}
