package com.huawei.hms.scankit.p;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes5.dex */
public class Tc implements Sc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f44226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f44227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f44228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Interpolator f44229f;

    public Tc(int i7, int i8, long j7, long j8, Interpolator interpolator) {
        this.f44224a = i7;
        this.f44225b = i8;
        this.f44226c = j7;
        this.f44227d = j8;
        this.f44228e = j8 - j7;
        this.f44229f = interpolator;
    }

    private int a(Pc pc) {
        int i7 = this.f44225b;
        return i7 == -1 ? pc.e() : i7;
    }

    private int b(Pc pc) {
        int i7 = this.f44224a;
        return i7 == -1 ? pc.a() : i7;
    }

    private int c(Pc pc) {
        return a(pc) - b(pc);
    }

    @Override // com.huawei.hms.scankit.p.Sc
    public void a(Pc pc, long j7) {
        if (j7 < this.f44226c || j7 > this.f44227d || Float.compare(this.f44228e, 0.0f) == 0) {
            return;
        }
        pc.a((int) (b(pc) + (c(pc) * this.f44229f.getInterpolation((j7 - this.f44226c) / this.f44228e))));
    }
}
