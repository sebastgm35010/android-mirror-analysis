package com.google.android.libraries.navigation.internal.sl;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.google.android.libraries.navigation.internal.yc.dp;
import com.google.android.libraries.navigation.internal.yc.jy;
import com.google.android.libraries.navigation.internal.yc.mx;
import com.google.android.libraries.navigation.internal.yc.mz;
import com.google.android.libraries.navigation.internal.yu.bv;
import com.google.android.libraries.navigation.internal.yu.ck;
import com.google.android.libraries.navigation.internal.yu.cm;
import com.google.android.libraries.navigation.internal.yu.cn;
import com.google.android.libraries.navigation.internal.yu.cq;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f35671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f35672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f35673e;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f35682n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f35669a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f35670b = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f35674f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f35675g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f35676h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f35677i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f35678j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f35679k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f35680l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f35681m = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List f35683o = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private mz f35684p = dp.g();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f35685q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f35686r = 0;

    public c(String str, com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f35673e = str;
        this.f35671c = bVar;
    }

    private final synchronized void s(String str, cm cmVar) {
        int i7;
        Map map;
        try {
            Long l6 = (Long) this.f35684p.a(str, cmVar);
            if (l6 != null) {
                long jC = this.f35671c.c() - l6.longValue();
                mz mzVar = this.f35684p;
                i7 = (int) jC;
                if (cmVar != null && (map = (Map) jy.e(((mx) mzVar).f40199a, str)) != null) {
                    map.remove(cmVar);
                    if (map.isEmpty()) {
                        ((mx) mzVar).f40199a.remove(str);
                    }
                }
            } else {
                i7 = 0;
            }
            if (i7 > 0) {
                ck ckVar = (ck) cn.f41158a.q();
                if (!ckVar.f15117b.G()) {
                    ckVar.x();
                }
                bi biVar = ckVar.f15117b;
                cn cnVar = (cn) biVar;
                cnVar.f41161c = cmVar.f41157d;
                cnVar.f41160b |= 1;
                if (!biVar.G()) {
                    ckVar.x();
                }
                bi biVar2 = ckVar.f15117b;
                cn cnVar2 = (cn) biVar2;
                cnVar2.f41160b |= 4;
                cnVar2.f41163e = i7;
                if (cmVar == cm.LOCAL) {
                    boolean z6 = this.f35669a;
                    if (!biVar2.G()) {
                        ckVar.x();
                    }
                    cn cnVar3 = (cn) ckVar.f15117b;
                    cnVar3.f41160b |= 2;
                    cnVar3.f41162d = z6;
                    this.f35669a = false;
                } else if (cmVar == cm.NETWORK) {
                    boolean z7 = this.f35670b;
                    if (!biVar2.G()) {
                        ckVar.x();
                    }
                    cn cnVar4 = (cn) ckVar.f15117b;
                    cnVar4.f41160b |= 2;
                    cnVar4.f41162d = z7;
                    this.f35670b = false;
                }
                this.f35683o.add((cn) ckVar.v());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a(bv bvVar) {
        if (this.f35674f == 0 && this.f35675g == 0 && this.f35676h == 0 && this.f35679k == 0 && this.f35680l == 0 && this.f35681m == 0 && this.f35683o.isEmpty() && this.f35685q == 0 && this.f35686r == 0 && this.f35678j == 0 && this.f35677i == 0) {
            return;
        }
        String str = this.f35672d;
        if (str != null) {
            if (!bvVar.f15117b.G()) {
                bvVar.x();
            }
            cq cqVar = (cq) bvVar.f15117b;
            cq cqVar2 = cq.f41171a;
            cqVar.f41173c |= 65536;
            cqVar.R = str;
        }
        String str2 = this.f35682n;
        if (str2 != null) {
            if (!bvVar.f15117b.G()) {
                bvVar.x();
            }
            cq cqVar3 = (cq) bvVar.f15117b;
            cq cqVar4 = cq.f41171a;
            cqVar3.f41174d |= 2;
            cqVar3.ab = str2;
        }
        String strValueOf = String.valueOf(this.f35673e);
        if (!bvVar.f15117b.G()) {
            bvVar.x();
        }
        bi biVar = bvVar.f15117b;
        cq cqVar5 = (cq) biVar;
        cq cqVar6 = cq.f41171a;
        cqVar5.f41173c |= 131072;
        cqVar5.S = strValueOf;
        int i7 = this.f35674f;
        if (!biVar.G()) {
            bvVar.x();
        }
        bi biVar2 = bvVar.f15117b;
        cq cqVar7 = (cq) biVar2;
        cqVar7.f41173c |= 524288;
        cqVar7.T = i7;
        int i8 = this.f35675g;
        if (!biVar2.G()) {
            bvVar.x();
        }
        bi biVar3 = bvVar.f15117b;
        cq cqVar8 = (cq) biVar3;
        cqVar8.f41173c |= 1048576;
        cqVar8.U = i8;
        int i9 = this.f35676h;
        if (!biVar3.G()) {
            bvVar.x();
        }
        bi biVar4 = bvVar.f15117b;
        cq cqVar9 = (cq) biVar4;
        cqVar9.f41173c |= 2097152;
        cqVar9.V = i9;
        int i10 = this.f35679k;
        if (!biVar4.G()) {
            bvVar.x();
        }
        bi biVar5 = bvVar.f15117b;
        cq cqVar10 = (cq) biVar5;
        cqVar10.f41173c |= 8388608;
        cqVar10.W = i10;
        int i11 = this.f35680l;
        if (!biVar5.G()) {
            bvVar.x();
        }
        bi biVar6 = bvVar.f15117b;
        cq cqVar11 = (cq) biVar6;
        cqVar11.f41173c |= 16777216;
        cqVar11.X = i11;
        int i12 = this.f35681m;
        if (!biVar6.G()) {
            bvVar.x();
        }
        bi biVar7 = bvVar.f15117b;
        cq cqVar12 = (cq) biVar7;
        cqVar12.f41173c |= NTLMConstants.FLAG_UNIDENTIFIED_8;
        cqVar12.Y = i12;
        List list = this.f35683o;
        if (!biVar7.G()) {
            bvVar.x();
        }
        cq cqVar13 = (cq) bvVar.f15117b;
        bz bzVar = cqVar13.ae;
        if (!bzVar.c()) {
            cqVar13.ae = bi.y(bzVar);
        }
        com.google.android.libraries.navigation.internal.adh.b.n(list, cqVar13.ae);
        int i13 = this.f35685q;
        if (!bvVar.f15117b.G()) {
            bvVar.x();
        }
        bi biVar8 = bvVar.f15117b;
        cq cqVar14 = (cq) biVar8;
        cqVar14.f41174d |= 4;
        cqVar14.ac = i13;
        int i14 = this.f35686r;
        if (!biVar8.G()) {
            bvVar.x();
        }
        bi biVar9 = bvVar.f15117b;
        cq cqVar15 = (cq) biVar9;
        cqVar15.f41174d |= 8;
        cqVar15.ad = i14;
        int i15 = this.f35678j;
        if (!biVar9.G()) {
            bvVar.x();
        }
        bi biVar10 = bvVar.f15117b;
        cq cqVar16 = (cq) biVar10;
        cqVar16.f41173c |= 134217728;
        cqVar16.aa = i15;
        int i16 = this.f35677i;
        if (!biVar10.G()) {
            bvVar.x();
        }
        cq cqVar17 = (cq) bvVar.f15117b;
        cqVar17.f41173c |= 67108864;
        cqVar17.Z = i16;
    }

    public final synchronized void b() {
        this.f35679k++;
    }

    public final synchronized void c() {
        this.f35677i++;
    }

    public final synchronized void d() {
        this.f35678j++;
    }

    public final synchronized void e() {
        this.f35680l++;
    }

    public final synchronized void f() {
        this.f35681m++;
    }

    public final synchronized void g() {
        this.f35675g++;
    }

    public final synchronized void h() {
        this.f35674f++;
    }

    public final synchronized void i() {
        this.f35676h++;
    }

    public final synchronized void j() {
        this.f35686r++;
    }

    public final synchronized void k() {
        this.f35685q++;
    }

    public final synchronized void l(String str) {
        s(str, cm.LOCAL);
    }

    public final synchronized void m(String str) {
        mz mzVar = this.f35684p;
        cm cmVar = cm.LOCAL;
        if (mzVar.f(str, cmVar)) {
            return;
        }
        this.f35684p.b(str, cmVar, Long.valueOf(this.f35671c.c()));
    }

    public final synchronized void n(String str) {
        s(str, cm.NETWORK);
    }

    public final synchronized void o(String str) {
        mz mzVar = this.f35684p;
        cm cmVar = cm.NETWORK;
        if (mzVar.f(str, cmVar)) {
            return;
        }
        this.f35684p.b(str, cmVar, Long.valueOf(this.f35671c.c()));
    }

    public final synchronized void p() {
        this.f35674f = 0;
        this.f35675g = 0;
        this.f35676h = 0;
        this.f35679k = 0;
        this.f35680l = 0;
        this.f35681m = 0;
        this.f35683o = new ArrayList();
        this.f35684p = dp.g();
        this.f35685q = 0;
        this.f35686r = 0;
        this.f35678j = 0;
        this.f35677i = 0;
    }

    public final synchronized void q(String str) {
        this.f35672d = str;
    }

    public final synchronized void r(String str) {
        this.f35682n = str;
    }

    public final synchronized String toString() {
        ak akVarC;
        try {
            ak akVarB = al.b(this);
            akVarB.g("TTS_ENGINE", this.f35672d);
            akVarB.g("TTS_LOCALE", this.f35673e);
            ak akVarC2 = akVarB.c("SYNTHESIS_COUNT", this.f35674f).c("NETWORK_SYNTHESIS_COUNT", this.f35675g).c("SYNTHESIS_TIMEOUTS", this.f35676h).c("VOICE_ALERTS_COUNT", this.f35679k).c("LOCAL_ALERTS_PLAYED", this.f35680l).c("NETWORK_ALERTS_PLAYED", this.f35681m).c("TTS_CACHE_REQUEST_COUNT", this.f35685q).c("TTS_CACHE_HIT_COUNT", this.f35686r);
            akVarC2.g("VOICE_NAME", this.f35682n);
            akVarC = akVarC2.c("CHIMES_COUNT", this.f35678j).c("CANNED_MESSAGES_COUNT", this.f35677i);
            for (cn cnVar : this.f35683o) {
                Locale locale = Locale.US;
                Object[] objArr = new Object[3];
                cm cmVarB = cm.b(cnVar.f41161c);
                if (cmVarB == null) {
                    cmVarB = cm.UNKNOWN_SYNTHESIS_TYPE;
                }
                objArr[0] = cmVarB;
                objArr[1] = Boolean.valueOf(cnVar.f41162d);
                objArr[2] = Integer.valueOf(cnVar.f41163e);
                akVarC.g("SYNTHESIS_EVENT", String.format(locale, "TYPE:%s;IS_INITIAL:%s;DURATION:%d", objArr));
            }
            akVarC.h();
        } catch (Throwable th) {
            throw th;
        }
        return akVarC.toString();
    }
}
