package com.google.ar.imp.core.media;

import android.media.MediaDataSource;
import com.google.android.libraries.navigation.UsedByNative;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
@UsedByNative
class ImpMediaDataSource extends MediaDataSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f42853a;

    @UsedByNative
    public ImpMediaDataSource() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return this.f42853a.length;
    }

    @Override // android.media.MediaDataSource
    public final synchronized int readAt(long j7, byte[] bArr, int i7, int i8) {
        byte[] bArr2 = this.f42853a;
        long length = bArr2.length;
        if (j7 >= length) {
            return -1;
        }
        long j8 = i8;
        long j9 = j7 + j8;
        if (j9 > length) {
            i8 = (int) ((j8 - j9) + length);
        }
        System.arraycopy(bArr2, (int) j7, bArr, i7, i8);
        return i8;
    }

    @UsedByNative
    public synchronized void setData(byte[] bArr) {
        this.f42853a = bArr;
    }
}
