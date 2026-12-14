package com.google.android.libraries.navigation.environment;

/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gb.f f6001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f6002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f6003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6004d = 0;

    public s(com.google.android.libraries.navigation.internal.gb.f fVar, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2) {
        this.f6001a = fVar;
        this.f6002b = aVar;
        this.f6003c = aVar2;
    }

    private final synchronized void c() {
        try {
            if (this.f6004d == 0) {
                com.google.android.libraries.navigation.internal.gb.f fVar = this.f6001a;
                if (!fVar.f24645e) {
                    com.google.android.libraries.navigation.internal.kc.a aVar = fVar.f24643c;
                    com.google.android.libraries.navigation.internal.kd.w wVar = com.google.android.libraries.navigation.internal.kd.w.f27592a;
                    aVar.l();
                    fVar.f24645e = true;
                }
                com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
                com.google.android.libraries.navigation.internal.wa.c cVar = fVar.f24642b;
                if (cVar != null) {
                    cVar.a(fVar.f24646f);
                }
                ((com.google.android.libraries.navigation.internal.jp.n) this.f6003c.a()).k();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void d() {
        if (this.f6004d == 0) {
            ((com.google.android.libraries.navigation.internal.jp.n) this.f6003c.a()).l();
            com.google.android.libraries.navigation.internal.gb.f fVar = this.f6001a;
            com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
            com.google.android.libraries.navigation.internal.wa.c cVar = fVar.f24642b;
            if (cVar != null) {
                cVar.b(fVar.f24646f);
            }
        }
    }

    public final synchronized void a() {
        try {
            c();
            if (this.f6004d == 0) {
                ((com.google.android.libraries.navigation.internal.dd.a) this.f6002b.a()).d();
            }
            this.f6004d++;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        this.f6004d--;
        d();
        if (this.f6004d == 0) {
            ((com.google.android.libraries.navigation.internal.dd.a) this.f6002b.a()).e();
        }
    }
}
