package com.mapbox.navigation.ui.maps.camera.data;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0000\u001a\f\u0010\u0002\u001a\u00020\u0001*\u00020\u0001H\u0000\u001a\f\u0010\u0002\u001a\u00020\u0001*\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"kilometersToMeters", "", "metersToKilometers", "", "libnavui-maps_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ViewportDataSourceProcessorKt {
    public static final double kilometersToMeters(double d7) {
        return d7 * 1000.0d;
    }

    public static final double metersToKilometers(double d7) {
        return d7 / 1000.0d;
    }

    public static final double metersToKilometers(float f7) {
        return ((double) f7) / 1000.0d;
    }
}
