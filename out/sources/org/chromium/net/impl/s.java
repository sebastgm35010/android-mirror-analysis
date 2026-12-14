package org.chromium.net.impl;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public final class s extends e6.o {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final e6.o f59471f0;

    public s(e6.o oVar) {
        this.f59471f0 = oVar;
    }

    @Override // e6.o, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f59471f0.close();
    }

    @Override // e6.o
    public long getLength() {
        return this.f59471f0.getLength();
    }

    @Override // e6.o
    public void read(e6.p pVar, ByteBuffer byteBuffer) {
        this.f59471f0.read(pVar, byteBuffer);
    }

    @Override // e6.o
    public void rewind(e6.p pVar) {
        this.f59471f0.rewind(pVar);
    }
}
