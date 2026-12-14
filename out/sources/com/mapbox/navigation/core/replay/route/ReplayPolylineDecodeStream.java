package com.mapbox.navigation.core.replay.route;

import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.turf.TurfConstants;
import com.mapbox.turf.TurfMeasurement;
import com.umeng.analytics.pro.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000f2\b\b\u0003\u0010\u0017\u001a\u00020\u0004J\t\u0010\u0018\u001a\u00020\u0019H\u0096\u0002J\t\u0010\u001a\u001a\u00020\u0002H\u0096\u0002J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0006R\"\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayPolylineDecodeStream;", "", "Lcom/mapbox/geojson/Point;", "encodedPath", "", "precision", "", "(Ljava/lang/String;I)V", "<set-?>", "current", "getCurrent", "()Lcom/mapbox/geojson/Point;", "getEncodedPath", "()Ljava/lang/String;", "factor", "", "index", f.C, "len", f.D, "decode", "", "minDistance", "units", "hasNext", "", "next", "skip", "", "count", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class ReplayPolylineDecodeStream implements Iterator<Point>, KMappedMarker {

    @Nullable
    private Point current;

    @NotNull
    private final String encodedPath;
    private final double factor;
    private int index;
    private int lat;
    private final int len;
    private int lng;

    public ReplayPolylineDecodeStream(@NotNull String encodedPath, int i7) {
        Intrinsics.j(encodedPath, "encodedPath");
        this.encodedPath = encodedPath;
        this.len = encodedPath.length();
        this.factor = Math.pow(10.0d, i7);
    }

    public static /* synthetic */ List decode$default(ReplayPolylineDecodeStream replayPolylineDecodeStream, double d7, String str, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str = "kilometers";
        }
        return replayPolylineDecodeStream.decode(d7, str);
    }

    @NotNull
    public final List<Point> decode(double minDistance, @TurfConstants.TurfUnitCriteria @NotNull String units) {
        Intrinsics.j(units, "units");
        ArrayList arrayList = new ArrayList();
        Point point = this.current;
        if (point != null && hasNext()) {
            arrayList.add(point);
        }
        double dDistance = 0.0d;
        while (dDistance < minDistance && hasNext()) {
            Point point2 = this.current;
            Point next = next();
            dDistance += point2 == null ? 0.0d : TurfMeasurement.distance(point2, next, units);
            arrayList.add(next);
        }
        return arrayList;
    }

    @Nullable
    public final Point getCurrent() {
        return this.current;
    }

    @NotNull
    public final String getEncodedPath() {
        return this.encodedPath;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.index < this.len;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void skip(int count) {
        int i7 = 0;
        while (true) {
            int i8 = i7 + 1;
            if (i7 > count || !hasNext()) {
                return;
            }
            next();
            i7 = i8;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    @NotNull
    public Point next() {
        int iCharAt;
        int iCharAt2;
        int i7 = 0;
        int i8 = 1;
        int i9 = 0;
        do {
            String str = this.encodedPath;
            int i10 = this.index;
            this.index = i10 + 1;
            iCharAt = str.charAt(i10) - '@';
            i8 += iCharAt << i9;
            i9 += 5;
        } while (iCharAt >= 31);
        int i11 = this.lat;
        int i12 = i8 & 1;
        int i13 = i8 >> 1;
        if (i12 != 0) {
            i13 = ~i13;
        }
        this.lat = i11 + i13;
        int i14 = 1;
        do {
            String str2 = this.encodedPath;
            int i15 = this.index;
            this.index = i15 + 1;
            iCharAt2 = str2.charAt(i15) - '@';
            i14 += iCharAt2 << i7;
            i7 += 5;
        } while (iCharAt2 >= 31);
        int i16 = this.lng;
        int i17 = i14 >> 1;
        if ((i14 & 1) != 0) {
            i17 = ~i17;
        }
        int i18 = i16 + i17;
        this.lng = i18;
        double d7 = this.factor;
        Point pointFromLngLat = Point.fromLngLat(((double) i18) / d7, ((double) this.lat) / d7);
        this.current = pointFromLngLat;
        Intrinsics.i(pointFromLngLat, "fromLngLat(lng / factor,… current = next\n        }");
        return pointFromLngLat;
    }
}
