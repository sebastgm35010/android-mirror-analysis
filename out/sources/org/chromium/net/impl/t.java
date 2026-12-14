package org.chromium.net.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public final class t extends e6.q.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e6.q.b f59472f;

    public t(e6.q.b bVar) {
        this.f59472f = bVar;
    }

    @Override // e6.q.b
    public void onCanceled(e6.q qVar, e6.r rVar) {
        this.f59472f.onCanceled(qVar, rVar);
    }

    @Override // e6.q.b
    public void onFailed(e6.q qVar, e6.r rVar, e6.c cVar) {
        this.f59472f.onFailed(qVar, rVar, cVar);
    }

    @Override // e6.q.b
    public void onReadCompleted(e6.q qVar, e6.r rVar, ByteBuffer byteBuffer) {
        this.f59472f.onReadCompleted(qVar, rVar, byteBuffer);
    }

    @Override // e6.q.b
    public void onRedirectReceived(e6.q qVar, e6.r rVar, String str) {
        this.f59472f.onRedirectReceived(qVar, rVar, str);
    }

    @Override // e6.q.b
    public void onResponseStarted(e6.q qVar, e6.r rVar) {
        this.f59472f.onResponseStarted(qVar, rVar);
    }

    @Override // e6.q.b
    public void onSucceeded(e6.q qVar, e6.r rVar) {
        this.f59472f.onSucceeded(qVar, rVar);
    }
}
