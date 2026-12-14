package com.google.android.apps.gmm.location.navigation;

import android.os.Build;
import com.google.android.libraries.navigation.internal.yc.fu;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final fu f2436c = fu.s("SM-S921B", "SM-S921N", "SM-S926B", "SM-S926N", "SM-A556B", "SM-A556S", "SM-A556E", "SM-A5560", "SM-A556D", "SM-A556J");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final float f2437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.kc.a f2438b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f2439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f2440e;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f2448m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2449n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f2450o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.di.o f2452q;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2441f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2442g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2443h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2444i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2445j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2446k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f2447l = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f2451p = false;

    public a(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.kc.a aVar, k kVar) {
        this.f2448m = bVar;
        this.f2438b = aVar;
        this.f2437a = (float) kVar.a("base_location_hardware_fixup_step_gps_accuracy", 2.0d, 1.0d);
        this.f2439d = (float) kVar.a("base_location_hardware_fixup_step_gps_speed_accuracy", 0.5d, 0.10000000149011612d);
        this.f2440e = (float) kVar.a("base_location_hardware_fixup_step_gps_bearing_accuracy", 1.0d, 0.05000000074505806d);
        a();
    }

    private final boolean e() {
        return this.f2448m.c() - this.f2447l > 4000;
    }

    protected final void a() {
        this.f2445j = -1;
        this.f2446k = 0;
        this.f2441f = false;
        this.f2442g = false;
        this.f2443h = false;
        this.f2447l = -1L;
        this.f2450o = false;
        this.f2449n = false;
        this.f2452q = null;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d4  */
    protected final boolean b(com.google.android.libraries.navigation.internal.di.n nVar) {
        if (nVar.n()) {
            float f7 = nVar.f22686i;
            if (f7 > 510.0f || f7 < 0.0f) {
                ((com.google.android.libraries.navigation.internal.kb.j) this.f2438b.a(com.google.android.libraries.navigation.internal.kd.ag.f27341k)).b(5);
                return false;
            }
        }
        if (nVar.i() && nVar.f22681d > 1000.0f) {
            ((com.google.android.libraries.navigation.internal.kb.j) this.f2438b.a(com.google.android.libraries.navigation.internal.kd.ag.f27341k)).b(6);
            return false;
        }
        double d7 = nVar.f22682e;
        if (!Double.isNaN(d7) && (d7 < -10000.0d || d7 > 18000.0d)) {
            ((com.google.android.libraries.navigation.internal.kb.j) this.f2438b.a(com.google.android.libraries.navigation.internal.kd.ag.f27341k)).b(7);
            return false;
        }
        double d8 = nVar.f22679b;
        if (Math.abs(d8) <= 90.0d) {
            double d9 = nVar.f22680c;
            if (Math.abs(d9) <= 180.0d) {
                if (d8 == 0.0d && d9 == 0.0d) {
                    ((com.google.android.libraries.navigation.internal.kb.j) this.f2438b.a(com.google.android.libraries.navigation.internal.kd.ag.f27341k)).b(9);
                    return false;
                }
                if (this.f2450o) {
                    if (nVar.i() && nVar.f22681d == 0.0f) {
                        if (f2436c.contains(Build.MODEL)) {
                            nVar.f22681d = 1.0f;
                            return true;
                        }
                        ((com.google.android.libraries.navigation.internal.kb.j) this.f2438b.a(com.google.android.libraries.navigation.internal.kd.ag.f27341k)).b(10);
                        return false;
                    }
                } else if (nVar.i() && nVar.f22681d > 0.0f) {
                    this.f2450o = true;
                    if (nVar.i()) {
                        if (f2436c.contains(Build.MODEL)) {
                            nVar.f22681d = 1.0f;
                            return true;
                        }
                        ((com.google.android.libraries.navigation.internal.kb.j) this.f2438b.a(com.google.android.libraries.navigation.internal.kd.ag.f27341k)).b(10);
                        return false;
                    }
                }
                return true;
            }
        }
        ((com.google.android.libraries.navigation.internal.kb.j) this.f2438b.a(com.google.android.libraries.navigation.internal.kd.ag.f27341k)).b(8);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0170  */
    /* JADX WARN: Code duplicated, block: B:143:0x021f  */
    /* JADX WARN: Code duplicated, block: B:90:0x012e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0159  */
    public boolean c(com.google.android.libraries.navigation.internal.di.n nVar) {
        boolean z6;
        com.google.android.libraries.navigation.internal.di.o oVar;
        com.google.android.libraries.navigation.internal.di.o oVar2;
        int i7;
        float f7;
        int i8;
        this.f2446k++;
        if (!b(nVar)) {
            return true;
        }
        nVar.d().f22726c = this.f2451p;
        if (!nVar.e().a()) {
            if (nVar.f22699v) {
                i8 = nVar.f22700w;
                this.f2444i = Math.max(this.f2444i, i8);
                this.f2443h = true;
            } else {
                i8 = -1;
            }
            int iMax = (!e() || i8 < 0) ? Math.max(i8, this.f2445j) : i8;
            if (iMax >= 0) {
                nVar.w(iMax);
            } else if (!this.f2443h) {
                nVar.w(-2);
            }
            if (nVar.e().f22729c > 0 || nVar.e().f22730d ? !((!this.f2441f || !e() || i8 != -1) && (nVar.e().f22729c >= 3 || nVar.e().f22730d || !this.f2442g)) : this.f2441f) {
                ((com.google.android.libraries.navigation.internal.kb.j) this.f2438b.a(com.google.android.libraries.navigation.internal.kd.ag.f27341k)).b(4);
                return true;
            }
        }
        com.google.android.libraries.navigation.internal.di.o oVar3 = this.f2452q;
        if (oVar3 != null && "Car-GPS".equals(nVar.f22678a) && !nVar.f22697t && !this.f2441f && this.f2444i == 0) {
            if (oVar3.f22704b == nVar.f22679b && oVar3.f22705c == nVar.f22680c && nVar.f22686i == 0.0f && nVar.f22684g == 0.0f) {
                nVar.c();
                return true;
            }
        }
        if (!this.f2450o && nVar.e().a() && !nVar.e().f22730d && (i7 = nVar.e().f22729c - 3) >= 0) {
            if (i7 == 0) {
                f7 = 1.0f;
            } else if (i7 == 1) {
                f7 = 0.75f;
            } else if (i7 == 2) {
                f7 = 0.5f;
            } else if (i7 != 3) {
                f7 = i7 != 4 ? 0.0f : 0.125f;
            } else {
                f7 = 0.25f;
            }
            nVar.f22681d = (int) ((f7 * 88.0f) + 8.0f);
        }
        if (nVar.i()) {
            float f8 = nVar.f22681d;
            if (f8 != 0.0f) {
                nVar.f22681d = Math.max(this.f2437a, f8);
            } else {
                nVar.f22681d = 48.12345f;
                ((com.google.android.libraries.navigation.internal.kb.j) this.f2438b.a(com.google.android.libraries.navigation.internal.kd.ag.f27341k)).b(11);
            }
        } else {
            nVar.f22681d = 48.12345f;
            ((com.google.android.libraries.navigation.internal.kb.j) this.f2438b.a(com.google.android.libraries.navigation.internal.kd.ag.f27341k)).b(11);
        }
        if (nVar.o()) {
            float f9 = nVar.f22687j;
            if (f9 != 0.0f) {
                nVar.f22687j = Math.max(this.f2439d, f9);
            } else {
                nVar.f22687j = Float.NaN;
            }
        } else {
            nVar.f22687j = Float.NaN;
        }
        if (nVar.k()) {
            float f10 = nVar.f22685h;
            if (f10 != 0.0f) {
                nVar.f22685h = Math.max(this.f2440e, f10);
            } else {
                nVar.f22685h = Float.NaN;
            }
        } else {
            nVar.f22685h = Float.NaN;
        }
        if (this.f2442g && nVar.e().a() && nVar.e().f22729c < 5 && nVar.f22681d < 96.0f && !nVar.e().f22730d) {
            nVar.f22681d = 96.0f;
        }
        if (nVar.n() && nVar.f22686i > 100.0f) {
            nVar.q();
            ((com.google.android.libraries.navigation.internal.kb.j) this.f2438b.a(com.google.android.libraries.navigation.internal.kd.ag.f27341k)).b(12);
        }
        if (!this.f2449n) {
            if (!nVar.j() || nVar.f22684g == 0.0f) {
                nVar.p();
                ((com.google.android.libraries.navigation.internal.kb.j) this.f2438b.a(com.google.android.libraries.navigation.internal.kd.ag.f27341k)).b(13);
            } else {
                this.f2449n = true;
            }
        }
        if (!nVar.n() && nVar.j()) {
            nVar.p();
            ((com.google.android.libraries.navigation.internal.kb.j) this.f2438b.a(com.google.android.libraries.navigation.internal.kd.ag.f27341k)).b(14);
        }
        if (nVar.n() && (oVar2 = this.f2452q) != null && oVar2.y()) {
            float f11 = nVar.f22686i;
            if (f11 == 0.0f || f11 != this.f2452q.f22708f) {
                z6 = false;
            } else {
                z6 = true;
            }
        } else {
            z6 = false;
        }
        boolean z7 = nVar.j() && (oVar = this.f2452q) != null && oVar.u() && nVar.f22684g == this.f2452q.f();
        if (z6 && z7) {
            nVar.q();
            nVar.p();
            ((com.google.android.libraries.navigation.internal.kb.j) this.f2438b.a(com.google.android.libraries.navigation.internal.kd.ag.f27341k)).b(15);
        }
        if (nVar.j()) {
            float f12 = nVar.f22684g;
            if (f12 < 0.0f || f12 >= 360.0f) {
                double d7 = f12 / 360.0f;
                nVar.f22684g = ((float) (d7 - Math.floor(d7))) * 360.0f;
            }
        }
        this.f2452q = nVar.c();
        return false;
    }

    protected final void d(int i7, boolean z6) {
        this.f2445j = i7;
        this.f2441f = (i7 > 0) | this.f2441f;
        this.f2442g |= i7 >= 3;
        this.f2443h = true;
        this.f2451p = z6;
        this.f2447l = this.f2448m.c();
    }
}
