package com.google.android.libraries.navigation.internal.gz;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.kd.ap;
import com.google.android.libraries.navigation.internal.kd.z;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ze.by;
import com.google.common.net.HttpHeaders;
import e6.q;
import e6.r;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class e extends q.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final by f25583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f25584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f25585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ i f25586d;

    public e(i iVar, by byVar, g gVar) {
        this.f25586d = iVar;
        this.f25583a = byVar;
        this.f25584b = gVar;
    }

    @Override // e6.q.b
    public final void onFailed(q qVar, r rVar, e6.c cVar) {
        this.f25586d.f25605k.execute(new d(this, cVar));
    }

    @Override // e6.q.b
    public final void onReadCompleted(q qVar, r rVar, ByteBuffer byteBuffer) throws Exception {
        byteBuffer.flip();
        try {
            h hVar = this.f25585c;
            ByteBuffer byteBuffer2 = hVar.f25590a;
            if (byteBuffer2 != null) {
                byteBuffer2.put(byteBuffer);
            } else {
                if (hVar.f25591b == null) {
                    throw new NullPointerException("Neither the ByteBuffer nor the ByteArrayOutputStream is non-null!");
                }
                int iRemaining = byteBuffer.remaining();
                byte[] bArr = new byte[iRemaining];
                byteBuffer.get(bArr);
                hVar.f25591b.write(bArr, 0, iRemaining);
            }
        } catch (Exception e7) {
            this.f25583a.an(e7);
        }
        byteBuffer.clear();
        qVar.c(byteBuffer);
    }

    @Override // e6.q.b
    public final void onRedirectReceived(q qVar, r rVar, String str) throws Exception {
        new RuntimeException("Unexpected redirect received from GMM Server for request: ".concat(this.f25586d.f25595a.getClass().getName()));
        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 582)).p("AsyncGmmServerProtocolRpc");
    }

    @Override // e6.q.b
    public final void onResponseStarted(q qVar, r rVar) {
        z zVarA;
        try {
            g gVar = this.f25584b;
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("GmmServerResponseReader readResponseHeaders");
            try {
                gVar.f25587a.b(gVar.f25588b.f25600f.c());
                Map mapA = rVar.a();
                int iB = rVar.b();
                if (iB != 200) {
                    throw new com.google.android.libraries.navigation.internal.gs.p(com.google.android.libraries.navigation.internal.gs.o.a(iB));
                }
                if (mapA.containsKey(HttpHeaders.SERVER_TIMING)) {
                    Map mapA2 = com.google.android.libraries.navigation.internal.hf.d.a((List) mapA.get(HttpHeaders.SERVER_TIMING));
                    if (mapA2.containsKey("gfet4t7")) {
                        Map map = (Map) mapA2.get("gfet4t7");
                        if (map.containsKey("dur") && (zVarA = ap.a(gVar.f25588b.f25595a.getClass())) != null) {
                            ((com.google.android.libraries.navigation.internal.kb.k) gVar.f25588b.f25601g.a(zVarA)).a(Math.round(Double.parseDouble((String) map.get("dur"))));
                        }
                    }
                }
                if (!mapA.containsKey("Content-Type") || !"application/binary".equals(aq.b((String) ((List) mapA.get("Content-Type")).get(0)))) {
                    throw new com.google.android.libraries.navigation.internal.gs.p(com.google.android.libraries.navigation.internal.gs.o.f25217e);
                }
                h hVar = mapA.containsKey(HttpHeaders.CONTENT_LENGTH) ? new h(Integer.parseInt((String) ((List) mapA.get(HttpHeaders.CONTENT_LENGTH)).get(0))) : new h();
                if (dVarB != null) {
                    Trace.endSection();
                }
                this.f25585c = hVar;
                qVar.c(ByteBuffer.allocateDirect(131072));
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
            this.f25583a.an(e7);
        }
    }

    @Override // e6.q.b
    public final void onSucceeded(q qVar, r rVar) {
        this.f25586d.f25605k.execute(new c(this));
    }

    @Override // e6.q.b
    public final void onCanceled(q qVar, r rVar) {
    }
}
