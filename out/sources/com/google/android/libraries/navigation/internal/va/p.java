package com.google.android.libraries.navigation.internal.va;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.aco.at;
import com.google.android.libraries.navigation.internal.aef.Cif;
import com.google.android.libraries.navigation.internal.aef.id;
import com.google.android.libraries.navigation.internal.bs.ac;
import com.google.android.libraries.navigation.internal.bs.af;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.bs.cj;
import com.google.android.libraries.navigation.internal.ro.eu;
import com.google.android.libraries.navigation.internal.sc.ab;
import com.google.android.libraries.navigation.internal.sc.ae;
import com.google.android.libraries.navigation.internal.sc.z;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.ze.as;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
final class p implements as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.uu.f f37850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bh f37851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ u f37852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.rm.f f37853d;

    public p(u uVar, com.google.android.libraries.navigation.internal.rm.f fVar, com.google.android.libraries.navigation.internal.uu.f fVar2, bh bhVar) {
        this.f37853d = fVar;
        this.f37850a = fVar2;
        this.f37851b = bhVar;
        this.f37852c = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        com.google.android.libraries.navigation.internal.rm.f fVar = this.f37853d;
        if (fVar != null) {
            fVar.a();
        }
        if (th instanceof z) {
            this.f37850a.a(com.google.android.libraries.navigation.internal.uu.c.NETWORK_ERROR);
        } else if (th instanceof s) {
            this.f37850a.a(com.google.android.libraries.navigation.internal.uu.c.LOCATION_DISABLED);
        } else if (!(th instanceof TimeoutException)) {
            this.f37850a.a(com.google.android.libraries.navigation.internal.uu.c.NO_ROUTE_FOUND);
        }
        this.f37852c.e();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ec A[Catch: ExecutionException -> 0x0177, PHI: r3
  0x00ec: PHI (r3v13 com.google.android.libraries.navigation.internal.yc.er) = 
  (r3v9 com.google.android.libraries.navigation.internal.yc.er)
  (r3v22 com.google.android.libraries.navigation.internal.yc.er)
 binds: [B:58:0x0134, B:38:0x00ea] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #3 {ExecutionException -> 0x0177, blocks: (B:20:0x004c, B:22:0x0070, B:23:0x0072, B:39:0x00ec, B:60:0x0137, B:69:0x0176, B:68:0x0173, B:64:0x016d), top: B:88:0x004c, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x016d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[Catch: ExecutionException -> 0x0177, SYNTHETIC, TRY_LEAVE, TryCatch #3 {ExecutionException -> 0x0177, blocks: (B:20:0x004c, B:22:0x0070, B:23:0x0072, B:39:0x00ec, B:60:0x0137, B:69:0x0176, B:68:0x0173, B:64:0x016d), top: B:88:0x004c, inners: #2 }] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) throws Throwable {
        boolean z6;
        Throwable th;
        er erVarP;
        ae aeVar = (ae) obj;
        com.google.android.libraries.navigation.internal.rm.f fVar = this.f37853d;
        if (fVar != null) {
            fVar.a();
        }
        ac acVar = aeVar.f35155c;
        if (acVar != null && !acVar.m()) {
            if (acVar.g() == at.WAYPOINT_FAILURE) {
                this.f37850a.a(com.google.android.libraries.navigation.internal.uu.c.WAYPOINT_ERROR);
            } else if (acVar.g() == at.NO_ROUTES_FOUND) {
                this.f37850a.a(com.google.android.libraries.navigation.internal.uu.c.NO_ROUTE_FOUND);
            } else if (acVar.g() == at.NAVIGATION_NOT_ALLOWED) {
                this.f37850a.a(com.google.android.libraries.navigation.internal.uu.c.NAVIGATION_DISALLOWED);
            }
            this.f37852c.e();
            return;
        }
        try {
            ab abVar = (ab) ax.l(this.f37851b);
            Objects.requireNonNull(abVar);
            com.google.android.libraries.navigation.internal.uu.f fVar2 = this.f37850a;
            u uVar = this.f37852c;
            Objects.requireNonNull(acVar);
            com.google.android.libraries.navigation.internal.bv.b bVarB = uVar.f37861d.b(abVar);
            id idVarD = uVar.f37861d.d(bVarB);
            com.google.android.libraries.navigation.internal.acs.b bVar = bVarB.f21317a.f17163s;
            if (bVar == null) {
                bVar = com.google.android.libraries.navigation.internal.acs.b.f14729a;
            }
            boolean z7 = bVar.f14731b;
            er erVar = bVarB.f21321e;
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("DirectionsFetcherImpl.refineWaypoints()");
            if (z7) {
                boolean z8 = dVarB == null;
                try {
                    er erVarA = com.google.android.libraries.navigation.internal.bw.j.a(acVar, uVar.f37858a);
                    int i7 = ((lr) erVarA).f40144c;
                    cg[] cgVarArr = new cg[i7];
                    try {
                        cgVarArr[0] = com.google.android.libraries.navigation.internal.bw.k.a(acVar.k(), uVar.f37858a, (cg) erVar.get(0), acVar.h(0));
                        for (int i8 = 1; i8 < ((lr) erVarA).f40144c - 1; i8++) {
                            cgVarArr[i8] = (cg) erVarA.get(i8);
                        }
                        cgVarArr[i7 - 1] = com.google.android.libraries.navigation.internal.bw.k.a(acVar.k(), uVar.f37858a, (cg) erVar.get(erVar.size() - 1), acVar.h(acVar.d() - 1));
                        erVarP = er.p(cgVarArr);
                        if (dVarB != null) {
                            Trace.endSection();
                        }
                        com.google.android.libraries.navigation.internal.bs.ae aeVar2 = new com.google.android.libraries.navigation.internal.bs.ae();
                        aeVar2.f20887a = acVar;
                        aeVar2.f20888b = bVarB.a();
                        aeVar2.d(erVarP);
                        aeVar2.c(bVarB.f21317a);
                        aeVar2.a(bVarB.f21318b);
                        aeVar2.f20895i = uVar.f37862e.g().toEpochMilli();
                        aeVar2.b(idVarD);
                        fVar2.b(new af(aeVar2));
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        z6 = z8;
                        if (true != z6) {
                            throw th;
                        }
                        try {
                            Trace.endSection();
                            throw th;
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                            throw th;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } else {
                z6 = dVarB == null;
                try {
                    int iD = acVar.d();
                    cj.a(iD);
                    cg[] cgVarArr2 = new cg[iD];
                    ar.a(erVar.size() == iD);
                    for (int i9 = 0; i9 < iD; i9++) {
                        cgVarArr2[i9] = com.google.android.libraries.navigation.internal.bw.k.a(acVar.k(), uVar.f37858a, (cg) erVar.get(i9), acVar.h(i9));
                    }
                    erVarP = er.p(cgVarArr2);
                    if (dVarB != null) {
                        Trace.endSection();
                    }
                    com.google.android.libraries.navigation.internal.bs.ae aeVar3 = new com.google.android.libraries.navigation.internal.bs.ae();
                    aeVar3.f20887a = acVar;
                    aeVar3.f20888b = bVarB.a();
                    aeVar3.d(erVarP);
                    aeVar3.c(bVarB.f21317a);
                    aeVar3.a(bVarB.f21318b);
                    aeVar3.f20895i = uVar.f37862e.g().toEpochMilli();
                    aeVar3.b(idVarD);
                    fVar2.b(new af(aeVar3));
                } catch (Throwable th5) {
                    th = th5;
                    if (true != z6) {
                        throw th;
                    }
                    Trace.endSection();
                    throw th;
                }
            }
        } catch (ExecutionException unused) {
        }
        if (acVar != null) {
            u uVar2 = this.f37852c;
            if (((eu) uVar2.f37863f.a()).e()) {
                Cif cif = acVar.f20879a.f17223g;
                if (cif == null) {
                    cif = Cif.f17206a;
                }
                if ((cif.f17208b & 1) != 0) {
                    ((eu) uVar2.f37863f.a()).c(cif.f17209c, cif.f17210d);
                }
            }
        }
        this.f37852c.e();
    }
}
