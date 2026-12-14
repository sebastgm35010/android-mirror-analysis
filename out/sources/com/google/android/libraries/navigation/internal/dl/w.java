package com.google.android.libraries.navigation.internal.dl;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f22861a = TimeUnit.MINUTES.toMillis(10);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f22862q = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f22863b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f22871j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f22872k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Float f22873l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l f22874m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f22876o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22877p;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakHashMap f22864c = new WeakHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22865d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f22866e = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f22875n = Float.NaN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f22867f = -1.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f22868g = -1000.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f22869h = -1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f22870i = Float.MAX_VALUE;

    public w(l lVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f22874m = lVar;
        ar.q(bVar);
        this.f22863b = bVar;
    }

    public final com.google.android.libraries.navigation.internal.di.o a() {
        return this.f22874m.a();
    }

    public final void b() {
        Iterator it = this.f22864c.keySet().iterator();
        while (it.hasNext()) {
            ((h) it.next()).a(this.f22865d);
        }
    }

    public final void c() {
        Iterator it = this.f22864c.keySet().iterator();
        while (it.hasNext()) {
            ((h) it.next()).b(this.f22867f, this.f22868g, this.f22873l, this.f22876o, this.f22877p, this.f22869h, this.f22870i);
        }
    }

    public final void d() {
        this.f22866e = Float.NaN;
    }

    public final void e(float f7) {
        float f8 = this.f22875n;
        int i7 = (int) f7;
        if (Float.isNaN(f8) || Math.abs(f7 - f8) > 10.0f || com.google.android.libraries.navigation.internal.dd.o.a(i7) >= 3) {
            this.f22865d = com.google.android.libraries.navigation.internal.dd.o.a(i7);
            b();
            this.f22875n = f7;
        }
        this.f22866e = f7;
    }

    public final void f(int i7, int i8) {
        this.f22876o = i7;
        this.f22877p = i8;
    }
}
