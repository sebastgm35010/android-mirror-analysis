package com.mapbox.navigation.ui.maps.internal.location;

import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.view.animation.PathInterpolator;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.ui.maps.internal.location.ConstantVelocityInterpolator;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u001e\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00122\u0006\u0010\u0013\u001a\u00020\tH\u0002R\u000e\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/location/ConstantVelocityInterpolator;", "Landroid/animation/TimeInterpolator;", "startPoint", "Lcom/mapbox/geojson/Point;", "keyPoints", "", "(Lcom/mapbox/geojson/Point;[Lcom/mapbox/geojson/Point;)V", "innerInterpolator", "distance", "", "p1", "p2", "getInterpolation", "", "input", "timingPath", "Landroid/graphics/Path;", "distances", "", FileDownloadModel.TOTAL, "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ConstantVelocityInterpolator implements TimeInterpolator {

    @NotNull
    private final TimeInterpolator innerInterpolator;

    public ConstantVelocityInterpolator(@NotNull Point startPoint, @NotNull Point[] keyPoints) {
        Intrinsics.j(startPoint, "startPoint");
        Intrinsics.j(keyPoints, "keyPoints");
        ArrayList arrayList = new ArrayList();
        int length = keyPoints.length;
        int i7 = 0;
        double d7 = 0.0d;
        while (i7 < length) {
            Point point = keyPoints[i7];
            double dDistance = distance(startPoint, point);
            if (0.0d < dDistance) {
                arrayList.add(Double.valueOf(dDistance));
                d7 += dDistance;
            }
            i7++;
            startPoint = point;
        }
        this.innerInterpolator = 0.0d < d7 ? new PathInterpolator(timingPath(arrayList, d7)) : new TimeInterpolator() { // from class: b0.a
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f7) {
                return ConstantVelocityInterpolator.m2127_init_$lambda1(f7);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-1, reason: not valid java name */
    public static final float m2127_init_$lambda1(float f7) {
        return f7;
    }

    private final double distance(Point p6, Point p7) {
        return Math.hypot(p7.latitude() - p6.latitude(), p7.longitude() - p6.longitude());
    }

    private final Path timingPath(List<Double> distances, double total) {
        Path path = new Path();
        double size = 1.0d / ((double) distances.size());
        int size2 = distances.size() - 2;
        if (size2 >= 0) {
            double dDoubleValue = 0.0d;
            int i7 = 0;
            while (true) {
                int i8 = i7 + 1;
                dDoubleValue += distances.get(i7).doubleValue() / total;
                if (dDoubleValue > 1.0d) {
                    dDoubleValue = 1.0d;
                }
                path.lineTo((float) dDoubleValue, (float) (((double) i8) * size));
                if (i7 == size2) {
                    break;
                }
                i7 = i8;
            }
        }
        path.lineTo(1.0f, 1.0f);
        return path;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float input) {
        return this.innerInterpolator.getInterpolation(input);
    }
}
