package com.google.android.libraries.navigation.internal.hb;

import com.google.android.libraries.navigation.internal.acg.ad;
import com.google.android.libraries.navigation.internal.acg.af;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.gy.ai;
import com.google.android.libraries.navigation.internal.gy.aj;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.ac;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.by;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements com.google.android.libraries.navigation.internal.gz.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cy f25700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gh.r f25701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f25702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.a f25703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gq.b f25704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Executor f25705g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25706j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final g f25707k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final aj f25708l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.c f25709m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f25710n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final x f25711o = new x();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f25712p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gt.e f25713q;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f25698h = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.hb.q");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f25697a = com.google.android.libraries.navigation.internal.gu.k.f25264a.f18367a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Executor f25699i = ac.INSTANCE;

    public q(cy cyVar, com.google.android.libraries.navigation.internal.aei.a aVar, g gVar, aj ajVar, com.google.android.libraries.navigation.internal.gh.r rVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.kc.a aVar2, com.google.android.libraries.navigation.internal.kc.c cVar, Executor executor, com.google.android.libraries.navigation.internal.aff.a aVar3, String str, com.google.android.libraries.navigation.internal.gq.b bVar2, com.google.android.libraries.navigation.internal.gt.e eVar) {
        this.f25700b = cyVar;
        this.f25706j = aVar;
        this.f25707k = gVar;
        this.f25708l = ajVar;
        this.f25702d = bVar;
        this.f25703e = aVar2;
        this.f25709m = cVar;
        this.f25701c = rVar;
        this.f25705g = executor;
        this.f25710n = aVar3;
        boolean z6 = true;
        if (str != null && str.isEmpty()) {
            z6 = false;
        }
        ar.a(z6);
        this.f25712p = str;
        this.f25704f = bVar2;
        this.f25713q = eVar;
    }

    private final long c(String str) throws com.google.android.libraries.navigation.internal.gs.p {
        try {
            String file = new URL(str).getFile();
            long jA = t.a(((af) this.f25710n.a()).f12563e);
            int length = file.length() + 1;
            long[] jArr = new long[length];
            jArr[0] = jA;
            int i7 = 0;
            while (i7 < file.length()) {
                int i8 = i7 + 1;
                jArr[i8] = t.a(file.codePointAt(i7));
                i7 = i8;
            }
            long j7 = 0;
            for (int i9 = 0; i9 < length; i9++) {
                j7 = ((j7 * 1729) + jArr[i9]) % 131071;
            }
            return j7;
        } catch (MalformedURLException e7) {
            throw new com.google.android.libraries.navigation.internal.gs.p(com.google.android.libraries.navigation.internal.gs.o.f25219g.c(e7));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gz.l
    public final bh a(ai aiVar, final com.google.android.libraries.navigation.internal.gs.k kVar) {
        p pVar;
        by byVar = new by();
        cy cyVar = this.f25700b;
        if (cyVar instanceof com.google.android.libraries.navigation.internal.acg.aj) {
            pVar = p.PAINT;
        } else {
            if (!(cyVar instanceof ad)) {
                throw new IllegalArgumentException("No Paint protocol RequestType for ".concat(String.valueOf(cyVar)));
            }
            pVar = p.GET_PARAMETERS;
        }
        try {
            String externalForm = this.f25707k.a().toExternalForm();
            if (!externalForm.endsWith("/")) {
                externalForm = externalForm.concat("/");
            }
            if (pVar.equals(p.GET_PARAMETERS) && externalForm.endsWith("/vt/")) {
                externalForm = externalForm.substring(0, externalForm.length() - 3);
            }
            String str = externalForm + pVar.f25696c + "?";
            cy cyVar2 = this.f25700b;
            com.google.android.libraries.navigation.internal.yq.g gVar = com.google.android.libraries.navigation.internal.yq.g.f40602e;
            String strConcat = str.concat(String.valueOf("bpb=".concat(String.valueOf(gVar.i(cyVar2.m())))));
            n nVar = new n(this, byVar, new o(this, pVar));
            this.f25701c.c(0L);
            this.f25701c.a(strConcat.length(), false);
            e6.g.a aVar = (e6.g.a) ((e6.b) this.f25706j.a()).f(strConcat, nVar, f25699i).b();
            aVar.d("GET");
            long jC = c(strConcat);
            this.f25708l.b(aiVar);
            com.google.android.libraries.navigation.internal.gt.b bVarA = aiVar.a("Authorization");
            if (bVarA != null) {
                aVar.a(bVarA.b(), "Bearer ".concat(String.valueOf((String) bVarA.a())));
            }
            aVar.a("X-Client-Signature", Long.toString(jC));
            String str2 = this.f25712p;
            if (!aq.c(str2)) {
                aVar.a("X-Google-Maps-Mobile-API", str2);
            }
            b bVar = this.f25713q.f25258j;
            if (bVar != null && bVar.a()) {
                aVar.a("x-geo-tile-fetching-context", gVar.i(((com.google.android.libraries.navigation.internal.acd.j) bVar.f25660a.v()).m()));
            }
            aVar.f(new com.google.android.libraries.navigation.internal.gw.a(this.f25700b.getClass(), kVar));
            e6.g gVarG = aVar.g();
            com.google.android.libraries.navigation.internal.xw.c.c(byVar, new j(gVarG), ac.INSTANCE);
            byVar.l(com.google.android.libraries.navigation.internal.xw.f.b(new Runnable() { // from class: com.google.android.libraries.navigation.internal.hb.i
                @Override // java.lang.Runnable
                public final void run() {
                    String str3 = q.f25697a;
                    kVar.a();
                }
            }), this.f25705g);
            gVarG.d();
            this.f25702d.d();
            return byVar;
        } catch (Exception e7) {
            byVar.an(e7);
            return byVar;
        }
    }

    public final void b() {
        byte[] bArrE = ((e6.b) this.f25706j.a()).e();
        if (bArrE == null || bArrE.length <= 0) {
            return;
        }
        this.f25709m.j();
    }
}
