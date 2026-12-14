package com.huawei.hms.scankit.p;

import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class Rc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f44180a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f44184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f44185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f44186g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int[] f44187h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f44188i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f44189j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f44190k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f44191l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f44192m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Path f44194o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private PathMeasure f44195p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<Pc> f44181b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<Pc> f44182c = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f44193n = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Uc f44196q = new Uc();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Wc f44197r = new Wc();

    public Rc(int i7, long j7) {
        a(i7, j7);
        a((Bitmap) null);
    }

    private void b(long j7) {
        PathMeasure pathMeasure;
        Pc pcRemove = this.f44181b.remove(0);
        this.f44197r.a(pcRemove);
        if (!this.f44193n || (pathMeasure = this.f44195p) == null) {
            pcRemove.a(this.f44184e, a(this.f44190k, this.f44189j), a(this.f44192m, this.f44191l), j7, this.f44196q);
        } else {
            float[] fArrB = b(0.0f, pathMeasure.getLength());
            pcRemove.a(this.f44184e, (int) fArrB[0], (int) fArrB[1], j7, this.f44196q);
        }
        synchronized (f44180a) {
            this.f44182c.add(pcRemove);
            this.f44188i++;
        }
    }

    private void c() {
        ArrayList arrayList;
        synchronized (f44180a) {
            arrayList = new ArrayList(this.f44182c);
        }
        this.f44181b.addAll(arrayList);
    }

    public Rc a(float f7, float f8) {
        a(new Xc(f7, f8));
        return this;
    }

    private void a(Vc vc) {
        if (this.f44197r == null) {
            this.f44197r = new Wc();
        }
        this.f44197r.a(vc);
    }

    public Rc a(int i7, int i8, long j7, long j8, Interpolator interpolator) {
        a(new Tc(i7, i8, j7, j8, interpolator));
        return this;
    }

    private void a(Sc sc) {
        if (this.f44196q == null) {
            this.f44196q = new Uc();
        }
        this.f44196q.a(sc);
    }

    private void a(int i7, long j7) {
        this.f44187h = new int[2];
        this.f44183d = i7;
        this.f44184e = j7;
    }

    private void a(Bitmap bitmap) {
        for (int i7 = 0; i7 < this.f44183d; i7++) {
            this.f44181b.add(new Pc(bitmap));
        }
    }

    public void a(Rect rect, int i7) {
        a(rect);
        a(i7);
    }

    private float[] b(float f7, float f8) {
        float fA;
        if (Float.compare(f7, f8) <= 0) {
            fA = Yc.a(f8 - f7) + f7;
        } else {
            fA = f8 + Yc.a(f7 - f8);
        }
        if (this.f44195p == null) {
            this.f44195p = new PathMeasure(this.f44194o, true);
        }
        float[] fArr = new float[2];
        this.f44195p.getPosTan(fA, fArr, null);
        float f9 = fArr[0];
        int[] iArr = this.f44187h;
        fArr[0] = f9 - iArr[0];
        fArr[1] = fArr[1] - iArr[1];
        return fArr;
    }

    private void a(int i7) {
        synchronized (f44180a) {
            this.f44188i = 0;
        }
        this.f44186g = i7 / 1000.0f;
        this.f44185f = true;
    }

    private void a(Rect rect) {
        int i7 = rect.left - this.f44187h[0];
        this.f44190k = i7;
        this.f44189j = i7 + rect.width();
        int i8 = rect.top - this.f44187h[1];
        this.f44192m = i8;
        this.f44191l = i8 + rect.height();
    }

    public List<Pc> b() {
        List<Pc> listUnmodifiableList;
        synchronized (f44180a) {
            listUnmodifiableList = Collections.unmodifiableList(this.f44182c);
        }
        return listUnmodifiableList;
    }

    private int a(int i7, int i8) {
        if (i7 == i8) {
            return i7;
        }
        if (i7 < i8) {
            return Yc.a(i8 - i7) + i7;
        }
        return Yc.a(i7 - i8) + i8;
    }

    public void a(long j7) {
        boolean z6 = this.f44185f;
        float f7 = this.f44186g * j7;
        ArrayList arrayList = new ArrayList();
        synchronized (f44180a) {
            while (z6) {
                try {
                    if (this.f44181b.isEmpty() || this.f44188i >= f7) {
                        break;
                    } else {
                        b(j7);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator<Pc> it = this.f44182c.iterator();
            while (it.hasNext()) {
                Pc next = it.next();
                if (!next.a(j7)) {
                    it.remove();
                    arrayList.add(next);
                }
            }
        }
        this.f44181b.addAll(arrayList);
    }

    public void a() {
        c();
    }
}
