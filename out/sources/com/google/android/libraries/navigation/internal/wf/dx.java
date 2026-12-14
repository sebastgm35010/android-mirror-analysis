package com.google.android.libraries.navigation.internal.wf;

import j$.util.DesugarTimeZone;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
final class dx implements com.google.android.libraries.navigation.internal.gh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dy f38424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ed f38425b;

    public dx(dy dyVar, ed edVar) {
        this.f38425b = edVar;
        this.f38424a = dyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gh.a
    public final void a() {
        boolean z6;
        this.f38424a.c(this.f38425b, 0);
        com.google.android.libraries.navigation.internal.wg.b bVar = this.f38424a.f38429d;
        com.google.android.libraries.navigation.internal.hi.d dVar = bVar.f38647a;
        com.google.android.libraries.navigation.internal.hi.s sVar = com.google.android.libraries.navigation.internal.hi.y.bg;
        long jB = dVar.b(sVar, 0L);
        long jB2 = bVar.f38648b.b();
        boolean z7 = true;
        if (jB == 0) {
            z6 = true;
        } else {
            TimeZone timeZone = DesugarTimeZone.getTimeZone("America/Los_Angeles");
            Calendar calendar = Calendar.getInstance(timeZone);
            calendar.setTimeInMillis(jB);
            Calendar calendar2 = Calendar.getInstance(timeZone);
            calendar2.setTimeInMillis(jB2);
            boolean z8 = (calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2)) ? false : true;
            z6 = z8 || calendar.get(5) != calendar2.get(5);
            z7 = z8;
        }
        final com.google.android.libraries.navigation.internal.wg.a aVar = new com.google.android.libraries.navigation.internal.wg.a(z6, z7, jB2);
        this.f38424a.f38429d.f38647a.q(sVar, aVar.f38646c);
        final dy dyVar = this.f38424a;
        dyVar.f38427b.Q().execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wf.du
            @Override // java.lang.Runnable
            public final void run() {
                dy dyVar2 = dyVar;
                dyVar2.f38430e.a(com.google.android.libraries.navigation.internal.ys.p.Ch);
                com.google.android.libraries.navigation.internal.wg.a aVar2 = aVar;
                if (aVar2.f38644a) {
                    dyVar2.f38430e.a(com.google.android.libraries.navigation.internal.ys.p.Ci);
                }
                if (aVar2.f38645b) {
                    dyVar2.f38430e.a(com.google.android.libraries.navigation.internal.ys.p.Cj);
                }
            }
        });
    }
}
