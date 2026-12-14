package com.google.android.libraries.navigation.internal.dp;

import com.google.android.libraries.navigation.internal.adh.ac;
import com.google.android.libraries.navigation.internal.adh.ad;
import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.adh.di;
import com.google.android.libraries.navigation.internal.adh.dr;
import com.google.android.libraries.navigation.internal.adh.ee;
import com.google.android.libraries.navigation.internal.adh.x;
import com.google.android.libraries.navigation.internal.adm.c;
import com.google.android.libraries.navigation.internal.dq.d;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.zz.f;
import com.google.android.libraries.navigation.internal.zz.h;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference f23124a = new AtomicReference("Needs to be loaded from perstistent storage.");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.dq.a f23125b;

    public a(com.google.android.libraries.navigation.internal.dq.a aVar) {
        this.f23125b = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.fz.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String b() throws cc {
        f fVar;
        String str = (String) this.f23124a.get();
        if (am.a(str, "Needs to be loaded from perstistent storage.")) {
            com.google.android.libraries.navigation.internal.adm.b bVar = this.f23125b.a().f15403c;
            if (bVar == null) {
                bVar = com.google.android.libraries.navigation.internal.adm.b.f15394a;
            }
            if ((bVar.f15396b & 2) != 0) {
                str = bVar.f15398d;
            } else {
                h hVar = bVar.f15399e;
                if (hVar == null) {
                    hVar = h.f42821a;
                }
                com.google.android.libraries.navigation.internal.zz.d dVar = hVar.f42823b;
                if (dVar == null) {
                    dVar = com.google.android.libraries.navigation.internal.zz.d.f42813a;
                }
                if (dVar.f42815b.A()) {
                    fVar = f.f42816a;
                } else {
                    try {
                        x xVar = dVar.f42815b;
                        ar arVar = ar.f15069a;
                        di diVar = di.f15213a;
                        ar arVar2 = ar.f15069a;
                        f fVar2 = f.f42816a;
                        ac acVarK = xVar.k();
                        bi biVarU = fVar2.u();
                        try {
                            try {
                                try {
                                    try {
                                        dr drVarB = di.f15213a.b(biVarU);
                                        drVarB.h(biVarU, ad.p(acVarK), arVar2);
                                        drVarB.f(biVarU);
                                        try {
                                            acVarK.z(0);
                                            bi.I(biVarU);
                                            fVar = (f) biVarU;
                                        } catch (cc e7) {
                                            throw e7;
                                        }
                                    } catch (IOException e8) {
                                        if (e8.getCause() instanceof cc) {
                                            throw ((cc) e8.getCause());
                                        }
                                        throw new cc(e8);
                                    }
                                } catch (RuntimeException e9) {
                                    if (e9.getCause() instanceof cc) {
                                        throw ((cc) e9.getCause());
                                    }
                                    throw e9;
                                }
                            } catch (cc e10) {
                                if (e10.f15145a) {
                                    throw new cc(e10);
                                }
                                throw e10;
                            }
                        } catch (ee e11) {
                            throw e11.a();
                        }
                    } catch (cc unused) {
                        fVar = f.f42816a;
                    }
                }
                str = new com.google.android.libraries.navigation.internal.vx.a(fVar, hVar).a().f42819c;
            }
            if (true == str.isEmpty()) {
                str = null;
            }
            this.f23124a.set(str);
        }
        return str;
    }

    @Override // com.google.android.libraries.navigation.internal.fz.b
    public final /* synthetic */ void c(Object obj, Object obj2) {
        com.google.android.libraries.navigation.internal.adm.d dVarA;
        c cVar;
        synchronized (this) {
            try {
                String strB = b();
                boolean zA = am.a(strB, obj);
                boolean z6 = !am.a(strB, obj2);
                if (!zA && !z6) {
                    this.f23124a.set(obj);
                    do {
                        dVarA = this.f23125b.a();
                        com.google.android.libraries.navigation.internal.adm.b bVar = dVarA.f15403c;
                        if (bVar == null) {
                            bVar = com.google.android.libraries.navigation.internal.adm.b.f15394a;
                        }
                        String str = bVar.f15398d;
                        if (!str.equals(obj2) && (!str.isEmpty() || obj2 != null)) {
                            break;
                        }
                        com.google.android.libraries.navigation.internal.adm.b bVar2 = dVarA.f15403c;
                        if (bVar2 == null) {
                            bVar2 = com.google.android.libraries.navigation.internal.adm.b.f15394a;
                        }
                        bb bbVar = (bb) bVar2.H(5);
                        bbVar.z(bVar2);
                        com.google.android.libraries.navigation.internal.adm.a aVar = (com.google.android.libraries.navigation.internal.adm.a) bbVar;
                        if (!aVar.f15117b.G()) {
                            aVar.x();
                        }
                        bi biVar = aVar.f15117b;
                        com.google.android.libraries.navigation.internal.adm.b bVar3 = (com.google.android.libraries.navigation.internal.adm.b) biVar;
                        bVar3.f15399e = null;
                        bVar3.f15396b &= -17;
                        if (obj == null) {
                            if (!biVar.G()) {
                                aVar.x();
                            }
                            com.google.android.libraries.navigation.internal.adm.b bVar4 = (com.google.android.libraries.navigation.internal.adm.b) aVar.f15117b;
                            bVar4.f15396b &= -3;
                            bVar4.f15398d = com.google.android.libraries.navigation.internal.adm.b.f15394a.f15398d;
                        } else {
                            if (!biVar.G()) {
                                aVar.x();
                            }
                            com.google.android.libraries.navigation.internal.adm.b bVar5 = (com.google.android.libraries.navigation.internal.adm.b) aVar.f15117b;
                            bVar5.f15396b |= 2;
                            bVar5.f15398d = (String) obj;
                        }
                        bb bbVar2 = (bb) dVarA.H(5);
                        bbVar2.z(dVarA);
                        cVar = (c) bbVar2;
                        if (!cVar.f15117b.G()) {
                            cVar.x();
                        }
                        com.google.android.libraries.navigation.internal.adm.d dVar = (com.google.android.libraries.navigation.internal.adm.d) cVar.f15117b;
                        com.google.android.libraries.navigation.internal.adm.b bVar6 = (com.google.android.libraries.navigation.internal.adm.b) aVar.v();
                        bVar6.getClass();
                        dVar.f15403c = bVar6;
                        dVar.f15402b |= 1;
                    } while (!this.f23125b.b(an.i(dVarA), (com.google.android.libraries.navigation.internal.adm.d) cVar.v()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
