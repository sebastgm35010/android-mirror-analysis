package org.wlf.filedownloader.file_download.http_downloader;

import androidx.annotation.NonNull;
import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class ContentLengthInputStream extends InputStream implements InputStreamRetargetInterface {
    private final long mLength;
    private final InputStream mStream;

    public ContentLengthInputStream(InputStream inputStream, long j7) {
        this.mStream = inputStream;
        this.mLength = j7;
    }

    @Override // java.io.InputStream
    public int available() {
        return (int) this.mLength;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.mStream.close();
    }

    public long getLength() {
        return this.mLength;
    }

    @Override // java.io.InputStream
    public void mark(int i7) {
        this.mStream.mark(i7);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.mStream.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        return this.mStream.read();
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        this.mStream.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j7) throws IOException {
        return this.mStream.skip(j7);
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] bArr) throws IOException {
        return this.mStream.read(bArr);
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] bArr, int i7, int i8) throws IOException {
        return this.mStream.read(bArr, i7, i8);
    }
}
