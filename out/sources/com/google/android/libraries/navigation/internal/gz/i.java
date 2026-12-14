package com.google.android.libraries.navigation.internal.gz;

import android.util.Base64;
import androidx.tracing.Trace;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.abb.af;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.aef.aa;
import com.google.android.libraries.navigation.internal.aef.ad;
import com.google.android.libraries.navigation.internal.aef.t;
import com.google.android.libraries.navigation.internal.aef.v;
import com.google.android.libraries.navigation.internal.di.aq;
import com.google.android.libraries.navigation.internal.gh.ae;
import com.google.android.libraries.navigation.internal.gh.ag;
import com.google.android.libraries.navigation.internal.gh.r;
import com.google.android.libraries.navigation.internal.gy.ai;
import com.google.android.libraries.navigation.internal.gy.aj;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.ac;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.by;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements l {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f25592l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f25593m = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.gz.i");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Executor f25594n = ac.INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cy f25595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f25596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final aj f25597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f25598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f25599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f25600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.a f25601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.c f25602h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aef.aj f25603i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile String f25604j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Executor f25605k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gj.f f25606o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ae f25607p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gt.e f25608q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f25609r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f25610s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ne.a f25611t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final an f25612u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final dg f25613v;

    public i(cy cyVar, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.gj.f fVar, ae aeVar, aj ajVar, com.google.android.libraries.navigation.internal.gt.e eVar, com.google.android.libraries.navigation.internal.aei.a aVar2, r rVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.kc.a aVar3, com.google.android.libraries.navigation.internal.kc.c cVar, Executor executor, String str, com.google.android.libraries.navigation.internal.ne.a aVar4, an anVar) {
        this.f25595a = cyVar;
        this.f25596b = aVar;
        this.f25606o = fVar;
        this.f25607p = aeVar;
        this.f25597c = ajVar;
        this.f25608q = eVar;
        this.f25598d = aVar2;
        this.f25599e = rVar;
        this.f25605k = executor;
        boolean z6 = true;
        if (str != null && str.isEmpty()) {
            z6 = false;
        }
        ar.a(z6);
        this.f25610s = str;
        this.f25600f = bVar;
        this.f25601g = aVar3;
        this.f25602h = cVar;
        this.f25611t = aVar4;
        this.f25612u = anVar;
        com.google.android.libraries.navigation.internal.aef.aj ajVar2 = eVar.f25254f;
        ar.r(ajVar2, "Null RequestId. Make sure request_handler is added to the rpc definition.");
        this.f25603i = ajVar2;
        dg dgVar = eVar.f25255g;
        ar.r(dgVar, "Null response Parser.");
        this.f25613v = dgVar;
        this.f25609r = Thread.currentThread().getName();
    }

    private final String b() {
        if (!this.f25612u.g()) {
            return null;
        }
        com.google.android.libraries.navigation.internal.fn.a aVar = (com.google.android.libraries.navigation.internal.fn.a) this.f25612u.c();
        this.f25595a.getClass();
        return (String) aVar.a().orElse(null);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0122 A[Catch: all -> 0x0041, Exception -> 0x00e3, TryCatch #6 {Exception -> 0x00e3, blocks: (B:22:0x005f, B:24:0x00c6, B:42:0x0156, B:68:0x0265, B:69:0x0268, B:76:0x0295, B:75:0x0292, B:27:0x00e6, B:29:0x00ea, B:31:0x00f1, B:32:0x00f3, B:34:0x00f7, B:36:0x00fd, B:37:0x00ff, B:38:0x0122, B:39:0x014b, B:79:0x0298), top: B:99:0x005f, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x014c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.libraries.navigation.internal.gz.l
    public final bh a(ai aiVar, final com.google.android.libraries.navigation.internal.gs.k kVar) {
        com.google.android.libraries.navigation.internal.gh.e eVar;
        r rVar;
        String strB;
        aa aaVar;
        com.google.android.libraries.navigation.internal.xv.a aVarA = com.google.android.libraries.navigation.internal.xv.d.a("AsyncGmmServerProtocolRpc.send");
        try {
            by byVar = new by();
            this.f25597c.b(aiVar);
            com.google.android.libraries.navigation.internal.gt.b bVarA = aiVar.a("apiToken");
            if (bVarA != null) {
                com.google.android.libraries.navigation.internal.gh.e eVar2 = (com.google.android.libraries.navigation.internal.gh.e) this.f25598d.a();
                String str = (String) bVarA.a();
                if (!eVar2.f24885f.get()) {
                    synchronized (eVar2.f24884e) {
                        aaVar = eVar2.f24884e;
                    }
                    if (!aaVar.f15117b.G()) {
                        aaVar.x();
                    }
                    ad adVar = (ad) aaVar.f15117b;
                    ad adVar2 = ad.f16291a;
                    str.getClass();
                    adVar.f16293c |= 32;
                    adVar.f16311u = str;
                    eVar2.f24885f.set(true);
                }
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                ae aeVar = this.f25607p;
                r rVar2 = this.f25599e;
                com.google.android.libraries.navigation.internal.ne.a aVar = this.f25611t;
                rVar2.c(dataOutputStream.size());
                dataOutputStream.writeShort(24);
                dataOutputStream.writeLong(-1L);
                dataOutputStream.writeUTF(aVar.c().toLanguageTag());
                dataOutputStream.writeUTF(aeVar.f24872a);
                dataOutputStream.writeUTF(aeVar.f24873b);
                dataOutputStream.writeUTF((String) aeVar.f24874c.a());
                int size = dataOutputStream.size() - ((int) rVar2.f24927d);
                rVar2.f24928e = size;
                rVar2.f24924a.f24960b += (long) size;
                rVar2.f24926c.c();
                rVar2.f24925b.f(rVar2.f24928e);
                cy cyVar = this.f25595a;
                if (cyVar instanceof af) {
                    com.google.android.libraries.navigation.internal.gh.e eVar3 = (com.google.android.libraries.navigation.internal.gh.e) this.f25598d.a();
                    r rVar3 = this.f25599e;
                    int i7 = com.google.android.libraries.navigation.internal.gt.e.f25248k;
                    ag.d(eVar3.f(new com.google.android.libraries.navigation.internal.gt.d(null), null), com.google.android.libraries.navigation.internal.aef.aj.CLIENT_PROPERTIES_2_REQUEST, dataOutputStream, rVar3);
                    this.f25604j = null;
                } else if (cyVar instanceof v) {
                    t tVar = ((v) cyVar).f17672d;
                    if (tVar == null) {
                        tVar = t.f17652a;
                    }
                    if (tVar.f17662j) {
                        t tVar2 = ((v) cyVar).f17672d;
                        if (tVar2 == null) {
                            tVar2 = t.f17652a;
                        }
                        String str2 = tVar2.f17661i;
                        com.google.android.libraries.navigation.internal.gh.e eVar4 = (com.google.android.libraries.navigation.internal.gh.e) this.f25598d.a();
                        r rVar4 = this.f25599e;
                        String strB2 = b();
                        int i8 = com.google.android.libraries.navigation.internal.gt.e.f25248k;
                        ag.d(eVar4.f(new com.google.android.libraries.navigation.internal.gt.d(str2), strB2), com.google.android.libraries.navigation.internal.aef.aj.CLIENT_PROPERTIES_2_REQUEST, dataOutputStream, rVar4);
                        this.f25604j = str2;
                    } else {
                        ((com.google.android.libraries.navigation.internal.gh.e) this.f25598d.a()).c();
                        this.f25604j = ((com.google.android.libraries.navigation.internal.gh.e) this.f25598d.a()).a();
                        eVar = (com.google.android.libraries.navigation.internal.gh.e) this.f25598d.a();
                        rVar = this.f25599e;
                        strB = b();
                        synchronized (eVar.f24884e) {
                            ag.d(eVar.f(null, strB), com.google.android.libraries.navigation.internal.aef.aj.CLIENT_PROPERTIES_2_REQUEST, dataOutputStream, rVar);
                        }
                    }
                } else {
                    ((com.google.android.libraries.navigation.internal.gh.e) this.f25598d.a()).c();
                    this.f25604j = ((com.google.android.libraries.navigation.internal.gh.e) this.f25598d.a()).a();
                    eVar = (com.google.android.libraries.navigation.internal.gh.e) this.f25598d.a();
                    rVar = this.f25599e;
                    strB = b();
                    synchronized (eVar.f24884e) {
                        ag.d(eVar.f(null, strB), com.google.android.libraries.navigation.internal.aef.aj.CLIENT_PROPERTIES_2_REQUEST, dataOutputStream, rVar);
                    }
                }
                ag.d(this.f25595a, this.f25603i, dataOutputStream, this.f25599e);
                dataOutputStream.close();
                URL urlA = this.f25606o.a();
                f fVar = new f(this, byteArrayOutputStream, kVar);
                e eVar5 = new e(this, byVar, new g(this, kVar, this.f25613v));
                e6.b bVar = (e6.b) this.f25596b.a();
                String externalForm = urlA.toExternalForm();
                Executor executor = f25594n;
                e6.g.a aVar2 = (e6.g.a) bVar.f(externalForm, eVar5, executor).b();
                aVar2.f(new com.google.android.libraries.navigation.internal.gw.a(this.f25595a.getClass(), kVar));
                aVar2.i(fVar, executor);
                com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("AsyncGmmServerProtocolRpc writeMetadata");
                try {
                    aVar2.d("POST");
                    aVar2.a("Content-Type", "application/binary");
                    com.google.android.libraries.navigation.internal.gt.b bVarA2 = aiVar.a("Authorization");
                    if (bVarA2 != null) {
                        aVar2.a(bVarA2.b(), "Bearer " + ((String) bVarA2.a()));
                    }
                    com.google.android.libraries.navigation.internal.gt.b bVar2 = aiVar.f25447a;
                    if (bVar2 != null) {
                        String strB3 = bVar2.b();
                        String strConcat = "";
                        Iterator it = ((List) bVar2.a()).iterator();
                        while (it.hasNext()) {
                            String strEncodeToString = Base64.encodeToString(((aq) it.next()).r().m(), 11);
                            if (!strConcat.isEmpty()) {
                                strConcat = strConcat.concat(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                            }
                            strConcat = strConcat + "w " + strEncodeToString;
                        }
                        aVar2.a(strB3, strConcat);
                    }
                    String str3 = this.f25610s;
                    if (!com.google.android.libraries.navigation.internal.ya.aq.c(str3)) {
                        aVar2.a("X-Google-Maps-Mobile-API", str3);
                    }
                    com.google.android.libraries.navigation.internal.gt.b bVarA3 = aiVar.a("X-Device-Elapsed-Time");
                    if (bVarA3 != null) {
                        aVar2.a("X-Device-Elapsed-Time", (String) bVarA3.a());
                    }
                    com.google.android.libraries.navigation.internal.gt.b bVarA4 = aiVar.a("X-Device-Boot-Count");
                    if (bVarA4 != null) {
                        aVar2.a("X-Device-Boot-Count", (String) bVarA4.a());
                    }
                    if (dVarB != null) {
                        Trace.endSection();
                    }
                    e6.g gVarG = aVar2.g();
                    com.google.android.libraries.navigation.internal.xw.c.c(byVar, new b(gVarG), ac.INSTANCE);
                    Objects.requireNonNull(kVar);
                    byVar.l(com.google.android.libraries.navigation.internal.xw.f.b(new Runnable() { // from class: com.google.android.libraries.navigation.internal.gz.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            kVar.a();
                        }
                    }), this.f25605k);
                    gVarG.d();
                } catch (Throwable th) {
                    if (dVarB != null) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e7) {
                byVar.an(e7);
            }
            aVarA.close();
            return byVar;
        } catch (Throwable th3) {
            try {
                aVarA.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }
}
