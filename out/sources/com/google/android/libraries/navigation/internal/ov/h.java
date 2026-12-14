package com.google.android.libraries.navigation.internal.ov;

import android.view.MotionEvent;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final float f30237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final float f30238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final long f30239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f30240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MotionEvent f30241e;

    protected h(MotionEvent motionEvent) {
        this.f30241e = motionEvent;
        int pointerCount = motionEvent.getPointerCount();
        this.f30240d = pointerCount;
        if (pointerCount > 1) {
            int i7 = 0;
            double x6 = motionEvent.getX(0);
            double x7 = motionEvent.getX(0);
            double y6 = motionEvent.getY(0);
            double y7 = motionEvent.getY(0);
            double d7 = y6;
            double d8 = x7;
            int i8 = 1;
            double d9 = x6;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i8 < this.f30240d) {
                int i12 = i7;
                int i13 = i9;
                double x8 = motionEvent.getX(i8);
                int i14 = i10;
                int i15 = i11;
                double y8 = motionEvent.getY(i8);
                d9 = d9 > x8 ? x8 : d9;
                i14 = d9 > x8 ? i8 : i14;
                d8 = d8 < x8 ? x8 : d8;
                i15 = d8 < x8 ? i8 : i15;
                d7 = d7 > y8 ? y8 : d7;
                i9 = d7 > y8 ? i8 : i13;
                y7 = y7 < y8 ? y8 : y7;
                i7 = y7 < y8 ? i8 : i12;
                i8++;
                i10 = i14;
                i11 = i15;
            }
            int i16 = i9;
            int i17 = i10;
            double d10 = d8 - d9;
            double d11 = y7 - d7;
            int i18 = d10 <= d11 ? i7 : i11;
            int i19 = d10 <= d11 ? i16 : i17;
            float x9 = motionEvent.getX(i19) - motionEvent.getX(i18);
            float y9 = motionEvent.getY(i19) - motionEvent.getY(i18);
            double d12 = x9;
            double d13 = y9;
            this.f30237a = (float) Math.atan2(d12, d13);
            this.f30238b = (float) Math.hypot(d12, d13);
        } else {
            this.f30237a = 0.0f;
            this.f30238b = 0.0f;
        }
        this.f30239c = motionEvent.getEventTime();
    }

    public static float a(float f7, float f8, float f9, float f10) {
        return (float) Math.atan2(f9 - f7, f10 - f8);
    }

    public final float b(int i7) {
        ar.r(this.f30241e, "Event has been recycled.");
        return this.f30241e.getX(i7);
    }

    public final float c(int i7) {
        ar.r(this.f30241e, "Event has been recycled.");
        return this.f30241e.getY(i7);
    }

    public final void d() {
        ar.r(this.f30241e, "Event has been recycled.");
        this.f30241e.recycle();
        this.f30241e = null;
    }
}
