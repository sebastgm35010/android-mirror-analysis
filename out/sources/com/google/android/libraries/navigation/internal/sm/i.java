package com.google.android.libraries.navigation.internal.sm;

import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.ed;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.yv.bf;
import com.google.android.libraries.navigation.internal.yv.bg;
import com.google.android.libraries.navigation.internal.yv.bh;
import com.google.android.libraries.navigation.internal.yv.ck;
import com.google.android.libraries.navigation.internal.yv.cl;
import com.google.android.libraries.navigation.internal.yv.cn;
import com.google.android.libraries.navigation.internal.yv.fd;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final aa f35761a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35766f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ac f35769i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ac f35770j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final e f35771k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35767g = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f35768h = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f35762b = new EnumMap(cn.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f35763c = new EnumMap(cn.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f35764d = new ArrayList();

    public i(com.google.android.libraries.navigation.internal.ir.e eVar, aa aaVar, ac acVar, ac acVar2, e eVar2) {
        this.f35761a = aaVar;
        this.f35769i = acVar;
        this.f35770j = acVar2;
        this.f35771k = eVar2;
        fv fvVar = new fv();
        fvVar.b(com.google.android.libraries.navigation.internal.p002do.g.class, new j(com.google.android.libraries.navigation.internal.p002do.g.class, this, ap.NAVIGATION_INTERNAL));
        eVar.c(this, fvVar.a());
    }

    private static boolean c(cn cnVar) {
        int iOrdinal = cnVar.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return false;
        }
        if (iOrdinal == 3 || iOrdinal == 4) {
            return true;
        }
        throw new RuntimeException();
    }

    public final cl a(cn cnVar, boolean z6, long j7, com.google.android.libraries.navigation.internal.di.o oVar) {
        ck ckVar = (ck) cl.f41601a.q();
        if (!ckVar.f15117b.G()) {
            ckVar.x();
        }
        cl clVar = (cl) ckVar.f15117b;
        clVar.f41603b |= 2;
        clVar.f41605d = z6;
        ed edVarB = com.google.android.libraries.navigation.internal.adj.d.b(j7);
        if (!ckVar.f15117b.G()) {
            ckVar.x();
        }
        cl clVar2 = (cl) ckVar.f15117b;
        edVarB.getClass();
        clVar2.f41606e = edVarB;
        clVar2.f41603b |= 4;
        if (!ckVar.f15117b.G()) {
            ckVar.x();
        }
        cl clVar3 = (cl) ckVar.f15117b;
        clVar3.f41604c = cnVar.f41626f;
        clVar3.f41603b |= 1;
        com.google.android.libraries.navigation.internal.aed.a aVar = (com.google.android.libraries.navigation.internal.aed.a) com.google.android.libraries.navigation.internal.aed.b.f16060a.q();
        double d7 = oVar.f22704b;
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        bi biVar = aVar.f15117b;
        ((com.google.android.libraries.navigation.internal.aed.b) biVar).f16062b = d7;
        double d8 = oVar.f22705c;
        if (!biVar.G()) {
            aVar.x();
        }
        ((com.google.android.libraries.navigation.internal.aed.b) aVar.f15117b).f16063c = d8;
        if (!ckVar.f15117b.G()) {
            ckVar.x();
        }
        cl clVar4 = (cl) ckVar.f15117b;
        com.google.android.libraries.navigation.internal.aed.b bVar = (com.google.android.libraries.navigation.internal.aed.b) aVar.v();
        bVar.getClass();
        clVar4.f41607f = bVar;
        clVar4.f41603b |= 8;
        if (oVar.s()) {
            float f7 = oVar.f22706d;
            if (f7 > 0.0f) {
                int iRound = Math.round(f7 * 10.0f);
                if (!ckVar.f15117b.G()) {
                    ckVar.x();
                }
                bi biVar2 = ckVar.f15117b;
                cl clVar5 = (cl) biVar2;
                clVar5.f41603b |= 32;
                clVar5.f41609h = iRound;
                if (!biVar2.G()) {
                    ckVar.x();
                }
                cl clVar6 = (cl) ckVar.f15117b;
                clVar6.f41603b |= 64;
                clVar6.f41610i = 68;
            }
        }
        al alVar = this.f35771k.f35735h;
        if (!ckVar.f15117b.G()) {
            ckVar.x();
        }
        cl clVar7 = (cl) ckVar.f15117b;
        clVar7.f41611j = alVar.f14776k;
        clVar7.f41603b |= 128;
        if (oVar.u() && (c(cnVar) || (oVar.y() && oVar.f22708f >= 3.0f))) {
            int iRound2 = Math.round(oVar.f());
            if (!ckVar.f15117b.G()) {
                ckVar.x();
            }
            cl clVar8 = (cl) ckVar.f15117b;
            clVar8.f41603b |= 512;
            clVar8.f41613l = iRound2;
        }
        if (oVar.y()) {
            int iRound3 = Math.round(oVar.f22708f * 10.0f);
            if (!ckVar.f15117b.G()) {
                ckVar.x();
            }
            cl clVar9 = (cl) ckVar.f15117b;
            clVar9.f41603b |= 1024;
            clVar9.f41614m = iRound3;
        }
        if (oVar.t()) {
            int iRound4 = (int) Math.round(oVar.f22707e);
            if (!ckVar.f15117b.G()) {
                ckVar.x();
            }
            cl clVar10 = (cl) ckVar.f15117b;
            clVar10.f41603b |= 2048;
            clVar10.f41615n = iRound4;
        }
        if (this.f35768h != -1 && oVar.k() - this.f35768h < 1500) {
            int i7 = this.f35767g;
            if (!ckVar.f15117b.G()) {
                ckVar.x();
            }
            cl clVar11 = (cl) ckVar.f15117b;
            clVar11.f41603b |= 8192;
            clVar11.f41617p = i7;
        }
        int i8 = this.f35770j.f35710a;
        if (!ckVar.f15117b.G()) {
            ckVar.x();
        }
        cl clVar12 = (cl) ckVar.f15117b;
        clVar12.f41603b |= 32768;
        clVar12.f41618q = i8;
        if (c(cnVar)) {
            boolean zD = oVar.o().d();
            if (!ckVar.f15117b.G()) {
                ckVar.x();
            }
            cl clVar13 = (cl) ckVar.f15117b;
            clVar13.f41603b |= 256;
            clVar13.f41612k = zD;
            long j8 = oVar.o().f22614r;
            if (j8 != -1) {
                if (!ckVar.f15117b.G()) {
                    ckVar.x();
                }
                cl clVar14 = (cl) ckVar.f15117b;
                clVar14.f41603b |= 16;
                clVar14.f41608g = j8;
            }
        }
        return (cl) ckVar.v();
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0267  */
    /* JADX WARN: Code duplicated, block: B:124:0x026f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0287  */
    /* JADX WARN: Code duplicated, block: B:205:0x041d  */
    /* JADX WARN: Code duplicated, block: B:207:0x0425  */
    /* JADX WARN: Code duplicated, block: B:210:0x043e  */
    /* JADX WARN: Code duplicated, block: B:386:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:388:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:392:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:393:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:398:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:400:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:403:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:407:0x081a  */
    /* JADX WARN: Code duplicated, block: B:410:0x0821  */
    /* JADX WARN: Code duplicated, block: B:412:0x082d  */
    /* JADX WARN: Code duplicated, block: B:415:0x0837  */
    /* JADX WARN: Code duplicated, block: B:417:0x083d  */
    /* JADX WARN: Code duplicated, block: B:420:0x084a  */
    public final void b(cl clVar) {
        long j7;
        int i7;
        boolean z6;
        fd fdVarA;
        boolean z7;
        int i8;
        bh bhVar;
        int iO;
        int iO2;
        cn cnVarB = cn.b(clVar.f41604c);
        if (cnVarB == null) {
            cnVarB = cn.UNKNOWN;
        }
        bh bhVar2 = bh.f41525a;
        bg bgVar = (bg) bhVar2.q();
        ab abVar = (ab) this.f35762b.get(cnVarB);
        if (abVar == null) {
            ab abVar2 = new ab(this.f35761a, this.f35771k, this.f35769i);
            this.f35762b.put(cnVarB, abVar2);
            abVar = abVar2;
        }
        Map map = this.f35763c;
        cn cnVarB2 = cn.b(clVar.f41604c);
        if (cnVarB2 == null) {
            cnVarB2 = cn.UNKNOWN;
        }
        bg bgVar2 = (bg) map.get(cnVarB2);
        boolean z8 = bgVar2 == null;
        if (bgVar2 == null) {
            bgVar2 = (bg) bhVar2.q();
            Map map2 = this.f35763c;
            cn cnVarB3 = cn.b(clVar.f41604c);
            if (cnVarB3 == null) {
                cnVarB3 = cn.UNKNOWN;
            }
            map2.put(cnVarB3, bgVar2);
        }
        boolean zC = c(cnVarB);
        ar.k(1 == (clVar.f41603b & 1));
        if (!bgVar.f15117b.G()) {
            bgVar.x();
        }
        bh bhVar3 = (bh) bgVar.f15117b;
        bhVar3.f41528c = cnVarB.f41626f;
        bhVar3.f41527b |= 1;
        if (!bgVar2.f15117b.G()) {
            bgVar2.x();
        }
        bh bhVar4 = (bh) bgVar2.f15117b;
        bhVar4.f41528c = cnVarB.f41626f;
        bhVar4.f41527b |= 1;
        ar.k((clVar.f41603b & 2) != 0);
        boolean z9 = clVar.f41605d;
        if (z8 || z9 != ((bh) bgVar2.f15117b).f41529d) {
            if (!bgVar.f15117b.G()) {
                bgVar.x();
            }
            bh bhVar5 = (bh) bgVar.f15117b;
            bhVar5.f41527b |= 2;
            bhVar5.f41529d = z9;
            if (!bgVar2.f15117b.G()) {
                bgVar2.x();
            }
            bh bhVar6 = (bh) bgVar2.f15117b;
            bhVar6.f41527b |= 2;
            bhVar6.f41529d = z9;
        }
        ar.k((clVar.f41603b & 4) != 0);
        ed edVar = clVar.f41606e;
        if (edVar == null) {
            edVar = ed.f15260a;
        }
        long jA = com.google.android.libraries.navigation.internal.adj.d.a(edVar);
        if (z8) {
            if (!bgVar.f15117b.G()) {
                bgVar.x();
            }
            bh bhVar7 = (bh) bgVar.f15117b;
            bhVar7.f41527b |= 4;
            bhVar7.f41530e = jA;
            if (!bgVar2.f15117b.G()) {
                bgVar2.x();
            }
            bh bhVar8 = (bh) bgVar2.f15117b;
            bhVar8.f41527b |= 4;
            bhVar8.f41530e = jA;
        } else {
            long j8 = jA - ((bh) bgVar2.f15117b).f41530e;
            if (j8 < 0) {
                return;
            }
            if (j8 != 0) {
                if (!bgVar.f15117b.G()) {
                    bgVar.x();
                }
                bh bhVar9 = (bh) bgVar.f15117b;
                bhVar9.f41527b |= 4;
                bhVar9.f41530e = j8;
                if (!bgVar2.f15117b.G()) {
                    bgVar2.x();
                }
                bh bhVar10 = (bh) bgVar2.f15117b;
                bhVar10.f41527b |= 4;
                bhVar10.f41530e = jA;
            }
        }
        ar.k((clVar.f41603b & 8) != 0);
        com.google.android.libraries.navigation.internal.aed.b bVar = clVar.f41607f;
        if (bVar == null) {
            bVar = com.google.android.libraries.navigation.internal.aed.b.f16060a;
        }
        int iRound = (int) Math.round(bVar.f16062b * 1.0E7d);
        if (z8) {
            if (!bgVar.f15117b.G()) {
                bgVar.x();
            }
            bh bhVar11 = (bh) bgVar.f15117b;
            bhVar11.f41527b |= 8;
            bhVar11.f41531f = iRound;
            if (!bgVar2.f15117b.G()) {
                bgVar2.x();
            }
            bh bhVar12 = (bh) bgVar2.f15117b;
            bhVar12.f41527b |= 8;
            bhVar12.f41531f = iRound;
        } else {
            int i9 = iRound - ((bh) bgVar2.f15117b).f41531f;
            if (i9 != 0) {
                if (!bgVar.f15117b.G()) {
                    bgVar.x();
                }
                bh bhVar13 = (bh) bgVar.f15117b;
                bhVar13.f41527b |= 8;
                bhVar13.f41531f = i9;
                if (!bgVar2.f15117b.G()) {
                    bgVar2.x();
                }
                bh bhVar14 = (bh) bgVar2.f15117b;
                bhVar14.f41527b |= 8;
                bhVar14.f41531f = iRound;
            }
        }
        ar.k((clVar.f41603b & 8) != 0);
        com.google.android.libraries.navigation.internal.aed.b bVar2 = clVar.f41607f;
        if (bVar2 == null) {
            bVar2 = com.google.android.libraries.navigation.internal.aed.b.f16060a;
        }
        int iRound2 = (int) Math.round(bVar2.f16063c * 1.0E7d);
        if (z8) {
            if (!bgVar.f15117b.G()) {
                bgVar.x();
            }
            bh bhVar15 = (bh) bgVar.f15117b;
            bhVar15.f41527b |= 16;
            bhVar15.f41532g = iRound2;
            if (!bgVar2.f15117b.G()) {
                bgVar2.x();
            }
            bh bhVar16 = (bh) bgVar2.f15117b;
            bhVar16.f41527b |= 16;
            bhVar16.f41532g = iRound2;
        } else {
            long j9 = ((long) iRound2) - ((long) ((bh) bgVar2.f15117b).f41532g);
            if (j9 > 1800000000) {
                j7 = -3600000000L;
            } else if (j9 <= -1800000000) {
                j7 = 3600000000L;
            } else if (j9 != 0) {
                if (!bgVar.f15117b.G()) {
                    bgVar.x();
                }
                int i10 = (int) j9;
                bh bhVar17 = (bh) bgVar.f15117b;
                bhVar17.f41527b |= 16;
                bhVar17.f41532g = i10;
                if (!bgVar2.f15117b.G()) {
                    bgVar2.x();
                }
                bh bhVar18 = (bh) bgVar2.f15117b;
                bhVar18.f41527b |= 16;
                bhVar18.f41532g = iRound2;
            }
            j9 += j7;
            if (j9 != 0) {
                if (!bgVar.f15117b.G()) {
                    bgVar.x();
                }
                int i11 = (int) j9;
                bh bhVar19 = (bh) bgVar.f15117b;
                bhVar19.f41527b |= 16;
                bhVar19.f41532g = i11;
                if (!bgVar2.f15117b.G()) {
                    bgVar2.x();
                }
                bh bhVar110 = (bh) bgVar2.f15117b;
                bhVar110.f41527b |= 16;
                bhVar110.f41532g = iRound2;
            }
        }
        if (zC) {
            long j10 = (clVar.f41603b & 16) != 0 ? clVar.f41608g : -1L;
            if (z8) {
                if (!bgVar.f15117b.G()) {
                    bgVar.x();
                }
                bh bhVar20 = (bh) bgVar.f15117b;
                bhVar20.f41527b |= 32;
                bhVar20.f41533h = j10;
                if (!bgVar2.f15117b.G()) {
                    bgVar2.x();
                }
                bh bhVar21 = (bh) bgVar2.f15117b;
                bhVar21.f41527b |= 32;
                bhVar21.f41533h = j10;
            } else {
                long j11 = j10 - ((bh) bgVar2.f15117b).f41533h;
                if (j11 != 0) {
                    if (!bgVar.f15117b.G()) {
                        bgVar.x();
                    }
                    bh bhVar22 = (bh) bgVar.f15117b;
                    bhVar22.f41527b |= 32;
                    bhVar22.f41533h = j11;
                    if (!bgVar2.f15117b.G()) {
                        bgVar2.x();
                    }
                    bh bhVar23 = (bh) bgVar2.f15117b;
                    bhVar23.f41527b |= 32;
                    bhVar23.f41533h = j10;
                }
            }
        }
        int i12 = (clVar.f41603b & 32) != 0 ? clVar.f41609h : -1;
        if (z8) {
            if (!bgVar.f15117b.G()) {
                bgVar.x();
            }
            bh bhVar24 = (bh) bgVar.f15117b;
            bhVar24.f41527b |= 64;
            bhVar24.f41534i = i12;
            if (!bgVar2.f15117b.G()) {
                bgVar2.x();
            }
            bh bhVar25 = (bh) bgVar2.f15117b;
            bhVar25.f41527b |= 64;
            bhVar25.f41534i = i12;
        } else {
            int i13 = i12 - ((bh) bgVar2.f15117b).f41534i;
            if (i13 != 0) {
                if (!bgVar.f15117b.G()) {
                    bgVar.x();
                }
                bh bhVar26 = (bh) bgVar.f15117b;
                bhVar26.f41527b |= 64;
                bhVar26.f41534i = i13;
                if (!bgVar2.f15117b.G()) {
                    bgVar2.x();
                }
                bh bhVar27 = (bh) bgVar2.f15117b;
                bhVar27.f41527b |= 64;
                bhVar27.f41534i = i12;
            }
        }
        int i14 = (clVar.f41603b & 64) != 0 ? clVar.f41610i : -1;
        if (z8) {
            if (!bgVar.f15117b.G()) {
                bgVar.x();
            }
            bh bhVar28 = (bh) bgVar.f15117b;
            bhVar28.f41527b |= 128;
            bhVar28.f41535j = i14;
            if (!bgVar2.f15117b.G()) {
                bgVar2.x();
            }
            bh bhVar29 = (bh) bgVar2.f15117b;
            bhVar29.f41527b |= 128;
            bhVar29.f41535j = i14;
        } else {
            int i15 = i14 - ((bh) bgVar2.f15117b).f41535j;
            if (i15 != 0) {
                if (!bgVar.f15117b.G()) {
                    bgVar.x();
                }
                bh bhVar30 = (bh) bgVar.f15117b;
                bhVar30.f41527b |= 128;
                bhVar30.f41535j = i15;
                if (!bgVar2.f15117b.G()) {
                    bgVar2.x();
                }
                bh bhVar31 = (bh) bgVar2.f15117b;
                bhVar31.f41527b |= 128;
                bhVar31.f41535j = i14;
            }
        }
        ar.k((clVar.f41603b & 128) != 0);
        al alVarB = al.b(clVar.f41611j);
        if (alVarB == null) {
            alVarB = al.DRIVE;
        }
        if (z8) {
            if (!bgVar.f15117b.G()) {
                bgVar.x();
            }
            bh bhVar32 = (bh) bgVar.f15117b;
            bhVar32.f41536k = alVarB.f14776k;
            bhVar32.f41527b |= 256;
            if (!bgVar2.f15117b.G()) {
                bgVar2.x();
            }
            bh bhVar33 = (bh) bgVar2.f15117b;
            bhVar33.f41536k = alVarB.f14776k;
            bhVar33.f41527b |= 256;
        } else {
            al alVarB2 = al.b(((bh) bgVar2.f15117b).f41536k);
            if (alVarB2 == null) {
                alVarB2 = al.DRIVE;
            }
            if (alVarB != alVarB2) {
                if (!bgVar.f15117b.G()) {
                    bgVar.x();
                }
                bh bhVar34 = (bh) bgVar.f15117b;
                bhVar34.f41536k = alVarB.f14776k;
                bhVar34.f41527b |= 256;
                if (!bgVar2.f15117b.G()) {
                    bgVar2.x();
                }
                bh bhVar35 = (bh) bgVar2.f15117b;
                bhVar35.f41536k = alVarB.f14776k;
                bhVar35.f41527b |= 256;
            }
        }
        if (zC) {
            ar.k((clVar.f41603b & 256) != 0);
            boolean z10 = clVar.f41612k;
            if (z8 || z10 != ((bh) bgVar2.f15117b).f41537l) {
                if (!bgVar.f15117b.G()) {
                    bgVar.x();
                }
                bh bhVar36 = (bh) bgVar.f15117b;
                bhVar36.f41527b |= 512;
                bhVar36.f41537l = z10;
                if (!bgVar2.f15117b.G()) {
                    bgVar2.x();
                }
                bh bhVar37 = (bh) bgVar2.f15117b;
                bhVar37.f41527b |= 512;
                bhVar37.f41537l = z10;
            }
        } else {
            ar.k(!((clVar.f41603b & 256) != 0));
        }
        int i16 = (clVar.f41603b & 512) != 0 ? clVar.f41613l : -1;
        if (z8) {
            if (!bgVar.f15117b.G()) {
                bgVar.x();
            }
            bh bhVar38 = (bh) bgVar.f15117b;
            bhVar38.f41527b |= 1024;
            bhVar38.f41538m = i16;
            if (!bgVar2.f15117b.G()) {
                bgVar2.x();
            }
            bh bhVar39 = (bh) bgVar2.f15117b;
            bhVar39.f41527b |= 1024;
            bhVar39.f41538m = i16;
        } else {
            int i17 = i16 - ((bh) bgVar2.f15117b).f41538m;
            if (i17 != 0) {
                if (!bgVar.f15117b.G()) {
                    bgVar.x();
                }
                bh bhVar40 = (bh) bgVar.f15117b;
                bhVar40.f41527b |= 1024;
                bhVar40.f41538m = i17;
                if (!bgVar2.f15117b.G()) {
                    bgVar2.x();
                }
                bh bhVar41 = (bh) bgVar2.f15117b;
                bhVar41.f41527b |= 1024;
                bhVar41.f41538m = i16;
            }
        }
        int i18 = (clVar.f41603b & 1024) != 0 ? clVar.f41614m : -1;
        if (z8) {
            if (!bgVar.f15117b.G()) {
                bgVar.x();
            }
            bh bhVar42 = (bh) bgVar.f15117b;
            bhVar42.f41527b |= 2048;
            bhVar42.f41539n = i18;
            if (!bgVar2.f15117b.G()) {
                bgVar2.x();
            }
            bh bhVar43 = (bh) bgVar2.f15117b;
            bhVar43.f41527b |= 2048;
            bhVar43.f41539n = i18;
        } else {
            int i19 = i18 - ((bh) bgVar2.f15117b).f41539n;
            if (i19 != 0) {
                if (!bgVar.f15117b.G()) {
                    bgVar.x();
                }
                bh bhVar44 = (bh) bgVar.f15117b;
                bhVar44.f41527b |= 2048;
                bhVar44.f41539n = i19;
                if (!bgVar2.f15117b.G()) {
                    bgVar2.x();
                }
                bh bhVar45 = (bh) bgVar2.f15117b;
                bhVar45.f41527b |= 2048;
                bhVar45.f41539n = i18;
            }
        }
        int i20 = clVar.f41615n;
        if (i20 > 0) {
            i7 = bf.f41522b;
        } else {
            i7 = i20 < 0 ? bf.f41523c : bf.f41521a;
        }
        int iAbs = (clVar.f41603b & 2048) != 0 ? Math.abs(i20) : -1;
        if (z8) {
            if (!bgVar.f15117b.G()) {
                bgVar.x();
            }
            bi biVar = bgVar.f15117b;
            bh bhVar46 = (bh) biVar;
            int i21 = i7 - 1;
            if (i7 == 0) {
                throw null;
            }
            bhVar46.f41540o = i21;
            bhVar46.f41527b |= 4096;
            if (!biVar.G()) {
                bgVar.x();
            }
            bh bhVar47 = (bh) bgVar.f15117b;
            bhVar47.f41527b |= 8192;
            bhVar47.f41541p = iAbs;
            if (!bgVar2.f15117b.G()) {
                bgVar2.x();
            }
            bi biVar2 = bgVar2.f15117b;
            bh bhVar48 = (bh) biVar2;
            if (i7 == 0) {
                throw null;
            }
            bhVar48.f41540o = i21;
            bhVar48.f41527b |= 4096;
            if (!biVar2.G()) {
                bgVar2.x();
            }
            bh bhVar49 = (bh) bgVar2.f15117b;
            bhVar49.f41527b |= 8192;
            bhVar49.f41541p = iAbs;
        } else {
            int iA = bf.a(((bh) bgVar2.f15117b).f41540o);
            if (iA == 0) {
                iA = bf.f41521a;
            }
            if (i7 != iA) {
                if (!bgVar.f15117b.G()) {
                    bgVar.x();
                }
                bh bhVar50 = (bh) bgVar.f15117b;
                int i22 = i7 - 1;
                if (i7 == 0) {
                    throw null;
                }
                bhVar50.f41540o = i22;
                bhVar50.f41527b |= 4096;
                if (!bgVar2.f15117b.G()) {
                    bgVar2.x();
                }
                bh bhVar51 = (bh) bgVar2.f15117b;
                if (i7 == 0) {
                    throw null;
                }
                bhVar51.f41540o = i22;
                bhVar51.f41527b |= 4096;
            }
            int i23 = iAbs - ((bh) bgVar2.f15117b).f41541p;
            if (i23 != 0) {
                if (!bgVar.f15117b.G()) {
                    bgVar.x();
                }
                bh bhVar52 = (bh) bgVar.f15117b;
                bhVar52.f41527b |= 8192;
                bhVar52.f41541p = i23;
                if (!bgVar2.f15117b.G()) {
                    bgVar2.x();
                }
                bh bhVar53 = (bh) bgVar2.f15117b;
                bhVar53.f41527b |= 8192;
                bhVar53.f41541p = iAbs;
            }
        }
        int i24 = (clVar.f41603b & 4096) != 0 ? clVar.f41616o : -1;
        if (z8) {
            if (!bgVar.f15117b.G()) {
                bgVar.x();
            }
            bh bhVar54 = (bh) bgVar.f15117b;
            bhVar54.f41527b |= 16384;
            bhVar54.f41542q = i24;
            if (!bgVar2.f15117b.G()) {
                bgVar2.x();
            }
            bh bhVar55 = (bh) bgVar2.f15117b;
            bhVar55.f41527b |= 16384;
            bhVar55.f41542q = i24;
        } else {
            int i25 = i24 - ((bh) bgVar2.f15117b).f41542q;
            if (i25 != 0) {
                if (!bgVar.f15117b.G()) {
                    bgVar.x();
                }
                bh bhVar56 = (bh) bgVar.f15117b;
                bhVar56.f41527b |= 16384;
                bhVar56.f41542q = i25;
                if (!bgVar2.f15117b.G()) {
                    bgVar2.x();
                }
                bh bhVar57 = (bh) bgVar2.f15117b;
                bhVar57.f41527b |= 16384;
                bhVar57.f41542q = i24;
            }
        }
        if ((clVar.f41603b & 8192) == 0) {
            if (z8 || (((bh) bgVar2.f15117b).f41527b & 32768) != 0) {
                if (!bgVar.f15117b.G()) {
                    bgVar.x();
                }
                bh bhVar58 = (bh) bgVar.f15117b;
                bhVar58.f41527b |= 32768;
                bhVar58.f41543r = Integer.MIN_VALUE;
                if (!bgVar2.f15117b.G()) {
                    bgVar2.x();
                }
                bh bhVar59 = (bh) bgVar2.f15117b;
                bhVar59.f41527b &= -32769;
                z6 = false;
                bhVar59.f41543r = 0;
            }
            fdVarA = abVar.a(null, null);
            if (fdVarA != null) {
                if (!bgVar.f15117b.G()) {
                    bgVar.x();
                }
                bh bhVar60 = (bh) bgVar.f15117b;
                bhVar60.f41544s = fdVarA;
                bhVar60.f41527b |= 65536;
            }
            if ((clVar.f41603b & 32768) != 0) {
                z7 = true;
            } else {
                z7 = z6;
            }
            ar.k(z7);
            i8 = clVar.f41618q;
            if (z8 || i8 != ((bh) bgVar2.f15117b).f41545t) {
                if (!bgVar.f15117b.G()) {
                    bgVar.x();
                }
                bh bhVar61 = (bh) bgVar.f15117b;
                bhVar61.f41527b |= 131072;
                bhVar61.f41545t = i8;
                if (!bgVar2.f15117b.G()) {
                    bgVar2.x();
                }
                bh bhVar62 = (bh) bgVar2.f15117b;
                bhVar62.f41527b |= 131072;
                bhVar62.f41545t = i8;
            }
            bhVar = (bh) bgVar.v();
            this.f35764d.add(bhVar);
            this.f35765e++;
            if (bhVar.G()) {
                iO2 = bhVar.o(null);
                if (iO2 < 0) {
                    throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO2, "serialized size must be non-negative, was "));
                }
            } else {
                iO = bhVar.am & Integer.MAX_VALUE;
                if (iO == Integer.MAX_VALUE) {
                    iO = bhVar.o(null);
                    if (iO >= 0) {
                        throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO, "serialized size must be non-negative, was "));
                    }
                    bhVar.am = (Integer.MIN_VALUE & bhVar.am) | iO;
                }
                iO2 = iO;
            }
            this.f35766f += iO2;
        }
        if (z8) {
            int i26 = clVar.f41617p;
            if (!bgVar.f15117b.G()) {
                bgVar.x();
            }
            bh bhVar63 = (bh) bgVar.f15117b;
            bhVar63.f41527b |= 32768;
            bhVar63.f41543r = i26;
        } else {
            bh bhVar64 = (bh) bgVar2.f15117b;
            int i27 = clVar.f41617p - ((bhVar64.f41527b & 32768) != 0 ? bhVar64.f41543r : 0);
            if (i27 != 0) {
                if (!bgVar.f15117b.G()) {
                    bgVar.x();
                }
                bh bhVar65 = (bh) bgVar.f15117b;
                bhVar65.f41527b |= 32768;
                bhVar65.f41543r = i27;
            }
        }
        int i28 = clVar.f41617p;
        if (!bgVar2.f15117b.G()) {
            bgVar2.x();
        }
        bh bhVar66 = (bh) bgVar2.f15117b;
        bhVar66.f41527b |= 32768;
        bhVar66.f41543r = i28;
        z6 = false;
        fdVarA = abVar.a(null, null);
        if (fdVarA != null) {
            if (!bgVar.f15117b.G()) {
                bgVar.x();
            }
            bh bhVar67 = (bh) bgVar.f15117b;
            bhVar67.f41544s = fdVarA;
            bhVar67.f41527b |= 65536;
        }
        if ((clVar.f41603b & 32768) != 0) {
            z7 = true;
        } else {
            z7 = z6;
        }
        ar.k(z7);
        i8 = clVar.f41618q;
        if (z8) {
            if (!bgVar.f15117b.G()) {
                bgVar.x();
            }
            bh bhVar68 = (bh) bgVar.f15117b;
            bhVar68.f41527b |= 131072;
            bhVar68.f41545t = i8;
            if (!bgVar2.f15117b.G()) {
                bgVar2.x();
            }
            bh bhVar69 = (bh) bgVar2.f15117b;
            bhVar69.f41527b |= 131072;
            bhVar69.f41545t = i8;
        } else {
            if (!bgVar.f15117b.G()) {
                bgVar.x();
            }
            bh bhVar610 = (bh) bgVar.f15117b;
            bhVar610.f41527b |= 131072;
            bhVar610.f41545t = i8;
            if (!bgVar2.f15117b.G()) {
                bgVar2.x();
            }
            bh bhVar611 = (bh) bgVar2.f15117b;
            bhVar611.f41527b |= 131072;
            bhVar611.f41545t = i8;
        }
        bhVar = (bh) bgVar.v();
        this.f35764d.add(bhVar);
        this.f35765e++;
        if (bhVar.G()) {
            iO2 = bhVar.o(null);
            if (iO2 < 0) {
                throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO2, "serialized size must be non-negative, was "));
            }
        } else {
            iO = bhVar.am & Integer.MAX_VALUE;
            if (iO == Integer.MAX_VALUE) {
                iO = bhVar.o(null);
                if (iO >= 0) {
                    throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO, "serialized size must be non-negative, was "));
                }
                bhVar.am = (Integer.MIN_VALUE & bhVar.am) | iO;
            }
            iO2 = iO;
        }
        this.f35766f += iO2;
    }
}
