package com.huawei.hms.scankit.drawable;

import android.view.animation.Interpolator;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes5.dex */
public class a implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final BigDecimal f43860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final BigDecimal f43861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f43862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f43863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f43864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f43865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f43866g;

    static {
        BigDecimal bigDecimal = new BigDecimal(Float.toString(1.0f));
        f43860a = bigDecimal;
        BigDecimal bigDecimal2 = new BigDecimal(Long.toString(4000L));
        f43861b = bigDecimal2;
        f43862c = bigDecimal.divide(bigDecimal2, 20, 4).floatValue();
    }

    public a(float f7, float f8, float f9, float f10) {
        this.f43863d = f7;
        this.f43864e = f8;
        this.f43865f = f9;
        this.f43866g = f10;
    }

    private long a(float f7) {
        long j7 = 0;
        long j8 = 4000;
        while (j7 <= j8) {
            long j9 = (j7 + j8) >>> 1;
            float fB = b(f43862c * j9);
            if (fB < f7) {
                j7 = j9 + 1;
            } else {
                if (fB <= f7) {
                    return j9;
                }
                j8 = j9 - 1;
            }
        }
        return j7;
    }

    private float b(float f7) {
        float f8 = 1.0f - f7;
        float f9 = 3.0f * f8;
        return (f8 * f9 * f7 * this.f43863d) + (f9 * f7 * f7 * this.f43865f) + (f7 * f7 * f7);
    }

    private float c(float f7) {
        float f8 = 1.0f - f7;
        float f9 = 3.0f * f8;
        return (f8 * f9 * f7 * this.f43864e) + (f9 * f7 * f7 * this.f43866g) + (f7 * f7 * f7);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f7) {
        return c(f43862c * a(f7));
    }

    public String toString() {
        return a();
    }

    private String a() {
        return "CubicBezierInterpolator  mControlPoint1x = " + this.f43863d + ", mControlPoint1y = " + this.f43864e + ", mControlPoint2x = " + this.f43865f + ", mControlPoint2y = " + this.f43866g;
    }
}
