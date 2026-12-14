package com.google.android.libraries.navigation.internal.wn;

import com.google.android.libraries.navigation.internal.ze.by;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
final class s extends e6.q.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final by f38762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ t f38763b;

    public s(t tVar, by byVar) {
        this.f38763b = tVar;
        this.f38762a = byVar;
    }

    @Override // e6.q.b
    public final void onCanceled(e6.q qVar, e6.r rVar) {
        this.f38763b.f38767a.execute(new q(this));
    }

    @Override // e6.q.b
    public final void onFailed(e6.q qVar, e6.r rVar, e6.c cVar) {
        this.f38763b.f38767a.execute(new p(this, cVar));
    }

    @Override // e6.q.b
    public final void onRedirectReceived(e6.q qVar, e6.r rVar, String str) throws Exception {
        this.f38763b.f38767a.execute(new r(this));
    }

    @Override // e6.q.b
    public final void onResponseStarted(e6.q qVar, e6.r rVar) {
        try {
            int iB = rVar.b();
            if (iB == 200) {
                qVar.c(ByteBuffer.allocateDirect(1024));
            } else {
                this.f38762a.an(new com.google.android.libraries.navigation.internal.gs.p(com.google.android.libraries.navigation.internal.gs.o.a(iB)));
            }
        } catch (Exception e7) {
            this.f38762a.an(e7);
        }
    }

    @Override // e6.q.b
    public final void onSucceeded(e6.q qVar, e6.r rVar) {
        this.f38763b.f38767a.execute(new o(this));
    }

    @Override // e6.q.b
    public final void onReadCompleted(e6.q qVar, e6.r rVar, ByteBuffer byteBuffer) throws Exception {
    }
}
