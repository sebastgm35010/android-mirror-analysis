package com.google.android.libraries.navigation.internal.nw;

import com.google.android.libraries.navigation.internal.ace.da;
import com.google.android.libraries.navigation.internal.ace.db;
import com.google.android.libraries.navigation.internal.ace.eh;
import com.google.android.libraries.navigation.internal.ace.em;
import com.google.android.libraries.navigation.internal.ace.fv;
import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.nu.au;

/* JADX INFO: loaded from: classes4.dex */
final class n extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ q f29677a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ace.b f29678c;

    /* JADX WARN: Illegal instructions before constructor call */
    public n(q qVar, com.google.android.libraries.navigation.internal.ace.b bVar) {
        this.f29677a = qVar;
        au auVar = qVar.f29685a;
        fv fvVar = (fv) fy.f12099a.q();
        da daVar = (da) db.f11764a.q();
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar = (db) daVar.f15117b;
        dbVar.f11766b |= 1;
        dbVar.f11767c = 0;
        eh ehVar = (eh) em.f11905a.q();
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        em emVar = (em) ehVar.f15117b;
        emVar.f11915j = bVar.f11546j;
        emVar.f11907b |= 128;
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar2 = (db) daVar.f15117b;
        em emVar2 = (em) ehVar.v();
        emVar2.getClass();
        dbVar2.f11769e = emVar2;
        dbVar2.f11766b |= 4;
        fvVar.c(daVar);
        super(qVar, auVar.a((fy) fvVar.v()));
        this.f29678c = bVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nw.p
    protected final void c() {
        synchronized (this.f29677a) {
            this.f29677a.f29687c.remove(this.f29678c);
        }
    }
}
