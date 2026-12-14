package com.google.android.libraries.navigation.internal.ks;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.TransactionTooLargeException;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.kq.an;
import com.google.android.libraries.navigation.internal.kq.ao;
import com.google.android.libraries.navigation.internal.kq.aq;
import com.google.android.libraries.navigation.internal.kq.ar;
import com.google.android.libraries.navigation.internal.kq.as;
import com.google.android.libraries.navigation.internal.kv.ac;
import com.google.android.libraries.navigation.internal.yc.nj;
import com.google.android.libraries.navigation.internal.ze.bh;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
final class g extends com.google.android.libraries.navigation.internal.kw.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f27809a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kq.f f27810h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, com.google.android.libraries.navigation.internal.kq.f fVar, com.google.android.libraries.navigation.internal.kv.s sVar) {
        super(com.google.android.libraries.navigation.internal.kq.e.f27755d, sVar);
        this.f27809a = hVar;
        this.f27810h = fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kw.q
    protected final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.kv.y a(ac acVar) {
        return acVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:182:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00af  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.kw.l
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void c(i iVar) throws Throwable {
        ArrayList arrayList;
        int i7;
        bh bhVar;
        com.google.android.libraries.navigation.internal.kq.q qVar;
        com.google.android.libraries.navigation.internal.aee.f fVar;
        int i8;
        long jLongValue;
        long jA;
        f fVar2 = new f(this);
        try {
            com.google.android.libraries.navigation.internal.kq.f fVarA = this.f27810h;
            Iterator it = ((com.google.android.libraries.navigation.internal.kq.k) ((com.google.android.libraries.navigation.internal.kq.j) fVarA).f27768a).f27784p.iterator();
            while (it.hasNext()) {
                fVarA = ((com.google.android.libraries.navigation.internal.kq.i) it.next()).a((com.google.android.libraries.navigation.internal.kq.j) fVarA);
            }
            Iterator it2 = com.google.android.libraries.navigation.internal.kq.k.f27783o.iterator();
            while (it2.hasNext()) {
                fVarA = ((com.google.android.libraries.navigation.internal.kq.i) it2.next()).a((com.google.android.libraries.navigation.internal.kq.j) fVarA);
            }
            com.google.android.libraries.navigation.internal.aee.a aVar = fVarA.f27769b;
            String str = fVarA.f27775h;
            int i9 = ((com.google.android.libraries.navigation.internal.aee.b) aVar.f15117b).f16075e;
            ao aoVar = null;
            if (str == null || str.isEmpty()) {
                str = null;
            }
            an anVar = fVarA.f27768a.f27758e;
            if (str == null) {
                arrayList = new ArrayList();
            } else {
                List<com.google.android.libraries.navigation.internal.aee.p> listA = ((v) anVar).a(str);
                ArrayList arrayList2 = new ArrayList();
                for (com.google.android.libraries.navigation.internal.aee.p pVar : listA) {
                    if ((pVar.f16126b & 1) == 0 || (i7 = pVar.f16127c) == 0 || i7 == i9) {
                        arrayList2.add(pVar);
                    }
                }
                arrayList = arrayList2;
            }
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (it3.hasNext()) {
                    com.google.android.libraries.navigation.internal.aee.p pVar2 = (com.google.android.libraries.navigation.internal.aee.p) it3.next();
                    String str2 = pVar2.f16128d;
                    Context context = ((v) anVar).f27826d;
                    if (com.google.android.libraries.navigation.internal.mv.a.b(context)) {
                        jLongValue = 0;
                    } else {
                        if (v.f27823c == null) {
                            if (context != null) {
                                if (v.f27822b == null) {
                                    v.f27822b = Boolean.valueOf(com.google.android.libraries.navigation.internal.lf.d.b(context).f28277a.checkCallingOrSelfPermission("com.google.android.providers.gsf.permission.READ_GSERVICES") == 0);
                                }
                                v.f27823c = v.f27822b.booleanValue() ? Long.valueOf(com.google.android.libraries.navigation.internal.lz.c.b(context.getContentResolver())) : 0L;
                            } else {
                                jLongValue = 0;
                            }
                        }
                        jLongValue = v.f27823c.longValue();
                    }
                    if (str2 == null || str2.isEmpty()) {
                        jA = m.a(ByteBuffer.allocate(8).putLong(jLongValue).array());
                    } else {
                        byte[] bytes = str2.getBytes(v.f27821a);
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bytes.length + 8);
                        byteBufferAllocate.put(bytes);
                        byteBufferAllocate.putLong(jLongValue);
                        jA = m.a(byteBufferAllocate.array());
                    }
                    long j7 = pVar2.f16129e;
                    Iterator it4 = it3;
                    long j8 = pVar2.f16130f;
                    if (j7 >= 0 && j8 > 0) {
                        if ((jA >= 0 ? jA % j8 : (((Long.MAX_VALUE % j8) + 1) + ((jA & Long.MAX_VALUE) % j8)) % j8) >= j7) {
                            i(ac.f27907a);
                            return;
                        }
                    }
                    it3 = it4;
                } else {
                    try {
                        if (!fVarA.f27778k) {
                            com.google.android.libraries.navigation.internal.kq.n nVar = fVarA.f27768a.f27764k;
                            com.google.android.libraries.navigation.internal.kq.p pVarA = nVar != null ? nVar.a() : null;
                            if (pVarA != null && (fVar = ((com.google.android.libraries.navigation.internal.kq.g) pVarA).f27780a) != com.google.android.libraries.navigation.internal.aee.f.LOGGER_OVERRIDE_PROVIDER && fVar != com.google.android.libraries.navigation.internal.aee.f.LOGGER_DEFERRING_PROVIDER) {
                                pVarA = null;
                            }
                            if (pVarA == null || ((com.google.android.libraries.navigation.internal.kq.g) pVarA).f27780a != com.google.android.libraries.navigation.internal.aee.f.LOGGER_OVERRIDE_PROVIDER) {
                                com.google.android.libraries.navigation.internal.kq.p pVar3 = fVarA.f27776i;
                                if (pVar3 != null && pVar3.a() == com.google.android.libraries.navigation.internal.aee.f.CPS_APP_PROCESS_GLOBAL_PROVIDER) {
                                    fVarA.c(pVar3);
                                } else if (pVarA != null) {
                                    fVarA.c(pVarA);
                                } else if (pVar3 != null) {
                                    fVarA.c(pVar3);
                                }
                            } else {
                                fVarA.c(pVarA);
                            }
                            if (!fVarA.f27768a.c() && (bhVar = fVarA.f27777j) != null) {
                                try {
                                    qVar = (com.google.android.libraries.navigation.internal.kq.q) bhVar.get();
                                } catch (InterruptedException | ExecutionException unused) {
                                    qVar = null;
                                }
                                if (qVar != null) {
                                    com.google.android.libraries.navigation.internal.aee.g gVar = ((com.google.android.libraries.navigation.internal.aee.b) fVarA.f27769b.f15117b).f16079i;
                                    if (gVar == null) {
                                        gVar = com.google.android.libraries.navigation.internal.aee.g.f16101a;
                                    }
                                    bb bbVar = (bb) gVar.H(5);
                                    bbVar.z(gVar);
                                    com.google.android.libraries.navigation.internal.aee.d dVar = (com.google.android.libraries.navigation.internal.aee.d) bbVar;
                                    com.google.android.libraries.navigation.internal.aee.g gVar2 = ((com.google.android.libraries.navigation.internal.aee.b) fVarA.f27769b.f15117b).f16079i;
                                    if (gVar2 == null) {
                                        gVar2 = com.google.android.libraries.navigation.internal.aee.g.f16101a;
                                    }
                                    com.google.android.libraries.navigation.internal.zz.f fVar3 = gVar2.f16106e;
                                    if (fVar3 == null) {
                                        fVar3 = com.google.android.libraries.navigation.internal.zz.f.f42816a;
                                    }
                                    bb bbVar2 = (bb) fVar3.H(5);
                                    bbVar2.z(fVar3);
                                    com.google.android.libraries.navigation.internal.zz.e eVar = (com.google.android.libraries.navigation.internal.zz.e) bbVar2;
                                    String strB = qVar.b();
                                    if (!eVar.f15117b.G()) {
                                        eVar.x();
                                    }
                                    com.google.android.libraries.navigation.internal.zz.f fVar4 = (com.google.android.libraries.navigation.internal.zz.f) eVar.f15117b;
                                    strB.getClass();
                                    fVar4.f42819c = strB;
                                    com.google.android.libraries.navigation.internal.zz.b bVarA = qVar.a();
                                    if (!eVar.f15117b.G()) {
                                        eVar.x();
                                    }
                                    com.google.android.libraries.navigation.internal.zz.f fVar5 = (com.google.android.libraries.navigation.internal.zz.f) eVar.f15117b;
                                    bVarA.getClass();
                                    fVar5.f42820d = bVarA;
                                    fVar5.f42818b |= 1;
                                    if (!dVar.f15117b.G()) {
                                        dVar.x();
                                    }
                                    com.google.android.libraries.navigation.internal.aee.g gVar3 = (com.google.android.libraries.navigation.internal.aee.g) dVar.f15117b;
                                    com.google.android.libraries.navigation.internal.zz.f fVar6 = (com.google.android.libraries.navigation.internal.zz.f) eVar.v();
                                    fVar6.getClass();
                                    gVar3.f16106e = fVar6;
                                    gVar3.f16103b |= 4;
                                    com.google.android.libraries.navigation.internal.aee.g gVar4 = (com.google.android.libraries.navigation.internal.aee.g) dVar.v();
                                    com.google.android.libraries.navigation.internal.aee.a aVar2 = fVarA.f27769b;
                                    if (!aVar2.f15117b.G()) {
                                        aVar2.x();
                                    }
                                    com.google.android.libraries.navigation.internal.aee.b bVar = (com.google.android.libraries.navigation.internal.aee.b) aVar2.f15117b;
                                    gVar4.getClass();
                                    bVar.f16079i = gVar4;
                                    bVar.f16072b |= 134217728;
                                }
                            }
                            fVarA.f27778k = true;
                        }
                        try {
                            com.google.android.libraries.navigation.internal.aee.a aVar3 = ((com.google.android.libraries.navigation.internal.kq.j) fVarA).f27769b;
                            com.google.android.libraries.navigation.internal.adh.x xVarK = ((com.google.android.libraries.navigation.internal.kq.j) fVarA).f27781m.k();
                            if (!aVar3.f15117b.G()) {
                                aVar3.x();
                            }
                            com.google.android.libraries.navigation.internal.aee.b bVar2 = (com.google.android.libraries.navigation.internal.aee.b) aVar3.f15117b;
                            bVar2.f16072b |= 2048;
                            bVar2.f16076f = xVarK;
                            com.google.android.libraries.navigation.internal.aee.b bVar3 = (com.google.android.libraries.navigation.internal.aee.b) ((com.google.android.libraries.navigation.internal.kq.j) fVarA).f27769b.v();
                            com.google.android.libraries.navigation.internal.kq.e eVar2 = ((com.google.android.libraries.navigation.internal.kq.j) fVarA).f27768a;
                            String str3 = ((com.google.android.libraries.navigation.internal.kq.k) eVar2).f27762i;
                            Context context2 = ((com.google.android.libraries.navigation.internal.kq.k) eVar2).f27759f;
                            int i10 = -1;
                            if (com.google.android.libraries.navigation.internal.kq.e.f27752a == -1) {
                                synchronized (com.google.android.libraries.navigation.internal.kq.e.class) {
                                    if (com.google.android.libraries.navigation.internal.kq.e.f27752a == -1) {
                                        try {
                                            com.google.android.libraries.navigation.internal.kq.e.f27752a = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode;
                                        } catch (PackageManager.NameNotFoundException unused2) {
                                        }
                                    }
                                }
                            }
                            int i11 = com.google.android.libraries.navigation.internal.kq.e.f27752a;
                            String str4 = ((com.google.android.libraries.navigation.internal.kq.j) fVarA).f27775h;
                            int iD = fVarA.d();
                            ar arVar = ((com.google.android.libraries.navigation.internal.kq.k) ((com.google.android.libraries.navigation.internal.kq.j) fVarA).f27768a).f27763j;
                            boolean zA = arVar.a(as.ANDROID_ID);
                            boolean zEquals = arVar.equals(ar.f27737b);
                            int i12 = iD - 1;
                            if (iD == 0) {
                                throw null;
                            }
                            if (arVar.equals(ar.f27736a)) {
                                i8 = 0;
                            } else {
                                nj njVarListIterator = arVar.f27739d.listIterator();
                                while (njVarListIterator.hasNext()) {
                                    i10 &= ~((as) njVarListIterator.next()).f27745e;
                                }
                                i8 = i10;
                            }
                            y yVar = new y(str3, i11, -1, null, zA, str4, zEquals, i12, null, false, i8);
                            byte[] bArrM = bVar3.m();
                            int[] iArrD = com.google.android.libraries.navigation.internal.kq.e.d(null);
                            int[] iArrD2 = com.google.android.libraries.navigation.internal.kq.e.d(((com.google.android.libraries.navigation.internal.kq.j) fVarA).f27771d);
                            ArrayList arrayList3 = ((com.google.android.libraries.navigation.internal.kq.j) fVarA).f27772e;
                            com.google.android.libraries.navigation.internal.ls.l[] lVarArr = arrayList3 != null ? (com.google.android.libraries.navigation.internal.ls.l[]) arrayList3.toArray(com.google.android.libraries.navigation.internal.kq.e.f27753b) : null;
                            Set set = ((com.google.android.libraries.navigation.internal.kq.j) fVarA).f27774g;
                            ao aoVar2 = new ao(yVar, bVar3, bArrM, iArrD, null, iArrD2, lVarArr, true, set != null ? (String[]) set.toArray(com.google.android.libraries.navigation.internal.kq.e.f27754c) : null, bVar3.f16075e, null);
                            aq aqVar = ((com.google.android.libraries.navigation.internal.kq.j) fVarA).f27782n;
                            if (aqVar != null) {
                                com.google.android.libraries.navigation.internal.aee.b bVar4 = aoVar2.f27734l;
                                com.google.android.libraries.navigation.internal.ya.ar.q(bVar4);
                                aqVar.a(bVar4.f16076f);
                                aoVar2.f27731i = new w(true);
                            }
                            aoVar = aoVar2;
                            if (aoVar == null) {
                                e(new ac(10, "MessageProducer"));
                                return;
                            }
                            try {
                                ((q) iVar.u()).f(fVar2, aoVar);
                                if (((Boolean) this.f27809a.f27811a.a()).booleanValue()) {
                                    this.f27809a.b(t.b().a());
                                    return;
                                }
                                return;
                            } catch (TransactionTooLargeException unused3) {
                                this.f27809a.b(new a(Arrays.asList(new r(aoVar.f27723a.f27833f, 31004, 1))));
                                return;
                            } catch (RemoteException e7) {
                                e = e7;
                                if (((Boolean) this.f27809a.f27811a.a()).booleanValue()) {
                                    t.b().c(new r(aoVar.f27723a.f27833f, 1003, 1));
                                }
                                throw e;
                            } catch (RuntimeException e8) {
                                e = e8;
                                if (((Boolean) this.f27809a.f27811a.a()).booleanValue()) {
                                    t.b().c(new r(aoVar.f27723a.f27833f, 1003, 1));
                                }
                                throw e;
                            }
                        } catch (RuntimeException unused4) {
                        }
                    } catch (RuntimeException unused5) {
                        e(new ac(10, "ResolveComplianceData"));
                        return;
                    }
                }
            }
        } catch (RuntimeException unused6) {
            e(new ac(10, "EventModifier"));
        }
    }
}
