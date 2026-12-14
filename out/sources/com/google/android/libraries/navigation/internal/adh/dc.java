package com.google.android.libraries.navigation.internal.adh;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class dc implements dr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cy f15207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ef f15208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f15209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final as f15210d;

    public dc(ef efVar, as asVar, cy cyVar) {
        this.f15208b = efVar;
        this.f15209c = asVar.j(cyVar);
        this.f15210d = asVar;
        this.f15207a = cyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final int a(Object obj) {
        ef efVar = this.f15208b;
        int iB = efVar.b(efVar.d(obj));
        if (!this.f15209c) {
            return iB;
        }
        av avVarB = this.f15210d.b(obj);
        int iA = avVarB.f15076b.a();
        int iB2 = 0;
        for (int i7 = 0; i7 < iA; i7++) {
            iB2 += avVarB.b(avVarB.f15076b.e(i7));
        }
        Iterator it = avVarB.f15076b.b().iterator();
        while (it.hasNext()) {
            iB2 += avVarB.b((Map.Entry) it.next());
        }
        return iB + iB2;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final int b(Object obj) {
        int iHashCode = this.f15208b.d(obj).hashCode();
        return this.f15209c ? (iHashCode * 53) + this.f15210d.b(obj).hashCode() : iHashCode;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final Object e() {
        cy cyVar = this.f15207a;
        return cyVar instanceof bi ? ((bi) cyVar).u() : cyVar.ak().w();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final void f(Object obj) {
        this.f15208b.m(obj);
        this.f15210d.f(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final void g(Object obj, Object obj2) {
        dt.n(this.f15208b, obj, obj2);
        if (this.f15209c) {
            dt.m(this.f15210d, obj, obj2);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final void h(Object obj, dl dlVar, ar arVar) throws IOException {
        boolean zP;
        ef efVar = this.f15208b;
        Object objC = efVar.c(obj);
        as asVar = this.f15210d;
        av avVarC = asVar.c(obj);
        while (dlVar.c() != Integer.MAX_VALUE) {
            try {
                int i7 = ((ad) dlVar).f15043b;
                int i8 = 0;
                if (i7 != eu.f15314a) {
                    if (eu.b(i7) == 2) {
                        Object objD = asVar.d(arVar, this.f15207a, eu.a(i7));
                        if (objD != null) {
                            asVar.g(dlVar, objD, arVar, avVarC);
                        } else {
                            zP = efVar.r(objC, dlVar, 0);
                        }
                    } else {
                        zP = dlVar.P();
                    }
                    if (!zP) {
                        break;
                    }
                } else {
                    Object objD2 = null;
                    x xVarO = null;
                    while (dlVar.c() != Integer.MAX_VALUE) {
                        int i9 = ((ad) dlVar).f15043b;
                        if (i9 == eu.f15316c) {
                            i8 = dlVar.i();
                            objD2 = asVar.d(arVar, this.f15207a, i8);
                        } else if (i9 == eu.f15317d) {
                            if (objD2 != null) {
                                asVar.g(dlVar, objD2, arVar, avVarC);
                            } else {
                                xVarO = dlVar.o();
                            }
                        } else if (!dlVar.P()) {
                            break;
                        }
                    }
                    if (((ad) dlVar).f15043b != eu.f15315b) {
                        throw new cc("Protocol message end-group tag did not match expected tag.");
                    }
                    if (xVarO != null) {
                        if (objD2 != null) {
                            asVar.h(xVarO, objD2, arVar, avVarC);
                        } else {
                            efVar.k(objC, i8, xVarO);
                        }
                    }
                }
            } catch (Throwable th) {
                efVar.n(obj, objC);
                throw th;
            }
        }
        efVar.n(obj, objC);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c2 A[EDGE_INSN: B:57:0x00c2->B:33:0x00c2 BREAK  A[LOOP:1: B:18:0x0068->B:60:0x0068], SYNTHETIC] */
    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final void i(Object obj, byte[] bArr, int i7, int i8, h hVar) throws IOException {
        bi biVar = (bi) obj;
        eg egVar = biVar.an;
        if (egVar == eg.f15265a) {
            egVar = new eg();
            biVar.an = egVar;
        }
        av avVarG = ((be) obj).g();
        Object objD = null;
        while (i7 < i8) {
            int iM = i.m(bArr, i7, hVar);
            int i9 = hVar.f15320a;
            if (i9 == eu.f15314a) {
                int i10 = 0;
                x xVar = null;
                while (iM < i8) {
                    iM = i.m(bArr, iM, hVar);
                    int i11 = hVar.f15320a;
                    int iA = eu.a(i11);
                    int iB = eu.b(i11);
                    if (iA == 2) {
                        if (iB != 0) {
                            if (i11 != eu.f15315b) {
                                break;
                                break;
                            }
                            iM = i.s(i11, bArr, iM, i8, hVar);
                        } else {
                            iM = i.m(bArr, iM, hVar);
                            i10 = hVar.f15320a;
                            objD = this.f15210d.d(hVar.f15323d, this.f15207a, i10);
                        }
                    } else {
                        if (iA == 3) {
                            if (objD != null) {
                                bh bhVar = (bh) objD;
                                iM = i.g(di.f15213a.a(bhVar.f15125c.getClass()), bArr, iM, i8, hVar);
                                avVarG.m(bhVar.f15126d, hVar.f15322c);
                            } else if (iB == 2) {
                                iM = i.d(bArr, iM, hVar);
                                xVar = (x) hVar.f15322c;
                            }
                        }
                        if (i11 != eu.f15315b) {
                            break;
                        } else {
                            iM = i.s(i11, bArr, iM, i8, hVar);
                        }
                    }
                }
                if (xVar != null) {
                    egVar.e(eu.c(i10, 2), xVar);
                }
                i7 = iM;
            } else if (eu.b(i9) == 2) {
                Object objD2 = this.f15210d.d(hVar.f15323d, this.f15207a, eu.a(i9));
                if (objD2 != null) {
                    bh bhVar2 = (bh) objD2;
                    i7 = i.g(di.f15213a.a(bhVar2.f15125c.getClass()), bArr, iM, i8, hVar);
                    avVarG.m(bhVar2.f15126d, hVar.f15322c);
                } else {
                    i7 = i.l(i9, bArr, iM, i8, egVar, hVar);
                }
                objD = objD2;
            } else {
                i7 = i.s(i9, bArr, iM, i8, hVar);
            }
        }
        if (i7 != i8) {
            throw new cc("Failed to parse the message.");
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final void j(Object obj, ev evVar) throws IOException {
        Iterator itD = this.f15210d.b(obj).d();
        while (itD.hasNext()) {
            Map.Entry entry = (Map.Entry) itD.next();
            bg bgVar = (bg) entry.getKey();
            if (bgVar.c() != et.MESSAGE || bgVar.d()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof cf) {
                evVar.m(bgVar.a(), ((ch) ((cf) entry).f15167a.getValue()).a());
            } else {
                evVar.m(bgVar.a(), entry.getValue());
            }
        }
        ef efVar = this.f15208b;
        efVar.p(efVar.d(obj), evVar);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final boolean k(Object obj, Object obj2) {
        ef efVar = this.f15208b;
        if (!efVar.d(obj).equals(efVar.d(obj2))) {
            return false;
        }
        if (this.f15209c) {
            return this.f15210d.b(obj).equals(this.f15210d.b(obj2));
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final boolean l(Object obj) {
        return this.f15210d.b(obj).i();
    }
}
