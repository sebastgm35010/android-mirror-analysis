package com.google.android.libraries.navigation.internal.ps;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.ace.Cdo;
import com.google.android.libraries.navigation.internal.ace.de;
import com.google.android.libraries.navigation.internal.ace.df;
import com.google.android.libraries.navigation.internal.ace.dh;
import com.google.android.libraries.navigation.internal.ace.dp;
import com.google.android.libraries.navigation.internal.ace.ef;
import com.google.android.libraries.navigation.internal.ace.eo;
import com.google.android.libraries.navigation.internal.ace.eq;
import com.google.android.libraries.navigation.internal.ace.fe;
import com.google.android.libraries.navigation.internal.ace.fg;
import com.google.android.libraries.navigation.internal.ace.fq;
import com.google.android.libraries.navigation.internal.ace.fs;
import com.google.android.libraries.navigation.internal.ace.gc;
import com.google.android.libraries.navigation.internal.ace.ge;
import com.google.android.libraries.navigation.internal.ace.gs;
import com.google.android.libraries.navigation.internal.ace.gu;
import com.google.android.libraries.navigation.internal.ace.gw;
import com.google.android.libraries.navigation.internal.ace.gy;
import com.google.android.libraries.navigation.internal.ace.hb;
import com.google.android.libraries.navigation.internal.ace.hc;
import com.google.android.libraries.navigation.internal.ace.hi;
import com.google.android.libraries.navigation.internal.ace.ir;
import com.google.android.libraries.navigation.internal.ace.jd;
import com.google.android.libraries.navigation.internal.ace.jf;
import com.google.android.libraries.navigation.internal.ace.jj;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.afa.fc;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.DataFormatException;

/* JADX INFO: loaded from: classes4.dex */
public final class cj implements bw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.adh.ar f32638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final by f32639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final er f32640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final er f32641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f32643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ef f32644g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final jj f32646i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final er f32647j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final er f32648k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ace.bu[] f32649l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acg.an f32650m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.api.model.az f32651n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f32654q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final byte[] f32655r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ez f32656s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.dv.s f32658u;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile Boolean f32657t = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.adh.x f32645h = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final byte[] f32652o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f32653p = false;

    static {
        com.google.android.libraries.navigation.internal.adh.ar arVarC = com.google.android.libraries.navigation.internal.adh.ar.c();
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11583a);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11584b);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11585c);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11586d);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11587e);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11588f);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11589g);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11590h);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11591i);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11592j);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11593k);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11594l);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11595m);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11596n);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11597o);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11598p);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11599q);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11600r);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11601s);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11602t);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11603u);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11604v);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11605w);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11606x);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11607y);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.f11608z);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.A);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.B);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.C);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.D);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.E);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.F);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.G);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.H);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.I);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.J);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.K);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.L);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.M);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.N);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.O);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.P);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.Q);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.R);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.S);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.T);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.U);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.V);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.W);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.X);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.Y);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.Z);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.aa);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.ab);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.ac);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.ad);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.ae);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.af);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.ag);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.ah);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.ai);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.aj);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.ak);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.al);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.am);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.an);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.ao);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.ap);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.aq);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bh.ar);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.er.f11939a);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.er.f11940b);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.er.f11941c);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.er.f11942d);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.er.f11943e);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.er.f11944f);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.er.f11945g);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.er.f11946h);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.er.f11947i);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.er.f11948j);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.er.f11949k);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.er.f11950l);
        arVarC.d(com.google.android.libraries.navigation.internal.abp.a.f10815a);
        arVarC.d(com.google.android.libraries.navigation.internal.ace.bk.f11611a);
        arVarC.d(fs.f12065b);
        arVarC.d(fs.f12066c);
        arVarC.d(fs.f12067d);
        arVarC.d(fs.f12068e);
        arVarC.d(fs.f12069f);
        arVarC.d(fs.f12070g);
        arVarC.d(fs.f12071h);
        arVarC.d(fs.f12072i);
        arVarC.d(fs.f12073j);
        arVarC.d(fs.f12074k);
        arVarC.d(fs.f12075l);
        arVarC.d(fs.f12076m);
        arVarC.d(fs.f12077n);
        arVarC.d(fs.f12078o);
        arVarC.d(fs.f12079p);
        arVarC.d(fs.f12080q);
        arVarC.d(fs.f12081r);
        arVarC.d(fs.f12082s);
        arVarC.d(fs.f12083t);
        arVarC.d(fs.f12084u);
        arVarC.d(fs.f12085v);
        arVarC.d(fs.f12086w);
        arVarC.d(fs.f12087x);
        arVarC.d(fs.f12088y);
        arVarC.d(fs.f12089z);
        arVarC.d(fs.A);
        arVarC.d(fs.B);
        arVarC.d(fs.C);
        arVarC.d(fs.D);
        arVarC.d(fs.E);
        arVarC.d(fs.F);
        arVarC.d(fs.G);
        arVarC.d(fs.H);
        arVarC.d(fs.I);
        arVarC.d(fs.J);
        arVarC.d(fs.K);
        arVarC.d(fs.L);
        arVarC.d(fs.M);
        arVarC.d(fs.N);
        arVarC.d(fs.O);
        arVarC.d(fs.P);
        arVarC.d(fs.Q);
        arVarC.d(fs.R);
        arVarC.d(fs.S);
        arVarC.d(fs.T);
        arVarC.d(fs.U);
        arVarC.d(fs.V);
        arVarC.d(fs.W);
        arVarC.d(fs.X);
        arVarC.d(fs.Y);
        arVarC.d(fs.Z);
        f32638a = arVarC;
    }

    protected cj(by byVar, com.google.android.libraries.navigation.internal.dv.s sVar, com.google.android.libraries.navigation.internal.acg.an anVar, er erVar, er erVar2, int i7, List list, ef efVar, com.google.android.libraries.navigation.internal.adh.x xVar, jj jjVar, er erVar3, er erVar4, com.google.android.libraries.navigation.internal.ace.bu[] buVarArr, byte[] bArr, int i8, com.google.android.libraries.geo.mapcore.api.model.az azVar, ez ezVar) {
        this.f32639b = byVar;
        this.f32658u = sVar;
        this.f32650m = anVar;
        this.f32640c = erVar;
        this.f32641d = erVar2;
        this.f32642e = i7;
        this.f32643f = list;
        this.f32644g = efVar;
        this.f32646i = jjVar;
        this.f32647j = erVar3;
        this.f32648k = erVar4;
        this.f32655r = bArr;
        this.f32654q = i8;
        this.f32651n = azVar;
        this.f32649l = buVarArr;
        this.f32656s = ezVar;
    }

    public static int g(byte[] bArr) throws IOException {
        i(bArr);
        com.google.android.libraries.navigation.internal.qw.e eVarA = com.google.android.libraries.navigation.internal.qw.h.a();
        try {
            try {
                try {
                    com.google.android.libraries.navigation.internal.qw.k.c(bArr, bArr.length, eVarA);
                    byte[] bArrE = eVarA.e();
                    int iA = eVarA.a();
                    long jR = com.google.android.libraries.navigation.internal.ace.bg.f11563a.f11577n;
                    try {
                        com.google.android.libraries.navigation.internal.adh.ac acVarL = com.google.android.libraries.navigation.internal.adh.ac.L(bArrE, 0, iA);
                        while (!acVarL.C()) {
                            int iM = acVarL.m();
                            if (iM == 112) {
                                jR = ((com.google.android.libraries.navigation.internal.adh.y) acVarL).r();
                                break;
                            }
                            acVarL.E(iM);
                        }
                        com.google.android.libraries.navigation.internal.qw.h.b(eVarA);
                        i(bArr);
                        return (int) jR;
                    } catch (IOException e7) {
                        throw new com.google.android.libraries.navigation.internal.adh.cc(e7);
                    }
                } catch (com.google.android.libraries.navigation.internal.adh.cc e8) {
                    e = e8;
                    throw new IOException("parseHeader: Error in decompressing or parsing proto - " + e.toString(), e);
                }
            } catch (DataFormatException e9) {
                e = e9;
                throw new IOException("parseHeader: Error in decompressing or parsing proto - " + e.toString(), e);
            }
        } catch (Throwable th) {
            com.google.android.libraries.navigation.internal.qw.h.b(eVarA);
            i(bArr);
            throw th;
        }
    }

    static void i(byte[] bArr) {
        for (int i7 = 0; i7 < bArr.length; i7++) {
            bArr[i7] = (byte) (bArr[i7] ^ 95);
        }
    }

    /* JADX WARN: Code duplicated, block: B:409:0x06b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:450:0x0699 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:496:? A[Catch: all -> 0x02eb, SYNTHETIC, TRY_LEAVE, TryCatch #3 {all -> 0x02eb, blocks: (B:348:0x06a2, B:347:0x069f, B:129:0x02e7, B:132:0x02ef, B:157:0x0374, B:158:0x0377, B:172:0x03ae, B:173:0x03b1, B:187:0x03f0, B:188:0x03f3, B:206:0x046c, B:207:0x046f, B:217:0x048c, B:218:0x048f, B:226:0x04a4, B:227:0x04a7, B:229:0x04b0, B:230:0x04b2, B:231:0x04b8, B:233:0x04be, B:234:0x04c5, B:236:0x04c9, B:237:0x04cb, B:239:0x04cf, B:240:0x04d1, B:242:0x04d9, B:244:0x04dd, B:245:0x04df, B:247:0x04e3, B:248:0x04e5, B:250:0x04f3, B:252:0x04f7, B:253:0x04f9, B:255:0x04fd, B:256:0x04ff, B:257:0x050c, B:259:0x0518, B:261:0x0522, B:263:0x053a, B:264:0x053d, B:266:0x0551, B:267:0x0554, B:269:0x0569, B:270:0x056f, B:271:0x0574, B:272:0x0577, B:274:0x0587, B:275:0x0589, B:277:0x059d, B:278:0x05a0, B:280:0x05bd, B:281:0x05c0, B:282:0x05e0, B:283:0x05e6, B:284:0x05ed, B:285:0x05fc, B:287:0x0602, B:289:0x0619, B:291:0x062a, B:293:0x0631, B:292:0x062d, B:294:0x0635, B:306:0x065a, B:305:0x0657, B:313:0x0666, B:312:0x0663, B:320:0x0672, B:319:0x066f, B:327:0x067e, B:326:0x067b, B:334:0x068a, B:333:0x0687, B:341:0x0696, B:340:0x0693, B:308:0x065d, B:315:0x0669, B:322:0x0675, B:208:0x0477, B:210:0x047d, B:212:0x0481, B:215:0x0488, B:174:0x03b7, B:176:0x03bd, B:178:0x03c1, B:181:0x03c8, B:182:0x03ce, B:184:0x03d4, B:329:0x0681, B:189:0x03f9, B:191:0x03ff, B:193:0x0406, B:196:0x040d, B:197:0x0413, B:199:0x0419, B:201:0x0425, B:202:0x0427, B:133:0x02fa, B:135:0x0302, B:137:0x0306, B:140:0x030d, B:141:0x0313, B:143:0x0319, B:147:0x0333, B:151:0x033e, B:153:0x0361, B:154:0x0363, B:159:0x037d, B:161:0x0383, B:163:0x0387, B:166:0x038e, B:167:0x0394, B:169:0x039a, B:336:0x068d, B:301:0x0651, B:219:0x0495, B:221:0x0499, B:224:0x04a0, B:343:0x0699), top: B:403:0x01dc, inners: #0, #6, #10, #14, #15, #16, #18, #19, #20, #26, #29, #32, #33 }] */
    /* JADX WARN: Code duplicated, block: B:498:? A[Catch: all -> 0x064c, IOException -> 0x06c4, cc | IndexOutOfBoundsException | DataFormatException -> 0x071a, cc | IndexOutOfBoundsException | DataFormatException -> 0x071a, SYNTHETIC, TRY_LEAVE, TryCatch #5 {cc | IndexOutOfBoundsException | DataFormatException -> 0x071a, blocks: (B:296:0x0647, B:362:0x06ff, B:362:0x06ff, B:359:0x06c4, B:359:0x06c4, B:357:0x06bb, B:357:0x06bb, B:356:0x06b8, B:356:0x06b8, B:361:0x06de, B:361:0x06de), top: B:406:0x016c }] */
    public static ce k(com.google.android.libraries.navigation.internal.dv.s sVar, com.google.android.libraries.navigation.internal.acg.an anVar, bx bxVar, byte[] bArr, boolean z6, com.google.android.libraries.navigation.internal.kc.b bVar, com.google.android.libraries.geo.mapcore.api.model.az azVar, Iterable iterable) throws Throwable {
        Throwable th;
        Throwable th2;
        byte[] bArr2;
        ce ceVarC;
        int iA;
        byte[] bArrE;
        int i7;
        q qVar;
        com.google.android.libraries.navigation.internal.nk.d dVar;
        Throwable th3;
        Throwable th4;
        by byVar;
        byte[] bArr3 = z6 ? (byte[]) bArr.clone() : bArr;
        com.google.android.libraries.navigation.internal.xv.a aVarC = com.google.android.libraries.navigation.internal.xv.d.c("VectorTile.unpack ", anVar);
        try {
            try {
                com.google.android.libraries.navigation.internal.kb.l lVarA = ((com.google.android.libraries.navigation.internal.kb.m) bVar.a(com.google.android.libraries.navigation.internal.kd.q.f27567t)).a();
                try {
                    try {
                        try {
                            com.google.android.libraries.navigation.internal.qw.e eVarA = com.google.android.libraries.navigation.internal.qw.h.a();
                            try {
                                try {
                                    i(bArr3);
                                    int length = bArr3.length;
                                    if (z6) {
                                        com.google.android.libraries.navigation.internal.qw.k.c(bArr3, length, eVarA);
                                        bArrE = eVarA.e();
                                        iA = eVarA.a();
                                    } else {
                                        iA = length;
                                        bArrE = bArr3;
                                    }
                                    ch chVar = new ch((com.google.android.libraries.navigation.internal.ace.bg) ((dg) com.google.android.libraries.navigation.internal.ace.bg.f11563a.H(7)).j(bArrE, 0, iA, f32638a), null);
                                    com.google.android.libraries.navigation.internal.ace.bg bgVar = chVar.f32634a;
                                    String str = "psm";
                                    if (anVar != com.google.android.libraries.navigation.internal.acg.an.GMM_SPOTLIGHT_PERSONALIZED_SMARTMAPS) {
                                        str = "m";
                                    }
                                    Iterator it = bgVar.f11578o.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            if (bgVar.f11578o.size() <= 0) {
                                                i7 = -1;
                                                break;
                                            }
                                            i7 = ((eo) bgVar.f11578o.get(0)).f11933c;
                                            break;
                                        }
                                        eo eoVar = (eo) it.next();
                                        if (str.equals(eoVar.f11932b)) {
                                            i7 = eoVar.f11933c;
                                            break;
                                        }
                                    }
                                    if (i7 == -1) {
                                        i7 = (sVar.f23225b & 8) != 0 ? sVar.f23229f : -1;
                                    }
                                    com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) sVar.H(5);
                                    bbVar.z(sVar);
                                    com.google.android.libraries.navigation.internal.dv.r rVar = (com.google.android.libraries.navigation.internal.dv.r) bbVar;
                                    byte b7 = (byte) chVar.f32634a.f11577n;
                                    if (!rVar.f15117b.G()) {
                                        rVar.x();
                                    }
                                    com.google.android.libraries.navigation.internal.adh.bi biVar = rVar.f15117b;
                                    com.google.android.libraries.navigation.internal.dv.s sVar2 = (com.google.android.libraries.navigation.internal.dv.s) biVar;
                                    com.google.android.libraries.navigation.internal.dv.s sVar3 = com.google.android.libraries.navigation.internal.dv.s.f23223a;
                                    sVar2.f23225b |= 128;
                                    sVar2.f23233j = b7;
                                    if (i7 != -1) {
                                        if (!biVar.G()) {
                                            rVar.x();
                                        }
                                        com.google.android.libraries.navigation.internal.dv.s sVar4 = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
                                        sVar4.f23225b |= 8;
                                        sVar4.f23229f = i7;
                                    }
                                    if ((sVar.f23225b & 512) == 0) {
                                        com.google.android.libraries.navigation.internal.ace.bg bgVar2 = chVar.f32634a;
                                        com.google.android.libraries.navigation.internal.adh.bh bhVar = com.google.android.libraries.navigation.internal.abp.a.f10815a;
                                        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                        bgVar2.h(bhVarS);
                                        if (bgVar2.A.n(bhVarS.f15126d)) {
                                            com.google.android.libraries.navigation.internal.ace.bg bgVar3 = chVar.f32634a;
                                            com.google.android.libraries.navigation.internal.adh.bh bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                            bgVar3.h(bhVarS2);
                                            Object objK = bgVar3.A.k(bhVarS2.f15126d);
                                            String str2 = (String) (objK == null ? bhVarS2.f15124b : bhVarS2.c(objK));
                                            if (!rVar.f15117b.G()) {
                                                rVar.x();
                                            }
                                            com.google.android.libraries.navigation.internal.dv.s sVar5 = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
                                            str2.getClass();
                                            sVar5.f23225b |= 512;
                                            sVar5.f23235l = str2;
                                        }
                                    }
                                    if ((sVar.f23225b & 256) == 0) {
                                        com.google.android.libraries.navigation.internal.ace.bg bgVar4 = chVar.f32634a;
                                        if ((bgVar4.f11565b & 4) != 0) {
                                            int i8 = bgVar4.f11568e;
                                            if (!rVar.f15117b.G()) {
                                                rVar.x();
                                            }
                                            com.google.android.libraries.navigation.internal.dv.s sVar6 = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
                                            sVar6.f23225b |= 256;
                                            sVar6.f23234k = i8;
                                        }
                                    }
                                    try {
                                        com.google.android.libraries.navigation.internal.dv.s sVar7 = (com.google.android.libraries.navigation.internal.dv.s) rVar.v();
                                        com.google.android.libraries.navigation.internal.ace.bg bgVar5 = chVar.f32634a;
                                        int length2 = bArr3.length;
                                        int iL = l(sVar7, bgVar5);
                                        try {
                                            s sVarH = bp.h(bgVar5.f11567d);
                                            ir irVar = bgVar5.f11566c;
                                            if (irVar == null) {
                                                irVar = ir.f12348a;
                                            }
                                            int iA2 = jd.a(irVar.f12350b);
                                            if (iA2 == 0) {
                                                iA2 = jd.f12378a;
                                            }
                                            int i9 = iA2;
                                            ir irVar2 = bgVar5.f11566c;
                                            if (irVar2 == null) {
                                                irVar2 = ir.f12348a;
                                            }
                                            int iA3 = jf.a(irVar2.f12351c);
                                            if (iA3 == 0) {
                                                iA3 = jf.f12384a;
                                            }
                                            by byVar2 = new by(bxVar, sVarH, iL, i9, iA3);
                                            try {
                                                try {
                                                    com.google.android.libraries.navigation.internal.nk.d dVarC = com.google.android.libraries.navigation.internal.nk.e.c("VectorTile.unpackProto ", anVar);
                                                    try {
                                                        int iL2 = l(sVar7, bgVar5);
                                                        com.google.android.libraries.navigation.internal.ace.bu[] buVarArr = (com.google.android.libraries.navigation.internal.ace.bu[]) bgVar5.f11579p.toArray(new com.google.android.libraries.navigation.internal.ace.bu[0]);
                                                        byte[] bArrB = bp.f32572d;
                                                        if ((sVar7.f23225b & 2048) != 0) {
                                                            try {
                                                                bArrB = sVar7.f23237n.B();
                                                            } catch (Throwable th5) {
                                                                th3 = th5;
                                                                dVar = dVarC;
                                                                if (dVar != null) {
                                                                    throw th3;
                                                                }
                                                                try {
                                                                    Trace.endSection();
                                                                    throw th3;
                                                                } catch (Throwable th6) {
                                                                    th3.addSuppressed(th6);
                                                                    throw th3;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            cg cgVar = new cg(sVar7, anVar, byVar2);
                                                            cgVar.f32627k = azVar;
                                                            cgVar.f32626j = length2;
                                                            cgVar.f32624h = buVarArr;
                                                            cgVar.f32625i = bArrB;
                                                            cgVar.f32620d = null;
                                                            com.google.android.libraries.navigation.internal.ya.ar.q(bgVar5);
                                                            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("VectorTile.unpackProto - Copyrights");
                                                            try {
                                                                if ((bgVar5.f11565b & 262144) != 0) {
                                                                    em emVar = new em();
                                                                    em emVar2 = new em();
                                                                    gu guVar = bgVar5.f11576m;
                                                                    if (guVar == null) {
                                                                        try {
                                                                            guVar = gu.f12174a;
                                                                        } catch (Throwable th7) {
                                                                            th4 = th7;
                                                                            dVar = dVarC;
                                                                            if (dVarB != null) {
                                                                                throw th4;
                                                                            }
                                                                            try {
                                                                                Trace.endSection();
                                                                                throw th4;
                                                                            } catch (Throwable th8) {
                                                                                th4.addSuppressed(th8);
                                                                                throw th4;
                                                                            }
                                                                        }
                                                                    }
                                                                    Iterator it2 = guVar.f12176b.iterator();
                                                                    while (it2.hasNext()) {
                                                                        gs gsVar = (gs) it2.next();
                                                                        Iterator it3 = it2;
                                                                        if ((gsVar.f12171b & 2) != 0) {
                                                                            try {
                                                                                com.google.android.libraries.geo.mapcore.api.model.ak akVarH = byVar2.f32598d.h(gsVar.f12173d, 2);
                                                                                try {
                                                                                    try {
                                                                                        dVar = dVarC;
                                                                                        try {
                                                                                            emVar.h(new r(gsVar.f12172c, new com.google.android.libraries.geo.mapcore.api.model.ap(com.google.android.libraries.geo.mapcore.api.model.z.A(akVarH.j(0).b(), akVarH.j(0).d()), com.google.android.libraries.geo.mapcore.api.model.z.A(akVarH.j(1).b(), akVarH.j(1).d()))));
                                                                                        } catch (Throwable th9) {
                                                                                            th = th9;
                                                                                            th4 = th;
                                                                                            if (dVarB != null) {
                                                                                                throw th4;
                                                                                            }
                                                                                            Trace.endSection();
                                                                                            throw th4;
                                                                                        }
                                                                                    } catch (Throwable th10) {
                                                                                        th = th10;
                                                                                        dVar = dVarC;
                                                                                        th4 = th;
                                                                                        if (dVarB != null) {
                                                                                            throw th4;
                                                                                        }
                                                                                        Trace.endSection();
                                                                                        throw th4;
                                                                                    }
                                                                                } catch (Throwable th11) {
                                                                                    th = th11;
                                                                                }
                                                                            } catch (Throwable th12) {
                                                                                th = th12;
                                                                                dVar = dVarC;
                                                                                th4 = th;
                                                                                if (dVarB != null) {
                                                                                    throw th4;
                                                                                }
                                                                                Trace.endSection();
                                                                                throw th4;
                                                                            }
                                                                        } else {
                                                                            dVar = dVarC;
                                                                            emVar2.h(gsVar.f12172c);
                                                                        }
                                                                        byVar2 = byVar2;
                                                                        it2 = it3;
                                                                        aVarC = aVarC;
                                                                        lVarA = lVarA;
                                                                        eVarA = eVarA;
                                                                        bArr3 = bArr3;
                                                                        dVarC = dVar;
                                                                    }
                                                                    aVarC = aVarC;
                                                                    lVarA = lVarA;
                                                                    eVarA = eVarA;
                                                                    byVar = byVar2;
                                                                    dVar = dVarC;
                                                                    cgVar.f32623g = emVar.g();
                                                                    cgVar.f32617a = emVar2.g();
                                                                } else {
                                                                    aVarC = aVarC;
                                                                    lVarA = lVarA;
                                                                    eVarA = eVarA;
                                                                    byVar = byVar2;
                                                                    dVar = dVarC;
                                                                }
                                                                if (dVarB != null) {
                                                                    Trace.endSection();
                                                                }
                                                                ArrayList arrayList = new ArrayList();
                                                                com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("VectorTile.unpackProto - RasterOps");
                                                                try {
                                                                    if ((bgVar5.f11565b & 2048) != 0) {
                                                                        gy gyVar = bgVar5.f11574k;
                                                                        if (gyVar == null) {
                                                                            gyVar = gy.f12187a;
                                                                        }
                                                                        for (gw gwVar : gyVar.f12189b) {
                                                                            int i10 = byVar.f32595a.f32585a;
                                                                            az azVar2 = new az();
                                                                            int i11 = gwVar.f12179b;
                                                                            azVar2.f((i11 & 4) != 0, gwVar.f12182e, (i11 & 2) != 0, gwVar.f12181d, eq.f11935a);
                                                                            ba baVarE = azVar2.e();
                                                                            int i12 = gwVar.f12184g ^ Integer.MIN_VALUE;
                                                                            int i13 = gwVar.f12183f;
                                                                            byte[] bArrB2 = gwVar.f12180c.B();
                                                                            fq fqVar = gwVar.f12185h;
                                                                            if (fqVar == null) {
                                                                                fqVar = fq.f12061a;
                                                                            }
                                                                            arrayList.add(new bk(i13, i12, bArrB2, baVarE, i10, fqVar));
                                                                        }
                                                                    }
                                                                    if (dVarB2 != null) {
                                                                        Trace.endSection();
                                                                    }
                                                                    com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("VectorTile.unpackProto - AreaOps");
                                                                    try {
                                                                        if ((bgVar5.f11565b & 128) != 0) {
                                                                            com.google.android.libraries.navigation.internal.ace.aq aqVar = bgVar5.f11571h;
                                                                            if (aqVar == null) {
                                                                                aqVar = com.google.android.libraries.navigation.internal.ace.aq.f11499a;
                                                                            }
                                                                            Iterator it4 = aqVar.f11501b.iterator();
                                                                            while (it4.hasNext()) {
                                                                                arrayList.add(g.d((com.google.android.libraries.navigation.internal.ace.ao) it4.next(), byVar.f32598d, null, byVar, false));
                                                                            }
                                                                        }
                                                                        if (dVarB3 != null) {
                                                                            Trace.endSection();
                                                                        }
                                                                        com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("VectorTile.unpackProto - LineOps");
                                                                        try {
                                                                            if ((bgVar5.f11565b & 64) != 0) {
                                                                                fg fgVar = bgVar5.f11570g;
                                                                                if (fgVar == null) {
                                                                                    fgVar = fg.f12033a;
                                                                                }
                                                                                Iterator it5 = fgVar.f12035b.iterator();
                                                                                while (it5.hasNext()) {
                                                                                    ar.d((fe) it5.next(), byVar.f32598d, null, byVar, false, arrayList, fc.f19260a);
                                                                                }
                                                                            }
                                                                            if (dVarB4 != null) {
                                                                                Trace.endSection();
                                                                            }
                                                                            com.google.android.libraries.navigation.internal.nk.d dVarB5 = com.google.android.libraries.navigation.internal.nk.e.b("VectorTile.unpackProto - PointOps");
                                                                            try {
                                                                                if ((bgVar5.f11565b & 32) != 0) {
                                                                                    int[] iArr = new int[2];
                                                                                    ge geVar = bgVar5.f11569f;
                                                                                    if (geVar == null) {
                                                                                        geVar = ge.f12123a;
                                                                                    }
                                                                                    for (gc gcVar : geVar.f12125b) {
                                                                                        com.google.android.libraries.geo.mapcore.api.model.o oVar = byVar.f32598d;
                                                                                        com.google.android.libraries.navigation.internal.ace.f fVar = gcVar.f12114c;
                                                                                        if (fVar == null) {
                                                                                            fVar = com.google.android.libraries.navigation.internal.ace.f.f11996a;
                                                                                        }
                                                                                        oVar.l(fVar.f11999c, 0, iArr);
                                                                                        int i14 = byVar.f32595a.f32585a;
                                                                                        arrayList.add(new bd(iArr[0], iArr[1], ay.e(i14, gcVar.f12115d), ay.c(i14, gcVar.f12116e), gcVar.f12119h, gcVar.f12120i ^ Integer.MIN_VALUE, new az().c(gcVar).e(), i14, null, false));
                                                                                    }
                                                                                }
                                                                                if (dVarB5 != null) {
                                                                                    Trace.endSection();
                                                                                }
                                                                                cgVar.f32618b = arrayList;
                                                                                com.google.android.libraries.navigation.internal.nk.d dVarB6 = com.google.android.libraries.navigation.internal.nk.e.b("VectorTile.unpackProto - VolumeOps");
                                                                                try {
                                                                                    if ((bgVar5.f11565b & 256) != 0) {
                                                                                        jj jjVar = bgVar5.f11572i;
                                                                                        if (jjVar == null) {
                                                                                            jjVar = jj.f12418a;
                                                                                        }
                                                                                        cgVar.f32621e = jjVar;
                                                                                    }
                                                                                    if (dVarB6 != null) {
                                                                                        Trace.endSection();
                                                                                    }
                                                                                    com.google.android.libraries.navigation.internal.nk.d dVarB7 = com.google.android.libraries.navigation.internal.nk.e.b("VectorTile.unpackProto - LabelOps");
                                                                                    try {
                                                                                        ef efVar = bgVar5.f11573j;
                                                                                        if (efVar == null) {
                                                                                            efVar = ef.f11890a;
                                                                                        }
                                                                                        cgVar.f32619c = efVar;
                                                                                        if (dVarB7 != null) {
                                                                                            Trace.endSection();
                                                                                        }
                                                                                        em emVar3 = new em();
                                                                                        hi hiVar = bgVar5.f11575l;
                                                                                        if (hiVar == null) {
                                                                                            hiVar = hi.f12228a;
                                                                                        }
                                                                                        for (hc hcVar : hiVar.f12230b) {
                                                                                            int i15 = 0;
                                                                                            while (true) {
                                                                                                df dfVar = hcVar.f12206d;
                                                                                                if (dfVar == null) {
                                                                                                    dfVar = df.f11779a;
                                                                                                }
                                                                                                dh dhVar = dfVar.f11783d;
                                                                                                if (dhVar == null) {
                                                                                                    dhVar = dh.f11789a;
                                                                                                }
                                                                                                if (i15 >= dhVar.f11791b.size()) {
                                                                                                    emVar3.h(hcVar);
                                                                                                    break;
                                                                                                }
                                                                                                df dfVar2 = hcVar.f12206d;
                                                                                                if (dfVar2 == null) {
                                                                                                    dfVar2 = df.f11779a;
                                                                                                }
                                                                                                dh dhVar2 = dfVar2.f11783d;
                                                                                                if (dhVar2 == null) {
                                                                                                    dhVar2 = dh.f11789a;
                                                                                                }
                                                                                                if ((((dp) dhVar2.f11791b.get(i15)).f11802b & 4) != 0) {
                                                                                                    df dfVar3 = hcVar.f12206d;
                                                                                                    if (dfVar3 == null) {
                                                                                                        dfVar3 = df.f11779a;
                                                                                                    }
                                                                                                    dh dhVar3 = dfVar3.f11783d;
                                                                                                    if (dhVar3 == null) {
                                                                                                        dhVar3 = dh.f11789a;
                                                                                                    }
                                                                                                    com.google.android.libraries.navigation.internal.adh.bb bbVar2 = (com.google.android.libraries.navigation.internal.adh.bb) dhVar3.H(5);
                                                                                                    bbVar2.z(dhVar3);
                                                                                                    com.google.android.libraries.navigation.internal.ace.dg dgVar = (com.google.android.libraries.navigation.internal.ace.dg) bbVar2;
                                                                                                    for (int i16 = 0; i16 < ((dh) dgVar.f15117b).f11791b.size(); i16++) {
                                                                                                        if ((dgVar.c(i16).f11802b & 4) != 0) {
                                                                                                            dp dpVarC = dgVar.c(i16);
                                                                                                            com.google.android.libraries.navigation.internal.adh.bb bbVar3 = (com.google.android.libraries.navigation.internal.adh.bb) dpVarC.H(5);
                                                                                                            bbVar3.z(dpVarC);
                                                                                                            Cdo cdo = (Cdo) bbVar3;
                                                                                                            if (!cdo.f15117b.G()) {
                                                                                                                cdo.x();
                                                                                                            }
                                                                                                            dp dpVar = (dp) cdo.f15117b;
                                                                                                            dpVar.f11802b |= 8;
                                                                                                            dpVar.f11806f = iL2;
                                                                                                            if (!dgVar.f15117b.G()) {
                                                                                                                dgVar.x();
                                                                                                            }
                                                                                                            dh dhVar4 = (dh) dgVar.f15117b;
                                                                                                            dp dpVar2 = (dp) cdo.v();
                                                                                                            dpVar2.getClass();
                                                                                                            com.google.android.libraries.navigation.internal.adh.bz bzVar = dhVar4.f11791b;
                                                                                                            if (!bzVar.c()) {
                                                                                                                dhVar4.f11791b = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
                                                                                                            }
                                                                                                            dhVar4.f11791b.set(i16, dpVar2);
                                                                                                        }
                                                                                                    }
                                                                                                    com.google.android.libraries.navigation.internal.adh.bb bbVar4 = (com.google.android.libraries.navigation.internal.adh.bb) hcVar.H(5);
                                                                                                    bbVar4.z(hcVar);
                                                                                                    hb hbVar = (hb) bbVar4;
                                                                                                    df dfVar4 = hcVar.f12206d;
                                                                                                    if (dfVar4 == null) {
                                                                                                        dfVar4 = df.f11779a;
                                                                                                    }
                                                                                                    com.google.android.libraries.navigation.internal.adh.bb bbVar5 = (com.google.android.libraries.navigation.internal.adh.bb) dfVar4.H(5);
                                                                                                    bbVar5.z(dfVar4);
                                                                                                    de deVar = (de) bbVar5;
                                                                                                    if (!deVar.f15117b.G()) {
                                                                                                        deVar.x();
                                                                                                    }
                                                                                                    df dfVar5 = (df) deVar.f15117b;
                                                                                                    dh dhVar5 = (dh) dgVar.v();
                                                                                                    dhVar5.getClass();
                                                                                                    dfVar5.f11783d = dhVar5;
                                                                                                    dfVar5.f11781b |= 2;
                                                                                                    if (!hbVar.f15117b.G()) {
                                                                                                        hbVar.x();
                                                                                                    }
                                                                                                    hc hcVar2 = (hc) hbVar.f15117b;
                                                                                                    df dfVar6 = (df) deVar.v();
                                                                                                    dfVar6.getClass();
                                                                                                    hcVar2.f12206d = dfVar6;
                                                                                                    hcVar2.f12204b |= 2;
                                                                                                    emVar3.h((hc) hbVar.v());
                                                                                                    break;
                                                                                                }
                                                                                                i15++;
                                                                                            }
                                                                                        }
                                                                                        cgVar.f32622f = emVar3.g();
                                                                                        ev evVar = new ev();
                                                                                        Iterator it6 = iterable.iterator();
                                                                                        while (it6.hasNext()) {
                                                                                            com.google.android.libraries.navigation.internal.adh.ap apVar = (com.google.android.libraries.navigation.internal.adh.ap) it6.next();
                                                                                            com.google.android.libraries.navigation.internal.adh.bh bhVarS3 = com.google.android.libraries.navigation.internal.adh.bi.s(apVar);
                                                                                            bgVar5.h(bhVarS3);
                                                                                            if (bgVar5.A.n(bhVarS3.f15126d)) {
                                                                                                com.google.android.libraries.navigation.internal.adh.bh bhVarS4 = com.google.android.libraries.navigation.internal.adh.bi.s(apVar);
                                                                                                bgVar5.h(bhVarS4);
                                                                                                Object objK2 = bgVar5.A.k(bhVarS4.f15126d);
                                                                                                evVar.e(apVar, objK2 == null ? bhVarS4.f15124b : bhVarS4.c(objK2));
                                                                                            }
                                                                                        }
                                                                                        cgVar.f32628l = evVar.c();
                                                                                        ceVarC = ce.c(cgVar.a(), cd.SUCCESS);
                                                                                        if (dVar != null) {
                                                                                            Trace.endSection();
                                                                                        }
                                                                                    } catch (Throwable th13) {
                                                                                        if (dVarB7 == null) {
                                                                                            throw th13;
                                                                                        }
                                                                                        try {
                                                                                            Trace.endSection();
                                                                                            throw th13;
                                                                                        } catch (Throwable th14) {
                                                                                            th13.addSuppressed(th14);
                                                                                            throw th13;
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th15) {
                                                                                    if (dVarB6 == null) {
                                                                                        throw th15;
                                                                                    }
                                                                                    try {
                                                                                        Trace.endSection();
                                                                                        throw th15;
                                                                                    } catch (Throwable th16) {
                                                                                        th15.addSuppressed(th16);
                                                                                        throw th15;
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th17) {
                                                                                if (dVarB5 == null) {
                                                                                    throw th17;
                                                                                }
                                                                                try {
                                                                                    Trace.endSection();
                                                                                    throw th17;
                                                                                } catch (Throwable th18) {
                                                                                    th17.addSuppressed(th18);
                                                                                    throw th17;
                                                                                }
                                                                            }
                                                                        } catch (Throwable th19) {
                                                                            if (dVarB4 == null) {
                                                                                throw th19;
                                                                            }
                                                                            try {
                                                                                Trace.endSection();
                                                                                throw th19;
                                                                            } catch (Throwable th20) {
                                                                                th19.addSuppressed(th20);
                                                                                throw th19;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th21) {
                                                                        if (dVarB3 == null) {
                                                                            throw th21;
                                                                        }
                                                                        try {
                                                                            Trace.endSection();
                                                                            throw th21;
                                                                        } catch (Throwable th22) {
                                                                            th21.addSuppressed(th22);
                                                                            throw th21;
                                                                        }
                                                                    }
                                                                } catch (Throwable th23) {
                                                                    if (dVarB2 == null) {
                                                                        throw th23;
                                                                    }
                                                                    try {
                                                                        Trace.endSection();
                                                                        throw th23;
                                                                    } catch (Throwable th24) {
                                                                        th23.addSuppressed(th24);
                                                                        throw th23;
                                                                    }
                                                                }
                                                            } catch (Throwable th25) {
                                                                th = th25;
                                                            }
                                                        } catch (Throwable th26) {
                                                            th = th26;
                                                            th3 = th;
                                                            if (dVar != null) {
                                                                throw th3;
                                                            }
                                                            Trace.endSection();
                                                            throw th3;
                                                        }
                                                    } catch (Throwable th27) {
                                                        th = th27;
                                                        dVar = dVarC;
                                                    }
                                                } catch (IOException unused) {
                                                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1049)).p("Error unpacking vector tile with styles");
                                                    qVar = new q(cd.IO_ERROR, com.google.android.libraries.navigation.internal.ya.a.f39427a);
                                                    ceVarC = qVar;
                                                }
                                            } catch (IOException unused2) {
                                                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1049)).p("Error unpacking vector tile with styles");
                                                qVar = new q(cd.IO_ERROR, com.google.android.libraries.navigation.internal.ya.a.f39427a);
                                                ceVarC = qVar;
                                            }
                                        } catch (IOException unused3) {
                                            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1048)).p("Error unpacking style table entries in tile");
                                            qVar = new q(cd.STYLE_TABLES_UNAVAILABLE, com.google.android.libraries.navigation.internal.ya.a.f39427a);
                                        }
                                        if (((q) ceVarC).f32766a == cd.IO_ERROR) {
                                            com.google.android.libraries.navigation.internal.qw.h.b(eVarA);
                                        } else {
                                            com.google.android.libraries.navigation.internal.qw.h.b(eVarA);
                                        }
                                    } catch (com.google.android.libraries.navigation.internal.adh.cc | IndexOutOfBoundsException | DataFormatException unused4) {
                                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1047)).y("Error parsing proto for tile %s %s %s exception=", bxVar, "type=" + anVar.name(), "data.length=" + bArr2.length);
                                        ((com.google.android.libraries.navigation.internal.kb.i) bVar.a(com.google.android.libraries.navigation.internal.kd.q.f27563p)).a();
                                        q qVar2 = new q(cd.PARSE_ERROR, com.google.android.libraries.navigation.internal.ya.a.f39427a);
                                        com.google.android.libraries.navigation.internal.qw.h.b(eVarA);
                                        ceVarC = qVar2;
                                    }
                                } catch (Throwable th28) {
                                    th = th28;
                                    com.google.android.libraries.navigation.internal.qw.h.b(eVarA);
                                    throw th;
                                }
                            } catch (com.google.android.libraries.navigation.internal.adh.cc | IndexOutOfBoundsException | DataFormatException unused5) {
                                bArr2 = bArr3;
                                aVarC = aVarC;
                                lVarA = lVarA;
                            }
                            lVarA.a();
                            aVarC.close();
                            return ceVarC;
                        } catch (Throwable th29) {
                            th = th29;
                            th2 = th;
                            try {
                                lVarA.a();
                                throw th2;
                            } catch (Throwable th30) {
                                th2.addSuppressed(th30);
                                throw th2;
                            }
                        }
                    } catch (Throwable th31) {
                        th = th31;
                    }
                } catch (Throwable th32) {
                    th = th32;
                    th2 = th;
                    lVarA.a();
                    throw th2;
                }
            } catch (Throwable th33) {
                th = th33;
                th = th;
                try {
                    aVarC.close();
                    throw th;
                } catch (Throwable th34) {
                    th.addSuppressed(th34);
                    throw th;
                }
            }
        } catch (Throwable th35) {
            th = th35;
            th = th;
            aVarC.close();
            throw th;
        }
    }

    private static int l(com.google.android.libraries.navigation.internal.dv.s sVar, com.google.android.libraries.navigation.internal.ace.bg bgVar) {
        int i7 = sVar.f23234k;
        return i7 != 0 ? i7 : bgVar.f11568e;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bw
    public final int a() {
        return this.f32654q;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bw
    public final synchronized com.google.android.libraries.navigation.internal.dv.s b() {
        return this.f32658u;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bw
    public final synchronized com.google.android.libraries.geo.mapcore.api.model.az c() {
        return this.f32651n;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bw
    public final com.google.android.libraries.navigation.internal.acg.an d() {
        return this.f32650m;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bw
    public final synchronized void e(com.google.android.libraries.navigation.internal.dv.s sVar) {
        this.f32658u = sVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bw
    public final synchronized void f(com.google.android.libraries.geo.mapcore.api.model.az azVar) {
        this.f32651n = azVar;
    }

    public final bx h() {
        return this.f32639b.f32595a;
    }

    public final ci j() {
        return new ci(this.f32643f);
    }
}
