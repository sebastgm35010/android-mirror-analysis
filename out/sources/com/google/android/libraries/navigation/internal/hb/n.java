package com.google.android.libraries.navigation.internal.hb;

import com.google.android.libraries.navigation.internal.acg.af;
import com.google.android.libraries.navigation.internal.acg.ax;
import com.google.android.libraries.navigation.internal.acg.az;
import com.google.android.libraries.navigation.internal.acg.z;
import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.di;
import com.google.android.libraries.navigation.internal.kd.ap;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.yu.de;
import com.google.android.libraries.navigation.internal.ze.by;
import com.google.common.net.HttpHeaders;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class n extends e6.q.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final by f25686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ q f25687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f25688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hf.a f25689d = new com.google.android.libraries.navigation.internal.hf.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f25690e = 1;

    public n(q qVar, by byVar, o oVar) {
        this.f25687b = qVar;
        this.f25686a = byVar;
        this.f25688c = oVar;
    }

    private final void b(e6.r rVar) {
        Map mapA = rVar.a();
        String str = q.f25697a;
        if (mapA.containsKey(str)) {
            Iterator it = ((List) mapA.get(str)).iterator();
            while (it.hasNext()) {
                String strTrim = aq.b((String) it.next()).trim();
                if (!strTrim.isEmpty()) {
                    try {
                        byte[] bArrJ = com.google.android.libraries.navigation.internal.yq.g.f40601d.j(strTrim);
                        com.google.android.libraries.navigation.internal.gq.b bVar = this.f25687b.f25704f;
                        ar arVar = ar.f15069a;
                        di diVar = di.f15213a;
                        bi biVarV = bi.v(de.f41241a, bArrJ, 0, bArrJ.length, ar.f15069a);
                        bi.I(biVarV);
                        bVar.a((de) biVarV);
                    } catch (Exception unused) {
                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 595)).p("Unable to parse a ServerVersionMetadata proto ");
                    }
                }
            }
        }
    }

    final /* synthetic */ void a(e6.r rVar) {
        dg dgVar;
        try {
            try {
                ByteBuffer byteBufferA = this.f25689d.a();
                o oVar = this.f25688c;
                oVar.f25692b.f25701c.c(byteBufferA.position());
                byte[] bArr = new byte[byteBufferA.remaining()];
                byteBufferA.get(bArr);
                ar arVarC = ar.c();
                int iOrdinal = oVar.f25691a.ordinal();
                if (iOrdinal == 0) {
                    dgVar = (dg) ax.f12672a.H(7);
                } else {
                    if (iOrdinal != 1) {
                        throw null;
                    }
                    dgVar = (dg) af.f12558a.H(7);
                }
                if (oVar.f25691a.equals(p.PAINT)) {
                    arVarC.d(z.f12894b);
                    arVarC.d(az.f12677b);
                } else {
                    oVar.f25691a.equals(p.GET_PARAMETERS);
                }
                Object objI = dgVar.i(bArr, arVarC);
                oVar.f25692b.f25701c.b(byteBufferA.position());
                oVar.f25692b.f25702d.d();
                this.f25686a.d(objI);
                this.f25687b.b();
            } catch (Exception e7) {
                String str = q.f25697a;
                this.f25686a.an(e7);
            }
            b(rVar);
        } catch (Throwable th) {
            b(rVar);
            throw th;
        }
    }

    @Override // e6.q.b
    public final void onFailed(e6.q qVar, e6.r rVar, e6.c cVar) {
        this.f25687b.f25705g.execute(new l(this, cVar));
    }

    @Override // e6.q.b
    public final void onReadCompleted(e6.q qVar, e6.r rVar, ByteBuffer byteBuffer) throws Exception {
        try {
            if (byteBuffer.hasRemaining()) {
                qVar.c(byteBuffer);
                return;
            }
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(131072);
            this.f25689d.b(byteBufferAllocateDirect);
            qVar.c(byteBufferAllocateDirect);
        } catch (Exception e7) {
            this.f25686a.an(e7);
        }
    }

    @Override // e6.q.b
    public final void onRedirectReceived(e6.q qVar, e6.r rVar, String str) throws Exception {
        int i7 = this.f25690e;
        this.f25690e = i7 - 1;
        if (i7 > 0) {
            qVar.b();
            return;
        }
        qVar.a();
        this.f25687b.f25705g.execute(new m(this));
    }

    @Override // e6.q.b
    public final void onResponseStarted(e6.q qVar, e6.r rVar) {
        com.google.android.libraries.navigation.internal.kd.z zVarA;
        try {
            int iB = rVar.b();
            if (iB != 200) {
                this.f25686a.an(new com.google.android.libraries.navigation.internal.gs.p(com.google.android.libraries.navigation.internal.gs.o.a(iB)));
                return;
            }
            Map mapA = rVar.a();
            if (mapA.containsKey(HttpHeaders.SERVER_TIMING)) {
                Map mapA2 = com.google.android.libraries.navigation.internal.hf.d.a((List) mapA.get(HttpHeaders.SERVER_TIMING));
                if (mapA2.containsKey("gfet4t7")) {
                    Map map = (Map) mapA2.get("gfet4t7");
                    if (map.containsKey("dur") && (zVarA = ap.a(this.f25687b.f25700b.getClass())) != null) {
                        ((com.google.android.libraries.navigation.internal.kb.k) this.f25687b.f25703e.a(zVarA)).a(Math.round(Double.parseDouble((String) map.get("dur"))));
                    }
                }
            }
            Map mapA3 = rVar.a();
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(mapA3.containsKey(HttpHeaders.CONTENT_LENGTH) ? Integer.parseInt((String) ((List) mapA3.get(HttpHeaders.CONTENT_LENGTH)).get(0)) + 1 : 131072);
            this.f25689d.b(byteBufferAllocateDirect);
            qVar.c(byteBufferAllocateDirect);
        } catch (Exception e7) {
            this.f25686a.an(e7);
        }
    }

    @Override // e6.q.b
    public final void onSucceeded(e6.q qVar, final e6.r rVar) {
        this.f25687b.f25705g.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.hb.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f25681a.a(rVar);
            }
        });
    }

    @Override // e6.q.b
    public final void onCanceled(e6.q qVar, e6.r rVar) {
    }
}
