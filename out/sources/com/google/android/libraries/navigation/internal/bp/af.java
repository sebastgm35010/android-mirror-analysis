package com.google.android.libraries.navigation.internal.bp;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
final class af implements com.google.android.libraries.navigation.internal.ze.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.bw.h f20593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ap f20594b;

    public af(ap apVar, com.google.android.libraries.navigation.internal.bw.h hVar) {
        this.f20593a = hVar;
        this.f20594b = apVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        boolean z6;
        int iN;
        List<ao> list = (List) obj;
        com.google.android.libraries.navigation.internal.mz.i.b();
        ap apVar = this.f20594b;
        com.google.android.libraries.navigation.internal.nu.ai aiVarU = apVar.f20619i.b().U();
        synchronized (apVar.Q) {
            try {
                if (this.f20593a == apVar.R.f20637a) {
                    apVar.f();
                    for (ao aoVar : list) {
                        com.google.android.libraries.navigation.internal.mz.i.b();
                        er erVarB = aoVar.b();
                        int size = erVarB.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            com.google.android.libraries.navigation.internal.nu.p pVar = (com.google.android.libraries.navigation.internal.nu.p) erVarB.get(i7);
                            aiVarU.at(pVar);
                            apVar.f20636z.add(pVar);
                        }
                        apVar.A.add(aoVar);
                    }
                    z6 = true;
                } else {
                    for (ao aoVar2 : list) {
                        com.google.android.libraries.navigation.internal.nu.au auVar = (com.google.android.libraries.navigation.internal.nu.au) apVar.f20632v.a();
                        er erVarB2 = aoVar2.b();
                        int size2 = erVarB2.size();
                        for (int i8 = 0; i8 < size2; i8++) {
                            aiVarU.c((com.google.android.libraries.navigation.internal.nu.p) erVarB2.get(i8));
                        }
                        aoVar2.d().d(null);
                        aoVar2.a().e(auVar);
                    }
                    z6 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            for (ao aoVar3 : list) {
                if (aoVar3.f()) {
                    er erVarC = aoVar3.c();
                    List<com.google.android.libraries.navigation.internal.nu.p> list2 = (List) apVar.N.get(erVarC);
                    if (list2 != null) {
                        for (com.google.android.libraries.navigation.internal.nu.p pVar2 : list2) {
                            aiVarU.e(pVar2);
                            aiVarU.c(pVar2);
                        }
                    }
                    apVar.N.put(erVarC, aoVar3.b());
                }
                er erVarB3 = aoVar3.b();
                int size3 = erVarB3.size();
                for (int i9 = 0; i9 < size3; i9++) {
                    com.google.android.libraries.navigation.internal.nu.p pVar3 = (com.google.android.libraries.navigation.internal.nu.p) erVarB3.get(i9);
                    com.google.android.libraries.navigation.internal.jp.g gVarC = apVar.C.c();
                    com.google.android.libraries.navigation.internal.ju.y yVar = new com.google.android.libraries.navigation.internal.ju.y();
                    yVar.f27003c = aoVar3.e() ? com.google.android.libraries.navigation.internal.adz.o.f16007v : com.google.android.libraries.navigation.internal.adz.o.f16008w;
                    com.google.android.libraries.navigation.internal.jp.d dVarB = gVarC.b(yVar.a());
                    if (dVarB != null) {
                        ConcurrentHashMap concurrentHashMap = apVar.O;
                        bi biVar = (bi) pVar3.r();
                        if (biVar.G()) {
                            iN = biVar.n();
                        } else {
                            int iN2 = biVar.ak;
                            if (iN2 == 0) {
                                iN2 = biVar.n();
                                biVar.ak = iN2;
                            }
                            iN = iN2;
                        }
                        concurrentHashMap.put(Integer.valueOf(iN), dVarB);
                    }
                }
                aoVar3.d().d(null);
                if (!apVar.V) {
                    apVar.V = true;
                }
            }
        }
    }
}
