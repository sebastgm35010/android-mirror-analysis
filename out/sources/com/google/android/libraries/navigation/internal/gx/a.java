package com.google.android.libraries.navigation.internal.gx;

import com.google.android.libraries.navigation.internal.adh.x;
import com.google.android.libraries.navigation.internal.gs.o;
import com.google.android.libraries.navigation.internal.gs.p;
import com.google.android.libraries.navigation.internal.gv.e;
import com.google.android.libraries.navigation.internal.gv.f;
import com.google.android.libraries.navigation.internal.ze.by;
import com.mapbox.common.HttpHeaders;
import e6.q;
import e6.r;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class a extends q.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f25415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final by f25416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteArrayOutputStream f25417c = new ByteArrayOutputStream(8192);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25418d;

    public a(b bVar, by byVar) {
        this.f25415a = bVar;
        this.f25416b = byVar;
        this.f25418d = bVar.f25420b.f25252d.f25070e;
    }

    @Override // e6.q.b
    public final void onFailed(q qVar, r rVar, e6.c cVar) {
        this.f25416b.an(com.google.android.libraries.navigation.internal.hf.b.a(cVar));
    }

    @Override // e6.q.b
    public final void onReadCompleted(q qVar, r rVar, ByteBuffer byteBuffer) {
        byteBuffer.flip();
        this.f25417c.write(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.limit());
        byteBuffer.clear();
        qVar.c(byteBuffer);
    }

    @Override // e6.q.b
    public final void onRedirectReceived(q qVar, r rVar, String str) {
        if (this.f25418d > 0) {
            if (!this.f25415a.f25420b.f25249a.f25079c || b.b(str)) {
                this.f25418d--;
                qVar.b();
                return;
            } else {
                qVar.a();
                this.f25416b.an(new p(o.f25220h.d("Don't send authentication credentials to non-Google redirects.")));
                return;
            }
        }
        qVar.a();
        by byVar = this.f25416b;
        b bVar = this.f25415a;
        byVar.an(new p(o.f25220h.d("More redirects than allowed: " + bVar.f25420b.f25252d.f25070e)));
    }

    @Override // e6.q.b
    public final void onResponseStarted(q qVar, r rVar) {
        if (b.f25419a.contains(Integer.valueOf(rVar.b()))) {
            qVar.c(ByteBuffer.allocateDirect(8192));
            return;
        }
        qVar.a();
        this.f25416b.an(new p(o.f25220h.d("Expected HTTP status code 200, but got " + rVar.b())));
    }

    @Override // e6.q.b
    public final void onSucceeded(q qVar, r rVar) {
        try {
            e eVar = (e) f.f25273a.q();
            x xVarT = x.t(this.f25417c.toByteArray());
            if (!eVar.f15117b.G()) {
                eVar.x();
            }
            f fVar = (f) eVar.f15117b;
            fVar.f25275b |= 1;
            fVar.f25276c = xVarT;
            if (rVar.a().containsKey(HttpHeaders.CONTENT_TYPE) && !((List) rVar.a().get(HttpHeaders.CONTENT_TYPE)).isEmpty()) {
                String str = (String) ((List) rVar.a().get(HttpHeaders.CONTENT_TYPE)).get(0);
                if (!eVar.f15117b.G()) {
                    eVar.x();
                }
                f fVar2 = (f) eVar.f15117b;
                str.getClass();
                fVar2.f25275b |= 2;
                fVar2.f25277d = str;
            }
            this.f25416b.d(eVar.v());
        } catch (ClassCastException unused) {
            this.f25416b.an(new p(o.f25224l.d("Expected type HttpResponse")));
        }
    }
}
