package com.google.android.libraries.navigation.internal.aaf;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.Circle;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class au extends com.google.android.libraries.navigation.internal.lr.c implements fo, fz {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final CircleOptions f6262b = new CircleOptions();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.lg.l f6263c = new com.google.android.libraries.navigation.internal.lg.n(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicInteger f6264d = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public fq f6265a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final fp f6267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final hw f6268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private LatLng f6269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private double f6270i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6271j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final LatLng[] f6272k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f6273l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6274m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6275n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f6276o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private PatternItem[] f6277p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f6278q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6279r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f6280s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f6281t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.lg.l f6282u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aad.z f6283v;

    public au(CircleOptions circleOptions, fp fpVar, hw hwVar, com.google.android.libraries.navigation.internal.aad.z zVar) {
        com.google.android.libraries.navigation.internal.aad.s.j(fpVar);
        this.f6267f = fpVar;
        com.google.android.libraries.navigation.internal.aad.s.j(hwVar);
        this.f6268g = hwVar;
        com.google.android.libraries.navigation.internal.aad.s.j(zVar);
        this.f6283v = zVar;
        this.f6282u = f6263c;
        this.f6266e = String.format(Locale.getDefault(), "ci%d", Integer.valueOf(f6264d.getAndIncrement()));
        com.google.android.libraries.navigation.internal.aad.s.a(circleOptions.getStrokeWidth() >= 0.0f, "stroke width is negative");
        com.google.android.libraries.navigation.internal.aad.s.j(circleOptions.getCenter());
        com.google.android.libraries.navigation.internal.aad.s.a(circleOptions.getRadius() >= 0.0d, "radius is negative");
        this.f6269h = circleOptions.getCenter();
        this.f6270i = circleOptions.getRadius();
        this.f6276o = circleOptions.getStrokeWidth();
        this.f6274m = circleOptions.getStrokeColor();
        this.f6277p = PatternItem.b(circleOptions.getStrokePattern());
        this.f6275n = circleOptions.getFillColor();
        this.f6278q = circleOptions.getZIndex();
        this.f6279r = circleOptions.isVisible();
        this.f6280s = circleOptions.isClickable();
        int fillColor = circleOptions.getFillColor();
        CircleOptions circleOptions2 = f6262b;
        if (fillColor != circleOptions2.getFillColor()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_FILL_COLOR);
        }
        if (circleOptions.getStrokeColor() != circleOptions2.getStrokeColor()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_STROKE_COLOR);
        }
        if (circleOptions.getStrokeWidth() != circleOptions2.getStrokeWidth()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_WIDTH);
        }
        if (!com.google.android.libraries.navigation.internal.aad.r.a(circleOptions.getStrokePattern(), circleOptions2.getStrokePattern())) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_STROKE_PATTERN);
        }
        if (circleOptions.isVisible() != circleOptions2.isVisible()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_VISIBILITY);
        }
        if (circleOptions.getZIndex() != circleOptions2.getZIndex()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_Z_INDEX);
        }
        if (circleOptions.isClickable() != circleOptions2.isClickable()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_CLICKABILITY);
        }
        this.f6272k = new LatLng[100];
        this.f6273l = false;
    }

    private final void L(int i7) {
        synchronized (this) {
            try {
                if (this.f6281t) {
                    return;
                }
                fq fqVar = this.f6265a;
                if (fqVar != null) {
                    fqVar.b(i7);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final synchronized int A() {
        return this.f6275n;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final synchronized int B() {
        return this.f6274m;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final int C() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final synchronized void D(List list) {
        com.google.android.libraries.navigation.internal.aad.s.k(list, "Null outputHoles");
        list.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final synchronized void E(List list) {
        boolean z6;
        boolean z7;
        try {
            com.google.android.libraries.navigation.internal.aad.s.k(list, "Null outputOutline");
            if (!this.f6273l) {
                LatLng latLng = this.f6269h;
                double d7 = this.f6270i;
                LatLng[] latLngArr = this.f6272k;
                com.google.android.libraries.navigation.internal.aad.s.k(latLng, "Null center");
                com.google.android.libraries.navigation.internal.aad.s.b(d7 >= 0.0d, "Negative radius: %s", Double.valueOf(d7));
                com.google.android.libraries.navigation.internal.aad.s.b(true, "Insufficient buffer size: %s", 100);
                if (Double.compare(d7, 0.0d) == 0) {
                    Arrays.fill(latLngArr, latLng);
                } else {
                    double radians = Math.toRadians(latLng.latitude);
                    double radians2 = Math.toRadians(latLng.longitude);
                    double d8 = d7 / 6371009.0d;
                    double dCos = Math.cos(d8);
                    double dSin = Math.sin(d8);
                    double dCos2 = Math.cos(radians);
                    double dSin2 = Math.sin(radians);
                    int i7 = 0;
                    for (int i8 = 100; i7 < i8; i8 = 100) {
                        double d9 = (((double) i7) * 6.283185307179586d) / 99.0d;
                        double dCos3 = (dSin2 * dCos) + (dCos2 * dSin * Math.cos(d9));
                        latLngArr[i7] = new LatLng(Math.toDegrees(Math.asin(dCos3)), Math.toDegrees(Math.atan2(Math.sin(d9) * dSin * dCos2, dCos - (dSin2 * dCos3)) + radians2));
                        i7++;
                    }
                }
                LatLng latLng2 = this.f6269h;
                double dA = bw.a(latLng2, this.f6270i);
                double d10 = latLng2.longitude;
                if (d10 < 0.0d ? d10 + dA > 0.0d || d10 - dA < -180.0d : d10 - dA < 0.0d || d10 + dA > 180.0d) {
                    z6 = true;
                    z7 = true;
                } else {
                    z6 = true;
                    z7 = false;
                }
                this.f6271j = !z7;
                this.f6273l = z6;
            }
            list.clear();
            Collections.addAll(list, this.f6272k);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final void F() {
        this.f6283v.a();
        fp fpVar = this.f6267f;
        com.google.android.libraries.navigation.internal.lq.af afVar = fpVar.f6707c;
        if (afVar == null) {
            fpVar.f6710f.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_CLICK_WITHOUT_LISTENER);
            return;
        }
        try {
            ((com.google.android.gms.maps.l) afVar).f3452a.onCircleClick(new Circle(this));
            fpVar.f6710f.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_CLICK_WITH_LISTENER);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fo
    public final void G() {
        synchronized (this) {
            try {
                if (this.f6281t) {
                    return;
                }
                this.f6282u = f6263c;
                this.f6281t = true;
                fq fqVar = this.f6265a;
                if (fqVar != null) {
                    fqVar.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final synchronized boolean H() {
        return this.f6280s;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final boolean I() {
        return this.f6271j;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final synchronized boolean J() {
        return this.f6279r;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    @Nullable
    public final synchronized PatternItem[] K() {
        return this.f6277p;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final synchronized double a() {
        this.f6283v.a();
        return this.f6270i;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final synchronized float b() {
        this.f6283v.a();
        return y();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final synchronized float c() {
        this.f6283v.a();
        return z();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final synchronized int d() {
        this.f6283v.a();
        return A();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final synchronized int e() {
        this.f6283v.a();
        return B();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final int f() {
        return hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final com.google.android.libraries.navigation.internal.lg.l g() {
        this.f6283v.a();
        return this.f6282u;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final synchronized LatLng h() {
        this.f6283v.a();
        return this.f6269h;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final String i() {
        return this.f6266e;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    @Nullable
    public final List j() {
        this.f6283v.a();
        PatternItem[] patternItemArrK = K();
        if (patternItemArrK == null) {
            return null;
        }
        return new ArrayList(Arrays.asList(patternItemArrK));
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final void k() {
        this.f6283v.a();
        this.f6268g.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_REMOVE);
        G();
        this.f6267f.b(this);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final void l(LatLng latLng) {
        boolean z6;
        this.f6283v.a();
        this.f6268g.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_SET_CENTER);
        synchronized (this) {
            try {
                if (this.f6269h.equals(latLng)) {
                    z6 = false;
                } else {
                    this.f6269h = latLng;
                    this.f6273l = false;
                    z6 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            L(0);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final void m(boolean z6) {
        this.f6283v.a();
        this.f6268g.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_CLICKABILITY);
        synchronized (this) {
            this.f6280s = z6;
        }
        L(12);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final void n(int i7) {
        this.f6283v.a();
        this.f6268g.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_FILL_COLOR);
        synchronized (this) {
            this.f6275n = i7;
        }
        L(5);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final void o(double d7) {
        boolean z6;
        this.f6283v.a();
        this.f6268g.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_SET_RADIUS);
        synchronized (this) {
            try {
                if (Double.doubleToLongBits(this.f6270i) != Double.doubleToLongBits(d7)) {
                    this.f6270i = d7;
                    this.f6273l = false;
                    z6 = true;
                } else {
                    z6 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            L(0);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final void p(int i7) {
        this.f6283v.a();
        this.f6268g.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_STROKE_COLOR);
        synchronized (this) {
            this.f6274m = i7;
        }
        L(4);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final void q(@Nullable List list) {
        this.f6283v.a();
        this.f6268g.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_STROKE_PATTERN);
        synchronized (this) {
            this.f6277p = PatternItem.b(list);
        }
        L(11);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final void r(float f7) {
        this.f6283v.a();
        this.f6268g.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_WIDTH);
        com.google.android.libraries.navigation.internal.aad.s.a(f7 >= 0.0f, "stroke width is negative");
        synchronized (this) {
            this.f6276o = f7;
        }
        L(3);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final void s(com.google.android.libraries.navigation.internal.lg.l lVar) {
        this.f6283v.a();
        this.f6268g.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_SET_TAG);
        this.f6282u = lVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final void t(boolean z6) {
        this.f6283v.a();
        this.f6268g.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_VISIBILITY);
        synchronized (this) {
            this.f6279r = z6;
        }
        L(6);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final void u(float f7) {
        this.f6283v.a();
        this.f6268g.c(com.google.android.libraries.navigation.internal.aav.b.CIRCLE_Z_INDEX);
        synchronized (this) {
            this.f6278q = f7;
        }
        L(7);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final boolean v(com.google.android.libraries.navigation.internal.lr.d dVar) {
        return equals(dVar);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final boolean w() {
        this.f6283v.a();
        return H();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.d
    public final synchronized boolean x() {
        this.f6283v.a();
        return J();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final synchronized float y() {
        return this.f6276o;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final synchronized float z() {
        return this.f6278q;
    }
}
