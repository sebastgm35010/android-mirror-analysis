package org.apache.mina.handler.stream;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.mina.core.buffer.IoBuffer;

/* JADX INFO: loaded from: classes8.dex */
class IoSessionInputStream extends InputStream implements InputStreamRetargetInterface {
    private final IoBuffer buf;
    private volatile boolean closed;
    private IOException exception;
    private final Object mutex = new Object();
    private volatile boolean released;

    public IoSessionInputStream() {
        IoBuffer ioBufferAllocate = IoBuffer.allocate(16);
        this.buf = ioBufferAllocate;
        ioBufferAllocate.setAutoExpand(true);
        ioBufferAllocate.limit(0);
    }

    private void releaseBuffer() {
        if (this.released) {
            return;
        }
        this.released = true;
    }

    private boolean waitForData() throws IOException {
        if (this.released) {
            return false;
        }
        synchronized (this.mutex) {
            while (!this.released && this.buf.remaining() == 0 && this.exception == null) {
                try {
                    this.mutex.wait();
                } catch (InterruptedException e7) {
                    IOException iOException = new IOException("Interrupted while waiting for more data");
                    iOException.initCause(e7);
                    throw iOException;
                }
            }
        }
        if (this.exception != null) {
            releaseBuffer();
            throw this.exception;
        }
        if (!this.closed || this.buf.remaining() != 0) {
            return true;
        }
        releaseBuffer();
        return false;
    }

    @Override // java.io.InputStream
    public int available() {
        int iRemaining;
        if (this.released) {
            return 0;
        }
        synchronized (this.mutex) {
            iRemaining = this.buf.remaining();
        }
        return iRemaining;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            return;
        }
        synchronized (this.mutex) {
            this.closed = true;
            releaseBuffer();
            this.mutex.notifyAll();
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        synchronized (this.mutex) {
            try {
                if (!waitForData()) {
                    return -1;
                }
                return this.buf.get() & 255;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void throwException(IOException iOException) {
        synchronized (this.mutex) {
            try {
                if (this.exception == null) {
                    this.exception = iOException;
                    this.mutex.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    public void write(IoBuffer ioBuffer) {
        synchronized (this.mutex) {
            try {
                if (this.closed) {
                    return;
                }
                if (this.buf.hasRemaining()) {
                    this.buf.compact();
                    this.buf.put(ioBuffer);
                    this.buf.flip();
                } else {
                    this.buf.clear();
                    this.buf.put(ioBuffer);
                    this.buf.flip();
                    this.mutex.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i8) throws IOException {
        synchronized (this.mutex) {
            try {
                if (!waitForData()) {
                    return -1;
                }
                if (i8 > this.buf.remaining()) {
                    i8 = this.buf.remaining();
                }
                this.buf.get(bArr, i7, i8);
                return i8;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
