package com.google.android.libraries.navigation.internal.ow;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class cv implements com.google.android.libraries.navigation.internal.nu.ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cw f30537a;

    public cv(cw cwVar) {
        this.f30537a = cwVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ac
    public final void a(com.google.android.libraries.navigation.internal.oj.t tVar, com.google.android.libraries.navigation.internal.ps.aq aqVar) {
        boolean z6 = this.f30537a.f30543f.getAndSet(false) || aqVar != this.f30537a.f30545h.f30593l;
        cw cwVar = this.f30537a;
        cwVar.f30545h.f30593l = aqVar;
        synchronized (cwVar.f30538a) {
            this.f30537a.f30540c.clear();
            cw cwVar2 = this.f30537a;
            cwVar2.f30540c.addAll(cwVar2.f30539b);
            this.f30537a.f30539b.clear();
            cw cwVar3 = this.f30537a;
            List list = cwVar3.f30541d;
            List list2 = cwVar3.f30542e;
            cwVar3.f30541d = list2;
            cwVar3.f30542e = list;
            list2.clear();
        }
        Iterator it = this.f30537a.f30540c.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        int size = this.f30537a.f30542e.size();
        while (true) {
            size--;
            if (size < 0) {
                synchronized (this.f30537a.f30538a) {
                    cw cwVar4 = this.f30537a;
                    cwVar4.f30542e.addAll(cwVar4.f30541d);
                    cw cwVar5 = this.f30537a;
                    List list3 = cwVar5.f30541d;
                    cwVar5.f30541d = cwVar5.f30542e;
                    cwVar5.f30542e = list3;
                    list3.clear();
                }
                return;
            }
            if (((ab) this.f30537a.f30542e.get(size)).B()) {
                this.f30537a.f30542e.remove(size);
            } else if (z6) {
                ab abVar = (ab) this.f30537a.f30542e.get(size);
                com.google.android.libraries.navigation.internal.pf.cb cbVar = this.f30537a.f30545h.f30587f;
                com.google.android.libraries.navigation.internal.ya.ar.q(cbVar);
                cw cwVar6 = this.f30537a;
                di diVar = cwVar6.f30545h;
                abVar.C(cbVar, diVar.f30588g, diVar.f30592k, cwVar6.f30545h.f30593l);
            }
        }
    }
}
