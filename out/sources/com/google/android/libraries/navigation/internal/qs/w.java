package com.google.android.libraries.navigation.internal.qs;

import android.graphics.Bitmap;
import com.google.android.libraries.navigation.internal.ace.cq;
import com.google.android.libraries.navigation.internal.ace.cr;
import com.google.android.libraries.navigation.internal.ace.da;
import com.google.android.libraries.navigation.internal.ace.db;
import com.google.android.libraries.navigation.internal.ace.eh;
import com.google.android.libraries.navigation.internal.ace.fv;
import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.nu.as;
import com.google.android.libraries.navigation.internal.ya.ao;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ge;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f33876a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u f33879d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f33878c = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33877b = false;

    public w(u uVar) {
        this.f33879d = uVar;
        this.f33876a = uVar.b();
    }

    public final c a(com.google.android.libraries.navigation.internal.nx.d dVar) {
        c cVarA;
        c cVar = (c) this.f33878c.get(dVar);
        if (cVar != null) {
            return cVar;
        }
        com.google.android.libraries.navigation.internal.qm.g gVar = (com.google.android.libraries.navigation.internal.qm.g) dVar;
        int iB = gVar.b() - 1;
        if (iB == 0) {
            cVarA = this.f33879d.a(((com.google.android.libraries.navigation.internal.qm.e) gVar).a().f11938c);
        } else if (iB != 1) {
            this.f33877b = true;
            ge geVarA = ((com.google.android.libraries.navigation.internal.qm.d) gVar).a();
            em emVarJ = er.j(geVarA.size());
            nj njVarListIterator = geVarA.entrySet().listIterator();
            while (njVarListIterator.hasNext()) {
                Map.Entry entry = (Map.Entry) njVarListIterator.next();
                emVarJ.h(new ao((Integer) entry.getKey(), (Bitmap) entry.getValue()));
            }
            d dVar2 = this.f33876a;
            final er erVarO = er.o(emVarJ.g());
            cVarA = ((r) dVar2).a(new i() { // from class: com.google.android.libraries.navigation.internal.qs.g
                /* JADX WARN: Bottom block not found for handler: all -> 0x0088 */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.libraries.navigation.internal.qs.i
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void a(com.google.android.libraries.navigation.internal.nu.as r12) {
                    /*
                        r11 = this;
                        r0 = r12
                        com.google.android.libraries.navigation.internal.ow.gt r0 = (com.google.android.libraries.navigation.internal.ow.gt) r0
                        java.util.concurrent.atomic.AtomicInteger r0 = r0.f30837b
                        com.google.android.libraries.navigation.internal.yc.er r1 = r1
                        int r0 = r0.getAndIncrement()
                        int r2 = r1.size()
                        com.google.android.libraries.navigation.internal.ps.ai[] r6 = new com.google.android.libraries.navigation.internal.ps.ai[r2]
                        int r2 = r1.size()
                        byte[] r7 = new byte[r2]
                        r2 = 0
                    L18:
                        int r3 = r1.size()
                        if (r2 >= r3) goto L52
                        java.lang.Object r3 = r1.get(r2)
                        com.google.android.libraries.navigation.internal.ya.ao r3 = (com.google.android.libraries.navigation.internal.ya.ao) r3
                        java.lang.Object r4 = r3.f39444a
                        java.lang.Integer r4 = (java.lang.Integer) r4
                        java.lang.Object r3 = r3.f39445b
                        android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
                        if (r4 != 0) goto L31
                        com.google.android.libraries.navigation.internal.nu.an r12 = com.google.android.libraries.navigation.internal.ow.he.f30858b
                        return
                    L31:
                        if (r3 != 0) goto L36
                        com.google.android.libraries.navigation.internal.nu.an r12 = com.google.android.libraries.navigation.internal.ow.he.f30858b
                        return
                    L36:
                        com.google.android.libraries.navigation.internal.ps.ah r5 = new com.google.android.libraries.navigation.internal.ps.ah
                        r5.<init>()
                        com.google.android.libraries.navigation.internal.ps.ab r8 = new com.google.android.libraries.navigation.internal.ps.ab
                        r8.<init>(r3)
                        r5.f32362p = r8
                        com.google.android.libraries.navigation.internal.ps.ai r3 = new com.google.android.libraries.navigation.internal.ps.ai
                        r3.<init>(r5)
                        r6[r2] = r3
                        byte r3 = r4.byteValue()
                        r7[r2] = r3
                        int r2 = r2 + 1
                        goto L18
                    L52:
                        java.lang.String r1 = "createMapStyleAndAddToNamespace-zooms"
                        com.google.android.libraries.navigation.internal.nk.d r1 = com.google.android.libraries.navigation.internal.nk.e.b(r1)
                        com.google.android.libraries.navigation.internal.ow.dr r2 = new com.google.android.libraries.navigation.internal.ow.dr     // Catch: java.lang.Throwable -> L88
                        com.google.android.libraries.navigation.internal.ps.bn r10 = new com.google.android.libraries.navigation.internal.ps.bn     // Catch: java.lang.Throwable -> L88
                        r3 = r12
                        com.google.android.libraries.navigation.internal.ow.gt r3 = (com.google.android.libraries.navigation.internal.ow.gt) r3     // Catch: java.lang.Throwable -> L88
                        boolean r9 = r3.f30840e     // Catch: java.lang.Throwable -> L88
                        r4 = 0
                        r8 = 0
                        r3 = r10
                        r3.<init>(r4, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L88
                        r3 = r12
                        com.google.android.libraries.navigation.internal.ow.gt r3 = (com.google.android.libraries.navigation.internal.ow.gt) r3     // Catch: java.lang.Throwable -> L88
                        r2.<init>(r3, r10, r0)     // Catch: java.lang.Throwable -> L88
                        r0 = r12
                        com.google.android.libraries.navigation.internal.ow.gt r0 = (com.google.android.libraries.navigation.internal.ow.gt) r0     // Catch: java.lang.Throwable -> L88
                        com.google.android.libraries.navigation.internal.afb.ez r0 = r0.f30836a     // Catch: java.lang.Throwable -> L88
                        monitor-enter(r0)     // Catch: java.lang.Throwable -> L88
                        com.google.android.libraries.navigation.internal.ow.gt r12 = (com.google.android.libraries.navigation.internal.ow.gt) r12     // Catch: java.lang.Throwable -> L85
                        com.google.android.libraries.navigation.internal.afb.ez r12 = r12.f30836a     // Catch: java.lang.Throwable -> L85
                        int r3 = r2.f30632e     // Catch: java.lang.Throwable -> L85
                        long r3 = (long) r3     // Catch: java.lang.Throwable -> L85
                        r12.a(r3, r2)     // Catch: java.lang.Throwable -> L85
                        monitor-exit(r0)     // Catch: java.lang.Throwable -> L85
                        if (r1 == 0) goto L84
                        androidx.tracing.Trace.endSection()
                    L84:
                        return
                    L85:
                        r12 = move-exception
                        monitor-exit(r0)     // Catch: java.lang.Throwable -> L85
                        throw r12     // Catch: java.lang.Throwable -> L88
                    L88:
                        r12 = move-exception
                        if (r1 == 0) goto L93
                        androidx.tracing.Trace.endSection()     // Catch: java.lang.Throwable -> L8f
                        goto L93
                    L8f:
                        r0 = move-exception
                        r12.addSuppressed(r0)
                    L93:
                        throw r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.qs.g.a(com.google.android.libraries.navigation.internal.nu.as):void");
                }
            }, new k() { // from class: com.google.android.libraries.navigation.internal.qs.h
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.libraries.navigation.internal.qs.k
                public final fy a(q qVar) {
                    fv fvVar = (fv) fy.f12099a.q();
                    er erVar = erVarO;
                    int size = erVar.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        ao aoVar = (ao) erVar.get(i7);
                        da daVar = (da) db.f11764a.q();
                        int iIntValue = ((Integer) aoVar.f39444a).intValue();
                        if (!daVar.f15117b.G()) {
                            daVar.x();
                        }
                        db dbVar = (db) daVar.f15117b;
                        dbVar.f11766b |= 1;
                        dbVar.f11767c = iIntValue;
                        eh ehVar = (eh) com.google.android.libraries.navigation.internal.ace.em.f11905a.q();
                        cq cqVar = (cq) cr.f11706a.q();
                        String strA = qVar.f33863b.a((Bitmap) aoVar.f39445b);
                        qVar.f33862a.add(strA);
                        if (!cqVar.f15117b.G()) {
                            cqVar.x();
                        }
                        cr crVar = (cr) cqVar.f15117b;
                        crVar.f11708b |= 1;
                        crVar.f11709c = strA;
                        ehVar.c(cqVar);
                        if (!daVar.f15117b.G()) {
                            daVar.x();
                        }
                        db dbVar2 = (db) daVar.f15117b;
                        com.google.android.libraries.navigation.internal.ace.em emVar = (com.google.android.libraries.navigation.internal.ace.em) ehVar.v();
                        emVar.getClass();
                        dbVar2.f11769e = emVar;
                        dbVar2.f11766b |= 4;
                        fvVar.c(daVar);
                    }
                    return (fy) fvVar.v();
                }
            });
        } else {
            this.f33877b = true;
            d dVar3 = this.f33876a;
            final fy fyVarA = ((com.google.android.libraries.navigation.internal.qm.f) gVar).a();
            cVarA = ((r) dVar3).a(new i() { // from class: com.google.android.libraries.navigation.internal.qs.e
                @Override // com.google.android.libraries.navigation.internal.qs.i
                public final void a(as asVar) {
                    asVar.b(fyVarA);
                }
            }, new k() { // from class: com.google.android.libraries.navigation.internal.qs.f
                @Override // com.google.android.libraries.navigation.internal.qs.k
                public final fy a(q qVar) {
                    return fyVarA;
                }
            });
        }
        Map map = this.f33878c;
        ar.q(cVarA);
        map.put(dVar, cVarA);
        return cVarA;
    }
}
