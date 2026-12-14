package com.google.android.libraries.navigation.internal.pa;

import com.google.android.libraries.geo.mapcore.api.model.ap;
import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.cm;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements com.google.android.libraries.navigation.internal.oo.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f30992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f30993b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oo.d f30996e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final cm f30998g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f30994c = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ap f30997f = new ap(new com.google.android.libraries.geo.mapcore.api.model.z(), new com.google.android.libraries.geo.mapcore.api.model.z());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f30995d = new n();

    public o(com.google.android.libraries.navigation.internal.oo.d dVar, cm cmVar) {
        this.f30996e = dVar;
        this.f30998g = cmVar;
    }

    private static bx e(bx bxVar, com.google.android.libraries.navigation.internal.pb.c cVar) {
        return bxVar.g(cVar.f31047e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.oo.d
    public final long a(com.google.android.libraries.navigation.internal.oj.t tVar, List list) {
        long j7;
        synchronized (this.f30995d) {
            try {
                synchronized (this.f30994c) {
                    try {
                        if (this.f30993b != null) {
                            long j8 = this.f30995d.f30991f;
                            if (tVar.u().f30062k >= 17.0f) {
                                n nVar = this.f30995d;
                                nVar.f30991f = this.f30996e.a(tVar, nVar.f30986a);
                            } else {
                                n nVar2 = this.f30995d;
                                nVar2.f30991f = -1L;
                                nVar2.f30986a.clear();
                            }
                            if (this.f30992a || this.f30995d.f30991f != j8) {
                                this.f30992a = false;
                                this.f30995d.f30987b.clear();
                                this.f30995d.f30988c.clear();
                                this.f30995d.f30989d.clear();
                                byte[] bArr = this.f30998g.a(tVar.r(), an.GMM_VECTOR_BASE).f32661c;
                                int length = bArr.length;
                                byte b7 = -1;
                                if (length != 0) {
                                    b7 = bArr[length - 1];
                                }
                                synchronized (this.f30994c) {
                                    try {
                                        k kVar = this.f30993b;
                                        if (kVar != null) {
                                            for (int i7 = 0; i7 < this.f30995d.f30986a.size(); i7++) {
                                                bx bxVar = (bx) this.f30995d.f30986a.get(i7);
                                                bxVar.i(this.f30997f);
                                                for (com.google.android.libraries.navigation.internal.pb.b bVar : kVar.f30984c) {
                                                    if (bVar.f31041c.b(this.f30997f)) {
                                                        com.google.android.libraries.navigation.internal.pb.a aVar = bVar.f31040b;
                                                        com.google.android.libraries.navigation.internal.pb.c cVarA = kVar.a(aVar);
                                                        if (cVarA != null) {
                                                            bx bxVarE = e(bxVar, cVarA);
                                                            if (bxVarE.f32585a > b7 || aVar == null || !cVarA.equals(aVar.a())) {
                                                                this.f30995d.f30987b.add(bxVarE);
                                                            } else {
                                                                this.f30995d.f30988c.add(bxVarE);
                                                            }
                                                        }
                                                        if (aVar != null && aVar.equals(kVar.f30982a)) {
                                                            nk it = aVar.f31034b.iterator();
                                                            while (it.hasNext()) {
                                                                com.google.android.libraries.navigation.internal.pb.c cVar = (com.google.android.libraries.navigation.internal.pb.c) it.next();
                                                                if (bxVar.f32585a > b7 || !cVar.equals(aVar.a())) {
                                                                    if (!cVar.equals(cVarA)) {
                                                                        this.f30995d.f30989d.add(e(bxVar, cVar));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            this.f30995d.f30990e++;
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                list.clear();
                list.addAll(this.f30995d.f30987b);
                j7 = this.f30995d.f30990e;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return j7;
    }

    @Override // com.google.android.libraries.navigation.internal.oo.d
    public final float b(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        this.f30996e.b(zVar);
        return 22.0f;
    }

    @Override // com.google.android.libraries.navigation.internal.oo.d
    public final bx c(bx bxVar, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        return this.f30996e.c(bxVar, zVar);
    }

    @Override // com.google.android.libraries.navigation.internal.oo.d
    public final List d(bx bxVar, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        return this.f30996e.d(bxVar, zVar);
    }
}
