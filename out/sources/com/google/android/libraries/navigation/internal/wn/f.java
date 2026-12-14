package com.google.android.libraries.navigation.internal.wn;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.ze.by;
import com.google.common.net.HttpHeaders;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class f extends e6.q.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final by f38733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ g f38734c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hf.a f38732a = new com.google.android.libraries.navigation.internal.hf.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f38735d = 32;

    public f(g gVar, by byVar) {
        this.f38734c = gVar;
        this.f38733b = byVar;
    }

    @Override // e6.q.b
    public final void onCanceled(e6.q qVar, e6.r rVar) {
        this.f38734c.f38737a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wn.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f38729a.f38733b.cancel(false);
            }
        });
    }

    @Override // e6.q.b
    public final void onFailed(e6.q qVar, e6.r rVar, final e6.c cVar) {
        this.f38734c.f38737a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wn.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f38727a.f38733b.an(com.google.android.libraries.navigation.internal.hf.b.a(cVar));
            }
        });
    }

    @Override // e6.q.b
    public final void onReadCompleted(e6.q qVar, e6.r rVar, ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            qVar.c(byteBuffer);
            return;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f38735d);
        this.f38732a.b(byteBufferAllocateDirect);
        qVar.c(byteBufferAllocateDirect);
    }

    @Override // e6.q.b
    public final void onRedirectReceived(e6.q qVar, e6.r rVar, String str) {
        this.f38734c.f38737a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wn.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f38730a.f38733b.an(new com.google.android.libraries.navigation.internal.gs.p(com.google.android.libraries.navigation.internal.gs.o.f25215c));
            }
        });
    }

    @Override // e6.q.b
    public final void onResponseStarted(e6.q qVar, e6.r rVar) {
        try {
            int iB = rVar.b();
            if (iB != 200) {
                this.f38733b.an(new com.google.android.libraries.navigation.internal.gs.p(com.google.android.libraries.navigation.internal.gs.o.a(iB)));
                return;
            }
            Map mapA = rVar.a();
            if (mapA.containsKey(HttpHeaders.CONTENT_LENGTH)) {
                this.f38735d = Integer.parseInt((String) ((List) mapA.get(HttpHeaders.CONTENT_LENGTH)).get(0));
            }
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f38735d);
            this.f38732a.b(byteBufferAllocateDirect);
            qVar.c(byteBufferAllocateDirect);
        } catch (RuntimeException e7) {
            this.f38733b.an(e7);
        }
    }

    @Override // e6.q.b
    public final void onSucceeded(e6.q qVar, e6.r rVar) {
        this.f38734c.f38737a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wn.e
            @Override // java.lang.Runnable
            public final void run() {
                f fVar = this.f38731a;
                try {
                    fVar.f38733b.d(((dg) com.google.android.libraries.navigation.internal.adn.l.f15426b.H(7)).f(fVar.f38732a.a()));
                } catch (Exception e7) {
                    fVar.f38733b.an(e7);
                }
            }
        });
    }
}
