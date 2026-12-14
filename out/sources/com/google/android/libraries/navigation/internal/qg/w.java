package com.google.android.libraries.navigation.internal.qg;

import android.content.Context;
import android.graphics.Bitmap;
import android.webkit.URLUtil;
import androidx.core.view.ViewCompat;
import androidx.tracing.Trace;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.libraries.navigation.internal.adh.ac;
import com.google.android.libraries.navigation.internal.adh.ad;
import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.adh.di;
import com.google.android.libraries.navigation.internal.adh.dr;
import com.google.android.libraries.navigation.internal.adh.ee;
import com.google.android.libraries.navigation.internal.aeg.ae;
import com.google.android.libraries.navigation.internal.aeg.af;
import com.google.android.libraries.navigation.internal.aeg.ai;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.kd.al;
import com.google.android.libraries.navigation.internal.ps.y;
import com.google.android.libraries.navigation.internal.ps.z;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.huawei.hms.framework.common.ContainerUtils;
import j$.net.URLDecoder;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.ref.SoftReference;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class w implements com.google.android.libraries.navigation.internal.qh.h {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f33665p = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f33668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f33669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f33670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f33671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Executor f33672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Executor f33673g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final br f33674h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final br f33675i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f33676j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f33677k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f33678l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    volatile com.google.android.libraries.navigation.internal.qe.b f33679m;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gs.g f33683t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f33684u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f33685v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final br f33686w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.qh.c f33687x;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f33666q = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.qg.w");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f33667r = TimeUnit.DAYS.toMillis(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f33664a = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f33682s = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gb.p f33681o = new j(this);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CountDownLatch f33680n = new CountDownLatch(1);

    public w(Context context, com.google.android.libraries.navigation.internal.gs.g gVar, com.google.android.libraries.navigation.internal.gs.f fVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, Executor executor, Executor executor2, com.google.android.libraries.navigation.internal.aei.a aVar3, com.google.android.libraries.navigation.internal.aei.a aVar4, com.google.android.libraries.navigation.internal.aei.a aVar5, com.google.android.libraries.navigation.internal.aei.a aVar6, br brVar, br brVar2, com.google.android.libraries.navigation.internal.aff.a aVar7, br brVar3) {
        this.f33668b = context;
        this.f33683t = gVar;
        this.f33687x = new a(fVar);
        this.f33670d = bVar;
        this.f33671e = aVar;
        this.f33684u = aVar2;
        this.f33672f = executor;
        this.f33673g = executor2;
        this.f33674h = brVar;
        this.f33675i = brVar2;
        this.f33685v = aVar7;
        this.f33678l = aVar3;
        this.f33669c = aVar4;
        this.f33676j = aVar6;
        this.f33677k = aVar5;
        this.f33686w = brVar3;
    }

    private final com.google.android.libraries.navigation.internal.qi.k h(String str, boolean z6) throws cc {
        com.google.android.libraries.navigation.internal.qi.k kVar = null;
        if (z6) {
            synchronized (this.f33675i) {
                try {
                    SoftReference softReference = (SoftReference) ((com.google.android.libraries.navigation.internal.gb.k) this.f33675i.a()).f(str);
                    kVar = softReference != null ? (com.google.android.libraries.navigation.internal.qi.k) softReference.get() : null;
                    if (kVar == null) {
                        ((com.google.android.libraries.navigation.internal.kb.h) ((com.google.android.libraries.navigation.internal.kc.b) this.f33669c.a()).a(al.f27397r)).a(false);
                        kVar = new com.google.android.libraries.navigation.internal.qi.k(str);
                        kVar.f33736c = false;
                        ((com.google.android.libraries.navigation.internal.gb.k) this.f33675i.a()).m(str, new SoftReference(kVar));
                    } else {
                        ((com.google.android.libraries.navigation.internal.kb.h) ((com.google.android.libraries.navigation.internal.kc.b) this.f33669c.a()).a(al.f27397r)).a(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            synchronized (this.f33674h) {
                try {
                    com.google.android.libraries.navigation.internal.qi.k kVar2 = (com.google.android.libraries.navigation.internal.qi.k) ((com.google.android.libraries.navigation.internal.gb.k) this.f33674h.a()).f(str);
                    if (kVar2 != null || this.f33679m == null) {
                        kVar = kVar2;
                    } else {
                        com.google.android.libraries.navigation.internal.qe.b bVar = this.f33679m;
                        com.google.android.libraries.navigation.internal.dv.h hVar = (com.google.android.libraries.navigation.internal.dv.h) com.google.android.libraries.navigation.internal.dv.i.f23183a.q();
                        int i7 = com.google.android.libraries.navigation.internal.dv.m.f23196a;
                        if (!hVar.f15117b.G()) {
                            hVar.x();
                        }
                        bi biVar = hVar.f15117b;
                        com.google.android.libraries.navigation.internal.dv.i iVar = (com.google.android.libraries.navigation.internal.dv.i) biVar;
                        if (i7 == 0) {
                            throw null;
                        }
                        iVar.f23186c = i7;
                        iVar.f23185b |= 1;
                        if (!biVar.G()) {
                            hVar.x();
                        }
                        com.google.android.libraries.navigation.internal.dv.i iVar2 = (com.google.android.libraries.navigation.internal.dv.i) hVar.f15117b;
                        str.getClass();
                        iVar2.f23185b |= 2;
                        iVar2.f23187d = str;
                        com.google.android.libraries.navigation.internal.dv.i iVar3 = (com.google.android.libraries.navigation.internal.dv.i) hVar.v();
                        try {
                            com.google.android.libraries.navigation.internal.dv.g gVarB = ((com.google.android.libraries.geo.mapcore.internal.store.diskcache.l) bVar).f4263b.b(iVar3);
                            if (gVarB != null) {
                                try {
                                    com.google.android.libraries.navigation.internal.adh.x xVar = gVarB.f23181c;
                                    ai aiVar = ai.f17704a;
                                    ar arVar = ar.f15069a;
                                    di diVar = di.f15213a;
                                    ar arVar2 = ar.f15069a;
                                    ac acVarK = xVar.k();
                                    bi biVarU = aiVar.u();
                                    try {
                                        dr drVarB = di.f15213a.b(biVarU);
                                        drVarB.h(biVarU, ad.p(acVarK), arVar2);
                                        drVarB.f(biVarU);
                                        try {
                                            acVarK.z(0);
                                            bi.I(biVarU);
                                            bi.I(biVarU);
                                            ai aiVar2 = (ai) biVarU;
                                            kVar = new com.google.android.libraries.navigation.internal.qi.k(str);
                                            kVar.f33736c = true;
                                            kVar.q(aiVar2);
                                        } catch (cc e7) {
                                            throw e7;
                                        }
                                    } catch (cc e8) {
                                        if (e8.f15145a) {
                                            throw new cc(e8);
                                        }
                                        throw e8;
                                    } catch (ee e9) {
                                        throw e9.a();
                                    } catch (IOException e10) {
                                        if (e10.getCause() instanceof cc) {
                                            throw ((cc) e10.getCause());
                                        }
                                        throw new cc(e10);
                                    } catch (RuntimeException e11) {
                                        if (e11.getCause() instanceof cc) {
                                            throw ((cc) e11.getCause());
                                        }
                                        throw e11;
                                    }
                                } catch (cc unused) {
                                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1183)).s("Failed to parse resource data from database of resource id= %s :", str);
                                    try {
                                        ((com.google.android.libraries.geo.mapcore.internal.store.diskcache.l) bVar).f4263b.e(iVar3);
                                    } catch (IOException unused2) {
                                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1184)).s("Failed to delete corrupt resources id= %s :", str);
                                    }
                                }
                            }
                        } catch (IOException unused3) {
                            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1185)).s("Failed to get resource %s", str);
                        }
                    }
                    if (kVar == null) {
                        ((com.google.android.libraries.navigation.internal.kb.h) ((com.google.android.libraries.navigation.internal.kc.b) this.f33669c.a()).a(al.f27397r)).a(false);
                        com.google.android.libraries.navigation.internal.qi.k kVar3 = new com.google.android.libraries.navigation.internal.qi.k(str);
                        kVar3.f33736c = true;
                        kVar = kVar3;
                    } else {
                        ((com.google.android.libraries.navigation.internal.kb.h) ((com.google.android.libraries.navigation.internal.kc.b) this.f33669c.a()).a(al.f27397r)).a(true);
                    }
                    ((com.google.android.libraries.navigation.internal.gb.k) this.f33674h.a()).m(str, kVar);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final com.google.android.libraries.navigation.internal.qi.k i(er erVar, int i7, String str, float f7, int i8, int i9, String str2, com.google.android.libraries.navigation.internal.qi.g gVar, int i10, int i11, com.google.android.libraries.navigation.internal.qi.m mVar) throws cc {
        com.google.android.libraries.navigation.internal.qi.k kVar;
        q qVar;
        com.google.android.libraries.navigation.internal.qi.k kVarC;
        StringBuilder sb = new StringBuilder();
        int size = erVar.size();
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            z zVar = (z) erVar.get(i13);
            sb.append("&name=");
            sb.append(zVar.f());
            sb.append("&highlight=");
            sb.append(zVar.c());
            sb.append("&filter=");
            sb.append(zVar.a());
            if (!aq.c(zVar.f())) {
                i12++;
            }
        }
        sb.append("&scale=");
        sb.append(i7);
        sb.append("&text=");
        sb.append(str);
        sb.append("&size=");
        sb.append(f7);
        sb.append("&color=");
        sb.append(i8);
        sb.append("&textAttributes=");
        sb.append(i9);
        sb.append("&contentWidth=");
        sb.append(0);
        sb.append("&contentHeight=");
        sb.append(0);
        com.google.android.libraries.navigation.internal.qi.k kVarH = h(sb.toString(), false);
        if (kVarH.o() || kVarH.p()) {
            kVar = kVarH;
            if (kVar.p()) {
                kVar.g(gVar);
            }
        } else {
            kVarH.i(true);
            q qVar2 = qVar;
            q qVar3 = new q(this, kVarH, i12, erVar.size(), this.f33670d, Boolean.FALSE, erVar, str, f7, i8, i9, 0, 0);
            int i14 = 0;
            while (i14 < erVar.size()) {
                String strF = ((z) erVar.get(i14)).f();
                if (strF.isEmpty()) {
                    qVar = qVar2;
                } else {
                    qVar = qVar2;
                    synchronized (qVar) {
                        kVarC = c(strF, str2, qVar, mVar);
                        qVar.f33659i[i14] = kVarC;
                    }
                    if (kVarC.o()) {
                        qVar.a(kVarC);
                    }
                }
                i14++;
                qVar2 = qVar;
            }
            kVar = kVarH;
            if (kVarH.p()) {
                kVar.g(gVar);
            }
        }
        return kVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qh.h
    public final com.google.android.libraries.navigation.internal.qi.k a(er erVar, int i7, String str, float f7, int i8, int i9, String str2, com.google.android.libraries.navigation.internal.qi.g gVar) {
        return i(erVar, i7, str, f7, i8, i9, str2, gVar, 0, 0, com.google.android.libraries.navigation.internal.qi.m.f33744a);
    }

    @Override // com.google.android.libraries.navigation.internal.qh.h
    public final com.google.android.libraries.navigation.internal.qi.k b(String str, String str2, com.google.android.libraries.navigation.internal.qi.g gVar) {
        return c(str, str2, gVar, com.google.android.libraries.navigation.internal.qi.m.f33744a);
    }

    public final com.google.android.libraries.navigation.internal.qi.k c(String str, String str2, com.google.android.libraries.navigation.internal.qi.g gVar, com.google.android.libraries.navigation.internal.qi.m mVar) {
        int i7;
        com.google.android.libraries.navigation.internal.qh.a aVar;
        Bitmap bitmapA;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("ResourceManagerImpl.getIconResource");
        try {
            String str3 = (str.startsWith("http://") || str.startsWith("https://") || str.startsWith("//") || str.startsWith("data:")) ? str : ((com.google.android.libraries.navigation.internal.nv.f) ((com.google.android.libraries.navigation.internal.nv.p) this.f33684u.a()).c()).f29605c + str;
            com.google.android.libraries.navigation.internal.qi.k kVarH = h(str3, false);
            if (!kVarH.o()) {
                if (str.startsWith("data:")) {
                    if (str.startsWith("data:image/svg")) {
                        ((com.google.android.libraries.navigation.internal.ye.h) f33666q.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1236)).p("SVG format not supported by Glide for data urls");
                    }
                    synchronized (kVarH) {
                        kVarH.g(gVar);
                    }
                    g(str3, new p(kVarH));
                } else {
                    URL urlI = com.google.android.libraries.navigation.internal.qh.g.i(str3);
                    if (urlI == null) {
                        aVar = null;
                    } else {
                        boolean zContains = str3.contains("texture/name=");
                        String query = urlI.getQuery();
                        HashMap map = new HashMap();
                        if (query != null) {
                            Iterator it = com.google.android.libraries.navigation.internal.qh.g.f33717j.g(query).iterator();
                            while (it.hasNext()) {
                                String[] strArrSplit = ((String) it.next()).split(ContainerUtils.KEY_VALUE_DELIMITER, 2);
                                if (strArrSplit.length == 2) {
                                    map.put(strArrSplit[0], strArrSplit[1]);
                                }
                            }
                        }
                        String str4 = (String) map.get("name");
                        if (!aq.c(str4)) {
                            ArrayList arrayList = new ArrayList();
                            for (String str5 : com.google.android.libraries.navigation.internal.qh.g.f33716i.g(str4)) {
                                if (str5.isEmpty()) {
                                    arrayList.add("");
                                } else if (zContains) {
                                    arrayList.add(com.google.android.libraries.navigation.internal.b.b.g(str5, "assets/textures/", ".png"));
                                } else if (str5.toLowerCase(Locale.US).endsWith(".png")) {
                                    arrayList.add(str5.replaceAll("icon\\/name=", ""));
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                String strDecode = (String) map.get("text");
                                if (!aq.c(strDecode)) {
                                    try {
                                        strDecode = URLDecoder.decode(strDecode, "UTF-8");
                                    } catch (UnsupportedEncodingException e7) {
                                        e7.getMessage();
                                        strDecode = "";
                                    }
                                }
                                boolean zContainsKey = map.containsKey("color");
                                int i8 = ViewCompat.MEASURED_STATE_MASK;
                                int iA = zContainsKey ? com.google.android.libraries.navigation.internal.hp.c.a("#".concat(String.valueOf((String) map.get("color"))), ViewCompat.MEASURED_STATE_MASK) : -16777216;
                                if (map.containsKey("textAttributes")) {
                                    try {
                                        i7 = Integer.parseInt(aq.b((String) map.get("textAttributes")));
                                    } catch (NumberFormatException unused) {
                                    }
                                } else {
                                    i7 = 8;
                                }
                                int i9 = i7;
                                float fRound = map.containsKey("psize") ? Math.round(Float.parseFloat(aq.b((String) map.get("psize"))) * 10.0f) / 10.0f : 12.0f;
                                if (map.containsKey("scale")) {
                                    float f7 = Float.parseFloat(aq.b((String) map.get("scale")));
                                    if (f7 <= 0.125d || f7 > 8.0f) {
                                    }
                                }
                                int[] iArrJ = com.google.android.libraries.navigation.internal.qh.g.f33718k;
                                int[] iArrJ2 = (!map.containsKey("highlight") || aq.c((String) map.get("highlight"))) ? iArrJ : com.google.android.libraries.navigation.internal.qh.g.j((String) map.get("highlight"));
                                if (map.containsKey("filter") && !aq.c((String) map.get("filter"))) {
                                    iArrJ = com.google.android.libraries.navigation.internal.qh.g.j((String) map.get("filter"));
                                }
                                em emVar = new em();
                                int i10 = 0;
                                while (i10 < arrayList.size()) {
                                    int i11 = i10 < iArrJ2.length ? iArrJ2[i10] : i8;
                                    int i12 = i10 < iArrJ.length ? iArrJ[i10] : 0;
                                    y yVarH = z.h();
                                    yVarH.f((String) arrayList.get(i10));
                                    yVarH.d(i11);
                                    yVarH.b(i12);
                                    emVar.h(yVarH.a());
                                    i10++;
                                    i8 = ViewCompat.MEASURED_STATE_MASK;
                                }
                                aVar = new com.google.android.libraries.navigation.internal.qh.a(emVar.g(), aq.b(strDecode), fRound, iA, i9, false, 0, 0);
                            }
                        }
                        aVar = null;
                    }
                    if (aVar == null || (bitmapA = ((com.google.android.libraries.navigation.internal.qh.f) this.f33678l.a()).a(aVar, null, null)) == null) {
                        kVarH = e(str3, str2, gVar, false, mVar);
                    } else {
                        kVarH.m(this.f33670d.g().toEpochMilli());
                        kVarH.k(bitmapA);
                        kVarH.n(3);
                    }
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            return kVarH;
        } catch (Throwable th) {
            if (dVarB == null) {
                throw th;
            }
            try {
                Trace.endSection();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qh.h
    public final com.google.android.libraries.navigation.internal.qi.k d(String str, String str2, com.google.android.libraries.navigation.internal.qi.g gVar) {
        return e(str, str2, gVar, false, com.google.android.libraries.navigation.internal.qi.m.f33744a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.qh.h
    public final com.google.android.libraries.navigation.internal.qi.k e(String str, String str2, com.google.android.libraries.navigation.internal.qi.g gVar, boolean z6, com.google.android.libraries.navigation.internal.qi.m mVar) throws cc {
        boolean zMatches;
        com.google.android.libraries.navigation.internal.qi.k kVarH = h(str, z6);
        try {
            ((com.google.android.libraries.navigation.internal.qh.f) this.f33678l.a()).c(str);
        } catch (IOException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1237)).p("IOException loading a resource in getResource");
        }
        synchronized (kVarH) {
            try {
                if (!kVarH.p()) {
                    long epochMilli = this.f33670d.g().toEpochMilli();
                    long jB = epochMilli - kVarH.b();
                    boolean z7 = kVarH.a() == 1 || kVarH.a() == 2;
                    if (f33667r < jB || kVarH.a() == 0 || (z7 && f33664a < jB)) {
                        kVarH.i(true);
                        kVarH.m(epochMilli);
                        boolean z8 = mVar.f33746b;
                        if (((com.google.android.libraries.navigation.internal.nv.d) ((com.google.android.libraries.navigation.internal.nv.p) this.f33684u.a()).b()).f29558d && ((com.google.android.libraries.navigation.internal.nv.d) ((com.google.android.libraries.navigation.internal.nv.p) this.f33684u.a()).b()).f29557c && z8) {
                            com.google.android.libraries.navigation.internal.qh.c cVar = this.f33687x;
                            s sVar = new s(this, str, kVarH);
                            Executor executor = this.f33673g;
                            if (URLUtil.isNetworkUrl(str)) {
                                er erVar = a.f33619a;
                                int i7 = ((lr) erVar).f40144c;
                                int i8 = 0;
                                do {
                                    if (i8 < i7) {
                                        zMatches = ((Pattern) erVar.get(i8)).matcher(str).matches();
                                        i8++;
                                    }
                                } while (!zMatches);
                                com.google.android.libraries.navigation.internal.gv.d dVar = com.google.android.libraries.navigation.internal.gv.d.f25270a;
                                com.google.android.libraries.navigation.internal.go.e eVar = new com.google.android.libraries.navigation.internal.gt.e(((a) cVar).f33620b.b()).f25252d;
                                bb bbVar = (bb) eVar.H(5);
                                bbVar.z(eVar);
                                com.google.android.libraries.navigation.internal.go.b bVar = (com.google.android.libraries.navigation.internal.go.b) bbVar;
                                if (!bVar.f15117b.G()) {
                                    bVar.x();
                                }
                                com.google.android.libraries.navigation.internal.go.e eVar2 = (com.google.android.libraries.navigation.internal.go.e) bVar.f15117b;
                                com.google.android.libraries.navigation.internal.go.e eVar3 = com.google.android.libraries.navigation.internal.go.e.f25065a;
                                str.getClass();
                                eVar2.f25067b |= 1;
                                eVar2.f25068c = str;
                                if (!bVar.f15117b.G()) {
                                    bVar.x();
                                }
                                bi biVar = bVar.f15117b;
                                com.google.android.libraries.navigation.internal.go.e eVar4 = (com.google.android.libraries.navigation.internal.go.e) biVar;
                                eVar4.f25067b |= 4;
                                eVar4.f25070e = 0;
                                int i9 = com.google.android.libraries.navigation.internal.go.d.f25063b;
                                if (!biVar.G()) {
                                    bVar.x();
                                }
                                com.google.android.libraries.navigation.internal.go.e eVar5 = (com.google.android.libraries.navigation.internal.go.e) bVar.f15117b;
                                int i10 = i9 - 1;
                                if (i9 == 0) {
                                    throw null;
                                }
                                eVar5.f25069d = i10;
                                eVar5.f25067b |= 2;
                                ((a) cVar).f33620b.b().f25240d = (com.google.android.libraries.navigation.internal.go.e) bVar.v();
                                ((a) cVar).f33620b.a().a(dVar, sVar, executor);
                            }
                            throw new IllegalArgumentException("Invalid URL: ".concat(String.valueOf(str)));
                        }
                        ae aeVar = (ae) af.f17697a.q();
                        if (!aeVar.f15117b.G()) {
                            aeVar.x();
                        }
                        af afVar = (af) aeVar.f15117b;
                        str.getClass();
                        afVar.f17699b |= 2;
                        afVar.f17701d = str;
                        if (str2 != null) {
                            if (!aeVar.f15117b.G()) {
                                aeVar.x();
                            }
                            af afVar2 = (af) aeVar.f15117b;
                            afVar2.f17699b |= 8;
                            afVar2.f17702e = str2;
                        }
                        if (kVarH.o()) {
                            long j7 = kVarH.f33739f;
                            if (!aeVar.f15117b.G()) {
                                aeVar.x();
                            }
                            af afVar3 = (af) aeVar.f15117b;
                            afVar3.f17699b |= 1;
                            afVar3.f17700c = j7;
                        }
                        this.f33683t.a((af) aeVar.v(), new v(this, kVarH), this.f33672f);
                    }
                }
                if (gVar != null && !kVarH.o()) {
                    kVarH.g(gVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return kVarH;
    }

    @Override // com.google.android.libraries.navigation.internal.qh.h
    public final synchronized void f() {
        if (this.f33682s) {
            return;
        }
        this.f33682s = true;
        this.f33673g.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qg.f
            @Override // java.lang.Runnable
            public final void run() {
                w wVar = this.f33628a;
                com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("ResourceManagerImpl.init");
                try {
                    ap.BACKGROUND_THREADPOOL.f();
                    com.google.android.libraries.navigation.internal.gb.f fVar = (com.google.android.libraries.navigation.internal.gb.f) wVar.f33671e.a();
                    com.google.android.libraries.navigation.internal.gb.p pVar = wVar.f33681o;
                    com.google.android.libraries.navigation.internal.ya.ar.q(pVar);
                    fVar.d(pVar, "ResourceManager");
                    com.google.android.libraries.navigation.internal.qe.b bVarA = ((com.google.android.libraries.navigation.internal.qe.a) wVar.f33677k.a()).a(wVar.f33670d);
                    if (bVarA != null) {
                        wVar.f33679m = bVarA;
                    }
                    wVar.f33680n.countDown();
                    if (dVarB != null) {
                        Trace.endSection();
                    }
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
            }
        });
    }

    public final void g(String str, com.google.android.libraries.navigation.internal.kl.a aVar) {
        RequestBuilder<Bitmap> requestBuilderListener = ((RequestManager) this.f33676j.a()).asBitmap().listener(new o(this, aVar));
        RequestOptions requestOptionsSkipMemoryCache = RequestOptions.downsampleOf(DownsampleStrategy.FIT_CENTER).skipMemoryCache(((com.google.android.libraries.navigation.internal.iu.a) this.f33685v).a().intValue() == 0);
        if (((Boolean) this.f33686w.a()).booleanValue()) {
            requestOptionsSkipMemoryCache = requestOptionsSkipMemoryCache.format(DecodeFormat.PREFER_RGB_565);
        }
        RequestBuilder<Bitmap> requestBuilderApply = requestBuilderListener.apply((BaseRequestOptions<?>) requestOptionsSkipMemoryCache);
        if (str.startsWith("//")) {
            str = "https:".concat(str);
        }
        requestBuilderApply.load(str).submit();
    }
}
