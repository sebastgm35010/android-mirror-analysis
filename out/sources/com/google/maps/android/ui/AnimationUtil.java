package com.google.maps.android.ui;

import android.os.Handler;
import android.os.SystemClock;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;

/* JADX INFO: loaded from: classes5.dex */
public class AnimationUtil {

    interface LatLngInterpolator {

        public static class Linear implements LatLngInterpolator {
            @Override // com.google.maps.android.ui.AnimationUtil.LatLngInterpolator
            public LatLng interpolate(float f7, LatLng latLng, LatLng latLng2) {
                double d7 = latLng2.latitude;
                double d8 = latLng.latitude;
                double d9 = f7;
                double d10 = ((d7 - d8) * d9) + d8;
                double dSignum = latLng2.longitude - latLng.longitude;
                if (Math.abs(dSignum) > 180.0d) {
                    dSignum -= Math.signum(dSignum) * 360.0d;
                }
                return new LatLng(d10, (dSignum * d9) + latLng.longitude);
            }
        }

        LatLng interpolate(float f7, LatLng latLng, LatLng latLng2);
    }

    public static void animateMarkerTo(final Marker marker, final LatLng latLng) {
        final LatLngInterpolator.Linear linear = new LatLngInterpolator.Linear();
        final LatLng position = marker.getPosition();
        final Handler handler = new Handler();
        final long jUptimeMillis = SystemClock.uptimeMillis();
        final AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        handler.post(new Runnable() { // from class: com.google.maps.android.ui.AnimationUtil.1
            long elapsed;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            float f42936t;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            float f42937v;

            @Override // java.lang.Runnable
            public void run() {
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                this.elapsed = jUptimeMillis2;
                float f7 = jUptimeMillis2 / 2000.0f;
                this.f42936t = f7;
                float interpolation = accelerateDecelerateInterpolator.getInterpolation(f7);
                this.f42937v = interpolation;
                marker.setPosition(linear.interpolate(interpolation, position, latLng));
                if (this.f42936t < 1.0f) {
                    handler.postDelayed(this, 16L);
                }
            }
        });
    }
}
