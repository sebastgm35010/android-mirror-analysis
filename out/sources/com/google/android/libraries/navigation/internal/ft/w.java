package com.google.android.libraries.navigation.internal.ft;

import android.location.Location;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.p002do.ai;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class w implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f24515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f24516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final bd f24517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f24518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f24519e;

    public w(com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.mb.b bVar, bd bdVar, float f7, double d7) {
        this.f24515a = eVar;
        this.f24516b = bVar;
        this.f24517c = bdVar;
        ar.a(f7 > 0.0f);
        this.f24518d = f7;
        ar.a(d7 >= 0.0d);
        this.f24519e = d7;
    }

    @Override // com.google.android.libraries.navigation.internal.ft.c
    public final void a(t tVar) {
        n nVar = new n(this.f24517c, this.f24518d, this.f24516b);
        double d7 = this.f24519e;
        boolean z6 = false;
        if (d7 > 0.0d) {
            ar.a(d7 >= 0.0d);
            nVar.f24491b = d7;
            nVar.a(0L);
        }
        long jC = this.f24516b.c();
        int i7 = 5;
        while (tVar.e()) {
            this.f24515a.b(new ai(6, 6, 30.0f, 30.0f, false));
            Location location = nVar.f24490a;
            if (z6) {
                location.setTime(this.f24516b.g().toEpochMilli());
                location.setElapsedRealtimeNanos(TimeUnit.MILLISECONDS.toNanos(this.f24516b.c()));
            }
            this.f24515a.b(new com.google.android.libraries.navigation.internal.p002do.a(location));
            tVar.f();
            tVar.g();
            long jC2 = this.f24516b.c();
            if (!z6) {
                z6 = !nVar.a(jC2 - jC);
            }
            if (z6) {
                if (i7 <= 0) {
                    return;
                } else {
                    i7--;
                }
            }
            jC = jC2;
        }
    }
}
