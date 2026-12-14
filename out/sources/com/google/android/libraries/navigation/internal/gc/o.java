package com.google.android.libraries.navigation.internal.gc;

import com.google.android.libraries.navigation.internal.di.ap;
import com.google.android.libraries.navigation.internal.di.aq;
import com.google.android.libraries.navigation.internal.ju.u;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.google.android.libraries.navigation.internal.yu.ae;
import com.google.android.libraries.navigation.internal.yu.ag;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private aq f24778a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private aq f24779b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f24780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u f24781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u f24782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ju.p f24783f;

    public o() {
        i();
    }

    private static float h(aq aqVar, aq aqVar2) {
        com.google.android.libraries.navigation.internal.di.o oVar = (com.google.android.libraries.navigation.internal.di.o) aqVar;
        double d7 = oVar.f22704b;
        com.google.android.libraries.navigation.internal.di.o oVar2 = (com.google.android.libraries.navigation.internal.di.o) aqVar2;
        double d8 = oVar2.f22704b;
        if (d7 == d8 && oVar.f22705c == oVar2.f22705c) {
            return 0.0f;
        }
        return ap.a(d7, oVar.f22705c, d8, oVar2.f22705c);
    }

    private final void i() {
        this.f24781d = new u(100.0f);
        this.f24782e = new u(10000.0f);
        this.f24783f = new com.google.android.libraries.navigation.internal.ju.p();
    }

    final synchronized float a() {
        aq aqVar;
        aq aqVar2 = this.f24778a;
        if (aqVar2 != null && (aqVar = this.f24779b) != null) {
            return h(aqVar, aqVar2);
        }
        return 0.0f;
    }

    final synchronized ae b() {
        return this.f24781d.a();
    }

    final synchronized ae c() {
        return this.f24782e.a();
    }

    final synchronized ag d() {
        return this.f24783f.a();
    }

    final synchronized void e() {
        i();
        this.f24778a = null;
        this.f24779b = null;
        this.f24780c = 0L;
    }

    final synchronized void f(aq aqVar, long j7) {
        try {
            if (this.f24778a == null) {
                this.f24778a = aqVar;
            } else {
                this.f24782e.b(j7 - this.f24780c);
                this.f24783f.b(h(aqVar, this.f24779b));
            }
            this.f24781d.b(((com.google.android.libraries.navigation.internal.di.o) aqVar).f22706d);
            this.f24779b = aqVar;
            this.f24780c = j7;
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized boolean g() {
        return this.f24781d.f26994a > 0 && this.f24782e.f26994a > 0;
    }

    public final synchronized String toString() {
        ak akVarB;
        akVarB = al.b(this);
        akVarB.g("accuracyTracker", this.f24781d);
        akVarB.g("locationFixAgeTracker", this.f24782e);
        akVarB.g("locationDistanceTracker", this.f24783f);
        return akVarB.toString();
    }
}
