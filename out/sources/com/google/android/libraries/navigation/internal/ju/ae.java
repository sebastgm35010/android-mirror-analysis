package com.google.android.libraries.navigation.internal.ju;

import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ys.bh;
import com.google.android.libraries.navigation.internal.ys.bi;
import com.google.android.libraries.navigation.internal.ys.bv;
import com.google.android.libraries.navigation.internal.ys.bx;
import com.google.android.libraries.navigation.internal.ys.by;
import com.google.android.libraries.navigation.internal.ys.ca;
import com.google.android.libraries.navigation.internal.ys.cb;
import com.google.android.libraries.navigation.internal.ys.cf;
import com.google.android.libraries.navigation.internal.ys.cg;
import j$.time.Duration;

/* JADX INFO: loaded from: classes4.dex */
public final class ae {
    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Code duplicated, block: B:27:0x0096  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:46:0x0111  */
    /* JADX WARN: Code duplicated, block: B:49:0x0120  */
    /* JADX WARN: Code duplicated, block: B:52:0x012f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0144  */
    /* JADX WARN: Code duplicated, block: B:59:0x014a  */
    /* JADX WARN: Code duplicated, block: B:60:0x015a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0169  */
    /* JADX WARN: Code duplicated, block: B:65:0x0178  */
    public static by a(ab abVar, Duration duration, int i7) {
        boolean z6;
        com.google.android.libraries.navigation.internal.ys.z zVar;
        bh bhVar;
        com.google.android.libraries.navigation.internal.ys.g gVar;
        by byVar = (by) cb.f40803a.q();
        byVar.C(bx.f40789b, Integer.valueOf(i7));
        cf cfVar = abVar.f26946f;
        if (cfVar != null) {
            int iA = cfVar.a();
            if (!byVar.f15117b.G()) {
                byVar.x();
            }
            cb cbVar = (cb) byVar.f15117b;
            cbVar.f40805b |= 1;
            cbVar.f40806c = iA;
        }
        String str = abVar.f26945e;
        String str2 = abVar.f26944d;
        com.google.android.libraries.navigation.internal.ys.y yVar = (com.google.android.libraries.navigation.internal.ys.y) com.google.android.libraries.navigation.internal.ys.z.f40892a.q();
        if (aq.c(str)) {
            z6 = false;
        } else {
            if (!yVar.f15117b.G()) {
                yVar.x();
            }
            com.google.android.libraries.navigation.internal.ys.z zVar2 = (com.google.android.libraries.navigation.internal.ys.z) yVar.f15117b;
            str.getClass();
            zVar2.f40894b = 4;
            zVar2.f40895c = str;
            z6 = true;
        }
        if (aq.c(str2)) {
            if (!z6) {
                zVar = null;
            }
            if (zVar != null) {
                gVar = (com.google.android.libraries.navigation.internal.ys.g) com.google.android.libraries.navigation.internal.ys.h.f40830a.q();
                if (!gVar.f15117b.G()) {
                    gVar.x();
                }
                com.google.android.libraries.navigation.internal.ys.h hVar = (com.google.android.libraries.navigation.internal.ys.h) gVar.f15117b;
                hVar.f40833c = zVar;
                hVar.f40832b |= 1;
                if (!byVar.f15117b.G()) {
                    byVar.x();
                }
                cb cbVar2 = (cb) byVar.f15117b;
                com.google.android.libraries.navigation.internal.ys.h hVar2 = (com.google.android.libraries.navigation.internal.ys.h) gVar.v();
                hVar2.getClass();
                cbVar2.f40810g = hVar2;
                cbVar2.f40805b |= 512;
            }
            if (abVar.h() != ca.VISIBILITY_VISIBLE) {
                ca caVarH = abVar.h();
                if (!byVar.f15117b.G()) {
                    byVar.x();
                }
                cb cbVar3 = (cb) byVar.f15117b;
                cbVar3.f40809f = caVarH.f40802f;
                cbVar3.f40805b |= 32;
            }
            if (abVar.a() != -1) {
                int iA2 = abVar.a();
                if (!byVar.f15117b.G()) {
                    byVar.x();
                }
                cb cbVar4 = (cb) byVar.f15117b;
                cbVar4.f40805b |= 2;
                cbVar4.f40807d = iA2;
            }
            if (abVar.d() != null) {
                byVar.E(com.google.android.libraries.navigation.internal.ys.t.f40879b, abVar.d());
            }
            if (abVar.i() != null) {
                byVar.E(com.google.android.libraries.navigation.internal.yw.ac.f41974b, abVar.i());
            }
            if (abVar.g() != null) {
                byVar.E(bv.f40786b, abVar.g());
            }
            if (abVar.e() == null || !duration.isZero()) {
                if (abVar.e() != null) {
                    bi biVarE = abVar.e();
                    bb bbVar = (bb) biVarE.H(5);
                    bbVar.z(biVarE);
                    bhVar = (bh) bbVar;
                } else {
                    bhVar = (bh) bi.f40740a.q();
                }
                if (!duration.isZero()) {
                    long millis = duration.toMillis() * 1000;
                    if (!bhVar.f15117b.G()) {
                        bhVar.x();
                    }
                    bi biVar = (bi) bhVar.f15117b;
                    bi biVar2 = bi.f40740a;
                    biVar.f40743c |= 8192;
                    biVar.f40746f = millis;
                }
                byVar.E(bi.f40741b, (bi) bhVar.v());
            }
            return byVar;
        }
        if (!yVar.f15117b.G()) {
            yVar.x();
        }
        com.google.android.libraries.navigation.internal.ys.z zVar3 = (com.google.android.libraries.navigation.internal.ys.z) yVar.f15117b;
        str2.getClass();
        zVar3.f40896d = 5;
        zVar3.f40897e = str2;
        zVar = (com.google.android.libraries.navigation.internal.ys.z) yVar.v();
        if (zVar != null) {
            gVar = (com.google.android.libraries.navigation.internal.ys.g) com.google.android.libraries.navigation.internal.ys.h.f40830a.q();
            if (!gVar.f15117b.G()) {
                gVar.x();
            }
            com.google.android.libraries.navigation.internal.ys.h hVar3 = (com.google.android.libraries.navigation.internal.ys.h) gVar.f15117b;
            hVar3.f40833c = zVar;
            hVar3.f40832b |= 1;
            if (!byVar.f15117b.G()) {
                byVar.x();
            }
            cb cbVar5 = (cb) byVar.f15117b;
            com.google.android.libraries.navigation.internal.ys.h hVar4 = (com.google.android.libraries.navigation.internal.ys.h) gVar.v();
            hVar4.getClass();
            cbVar5.f40810g = hVar4;
            cbVar5.f40805b |= 512;
        }
        if (abVar.h() != ca.VISIBILITY_VISIBLE) {
            ca caVarH2 = abVar.h();
            if (!byVar.f15117b.G()) {
                byVar.x();
            }
            cb cbVar6 = (cb) byVar.f15117b;
            cbVar6.f40809f = caVarH2.f40802f;
            cbVar6.f40805b |= 32;
        }
        if (abVar.a() != -1) {
            int iA3 = abVar.a();
            if (!byVar.f15117b.G()) {
                byVar.x();
            }
            cb cbVar7 = (cb) byVar.f15117b;
            cbVar7.f40805b |= 2;
            cbVar7.f40807d = iA3;
        }
        if (abVar.d() != null) {
            byVar.E(com.google.android.libraries.navigation.internal.ys.t.f40879b, abVar.d());
        }
        if (abVar.i() != null) {
            byVar.E(com.google.android.libraries.navigation.internal.yw.ac.f41974b, abVar.i());
        }
        if (abVar.g() != null) {
            byVar.E(bv.f40786b, abVar.g());
        }
        if (abVar.e() == null) {
            if (abVar.e() != null) {
                bi biVarE2 = abVar.e();
                bb bbVar2 = (bb) biVarE2.H(5);
                bbVar2.z(biVarE2);
                bhVar = (bh) bbVar2;
            } else {
                bhVar = (bh) bi.f40740a.q();
            }
            if (!duration.isZero()) {
                long millis2 = duration.toMillis() * 1000;
                if (!bhVar.f15117b.G()) {
                    bhVar.x();
                }
                bi biVar3 = (bi) bhVar.f15117b;
                bi biVar4 = bi.f40740a;
                biVar3.f40743c |= 8192;
                biVar3.f40746f = millis2;
            }
            byVar.E(bi.f40741b, (bi) bhVar.v());
        } else {
            if (abVar.e() != null) {
                bi biVarE3 = abVar.e();
                bb bbVar3 = (bb) biVarE3.H(5);
                bbVar3.z(biVarE3);
                bhVar = (bh) bbVar3;
            } else {
                bhVar = (bh) bi.f40740a.q();
            }
            if (!duration.isZero()) {
                long millis3 = duration.toMillis() * 1000;
                if (!bhVar.f15117b.G()) {
                    bhVar.x();
                }
                bi biVar5 = (bi) bhVar.f15117b;
                bi biVar6 = bi.f40740a;
                biVar5.f40743c |= 8192;
                biVar5.f40746f = millis3;
            }
            byVar.E(bi.f40741b, (bi) bhVar.v());
        }
        return byVar;
    }

    public static cb b(cg cgVar) {
        by byVar = (by) cb.f40803a.q();
        int iA = cgVar.a();
        if (!byVar.f15117b.G()) {
            byVar.x();
        }
        cb cbVar = (cb) byVar.f15117b;
        cbVar.f40805b |= 1;
        cbVar.f40806c = iA;
        return (cb) byVar.v();
    }
}
