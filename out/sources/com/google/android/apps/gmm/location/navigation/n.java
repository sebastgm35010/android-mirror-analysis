package com.google.android.apps.gmm.location.navigation;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f2672a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    bf f2679h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2673b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2674c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2675d = -5000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2676e = -5000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f2677f = -5000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f2678g = -5000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f2680i = -900;

    public n(com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f2672a = bVar;
    }

    public static boolean e(long j7, long j8) {
        return j7 - j8 >= 2000;
    }

    public static boolean f(long j7, long j8) {
        return j7 - j8 >= 5000;
    }

    public final void a(long j7, int i7, double d7) {
        bf bfVar;
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        if (j7 - this.f2680i >= 900 && e(j7, this.f2678g) && this.f2673b && (bfVar = this.f2679h) != null) {
            this.f2680i = j7;
            com.google.android.libraries.navigation.internal.abt.u uVar = (com.google.android.libraries.navigation.internal.abt.u) com.google.android.libraries.navigation.internal.abt.v.f11104a.q();
            if (!uVar.f15117b.G()) {
                uVar.x();
            }
            com.google.android.libraries.navigation.internal.abt.v vVar = (com.google.android.libraries.navigation.internal.abt.v) uVar.f15117b;
            vVar.f11106b |= 1;
            vVar.f11107c = i7;
            if (!Double.isNaN(d7)) {
                if (!uVar.f15117b.G()) {
                    uVar.x();
                }
                com.google.android.libraries.navigation.internal.abt.v vVar2 = (com.google.android.libraries.navigation.internal.abt.v) uVar.f15117b;
                vVar2.f11106b |= 2;
                vVar2.f11108d = d7;
            }
            com.google.android.libraries.navigation.internal.abt.av avVar = (com.google.android.libraries.navigation.internal.abt.av) com.google.android.libraries.navigation.internal.abt.aw.f10946a.q();
            if (!avVar.f15117b.G()) {
                avVar.x();
            }
            com.google.android.libraries.navigation.internal.adh.bi biVar = avVar.f15117b;
            com.google.android.libraries.navigation.internal.abt.aw awVar = (com.google.android.libraries.navigation.internal.abt.aw) biVar;
            awVar.f10948b |= 1;
            awVar.f10951e = j7;
            if (!biVar.G()) {
                avVar.x();
            }
            com.google.android.libraries.navigation.internal.abt.aw awVar2 = (com.google.android.libraries.navigation.internal.abt.aw) avVar.f15117b;
            com.google.android.libraries.navigation.internal.abt.v vVar3 = (com.google.android.libraries.navigation.internal.abt.v) uVar.v();
            vVar3.getClass();
            awVar2.f10950d = vVar3;
            awVar2.f10949c = 6;
            bfVar.b((com.google.android.libraries.navigation.internal.abt.aw) avVar.v());
        }
    }

    public final void b(long j7, int i7, float f7) {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        a(j7, i7, this.f2674c ? f7 : Double.NaN);
    }

    public final void c(long j7, int i7) {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        a(j7, i7, Double.NaN);
    }

    public final void d(bf bfVar) {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        this.f2679h = bfVar;
    }
}
