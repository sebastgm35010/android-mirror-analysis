package com.fasterxml.jackson.core.io;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class MergedStream extends InputStream implements InputStreamRetargetInterface {
    byte[] _buffer;
    protected final IOContext _context;
    final int _end;
    final InputStream _in;
    int _ptr;

    public MergedStream(IOContext iOContext, InputStream inputStream, byte[] bArr, int i7, int i8) {
        this._context = iOContext;
        this._in = inputStream;
        this._buffer = bArr;
        this._ptr = i7;
        this._end = i8;
    }

    private void freeMergedBuffer() {
        byte[] bArr = this._buffer;
        if (bArr != null) {
            this._buffer = null;
            IOContext iOContext = this._context;
            if (iOContext != null) {
                iOContext.releaseReadIOBuffer(bArr);
            }
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this._buffer != null ? this._end - this._ptr : this._in.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        freeMergedBuffer();
        this._in.close();
    }

    @Override // java.io.InputStream
    public void mark(int i7) {
        if (this._buffer == null) {
            this._in.mark(i7);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this._buffer == null && this._in.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = this._buffer;
        if (bArr == null) {
            return this._in.read();
        }
        int i7 = this._ptr;
        int i8 = i7 + 1;
        this._ptr = i8;
        int i9 = bArr[i7] & 255;
        if (i8 >= this._end) {
            freeMergedBuffer();
        }
        return i9;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        if (this._buffer == null) {
            this._in.reset();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j7) throws IOException {
        long j8;
        if (this._buffer != null) {
            int i7 = this._end;
            int i8 = this._ptr;
            j8 = i7 - i8;
            if (j8 > j7) {
                this._ptr = i8 + ((int) j7);
                return j7;
            }
            freeMergedBuffer();
            j7 -= j8;
        } else {
            j8 = 0;
        }
        return j7 > 0 ? j8 + this._in.skip(j7) : j8;
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i8) throws IOException {
        byte[] bArr2 = this._buffer;
        if (bArr2 != null) {
            int i9 = this._end;
            int i10 = this._ptr;
            int i11 = i9 - i10;
            if (i8 > i11) {
                i8 = i11;
            }
            System.arraycopy(bArr2, i10, bArr, i7, i8);
            int i12 = this._ptr + i8;
            this._ptr = i12;
            if (i12 >= this._end) {
                freeMergedBuffer();
            }
            return i8;
        }
        return this._in.read(bArr, i7, i8);
    }
}
