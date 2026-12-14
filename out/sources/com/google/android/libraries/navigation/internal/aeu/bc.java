package com.google.android.libraries.navigation.internal.aeu;

import java.net.SocketAddress;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class bc implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f18563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bo f18564b;

    public bc(bo boVar, List list) {
        this.f18563a = list;
        this.f18564b = boVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        db dbVar;
        bi biVar = this.f18564b.f18589g;
        SocketAddress socketAddressA = biVar.a();
        biVar.f18572a = this.f18563a;
        biVar.b();
        this.f18564b.f18590h = this.f18563a;
        if (this.f18564b.f18599q.f18461a != com.google.android.libraries.navigation.internal.aer.r.READY && this.f18564b.f18599q.f18461a != com.google.android.libraries.navigation.internal.aer.r.CONNECTING) {
            dbVar = null;
            break;
        }
        bo boVar = this.f18564b;
        int i7 = 0;
        while (true) {
            bi biVar2 = boVar.f18589g;
            if (i7 < biVar2.f18572a.size()) {
                int iIndexOf = ((com.google.android.libraries.navigation.internal.aer.z) biVar2.f18572a.get(i7)).f18472b.indexOf(socketAddressA);
                if (iIndexOf == -1) {
                    i7++;
                } else {
                    biVar2.f18573b = i7;
                    biVar2.f18574c = iIndexOf;
                }
            } else {
                if (this.f18564b.f18599q.f18461a == com.google.android.libraries.navigation.internal.aer.r.READY) {
                    bo boVar2 = this.f18564b;
                    dbVar = boVar2.f18598p;
                    boVar2.f18598p = null;
                    this.f18564b.f18589g.b();
                    this.f18564b.d(com.google.android.libraries.navigation.internal.aer.r.IDLE);
                    break;
                }
                this.f18564b.f18597o.c(com.google.android.libraries.navigation.internal.aer.cl.f18433f.b("InternalSubchannel closed pending transport due to address change"));
                this.f18564b.f18597o = null;
                this.f18564b.f18589g.b();
                this.f18564b.h();
            }
            dbVar = null;
            break;
        }
        if (dbVar != null) {
            bo boVar3 = this.f18564b;
            if (boVar3.f18593k != null) {
                boVar3.f18594l.c(com.google.android.libraries.navigation.internal.aer.cl.f18433f.b("InternalSubchannel closed transport early due to address change"));
                this.f18564b.f18593k.a();
                bo boVar4 = this.f18564b;
                boVar4.f18593k = null;
                boVar4.f18594l = null;
            }
            bo boVar5 = this.f18564b;
            boVar5.f18594l = dbVar;
            boVar5.f18593k = boVar5.f18588f.a(new bb(this), 5L, TimeUnit.SECONDS, this.f18564b.f18584b);
        }
    }
}
